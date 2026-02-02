package com.kingdee.bos.ctrl.report.forapp.kdnote.webserver;

import java.util.Set;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.DefaultNoteDataProvider;
import com.kingdee.bos.dao.query.IMultiQueryExecutor;
import com.kingdee.bos.dao.query.IQueryExecutor;
import com.kingdee.bos.dao.query.MultiQueryExecutorFactory;
import com.kingdee.bos.dao.query.QueryExecutorFactory;
import com.kingdee.bos.metadata.IMetaDataPK;

public class GuoYaoPrintingDataProvider extends DefaultNoteDataProvider {
	
	Context ctx;
	
	public GuoYaoPrintingDataProvider(Set<String> idSet) {
		// TODO Auto-generated constructor stub
		super(idSet);
	}



	public void init_setContext(Context ctx)
	{
		this.ctx=ctx;
		setCustomQueryExecutorFactory(new DefaultQueryExecutorFactory());
	}
	
	

	private  class DefaultQueryExecutorFactory
	implements DefaultNoteDataProvider.ICustomQueryExecutorFactory
	{

	public IMultiQueryExecutor getMultiQueryExecutor() throws BOSException
	{
	  return MultiQueryExecutorFactory.getLocalInstance(ctx);
	}

	@Override
	public IQueryExecutor getQueryExecutor(IMetaDataPK imetadatapk) {
		// TODO Auto-generated method stub
		return QueryExecutorFactory.getLocalInstance(ctx, imetadatapk);
	}
	}

	
	
}

