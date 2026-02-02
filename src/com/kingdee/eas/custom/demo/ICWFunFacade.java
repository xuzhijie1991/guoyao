package com.kingdee.eas.custom.demo;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface ICWFunFacade extends IBizCtrl
{
    public String fun1(String sourceSys, String params) throws BOSException, EASBizException;
    public String fun2(String sourceSys, String params) throws BOSException, EASBizException;
}