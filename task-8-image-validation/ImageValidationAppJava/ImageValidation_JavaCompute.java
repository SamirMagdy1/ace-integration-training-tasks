import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;
import java.util.Iterator;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

import com.ibm.broker.javacompute.MbJavaComputeNode;
import com.ibm.broker.plugin.MbElement;
import com.ibm.broker.plugin.MbException;
import com.ibm.broker.plugin.MbMessage;
import com.ibm.broker.plugin.MbMessageAssembly;
import com.ibm.broker.plugin.MbOutputTerminal;

public class ImageValidation_JavaCompute extends MbJavaComputeNode {

    @Override
    public void evaluate(MbMessageAssembly inAssembly) throws MbException {

        MbOutputTerminal out = getOutputTerminal("out");

        // Create new message for output
        MbMessage outMessage = new MbMessage(inAssembly.getMessage());
        MbMessageAssembly outAssembly = new MbMessageAssembly(inAssembly, outMessage);

        try {
            MbElement imageElement = inAssembly.getMessage()
                    .getRootElement()
                    .getFirstElementByPath("JSON/Data/image");

            if (imageElement == null) {
                throw new Exception("Field 'image' not found.");
            }

            String imageBase64 = imageElement.getValueAsString();

            if (imageBase64 == null || imageBase64.trim().isEmpty()) {
                throw new Exception("Image is empty.");
            }

            // Clean up Data URI headers if present (e.g., "data:image/png;base64,...")
            if (imageBase64.contains(",")) {
                imageBase64 = imageBase64.substring(imageBase64.indexOf(",") + 1);
            }

            byte[] imageBytes;
            try {
                imageBytes = Base64.getDecoder().decode(imageBase64.trim());
            } catch (IllegalArgumentException ex) {
                throw new Exception("Invalid Base64 string format.");
            }

            BufferedImage image = ImageIO.read(new ByteArrayInputStream(imageBytes));

            if (image == null) {
                throw new Exception("Payload is not a valid or supported image format.");
            }

            // Detect format name
            String format = "UNKNOWN";
            try (ImageInputStream stream = ImageIO.createImageInputStream(new ByteArrayInputStream(imageBytes))) {
                Iterator<ImageReader> readers = ImageIO.getImageReaders(stream);
                if (readers.hasNext()) {
                    ImageReader reader = readers.next();
                    format = reader.getFormatName();
                    reader.dispose();
                }
            }

            // ----------------------------------------------------------
            // 4. Build SUCCESS JSON Response
            // ----------------------------------------------------------
            MbElement jsonRoot = prepareJsonBody(outMessage);

            // Add fields to JSON/Data/
            jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "status", "SUCCESS");
            jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "isImage", true);
            jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "imageType", format);
            jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "width", image.getWidth());
            jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "height", image.getHeight());

        } catch (Exception e) {
        	
            try {
                MbElement jsonRoot = prepareJsonBody(outMessage);

                jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "status", "FAILED");
                jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "isImage", false);
                jsonRoot.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "message", 
                        e.getMessage() != null ? e.getMessage() : e.toString());
            } catch (MbException mbe) {
                throw mbe;
            }
        }

        // Propagate output
        out.propagate(outAssembly);
    }

    /**
     * Helper to clear old JSON elements and establish a valid ACE JSON tree structure:
     * JSON (Parser) -> Data (Object Root)
     */
    private MbElement prepareJsonBody(MbMessage message) throws MbException {
        MbElement root = message.getRootElement();

        // Remove existing JSON domain if present
        MbElement oldJson = root.getFirstElementByPath("JSON");
        if (oldJson != null) {
            oldJson.delete();
        }

        // Create the top-level JSON domain parser element
        MbElement jsonDomain = root.createElementAsLastChild("JSON");

        // Create the mandatory JSON object container element "Data"
        return jsonDomain.createElementAsLastChild(MbElement.TYPE_NAME, "Data", null);
    }
}