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

public class ChangeManage extends CoreBillBase implements IChangeManage
{
    public ChangeManage()
    {
        super();
        registerInterface(IChangeManage.class, this);
    }
    public ChangeManage(Context ctx)
    {
        super(ctx);
        registerInterface(IChangeManage.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("430FDA1C");
    }
    private ChangeManageController getController() throws BOSException
    {
        return (ChangeManageController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public ChangeManageCollection getChangeManageCollection() throws BOSException
    {
        try {
            return getController().getChangeManageCollection(getContext());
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
    public ChangeManageCollection getChangeManageCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getChangeManageCollection(getContext(), view);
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
    public ChangeManageCollection getChangeManageCollection(String oql) throws BOSException
    {
        try {
            return getController().getChangeManageCollection(getContext(), oql);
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
    public ChangeManageInfo getChangeManageInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getChangeManageInfo(getContext(), pk);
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
    public ChangeManageInfo getChangeManageInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getChangeManageInfo(getContext(), pk, selector);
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
    public ChangeManageInfo getChangeManageInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getChangeManageInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *传入一个未执行save的合同info生成新旧差异的变更单与旧版本合同备份 返回值为生成的备份合同的ID-User defined method
     *@param _tinfo 未保存合同info
     *@param changeType 变更类型
     *@param srcId 来源ID
     *@param logId 实体日志ID
     *@param needCalIncome 是否需要重算收入分布
     *@return
     */
    public IObjectPK genChangeMange(TenantContractInfo _tinfo, ContractChangeTypeEnum changeType, String srcId, String logId, boolean needCalIncome) throws BOSException
    {
        try {
            return getController().genChangeMange(getContext(), _tinfo, changeType, srcId, logId, needCalIncome);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}