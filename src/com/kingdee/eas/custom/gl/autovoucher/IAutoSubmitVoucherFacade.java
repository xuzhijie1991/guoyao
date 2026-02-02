package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface IAutoSubmitVoucherFacade extends IBizCtrl
{
    public void autoSubmitVoucher() throws BOSException, EASBizException;
    public void threadExec(Set configIds) throws BOSException, EASBizException;
    public void threadForbid(String threadNum) throws BOSException, EASBizException;
    public void setSort(String IDs) throws BOSException, EASBizException;
}