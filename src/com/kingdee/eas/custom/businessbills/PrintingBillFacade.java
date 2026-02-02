package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.*;
import java.util.List;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class PrintingBillFacade extends AbstractBizCtrl implements IPrintingBillFacade
{
    public PrintingBillFacade()
    {
        super();
        registerInterface(IPrintingBillFacade.class, this);
    }
    public PrintingBillFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IPrintingBillFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("B217CB30");
    }
    private PrintingBillFacadeController getController() throws BOSException
    {
        return (PrintingBillFacadeController)getBizController();
    }
    /**
     *自动生成pdf并上传-User defined method
     */
    public void autoPrint() throws BOSException
    {
        try {
            getController().autoPrint(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description]后台打印所有的话，参数要传空null，不是空表[%description][invokedemo][%invokedemo][returndesc]每一个值是每一个打印的错误信息，没有为空字符串[%returndesc]-User defined method
     *@param idList idList
     *@return
     */
    public String[] printByIdList(List idList) throws BOSException
    {
        try {
            return getController().printByIdList(getContext(), idList);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description]后台打印所有的话，参数要传空null，不是空表[%description][invokedemo][%invokedemo][returndesc]每一个值是每一个打印的错误信息，没有为空字符串[%returndesc]-User defined method
     *@param paRecPrtIdArray 打印收据ID数组
     *@return
     */
    public String[] printByIdArray(String[] paRecPrtIdArray) throws BOSException
    {
        try {
            return getController().printByIdArray(getContext(), paRecPrtIdArray);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]每一行分别结果[%returndesc]-User defined method
     *@param pasRecPrtIds Ids of RecPrt
     *@return
     */
    public String[] RecPrtNotifyPrinted(String[] pasRecPrtIds) throws BOSException
    {
        try {
            return getController().RecPrtNotifyPrinted(getContext(), pasRecPrtIds);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}