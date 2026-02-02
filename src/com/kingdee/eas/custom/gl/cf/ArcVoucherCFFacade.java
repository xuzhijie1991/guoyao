package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.gl.cf.app.*;
import com.kingdee.bos.util.*;

public class ArcVoucherCFFacade extends AbstractBizCtrl implements IArcVoucherCFFacade
{
    public ArcVoucherCFFacade()
    {
        super();
        registerInterface(IArcVoucherCFFacade.class, this);
    }
    public ArcVoucherCFFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IArcVoucherCFFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("9965EE00");
    }
    private ArcVoucherCFFacadeController getController() throws BOSException
    {
        return (ArcVoucherCFFacadeController)getBizController();
    }
    /**
     *推送单体银行提款申请单预制证-User defined method
     */
    public void genSingleBankApplyVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genSingleBankApplyVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送银团提款申请单预制证-User defined method
     */
    public void genTeamBankApplyVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genTeamBankApplyVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送还本付息预制证-User defined method
     */
    public void genRepayCapitalAndInterestVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genRepayCapitalAndInterestVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送扣额表预制证-User defined method
     */
    public void genQuotaLimitVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genQuotaLimitVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送费用付款资金预制证-User defined method
     */
    public void genPaymentCAPVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genPaymentCAPVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送费用付款财务预制证-User defined method
     */
    public void genPaymentFINVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genPaymentFINVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送费用付款红冲预制证-User defined method
     */
    public void genPaymentRFVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genPaymentRFVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送应急会计利息预制证-User defined method
     */
    public void genAccruedInterestVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genAccruedInterestVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送费用分摊预制证-User defined method
     */
    public void genCostShareVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genCostShareVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取默认预制证模板编码-User defined method
     *@param billID 单据ID
     *@return
     */
    public String getDefaultTemplateNum(String billID) throws BOSException, EASBizException
    {
        try {
            return getController().getDefaultTemplateNum(getContext(), billID);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *单体银行提款变更预制证-User defined method
     */
    public void genSingleBankChangeVoucher() throws BOSException, EASBizException
    {
        try {
            getController().genSingleBankChangeVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}