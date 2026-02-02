package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.customer.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class CustomerPostFacade extends AbstractBizCtrl implements ICustomerPostFacade
{
    public CustomerPostFacade()
    {
        super();
        registerInterface(ICustomerPostFacade.class, this);
    }
    public CustomerPostFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ICustomerPostFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("4835DDE4");
    }
    private CustomerPostFacadeController getController() throws BOSException
    {
        return (CustomerPostFacadeController)getBizController();
    }
    /**
     *客户变更-User defined method
     *@param csm 客户变更信息
     *@return
     */
    public String customerChange(String csm) throws BOSException, EASBizException
    {
        try {
            return getController().customerChange(getContext(), csm);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *customerChangeEas-User defined method
     *@param billNumber 单据编码
     *@param csm 客户变更信息
     */
    public void customerChangeEas(String billNumber, String csm) throws BOSException, EASBizException
    {
        try {
            getController().customerChangeEas(getContext(), billNumber, csm);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *添加日志-User defined method
     *@param name 接口名称
     *@param requestMsg 请求报文
     *@param responseMsg 相应报文
     *@param isSucceed isSucceed
     */
    public void addLog(String name, String requestMsg, String responseMsg, boolean isSucceed) throws BOSException
    {
        try {
            getController().addLog(getContext(), name, requestMsg, responseMsg, isSucceed);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *手工执行-User defined method
     *@param billi 客户变更单
     */
    public void manual(IObjectValue billi) throws BOSException, EASBizException
    {
        try {
            getController().manual(getContext(), billi);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}