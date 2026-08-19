
import com.ibm.broker.javacompute.MbJavaComputeNode;
import com.ibm.broker.plugin.MbElement;
import com.ibm.broker.plugin.MbException;
import com.ibm.broker.plugin.MbMessage;
import com.ibm.broker.plugin.MbMessageAssembly;
import com.ibm.broker.plugin.MbOutputTerminal;
import com.ibm.broker.plugin.MbPolicy;
import com.ibm.broker.plugin.MbUserException;

public class AggregateFlow_JavaCompute extends MbJavaComputeNode {

	public void evaluate(MbMessageAssembly inAssembly) throws MbException {
	    MbOutputTerminal out = getOutputTerminal("out");

	    MbMessage inMessage = inAssembly.getMessage();
	    MbMessageAssembly outAssembly = null;
	    try {
	        MbMessage outMessage = new MbMessage(inMessage);
	        outAssembly = new MbMessageAssembly(inAssembly, outMessage);

	        // ----------------------------------------------------------
	        // 1. محاولة جلب الـ Policy (جرب الصيغتين للأمان)
	        MbPolicy myPolicy = null;
	        try {
	            // جرب الصيغة المباشرة أولاً
	            myPolicy = MbPolicy.getPolicy("UserDefined", "{Task5_Policies}:HTTPSInputPolicy");
	        } catch (Exception e) {
	            // إذا فشلت جرب بدون أقواس المشروع
	            myPolicy = MbPolicy.getPolicy("UserDefined", "Task5_Policies:HTTPSInputPolicy");
	        }

	        if (myPolicy == null) {
	            // تجربة البحث باسم الـ Policy المباشر فقط
	            myPolicy = MbPolicy.getPolicy("UserDefined", "HTTPSInputPolicy");
	        }

	        // 2. التحقق وقراءة القيم
	        if (myPolicy != null) {
	            String service1 = myPolicy.getPropertyValueAsString("service1Url");
	            String service2 = myPolicy.getPropertyValueAsString("service2Url");
	            String service3 = myPolicy.getPropertyValueAsString("service3Url");

	            // تخزين القيم في الـ Environment
	            MbMessage env = outAssembly.getGlobalEnvironment();
	            MbElement rootEnv = env.getRootElement();
	            
	            rootEnv.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "Service1Url", service1);
	            rootEnv.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "Service2Url", service2);
	            rootEnv.createElementAsLastChild(MbElement.TYPE_NAME_VALUE, "Service3Url", service3);
	        } else {
	            throw new MbUserException(this, "evaluate()", "", "", "Policy HTTPSInputPolicy could not be found on server!", null);
	        }
	        // ----------------------------------------------------------

	    } catch (MbException e) {
	        throw e;
	    } catch (Exception e) {
	        throw new MbUserException(this, "evaluate()", "", "", e.toString(), null);
	    }

	    out.propagate(outAssembly);
	}

	@Override
	public void onPreSetupValidation() throws MbException {
	}

	@Override
	public void onSetup() throws MbException {
	}

	@Override
	public void onStart() throws MbException {
	}

	@Override
	public void onStop(boolean wait) throws MbException {
	}

	@Override
	public void onTearDown() throws MbException {
	}

}