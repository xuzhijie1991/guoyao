package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.businessbills.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class TenantContract extends CoreBillBase implements ITenantContract
{
    public TenantContract()
    {
        super();
        registerInterface(ITenantContract.class, this);
    }
    public TenantContract(Context ctx)
    {
        super(ctx);
        registerInterface(ITenantContract.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("FBFC3703");
    }
    private TenantContractController getController() throws BOSException
    {
        return (TenantContractController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public TenantContractCollection getTenantContractCollection() throws BOSException
    {
        try {
            return getController().getTenantContractCollection(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param view 取集合
     *@return
     */
    public TenantContractCollection getTenantContractCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getTenantContractCollection(getContext(), view);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@param oql 取集合
     *@return
     */
    public TenantContractCollection getTenantContractCollection(String oql) throws BOSException
    {
        try {
            return getController().getTenantContractCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public TenantContractInfo getTenantContractInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractInfo(getContext(), pk);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@param selector 取值
     *@return
     */
    public TenantContractInfo getTenantContractInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractInfo(getContext(), pk, selector);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取值-System defined method
     *@param oql 取值
     *@return
     */
    public TenantContractInfo getTenantContractInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getTenantContractInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *同步租赁合同-User defined method
     *@param info 租赁合同
     *@param logId 实体日志ID
     *@return
     */
    public IObjectPK sysContract(TenantContractInfo info, String logId) throws BOSException, EASBizException
    {
        try {
            return getController().sysContract(getContext(), info, logId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *起租-User defined method
     *@param info 租赁合同
     *@param logId 实体日志ID
     *@return
     */
    public IObjectPK start(TenantContractInfo info, String logId) throws BOSException, EASBizException
    {
        try {
            return getController().start(getContext(), info, logId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同变更-User defined method
     *@param info 租赁合同(新)
     *@param changeType 变更类型
     *@param logId 实体日志ID
     *@return
     */
    public IObjectPK change(TenantContractInfo info, ContractChangeTypeEnum changeType, String logId) throws BOSException, EASBizException
    {
        try {
            return getController().change(getContext(), info, changeType, logId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *调息变更-User defined method
     *@param info 租赁合同
     *@param logId 日志ID
     */
    public void interestChange(TenantContractInfo info, String logId) throws BOSException, EASBizException
    {
        try {
            getController().interestChange(getContext(), info, logId);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}