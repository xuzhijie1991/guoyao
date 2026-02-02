package com.kingdee.eas.custom.businessbills;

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

public interface IQiyesuoHelperFacade extends IBizCtrl
{
    public Map foundDownUrl(String url, String appkey, String appsecret, long category, long sealId, byte[] fileOutStr, String easpath) throws BOSException;
}