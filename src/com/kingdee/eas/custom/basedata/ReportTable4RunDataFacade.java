package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class ReportTable4RunDataFacade extends AbstractBizCtrl implements IReportTable4RunDataFacade
{
    public ReportTable4RunDataFacade()
    {
        super();
        registerInterface(IReportTable4RunDataFacade.class, this);
    }
    public ReportTable4RunDataFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IReportTable4RunDataFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("6BE89B0D");
    }
    private ReportTable4RunDataFacadeController getController() throws BOSException
    {
        return (ReportTable4RunDataFacadeController)getBizController();
    }
    /**
     *生息资产报表用于更新未收租金和未确认收入数据-User defined method
     */
    public void updateUnpaidRentAndIncome() throws BOSException, EASBizException
    {
        try {
            getController().updateUnpaidRentAndIncome(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生息资产报表用于更新未收租金和未确认收入数据（委贷）-User defined method
     */
    public void updateUnpaidRentAndIncome4wd() throws BOSException, EASBizException
    {
        try {
            getController().updateUnpaidRentAndIncome4wd(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *更新报表资金成本数据-User defined method
     */
    public void updateCappitalCost() throws BOSException, EASBizException
    {
        try {
            getController().updateCappitalCost(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *更新租金序列报表中间表数据-User defined method
     */
    public void contractRentMidPro() throws BOSException, EASBizException
    {
        try {
            getController().contractRentMidPro(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *更新租金序列报表发票相关中间表数据-User defined method
     */
    public void invoiceInfoPro() throws BOSException, EASBizException
    {
        try {
            getController().invoiceInfoPro(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *合同在上线节点后需要将所有对应的数据按照对应的规则进行拼装，使用特殊标记就那些区分-User defined method
     */
    public void contractChangeReloadData() throws BOSException, EASBizException
    {
        try {
            getController().contractChangeReloadData(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *预算报表成本端以及收入端数据库事务执行-User defined method
     */
    public void budgetReportPOne() throws BOSException, EASBizException
    {
        try {
            getController().budgetReportPOne(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}