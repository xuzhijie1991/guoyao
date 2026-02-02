package com.kingdee.eas.custom.moe;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IUpdateInvoiceRemarkFacade extends IBizCtrl
{
    public String UpdateInvoiceRemarkInRpt(Map pmss_updateInvoiceRemark, String psParam) throws BOSException;
}