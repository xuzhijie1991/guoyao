package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import java.lang.StringBuffer;
import com.kingdee.bos.BOSException;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.bos.util.*;

public class CFModuleFacade extends AbstractBizCtrl implements ICFModuleFacade
{
    public CFModuleFacade()
    {
        super();
        registerInterface(ICFModuleFacade.class, this);
    }
    public CFModuleFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ICFModuleFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F735D0B0");
    }
    private CFModuleFacadeController getController() throws BOSException
    {
        return (CFModuleFacadeController)getBizController();
    }
    /**
     *删除预制证-User defined method
     *@param billID 单据ID
     *@param billNum 单据编号
     *@return
     */
    public String removeProVoucher(String billID, String billNum) throws BOSException
    {
        try {
            return getController().removeProVoucher(getContext(), billID, billNum);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *校验预制证-User defined method
     *@param billInfo 单据对象
     */
    public void checkValiateOfRemove(ActProVoucherInfo billInfo) throws BOSException, EASBizException
    {
        try {
            getController().checkValiateOfRemove(getContext(), billInfo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *核查预制证模板-User defined method
     *@param templeteNum 模板编码
     *@return
     */
    public StringBuffer checkActPro4LoanKind(String templeteNum) throws BOSException, EASBizException
    {
        try {
            return getController().checkActPro4LoanKind(getContext(), templeteNum);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *打包生成预制证-User defined method
     *@param billIds 单据ID集合
     *@return
     */
    public String genProVoucherPackage(Set billIds) throws BOSException, EASBizException
    {
        try {
            return getController().genProVoucherPackage(getContext(), billIds);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *创建BOTP关系-User defined method
     *@param sourceBillId 源单据ID
     *@param destBillId 目标单据ID
     */
    public void creatBotpRelation(String sourceBillId, String destBillId) throws BOSException, EASBizException
    {
        try {
            getController().creatBotpRelation(getContext(), sourceBillId, destBillId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *删除合并凭证-User defined method
     *@param billIds 单据ID集合
     *@return
     */
    public String removeProVoucherPackage(Set billIds) throws BOSException, EASBizException
    {
        try {
            return getController().removeProVoucherPackage(getContext(), billIds);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}