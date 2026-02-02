package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface IReportTable4RunDataFacade extends IBizCtrl
{
    public void updateUnpaidRentAndIncome() throws BOSException, EASBizException;
    public void updateUnpaidRentAndIncome4wd() throws BOSException, EASBizException;
    public void updateCappitalCost() throws BOSException, EASBizException;
    public void contractRentMidPro() throws BOSException, EASBizException;
    public void invoiceInfoPro() throws BOSException, EASBizException;
    public void contractChangeReloadData() throws BOSException, EASBizException;
    public void budgetReportPOne() throws BOSException, EASBizException;
}