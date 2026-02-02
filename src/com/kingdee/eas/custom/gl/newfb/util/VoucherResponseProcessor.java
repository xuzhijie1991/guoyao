package com.kingdee.eas.custom.gl.newfb.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.eas.util.app.DbUtil;

public class VoucherResponseProcessor {
	private String serNo = null;
	private int beginIndex = 0;
	public VoucherResponseProcessor (String serNo, int beginIndex) {
		this.serNo = serNo;
		this.beginIndex = beginIndex;
	}
	
	public void dealResponse(Context ctx, Map responseMap){
		if (responseMap == null) {
			return;
		}
		Map sucs = (Map) responseMap.get("sucs");
        Map errs = (Map) responseMap.get("errs");
        String updateSucSQL = "update CT_CUS_VoucherLogDetails set CFVoucherId = ?, CFVoucherNum = ? where fnumber = '" + this.serNo +"' and CFDataLine = ?";
        if(sucs.size() > 0) {
            System.out.println("成功信息：");
            List<Object> paramsList = new ArrayList<Object>();
            for(Object key : sucs.keySet()) {
            	Object[] valObj = new Object[3];
                    Map suc = (Map) sucs.get(key);
                    key = Integer.valueOf(key.toString()) - this.beginIndex;
                    String info = "　　数据起始行" + key;
                    info += ", 组织"+suc.get("companyNumber");
                        info += ", 期间"+suc.get("periodNumber");
                        info += ", 原凭证号"+suc.get("voucherNumber");
                    info += ", 新凭证号" + suc.get("number");
                    info += ", ID " + suc.get("id");
                    valObj[0] = suc.get("id");
                    valObj[1] = suc.get("number");
                    valObj[2] = key;
                	paramsList.add(valObj);
            }
            try {
    			DbUtil.executeBatch(ctx, updateSucSQL, paramsList);
    		} catch (BOSException e) {
    			e.printStackTrace();
    		}
        }
        String updateErrSQL = "update CT_CUS_VoucherLogDetails set CFFail = 1, CFErrorMsg = ? where fnumber = '" + this.serNo +"' and CFDataLine = ?";
        if(errs.size() > 0) {
                System.out.println("错误信息：");
                List<Object> paramsList = new ArrayList<Object>();
            for(Object key : errs.keySet()) {
                    Map err = (Map) errs.get(key);
                	key = Integer.valueOf(key.toString()) - this.beginIndex;
                    Object[] valObj = new Object[2];
                    valObj[1] = key;
                    if("v".equals(err.get("type"))) {
                            String info = "　　数据起始行" + key;
                            info += ", 组织"+err.get("companyNumber");
                            info += ", 期间"+err.get("periodNumber");
                            info += ", 原凭证号"+err.get("voucherNumber");
                        info += ": " + err.get("msg");
                        System.out.println(info);
                        if(err.containsKey("ex")) {
//                                System.out.println((String) err.get("ex"));
                        }
                        valObj[0] = info;
                    }
                    else {
                            String info = "　　数据行" + key;
                        if(err.containsKey("col")) {
                                info += ", 数据列" + err.get("col");
                        }
                        if(err.containsKey("val")) {
                                info += "[" + err.get("val") + "]";
                        }
                        info += ": " + err.get("msg");
                        //重复引入
                        if("description".equals(err.get("col")) || "importKey".equals(err.get("col"))) {
                                if(err.containsKey("row")) {
                                        info += ", 相关行" + err.get("row");
                                }
                                else if(err.containsKey("id")) {
                                        info += ", 相关凭证, 组织" + err.get("companyNumber") + ",期间" + err.get("periodNumber") + ",编码" + err.get("number") + ",ID[" + err.get("id") +"]";
                                }
                        }
                        System.out.println(info);
                        if(err.containsKey("ex")) {
//                                System.out.println((String) err.get("ex"));
                        }
                        valObj[0] = info;
                    }
                    paramsList.add(valObj);
            }
            try {
    			DbUtil.executeBatch(ctx, updateErrSQL, paramsList);
    		} catch (BOSException e) {
    			e.printStackTrace();
    		}
        }
	}
}
