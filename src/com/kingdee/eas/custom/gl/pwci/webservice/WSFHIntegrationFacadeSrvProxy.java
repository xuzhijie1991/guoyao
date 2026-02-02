package com.kingdee.eas.custom.gl.pwci.webservice;

import org.apache.axis.Message;

import org.apache.axis.MessageContext;

import org.apache.axis.message.SOAPEnvelope;

import org.apache.axis.message.SOAPHeaderElement;

import com.kingdee.bos.webservice.WSConfig;

import com.kingdee.bos.webservice.WSInvokeException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ObjectMultiPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.orm.core.ORMEngine;
import com.kingdee.bos.webservice.BeanConvertHelper;
import com.kingdee.bos.webservice.BOSTypeConvertor;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.bos.webservice.WSConfig;
import com.kingdee.bos.webservice.MetaDataHelper;
import com.kingdee.bos.BOSObjectFactory;

public class WSFHIntegrationFacadeSrvProxy { 

    public String voucherSub( String json , String transactionCode ) throws WSInvokeException {
        try {
            return getController().voucherSub(
            json,
            transactionCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public void addLog( String interfaceType , String requestMsg , String responseMsg , boolean isSuccess ) throws WSInvokeException {
        try {
            getController().addLog(
            interfaceType,
            requestMsg,
            responseMsg,
            isSuccess
            );
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    private com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade getController() {
        try {
        if (WSConfig.getRomoteLocate()!=null&&WSConfig.getRomoteLocate().equals("false")){
            Message message =MessageContext.getCurrentContext().getRequestMessage();
            SOAPEnvelope soap =message.getSOAPEnvelope();
            SOAPHeaderElement headerElement=soap.getHeaderByName(WSConfig.loginQName,WSConfig.loginSessionId);
            String SessionId=headerElement.getValue();
            return ( com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade )BOSObjectFactory.createBOSObject( SessionId , "com.kingdee.eas.custom.gl.pwci.FHIntegrationFacade") ; 
        } else {
            return ( com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade )BOSObjectFactory.createRemoteBOSObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.gl.pwci.FHIntegrationFacade" , com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade.class ) ; 
        }
        }
        catch( Throwable e ) {
            return ( com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade )ORMEngine.createRemoteObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.gl.pwci.FHIntegrationFacade" , com.kingdee.eas.custom.gl.pwci.IFHIntegrationFacade.class ) ; 
        }
    }

    private BeanConvertHelper getBeanConvertor() {
        return new BeanConvertHelper(); 
    }

}