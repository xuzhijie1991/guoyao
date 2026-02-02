package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.gl.cf.basedata.app.*;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class LoanKind extends DataBase implements ILoanKind
{
    public LoanKind()
    {
        super();
        registerInterface(ILoanKind.class, this);
    }
    public LoanKind(Context ctx)
    {
        super(ctx);
        registerInterface(ILoanKind.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("BD313DAA");
    }
    private LoanKindController getController() throws BOSException
    {
        return (LoanKindController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public LoanKindInfo getLoanKindInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getLoanKindInfo(getContext(), pk);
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
    public LoanKindInfo getLoanKindInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getLoanKindInfo(getContext(), pk, selector);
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
    public LoanKindInfo getLoanKindInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getLoanKindInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public LoanKindCollection getLoanKindCollection() throws BOSException
    {
        try {
            return getController().getLoanKindCollection(getContext());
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
    public LoanKindCollection getLoanKindCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getLoanKindCollection(getContext(), view);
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
    public LoanKindCollection getLoanKindCollection(String oql) throws BOSException
    {
        try {
            return getController().getLoanKindCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}