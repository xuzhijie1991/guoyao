package com.kingdee.eas.custom.businessbills.webservice;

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

public class WSEleasingFacadeSrvProxy { 

    public String contractState( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().contractState(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String closeAccount( String json , String eleasingCode ) throws WSInvokeException {
        try {
            return getController().closeAccount(
            json,
            eleasingCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String contractRentSeq( String json ) throws WSInvokeException {
        try {
            return getController().contractRentSeq(
            json);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String proportionRecord( String json ) throws WSInvokeException {
        try {
            return getController().proportionRecord(
            json);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String customerChange( String csm , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().customerChange(
            csm,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String customerChange( String csm , String eleasingCode ) throws WSInvokeException {
        try {
            return getController().customerChange(
            csm,
            eleasingCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String contractRevPlan( String json ) throws WSInvokeException {
        try {
            return getController().contractRevPlan(
            json);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String payConfirm( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().payConfirm(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String contractBase( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().contractBase(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String rentBill( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().rentBill(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String preBill( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().preBill(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String interestRateChange( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().interestRateChange(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String test( String json ) throws WSInvokeException {
        try {
            return getController().test(
            json);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String fundBill( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().fundBill(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String cancelOrRedInvoice( String json , String eleasingCode ) throws WSInvokeException {
        try {
            return getController().cancelOrRedInvoice(
            json,
            eleasingCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String invoice( String json , String eleasingCode ) throws WSInvokeException {
        try {
            return getController().invoice(
            json,
            eleasingCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String putPayment( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().putPayment(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String queryInvoice( String json , String eleasingCode ) throws WSInvokeException {
        try {
            return getController().queryInvoice(
            json,
            eleasingCode);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    public String marginDeduction( String json , String eleasingCode , String bizSysNo ) throws WSInvokeException {
        try {
            return getController().marginDeduction(
            json,
            eleasingCode,
            bizSysNo);
        }
        catch( Throwable e ) {
            throw new WSInvokeException( e ) ;
        }
    }

    private com.kingdee.eas.custom.businessbills.IEleasingFacade getController() {
        try {
        if (WSConfig.getRomoteLocate()!=null&&WSConfig.getRomoteLocate().equals("false")){
            Message message =MessageContext.getCurrentContext().getRequestMessage();
            SOAPEnvelope soap =message.getSOAPEnvelope();
            SOAPHeaderElement headerElement=soap.getHeaderByName(WSConfig.loginQName,WSConfig.loginSessionId);
            String SessionId=headerElement.getValue();
            return ( com.kingdee.eas.custom.businessbills.IEleasingFacade )BOSObjectFactory.createBOSObject( SessionId , "com.kingdee.eas.custom.businessbills.EleasingFacade") ; 
        } else {
            return ( com.kingdee.eas.custom.businessbills.IEleasingFacade )BOSObjectFactory.createRemoteBOSObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.businessbills.EleasingFacade" , com.kingdee.eas.custom.businessbills.IEleasingFacade.class ) ; 
        }
        }
        catch( Throwable e ) {
            return ( com.kingdee.eas.custom.businessbills.IEleasingFacade )ORMEngine.createRemoteObject( WSConfig.getSrvURL() , "com.kingdee.eas.custom.businessbills.EleasingFacade" , com.kingdee.eas.custom.businessbills.IEleasingFacade.class ) ; 
        }
    }

    private BeanConvertHelper getBeanConvertor() {
        return new BeanConvertHelper(); 
    }

}