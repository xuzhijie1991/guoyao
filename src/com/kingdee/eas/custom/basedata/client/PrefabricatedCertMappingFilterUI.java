/**
 * 预制证模板自定义查询界面
 * @author weishengli
 * @date 2019.11.05
 */
package com.kingdee.eas.custom.basedata.client;


import org.apache.log4j.Logger;

import com.kingdee.bos.metadata.data.SortType;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;

/**
 * 预制证模板自定义查询界面UI
 */
public class PrefabricatedCertMappingFilterUI extends AbstractPrefabricatedCertMappingFilterUI
{
    /**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -1416983909062334761L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(PrefabricatedCertMappingFilterUI.class);
    
    /**
     * UI构造
     */
    public PrefabricatedCertMappingFilterUI() throws Exception
    {
        super();
    }

    /**
     * 字段存储
     */
    public void storeFields()
    {
        super.storeFields();
    }

    
    /**
     * 重置过滤条件
     */
	@Override
    public FilterInfo getFilterInfo() {
		//添加定位索引
		int conditionIndex = 0;
		//查询条件对应
		StringBuffer markingStr = new StringBuffer("");
    	//模板名称
    	String eventStr = this.txtEvent.getText();
    	//业务类型·字符串·模糊搜索
    	String contractNumber = this.txtContractNumber.getText();
    	//过滤对象
    	FilterInfo filter = new FilterInfo();
    	//添加过滤条件
    	if(eventStr!=null&&!eventStr.equals("")){
    		filter.getFilterItems().add(new FilterItemInfo("templateName","%"+eventStr+"%",CompareType.LIKE));//模板名称·类似·模糊查询
    		markingStr.append("#"+conditionIndex);
    		conditionIndex++;
    	}
    	if(contractNumber!=null&&!contractNumber.equals("")){
    		filter.getFilterItems().add(new FilterItemInfo("templateName","%（"+contractNumber+"）%",CompareType.LIKE));//业务类型·类似·模糊查询
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	filter.setMaskString(markingStr.toString());
    	logger.info("查询条件为："+filter.toSql());
    	return filter;
    }
	
    /**
     * 重置排序条件
     */
    @Override
    public SorterItemCollection getSorterItems() {
    	//父级排序器
    	SorterItemCollection sorter = super.getSorterItems();
    	//设置排序
    	SorterItemInfo sorterItemInfo1 = new SorterItemInfo("templateName");
    	sorterItemInfo1.setSortType(SortType.ASCEND);
    	SorterItemInfo sorterItemInfo2 = new SorterItemInfo("RoleDetials.seq");
    	sorterItemInfo2.setSortType(SortType.ASCEND);
    	sorter.add(sorterItemInfo1);
    	sorter.add(sorterItemInfo2);
    	return sorter;
    }
    
}