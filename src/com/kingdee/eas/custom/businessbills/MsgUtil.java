package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.message.BMCMessageFactory;
import com.kingdee.eas.base.message.BMCMessageInfo;
import com.kingdee.eas.base.message.IBMCMessage;
import com.kingdee.eas.base.message.MsgBizType;
import com.kingdee.eas.base.message.MsgPriority;
import com.kingdee.eas.base.message.MsgStatus;
import com.kingdee.eas.base.message.MsgType;
import com.kingdee.eas.base.permission.UserFactory;
import com.kingdee.eas.common.EASBizException;

public class MsgUtil {

	
	
	public static void sendMessageToCenter(Context ctx,String id,String name,String userid,String content,String title) throws EASBizException, BOSException{
        IBMCMessage i = BMCMessageFactory.getLocalInstance(ctx);
    BMCMessageInfo BMCMInfo = new BMCMessageInfo();
    BMCMInfo.setType(MsgType.NOTICE);// 消息类型，ONLINE 即时消息  NOTICE通知
    BMCMInfo.setBizType(MsgBizType.URGENT);// 业务类型，例如工作流，预警平台    ONLINE 即时消息   URGENT催办
    BMCMInfo.setPriority(MsgPriority.HIGH); // 优先级    HIGH 高
    BMCMInfo.setStatus(MsgStatus.UNREADED);// 消息状态  UNREADED 未读
    BMCMInfo.setReceiver(userid); // 接收人ID （User的ID，不是Person的ID）
    BMCMInfo.setSender(name);// 消息发送人
    BMCMInfo.setTitle(title); // 消息标题
    BMCMInfo.setBody(content);// 消息内容
    BMCMInfo.setId(BOSUuid.create(BMCMInfo.getBOSType()));
    BMCMInfo.setSourceID(id);
    i.submit(BMCMInfo);
}
	
	public static String getRevId(Context ctx){
		try{
		 return UserFactory.getLocalInstance(ctx).getUserInfo("where number='"+"yangwenjing"+"'").getId().toString();
		}catch(Exception e){
			return null;
		}
	}
	
}
