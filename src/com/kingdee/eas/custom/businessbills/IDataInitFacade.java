package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IDataInitFacade extends IBizCtrl
{
    public void contractInit() throws BOSException;
    public void contractRentInit() throws BOSException;
    public void actRevInit() throws BOSException;
    public void revBillInit() throws BOSException;
}