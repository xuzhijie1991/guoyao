package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.List;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IPrintingBillFacade extends IBizCtrl
{
    public void autoPrint() throws BOSException;
    public String[] printByIdList(List idList) throws BOSException;
    public String[] printByIdArray(String[] paRecPrtIdArray) throws BOSException;
    public String[] RecPrtNotifyPrinted(String[] pasRecPrtIds) throws BOSException;
}