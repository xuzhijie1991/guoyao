package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.eas.custom.gl.dei.bizbill.app.*;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.framework.CoreBillBase;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class RedConfirmBill extends CoreBillBase implements IRedConfirmBill
{
    public RedConfirmBill()
    {
        super();
        registerInterface(IRedConfirmBill.class, this);
    }
    public RedConfirmBill(Context ctx)
    {
        super(ctx);
        registerInterface(IRedConfirmBill.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("981A66CE");
    }
    private RedConfirmBillController getController() throws BOSException
    {
        return (RedConfirmBillController)getBizController();
    }
    /**
     *取集合-System defined method
     *@return
     */
    public RedConfirmBillCollection getRedConfirmBillCollection() throws BOSException
    {
        try {
            return getController().getRedConfirmBillCollection(getContext());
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
    public RedConfirmBillCollection getRedConfirmBillCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getRedConfirmBillCollection(getContext(), view);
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
    public RedConfirmBillCollection getRedConfirmBillCollection(String oql) throws BOSException
    {
        try {
            return getController().getRedConfirmBillCollection(getContext(), oql);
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
    public RedConfirmBillInfo getRedConfirmBillInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillInfo(getContext(), pk);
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
    public RedConfirmBillInfo getRedConfirmBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillInfo(getContext(), pk, selector);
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
    public RedConfirmBillInfo getRedConfirmBillInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getRedConfirmBillInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}