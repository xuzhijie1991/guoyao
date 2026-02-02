package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class BizPeriodMaintainFacade extends AbstractBizCtrl implements IBizPeriodMaintainFacade
{
    public BizPeriodMaintainFacade()
    {
        super();
        registerInterface(IBizPeriodMaintainFacade.class, this);
    }
    public BizPeriodMaintainFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IBizPeriodMaintainFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("D0B11D71");
    }
    private BizPeriodMaintainFacadeController getController() throws BOSException
    {
        return (BizPeriodMaintainFacadeController)getBizController();
    }
    /**
     *bizPeriodMaintain-User defined method
     *@return
     */
    public String bizPeriodMaintain() throws BOSException, EASBizException
    {
        try {
            return getController().bizPeriodMaintain(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *根据自定义核算项目反写对应封包合同的收入分布-User defined method
     *@return
     */
    public String glUpdateIncomeData() throws BOSException
    {
        try {
            return getController().glUpdateIncomeData(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *调息-User defined method
     *@return
     */
    public String adjInterest() throws BOSException, EASBizException
    {
        try {
            return getController().adjInterest(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *定时查找收入分布未能计算出来的合同，进行计算-User defined method
     *@return
     */
    public String incomeComput() throws BOSException, EASBizException
    {
        try {
            return getController().incomeComput(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *银行失败重跑报文-User defined method
     *@return
     */
    public String redoLogforBank() throws BOSException, EASBizException
    {
        try {
            return getController().redoLogforBank(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *自动重跑未执行报文-User defined method
     */
    public void redoInterfaceLog() throws BOSException
    {
        try {
            getController().redoInterfaceLog(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *设置后台事务每天执行当天未执行回传动作的发票-User defined method
     *@param preDayNumber 用于后台事务中定义重新回传前几天的发票数据
     */
    public void redoInvoiceResponse(int preDayNumber) throws BOSException, EASBizException
    {
        try {
            getController().redoInvoiceResponse(getContext(), preDayNumber);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *设置后台事务每天执行当天未执行回传动作的收据-User defined method
     *@param preDayNumber 用于设置同步包含前几天的收据数据
     */
    public void redoPrintBillResponse(int preDayNumber) throws BOSException
    {
        try {
            getController().redoPrintBillResponse(getContext(), preDayNumber);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}