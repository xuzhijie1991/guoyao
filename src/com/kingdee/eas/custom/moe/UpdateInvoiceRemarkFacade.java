package com.kingdee.eas.custom.moe;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import com.kingdee.eas.custom.moe.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class UpdateInvoiceRemarkFacade extends AbstractBizCtrl implements IUpdateInvoiceRemarkFacade
{
    public UpdateInvoiceRemarkFacade()
    {
        super();
        registerInterface(IUpdateInvoiceRemarkFacade.class, this);
    }
    public UpdateInvoiceRemarkFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IUpdateInvoiceRemarkFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F27CE03B");
    }
    private UpdateInvoiceRemarkFacadeController getController() throws BOSException
    {
        return (UpdateInvoiceRemarkFacadeController)getBizController();
    }
    /**
     *UpdateInvoiceRemarkInRpt-User defined method
     *@param pmss_updateInvoiceRemark pmss_updateInvoiceRemark
     *@param psParam psParam
     *@return
     */
    public String UpdateInvoiceRemarkInRpt(Map pmss_updateInvoiceRemark, String psParam) throws BOSException
    {
        try {
            return getController().UpdateInvoiceRemarkInRpt(getContext(), pmss_updateInvoiceRemark, psParam);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}