package com.kingdee.eas.custom.gl.cf.app.webservice;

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

public class WSCapitalBizPostFacadeSrvProxy { 

    public String repayCapitalAndInterest( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().repayCapitalAndInterest(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String teamBankApply( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().teamBankApply(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String costShare( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().costShare(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String paymentFIN( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().paymentFIN(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String paymentCAP( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().paymentCAP(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String quotaLimit( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().quotaLimit(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String paymentRF( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().paymentRF(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String sysBank( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().sysBank(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String quotaLimitBatch( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().quotaLimitBatch(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String singleBankApply( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().singleBankApply(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String repayCapitalAndInterestBatch( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().repayCapitalAndInterestBatch(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String singleBankChange( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().singleBankChange(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String accruedInterest( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().accruedInterest(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String test( String jsonStr ) throws WSInvokeException {
        try {
            return getController().test(
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String accruedInterestBatch( String eleasingCode , String jsonStr ) throws WSInvokeException {
        try {
            return getController().accruedInterestBatch(
            eleasingCode,
            jsonStr);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    private com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade getController() {
        try {
        if (WSConfig.getRomoteLocate()!=null&&WSConfig.getRomoteLocate().equals("false")){
            Message message =MessageContext.getCurrentContext().getRequestMessage();
            SOAPEnvelope soap =message.getSOAPEnvelope();
            SOAPHeaderElement headerElement=soap.getHeaderByName(WSConfig.loginQName,WSConfig.loginSessionId);
            String SessionId=headerElement.getValue();
            return ( com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade )BOSObjectFactory.createBOSObject( SessionId , "com.kingdee.eas.custom.gl.cf.CapitalBizPostFacade") ; 
        } else {
            return ( com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade )BOSObjectFactory.createRemoteBOSObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.gl.cf.CapitalBizPostFacade" , com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade.class ) ; 
        }
        }
        catch( Throwable e ) {
            return ( com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade )ORMEngine.createRemoteObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.gl.cf.CapitalBizPostFacade" , com.kingdee.eas.custom.gl.cf.ICapitalBizPostFacade.class ) ; 
        }
    }

    private BeanConvertHelper getBeanConvertor() {
        return new BeanConvertHelper(); 
    }

}