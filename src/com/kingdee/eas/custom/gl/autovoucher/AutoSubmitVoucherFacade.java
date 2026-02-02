package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.gl.autovoucher.app.*;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class AutoSubmitVoucherFacade extends AbstractBizCtrl implements IAutoSubmitVoucherFacade
{
    public AutoSubmitVoucherFacade()
    {
        super();
        registerInterface(IAutoSubmitVoucherFacade.class, this);
    }
    public AutoSubmitVoucherFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IAutoSubmitVoucherFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("31642334");
    }
    private AutoSubmitVoucherFacadeController getController() throws BOSException
    {
        return (AutoSubmitVoucherFacadeController)getBizController();
    }
    /**
     *凭证自动提交-User defined method
     */
    public void autoSubmitVoucher() throws BOSException, EASBizException
    {
        try {
            getController().autoSubmitVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *多线程执行-User defined method
     *@param configIds 配置表ID集合
     */
    public void threadExec(Set configIds) throws BOSException, EASBizException
    {
        try {
            getController().threadExec(getContext(), configIds);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *挂起线程-User defined method
     *@param threadNum 线程编码
     */
    public void threadForbid(String threadNum) throws BOSException, EASBizException
    {
        try {
            getController().threadForbid(getContext(), threadNum);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *排序-User defined method
     *@param IDs 所选数据
     */
    public void setSort(String IDs) throws BOSException, EASBizException
    {
        try {
            getController().setSort(getContext(), IDs);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}