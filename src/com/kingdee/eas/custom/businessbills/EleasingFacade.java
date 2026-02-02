package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class EleasingFacade extends AbstractBizCtrl implements IEleasingFacade
{
    public EleasingFacade()
    {
        super();
        registerInterface(IEleasingFacade.class, this);
    }
    public EleasingFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IEleasingFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("CECC6086");
    }
    private EleasingFacadeController getController() throws BOSException
    {
        return (EleasingFacadeController)getBizController();
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]返回json[%returndesc]-User defined method
     *@param json 传入json
     *@return
     */
    public String test(String json) throws BOSException
    {
        try {
            return getController().test(getContext(), json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同基本信息-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编码
     *@return
     */
    public String contractBase(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().contractBase(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同租金序列-User defined method
     *@param json json
     *@return
     */
    public String contractRentSeq(String json) throws BOSException
    {
        try {
            return getController().contractRentSeq(getContext(), json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同收付计划-User defined method
     *@param json json
     *@return
     */
    public String contractRevPlan(String json) throws BOSException
    {
        try {
            return getController().contractRevPlan(getContext(), json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同状态变更-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String contractState(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().contractState(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *资金核销-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String fundBill(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().fundBill(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *租金核销-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String rentBill(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().rentBill(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *预收-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String preBill(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().preBill(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *资产分类-User defined method
     *@param json json
     *@return
     */
    public String proportionRecord(String json) throws BOSException
    {
        try {
            return getController().proportionRecord(getContext(), json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *调息-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String interestRateChange(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().interestRateChange(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *票据接口-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@return
     */
    public String invoice(String json, String eleasingCode) throws BOSException
    {
        try {
            return getController().invoice(getContext(), json, eleasingCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *应付单接口-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String payConfirm(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().payConfirm(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发票作废/红冲-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@return
     */
    public String cancelOrRedInvoice(String json, String eleasingCode) throws BOSException
    {
        try {
            return getController().cancelOrRedInvoice(getContext(), json, eleasingCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发票查询接口-User defined method
     *@param json json
     *@param eleasingCode 交易码
     *@return
     */
    public String queryInvoice(String json, String eleasingCode) throws BOSException
    {
        try {
            return getController().queryInvoice(getContext(), json, eleasingCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]返回json[%returndesc]-User defined method
     *@param json 传入json
     *@param eleasingCode 交易码
     *@return
     */
    public String closeAccount(String json, String eleasingCode) throws BOSException
    {
        try {
            return getController().closeAccount(getContext(), json, eleasingCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]返回json[%returndesc]-User defined method
     *@param json 传入json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String marginDeduction(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().marginDeduction(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]返回json[%returndesc]-User defined method
     *@param json 传入json
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String putPayment(String json, String eleasingCode, String bizSysNo) throws BOSException
    {
        try {
            return getController().putPayment(getContext(), json, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *客商变更-User defined method
     *@param csm 客户变更信息
     *@param eleasingCode 交易码
     *@return
     */
    public String customerChange(String csm, String eleasingCode) throws BOSException, EASBizException
    {
        try {
            return getController().customerChange(getContext(), csm, eleasingCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *客商变更支持多前端-User defined method
     *@param csm 客户变更信息
     *@param eleasingCode 交易码
     *@param bizSysNo 业务系统编号
     *@return
     */
    public String customerChange(String csm, String eleasingCode, String bizSysNo) throws BOSException, EASBizException
    {
        try {
            return getController().customerChange(getContext(), csm, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}