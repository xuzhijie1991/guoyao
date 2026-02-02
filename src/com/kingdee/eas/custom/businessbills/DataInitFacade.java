package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class DataInitFacade extends AbstractBizCtrl implements IDataInitFacade
{
    public DataInitFacade()
    {
        super();
        registerInterface(IDataInitFacade.class, this);
    }
    public DataInitFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IDataInitFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("9A4ABDCE");
    }
    private DataInitFacadeController getController() throws BOSException
    {
        return (DataInitFacadeController)getBizController();
    }
    /**
     *必须先执行-User defined method
     */
    public void contractInit() throws BOSException
    {
        try {
            getController().contractInit(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *租金序列初始化-User defined method
     */
    public void contractRentInit() throws BOSException
    {
        try {
            getController().contractRentInit(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *资金序列初始化-User defined method
     */
    public void actRevInit() throws BOSException
    {
        try {
            getController().actRevInit(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *初始化收款单信息，生成收款单，会更新合同-User defined method
     */
    public void revBillInit() throws BOSException
    {
        try {
            getController().revBillInit(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}