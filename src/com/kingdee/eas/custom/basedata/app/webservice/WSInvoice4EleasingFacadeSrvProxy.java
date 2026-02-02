package com.kingdee.eas.custom.basedata.app.webservice;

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

public class WSInvoice4EleasingFacadeSrvProxy { 

    public String creatMakeInvoiceReq( String data , String timeStamp , boolean isEncrypt , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().creatMakeInvoiceReq(
            data,
            timeStamp,
            isEncrypt,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    private com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade getController() {
        try {
        if (WSConfig.getRomoteLocate()!=null&&WSConfig.getRomoteLocate().equals("false")){
            Message message =MessageContext.getCurrentContext().getRequestMessage();
            SOAPEnvelope soap =message.getSOAPEnvelope();
            SOAPHeaderElement headerElement=soap.getHeaderByName(WSConfig.loginQName,WSConfig.loginSessionId);
            String SessionId=headerElement.getValue();
            return ( com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade )BOSObjectFactory.createBOSObject( SessionId , "com.kingdee.eas.custom.basedata.Invoice4EleasingFacade") ; 
        } else {
            return ( com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade )BOSObjectFactory.createRemoteBOSObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.basedata.Invoice4EleasingFacade" , com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade.class ) ; 
        }
        }
        catch( Throwable e ) {
            return ( com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade )ORMEngine.createRemoteObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.basedata.Invoice4EleasingFacade" , com.kingdee.eas.custom.basedata.IInvoice4EleasingFacade.class ) ; 
        }
    }

    private BeanConvertHelper getBeanConvertor() {
        return new BeanConvertHelper(); 
    }

}