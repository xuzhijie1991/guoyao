package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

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
import com.kingdee.eas.custom.gl.stopstartofinterest.basedata.app.*;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.DataBase;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public class CTStopAndStrat extends DataBase implements ICTStopAndStrat
{
    public CTStopAndStrat()
    {
        super();
        registerInterface(ICTStopAndStrat.class, this);
    }
    public CTStopAndStrat(Context ctx)
    {
        super(ctx);
        registerInterface(ICTStopAndStrat.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("70697822");
    }
    private CTStopAndStratController getController() throws BOSException
    {
        return (CTStopAndStratController)getBizController();
    }
    /**
     *取值-System defined method
     *@param pk 取值
     *@return
     */
    public CTStopAndStratInfo getCTStopAndStratInfo(IObjectPK pk) throws BOSException, EASBizException
    {
        try {
            return getController().getCTStopAndStratInfo(getContext(), pk);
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
    public CTStopAndStratInfo getCTStopAndStratInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException
    {
        try {
            return getController().getCTStopAndStratInfo(getContext(), pk, selector);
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
    public CTStopAndStratInfo getCTStopAndStratInfo(String oql) throws BOSException, EASBizException
    {
        try {
            return getController().getCTStopAndStratInfo(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *取集合-System defined method
     *@return
     */
    public CTStopAndStratCollection getCTStopAndStratCollection() throws BOSException
    {
        try {
            return getController().getCTStopAndStratCollection(getContext());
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
    public CTStopAndStratCollection getCTStopAndStratCollection(EntityViewInfo view) throws BOSException
    {
        try {
            return getController().getCTStopAndStratCollection(getContext(), view);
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
    public CTStopAndStratCollection getCTStopAndStratCollection(String oql) throws BOSException
    {
        try {
            return getController().getCTStopAndStratCollection(getContext(), oql);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}