package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.bos.util.*;

public class CapitalBizPostFacade extends AbstractBizCtrl implements ICapitalBizPostFacade
{
    public CapitalBizPostFacade()
    {
        super();
        registerInterface(ICapitalBizPostFacade.class, this);
    }
    public CapitalBizPostFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ICapitalBizPostFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("CD72B3AC");
    }
    private CapitalBizPostFacadeController getController() throws BOSException
    {
        return (CapitalBizPostFacadeController)getBizController();
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]字符串[%returndesc]-User defined method
     *@param jsonStr json字符串
     *@return
     */
    public String test(String jsonStr) throws BOSException
    {
        try {
            return getController().test(getContext(), jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *金融机构同步-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String sysBank(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().sysBank(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *单体银行提款申请-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String singleBankApply(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().singleBankApply(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *银团提款申请-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String teamBankApply(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().teamBankApply(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *还本付息-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String repayCapitalAndInterest(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().repayCapitalAndInterest(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *还本付息批量-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String repayCapitalAndInterestBatch(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().repayCapitalAndInterestBatch(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *扣额表-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String quotaLimit(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().quotaLimit(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *费用付款_资金-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String paymentCAP(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().paymentCAP(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *费用付款_财务-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String paymentFIN(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().paymentFIN(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *费用红冲-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String paymentRF(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().paymentRF(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *应计会计利息-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String accruedInterest(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().accruedInterest(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *费用分摊-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String costShare(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().costShare(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *扣额表批量-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String quotaLimitBatch(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().quotaLimitBatch(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *应计会计利息批量-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String accruedInterestBatch(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().accruedInterestBatch(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *单体银行提款变更-User defined method
     *@param eleasingCode 交易码
     *@param jsonStr json字符串
     *@return
     */
    public String singleBankChange(String eleasingCode, String jsonStr) throws BOSException
    {
        try {
            return getController().singleBankChange(getContext(), eleasingCode, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}