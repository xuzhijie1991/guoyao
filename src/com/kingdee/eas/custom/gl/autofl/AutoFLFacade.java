package com.kingdee.eas.custom.gl.autofl;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.autofl.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class AutoFLFacade extends AbstractBizCtrl implements IAutoFLFacade
{
    public AutoFLFacade()
    {
        super();
        registerInterface(IAutoFLFacade.class, this);
    }
    public AutoFLFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IAutoFLFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("A6A86084");
    }
    private AutoFLFacadeController getController() throws BOSException
    {
        return (AutoFLFacadeController)getBizController();
    }
    /**
     *测试-User defined method
     *@param param 参数
     *@return
     */
    public String test(String param) throws BOSException
    {
        try {
            return getController().test(getContext(), param);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *返利分摊自动化-User defined method
     *@return
     */
    public String autoFunction() throws BOSException, EASBizException
    {
        try {
            return getController().autoFunction(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}