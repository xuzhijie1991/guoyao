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

public class ArcVoucherFacade extends AbstractBizCtrl implements IArcVoucherFacade
{
    public ArcVoucherFacade()
    {
        super();
        registerInterface(IArcVoucherFacade.class, this);
    }
    public ArcVoucherFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IArcVoucherFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C7A93D1E");
    }
    private ArcVoucherFacadeController getController() throws BOSException
    {
        return (ArcVoucherFacadeController)getBizController();
    }
    /**
     *生成收款预制证-User defined method
     */
    public void GenerateReceiptManagementVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateReceiptManagementVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成投放审批预制证-User defined method
     */
    public void GeneratePayConfirmVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GeneratePayConfirmVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成首次投放预制证-User defined method
     */
    public void GeneratePutPaymentVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GeneratePutPaymentVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成起租预制证-User defined method
     */
    public void GenerateRentCreationVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateRentCreationVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成付款预制证-User defined method
     */
    public void GeneratePaymentManagementVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GeneratePaymentManagementVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成预收冲销预制证-User defined method
     */
    public void GenerateAdvanceManagementVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateAdvanceManagementVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成收入确认预制证-User defined method
     */
    public void GenerateIncomeConfirmVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateIncomeConfirmVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成保证金抵扣-User defined method
     */
    public void GenerateMarginDeductionVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateMarginDeductionVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成合同变更预制证-User defined method
     */
    public void GenerateChangeManageVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateChangeManageVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成利率调整预制证-User defined method
     */
    public void GenerateAdjustInterestMatterVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateAdjustInterestMatterVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成税率调整（设备款进项）预制证-User defined method
     */
    public void GenerateBasAssChangeTaxVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateBasAssChangeTaxVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成税率调整（租金序列销项）-User defined method
     */
    public void GenerateRentTaxChangeVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateRentTaxChangeVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成收款核销红冲预制证-User defined method
     */
    public void GenerateRevVerifyRedVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateRevVerifyRedVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成收款核销预制证-User defined method
     */
    public void GenerateRevVerifyVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GenerateRevVerifyVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成预收核销预制证-User defined method
     */
    public void GeneratePreVerifyVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GeneratePreVerifyVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *生成预收核销红冲预制证-User defined method
     */
    public void GeneratePreVerifyRedVoucher() throws BOSException, EASBizException
    {
        try {
            getController().GeneratePreVerifyRedVoucher(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}