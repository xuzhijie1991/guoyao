// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdjustExchangeRateGenVchService.java

package com.kingdee.eas.fi.gl.app;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.ejb.EJBFactory;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.metadata.entity.SorterItemInfo;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.param.IParamControl;
import com.kingdee.eas.base.param.ParamControlFactory;
import com.kingdee.eas.base.permission.UserInfo;
import com.kingdee.eas.basedata.assistant.ConvertModeEnum;
import com.kingdee.eas.basedata.assistant.CurrencyCollection;
import com.kingdee.eas.basedata.assistant.CurrencyFactory;
import com.kingdee.eas.basedata.assistant.CurrencyInfo;
import com.kingdee.eas.basedata.assistant.ExchangeTableInfo;
import com.kingdee.eas.basedata.assistant.ExchangeTypeEnum;
import com.kingdee.eas.basedata.assistant.ICurrency;
import com.kingdee.eas.basedata.assistant.MeasureUnitGroupInfo;
import com.kingdee.eas.basedata.assistant.MeasureUnitInfo;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.master.account.AccountCurrencyCollection;
import com.kingdee.eas.basedata.master.account.AccountCurrencyInfo;
import com.kingdee.eas.basedata.master.account.AccountTableInfo;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.AccountingCurrencyEnum;
import com.kingdee.eas.basedata.master.account.AccrualDirectionEnum;
import com.kingdee.eas.basedata.master.account.BalanceDirectionEnum;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGFactory;
import com.kingdee.eas.basedata.master.auxacct.AssistantHGInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstAccountInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActGroupDetailCollection;
import com.kingdee.eas.basedata.master.auxacct.AsstActGroupDetailFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActGroupDetailInfo;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.IAssistantHG;
import com.kingdee.eas.basedata.master.auxacct.IAsstActGroupDetail;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.basedata.org.ReportCurrencyConvertMode;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.fi.gl.AE_VoucherDataEnum;
import com.kingdee.eas.fi.gl.AdjExchRateHistoryCollection;
import com.kingdee.eas.fi.gl.AdjExchRateHistoryInfo;
import com.kingdee.eas.fi.gl.AdjExchRateTypeEnum;
import com.kingdee.eas.fi.gl.AdjustExchangeRateFactory;
import com.kingdee.eas.fi.gl.AdjustExchangeRateInfo;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_AeAccCollection;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_AeAccInfo;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_LocCurCollection;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_LocCurInfo;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_RptCurCollection;
import com.kingdee.eas.fi.gl.AdjustExchangeRate_RptCurInfo;
import com.kingdee.eas.fi.gl.EntryDC;
import com.kingdee.eas.fi.gl.GLBalanceUtils;
import com.kingdee.eas.fi.gl.GLException;
import com.kingdee.eas.fi.gl.GLPeriodEndException;
import com.kingdee.eas.fi.gl.GLPeriodEndFilter;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.fi.gl.IAdjustExchangeRate;
import com.kingdee.eas.fi.gl.IVoucher;
import com.kingdee.eas.fi.gl.IVoucherFacade;
import com.kingdee.eas.fi.gl.SourceType;
import com.kingdee.eas.fi.gl.VoucherAssistRecordCollection;
import com.kingdee.eas.fi.gl.VoucherAssistRecordInfo;
import com.kingdee.eas.fi.gl.VoucherEntryCollection;
import com.kingdee.eas.fi.gl.VoucherEntryInfo;
import com.kingdee.eas.fi.gl.VoucherException;
import com.kingdee.eas.fi.gl.VoucherFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.framework.BillBaseInfo;
import com.kingdee.eas.framework.DataBaseInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.eas.util.ResourceBase;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.LocaleUtils;
import com.kingdee.util.NumericExceptionSubItem;
import com.kingdee.util.StringUtils;
import com.kingdee.util.db.SQLUtils;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

// Referenced classes of package com.kingdee.eas.fi.gl.app:
//            VoucherUtil

public class AdjustExchangeRateGenVchService
{

    AdjustExchangeRateGenVchService(Context ctx, AdjustExchangeRateInfo adjRateInfo, boolean isSaveVoucher, Map paramMap)
        throws EASBizException, BOSException
    {
        needAdjustFromBalanceCurIdSet = new HashSet();
        resultMap = new HashMap();
        plSumCurrency = new HashMap();
        allCurrencyNameMap = new HashMap();
        this.ctx = ctx;
        if(adjRateInfo.getNumber() == null)
            adjRateInfo = AdjustExchangeRateFactory.getLocalInstance(ctx).getAdjustExchangeRateInfo(new ObjectUuidPK(adjRateInfo.getId()), AdjustExchangeRateInfo.getDefaultSelector());
        if(paramMap == null)
            paramMap = AdjustExchangeRateFactory.getLocalInstance(ctx).fetchInitData(adjRateInfo.getFICompany().getId().toString());
        this.adjRateInfo = adjRateInfo;
        this.isSaveVoucher = isSaveVoucher;
        company = adjRateInfo.getFICompany();
        _checkCanAdjRate();
        isQtyByAsst = ((Boolean)paramMap.get("G010")).booleanValue();
        period = GlUtils.getCurrentPeriod(ctx, company.getId().toString());
        user = getCurrentUser();
        if(AE_VoucherDataEnum.SYSTEM_DATE.equals(adjRateInfo.getVoucherDate()))
        {
            bizDate = new Date();
            if(bizDate.compareTo(period.getEndDate()) > 0)
                bizDate = period.getEndDate();
            else
            if(bizDate.compareTo(period.getBeginDate()) < 0)
                throw new GLPeriodEndException(GLPeriodEndException.SYSDATA_GREATER_THAN_PEIOD);
        } else
        {
            bizDate = period.getEndDate();
        }
        isUseReportCurrency = ((Boolean)paramMap.get("G001")).booleanValue();
        isUseReportAdj = ((Boolean)paramMap.get("GL_072")).booleanValue();
        exchangeRateMustSameDate = ((Boolean)paramMap.get("GL_067")).booleanValue();
        HashMap adjExchRate = (HashMap)paramMap.get("adjExchRate");
        localAdjustExRate = (HashMap)adjExchRate.get("LocalAdjust");
        RptAdjustExRate = (HashMap)adjExchRate.get("RptAdjust");
        locCurrencyIDSet = new HashSet();
        int i = 0;
        for(int j = adjRateInfo.get_LocCur().size(); i < j; i++)
        {
            AdjustExchangeRate_LocCurInfo locCurInfo = adjRateInfo.get_LocCur().get(i);
            locCurrencyIDSet.add(locCurInfo.getCurrencyID());
        }

        rptCurrencyIDSet = new HashSet();
        i = 0;
        for(int j = adjRateInfo.get_RptCur().size(); i < j; i++)
        {
            AdjustExchangeRate_RptCurInfo rptCurInfo = adjRateInfo.get_RptCur().get(i);
            rptCurrencyIDSet.add(rptCurInfo.getCurrencyID());
        }

        isRptByLocal = false;
        localToRpt = com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue.STANDARD_EXCHANGERATE;
        if(isUseReportCurrency && company.getReportConvertMode() != null && company.getReportCurrency() != null && company.getReportExchangeTable() != null)
        {
            isRptByLocal = 3 == company.getReportConvertMode().getValue();
            localToRpt = getLocalToRptExRate();
        }
        vchCtrl = VoucherFactory.getLocalInstance(ctx);
        allCurrency = (CurrencyCollection)paramMap.get("allCurrency");
        if(allCurrency == null)
            allCurrency = CurrencyFactory.getLocalInstance(ctx).getCurrencyCollection(true);
        for(int j = 0; j < allCurrency.size(); j++)
        {
            CurrencyInfo info = allCurrency.get(j);
            allCurrencyNameMap.put(info.getId().toString(), info.getName());
        }

    }

    public Map generateVoucher()
        throws BOSException, EASBizException
    {
        CurrencyInfo localCurrency = company.getBaseCurrency();
        String localCurrencyID = localCurrency.getId().toString();
        AccountViewInfo plAcct = adjRateInfo.getPLAccount();
        boolean vchGenPLSeparate = adjRateInfo.isByPL();
        int vchGenProfitOrLoss = 3;
        String vchDesc = adjRateInfo.getDescription();
        Map localAdjAmtMap = new HashMap();
        VoucherInfo preVch1 = getNewAdjExVoucher();
        VoucherInfo preVch2 = getNewAdjExVoucher();
        AdjExchRateHistoryCollection adjHisCol1 = new AdjExchRateHistoryCollection();
        AdjExchRateHistoryCollection adjHisCol2 = new AdjExchRateHistoryCollection();
        HashMap plSum1 = new HashMap();
        HashMap plSum2 = new HashMap();
        CurrencyCollection curplAcctCol = new CurrencyCollection();
        try
        {
            VoucherEntryInfo preEntry = null;
            BigDecimal max = GlUtils.zero;
            VoucherAssistRecordInfo maxRecord = null;
            AdjExchRateHistoryInfo maxHis = null;
            boolean onlyAssistBal = false;
            BigDecimal assistDebitBal = GlUtils.zero;
            BigDecimal exBefore = null;
            BigDecimal exAfter = null;
            BigDecimal org = null;
            BigDecimal loc = null;
            BigDecimal locAdj = null;
            BigDecimal delta = null;
            BigDecimal abs = null;
            if(plAcct.getAccountingcurrency().equals(AccountingCurrencyEnum.ONECURRENCY))
            {
                if(adjRateInfo.isIsSplitCur())
                {
                    AccountCurrencyCollection placc = plAcct.getAccountCurrency();
                    for(int i = 0; i < placc.size(); i++)
                    {
                        for(int j = 0; j < allCurrency.size(); j++)
                            if(placc.get(i).getCurrency().getId().equals(allCurrency.get(j).getId()))
                                curplAcctCol.add(allCurrency.get(j));

                    }

                } else
                {
                    curplAcctCol.add(localCurrency);
                }
            } else
            if(plAcct.getAccountingcurrency().equals(AccountingCurrencyEnum.ALLCURRENCY))
            {
                if(adjRateInfo.isIsSplitCur())
                    curplAcctCol = allCurrency;
                else
                    curplAcctCol.add(localCurrency);
            } else
            {
                curplAcctCol.add(localCurrency);
            }
            for(int i = 0; i < curplAcctCol.size(); i++)
            {
                plSum1.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
                plSumCurrency.put(curplAcctCol.get(i).getId().toString(), curplAcctCol.get(i));
                plSum2.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
            }

            AdjustExchangeRate_LocCurCollection locCurColl = adjRateInfo.get_LocCur();
            AdjustExchangeRate_RptCurCollection rptCurColl = adjRateInfo.get_RptCur();
            String nameNotSupportCurrencyLocal = "";
            String nameNotSupportCurrencyRpt = "";
            if(plAcct.getAccountingcurrency().equals(AccountingCurrencyEnum.NOCURRENCY) || plAcct.getAccountingcurrency().equals(AccountingCurrencyEnum.ALLCURRENCY))
            {
                nameNotSupportCurrencyLocal = "";
                nameNotSupportCurrencyRpt = "";
            } else
            if(adjRateInfo.isIsSplitCur())
            {
                int i = 0;
                for(int j = locCurColl.size(); i < j; i++)
                {
                    AdjustExchangeRate_LocCurInfo locCurInfo = locCurColl.get(i);
                    if(plSumCurrency.get(locCurInfo.getCurrencyID()) == null)
                        nameNotSupportCurrencyLocal = (new StringBuilder()).append(nameNotSupportCurrencyLocal).append((String)allCurrencyNameMap.get(locCurInfo.getCurrencyID())).append(",").toString();
                }

                i = 0;
                for(int j = rptCurColl.size(); i < j; i++)
                {
                    AdjustExchangeRate_RptCurInfo rptCurInfo = rptCurColl.get(i);
                    if(plSumCurrency.get(rptCurInfo.getCurrencyID()) == null)
                        nameNotSupportCurrencyRpt = (new StringBuilder()).append(nameNotSupportCurrencyRpt).append((String)allCurrencyNameMap.get(rptCurInfo.getCurrencyID())).append(",").toString();
                }

            } else
            {
                boolean curFlag = true;
                AccountCurrencyCollection placc = plAcct.getAccountCurrency();
                int i = 0;
                do
                {
                    if(i >= placc.size())
                        break;
                    if(placc.get(i).getCurrency().getId().equals(localCurrency.getId()))
                    {
                        curFlag = false;
                        break;
                    }
                    i++;
                } while(true);
                if(curFlag)
                    nameNotSupportCurrencyLocal = (new StringBuilder()).append(nameNotSupportCurrencyLocal).append((String)allCurrencyNameMap.get(localCurrency.getId().toString())).append(",").toString();
            }
            if(nameNotSupportCurrencyLocal.length() > 0)
                throw new EASBizException(new NumericExceptionSubItem("9993", (new StringBuilder()).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "19_AdjustExchangeRateGenVchService", ctx.getLocale())).append(plAcct.getNumber()).append(plAcct.getName()).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "20_AdjustExchangeRateGenVchService", ctx.getLocale())).append(nameNotSupportCurrencyLocal).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "21_AdjustExchangeRateGenVchService", ctx.getLocale())).toString()));
            if(nameNotSupportCurrencyRpt.length() > 0 && RptAdjustExRate.size() > 0)
                throw new EASBizException(new NumericExceptionSubItem("9993", (new StringBuilder()).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "22_AdjustExchangeRateGenVchService", ctx.getLocale())).append(plAcct.getNumber()).append(plAcct.getName()).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "20_AdjustExchangeRateGenVchService", ctx.getLocale())).append(nameNotSupportCurrencyRpt).append(ResourceBase.getString("com.kingdee.eas.fi.gl.FIAutoGenerateResource", "21_AdjustExchangeRateGenVchService", ctx.getLocale())).toString()));
            IRowSet rs = DbUtil.executeQuery(ctx, getBalanceSql(), getBalanceSqlParam().toArray());
            if(!isRptByLocal)
            {
                String curId;
                for(IRowSet rsForNeedSet = DbUtil.executeQuery(ctx, getBalanceSql(), getBalanceSqlParam().toArray()); rsForNeedSet.next(); needAdjustFromBalanceCurIdSet.add(curId))
                    curId = rsForNeedSet.getString("FCurrencyID");

            }
            BigDecimal preOrg = new BigDecimal(0);
            BigDecimal preLoc = new BigDecimal(0);
            do
            {
                if(!rs.next())
                    break;
                String grpId = rs.getString("FAssistGrpID");
                String curId = rs.getString("FCurrencyID");
                if(locCurrencyIDSet.contains(curId))
                {
                    boolean isAccountBal = StringUtils.isEmpty(grpId);
                    String acctId = rs.getString("FAccountID");
                    org = rs.getBigDecimal("FEndBalanceFor");
                    loc = rs.getBigDecimal("FEndBalanceLocal");
                    int acctDC = rs.getInt("FAccountDC");
                    boolean isQty = rs.getInt("FIsQty") != 0;
                    String bookId = rs.getString("FCAA");
                    int accrualDirection = rs.getInt("FAccrualDirection");
                    boolean entryHasChanged = preEntry == null || !preEntry.getAccount().getId().toString().equals(acctId) || !preEntry.getCurrency().getId().toString().equals(curId);
                    if(onlyAssistBal && preEntry != null && entryHasChanged)
                    {
                        fillEntryInfo4OnlyAssistBal(preEntry, assistDebitBal, localCurrencyID, preVch1, preVch2, plSum1, plSum2);
                        onlyAssistBal = false;
                        assistDebitBal = GlUtils.zero;
                    }
                    if((isAccountBal || entryHasChanged) && preEntry != null)
                    {
                        if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
                        {
                            VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                            BigDecimal total = GlUtils.zero;
                            for(Iterator itr = records.iterator(); itr.hasNext();)
                            {
                                VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                                total = total.add(rec.getLocalAmount());
                            }

                            if(preEntry.getLocalAmount().abs().subtract(total.abs()).signum() != 0)
                            {
                                int flag = preEntry.getInt("SunYi");
                                BigDecimal delta0 = (BigDecimal)preEntry.get("delta");
                                if(flag == 1)
                                {
                                    String curThisid = preEntry.getCurrency().getId().toString();
                                    curThisid = plSum2.get(curThisid) != null ? curThisid : localCurrencyID;
                                    BigDecimal plSum = (BigDecimal)plSum2.get(curThisid);
                                    plSum = plSum.subtract(delta0.negate());
                                    if(delta0.multiply(total).signum() < 0)
                                        plSum = plSum.add(total);
                                    else
                                        plSum = plSum.add(total.negate());
                                    plSum2.put(curThisid, plSum);
                                } else
                                {
                                    String curThisid = preEntry.getCurrency().getId().toString();
                                    curThisid = plSum1.get(curThisid) != null ? curThisid : localCurrencyID;
                                    BigDecimal plSum = (BigDecimal)plSum1.get(curThisid);
                                    plSum = plSum.subtract(delta0.negate());
                                    if(delta0.multiply(total).signum() < 0)
                                        plSum = plSum.add(total);
                                    else
                                        plSum = plSum.add(total.negate());
                                    plSum1.put(curThisid, plSum);
                                }
                                if(preEntry.getLocalAmount().multiply(total).signum() < 0)
                                {
                                    preEntry.setLocalAmount(total.negate());
                                    if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getReportCurrency().getId().toString().equals(localCurrencyID))
                                        preEntry.setReportingAmount(preEntry.getLocalAmount());
                                } else
                                {
                                    preEntry.setLocalAmount(total);
                                    if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getReportCurrency().getId().toString().equals(localCurrencyID))
                                        preEntry.setReportingAmount(preEntry.getLocalAmount());
                                }
                            }
                        }
                        AdjExchRateHistoryCollection col = preEntry.getBill() != preVch1 ? adjHisCol2 : adjHisCol1;
                        if(dealWithAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
                        {
                            AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, preOrg, preLoc, locAdj, delta, AdjExchRateTypeEnum.LOCALCURRENCY);
                            col.add(his);
                        }
                        preEntry = null;
                    }
                    com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest ex = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)localAdjustExRate.get(curId);
                    if(ex != null)
                    {
                        Date prdEnd = period.getEndDate();
                        if(bizDate.compareTo(prdEnd) != 0 && isUseReportCurrency && company.getReportConvertMode() != null && company.getReportCurrency() != null && company.getReportExchangeTable() != null)
                        {
                            Object info[] = new Object[8];
                            info[0] = company.getBaseExchangeTable().getId().toString();
                            info[1] = null;
                            info[2] = curId;
                            info[3] = company.getBaseCurrency().getId().toString();
                            info[4] = company.getReportCurrency().getId().toString();
                            info[5] = bizDate;
                            info[6] = period.getBeginDate();
                            Object exes[] = VoucherFacadeFactory.getLocalInstance(ctx).fetchExchangeRate(info);
                            com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue exLoc = (com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue)exes[0];
                            if(exLoc == null)
                                if(exchangeRateMustSameDate)
                                {
                                    DateFormat df = DateFormat.getDateInstance(1, Locale.CHINESE);
                                    String param[] = {
                                        GlUtils.formatDate(df, bizDate)
                                    };
                                    throw new GLException(GLException.NOLOCALTHISDATE, param);
                                } else
                                {
                                    throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_LOCAL_EXCHAUX, new Object[] {
                                        allCurrencyNameMap.get(curId)
                                    });
                                }
                            ex.setConvertMode(exLoc.getConvertMode());
                            ex.setConvertRatea(exLoc.getValue());
                        }
                        if(ex == null)
                            throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_LOCAL_EXCHAUX, new Object[] {
                                allCurrencyNameMap.get(curId)
                            });
                        exAfter = ex.getConvertRatea();
                        int beforeExScale = 6;
                        try
                        {
                            beforeExScale = exAfter.toString().split("\\.")[1].length();
                        }
                        catch(Exception e) { }
                        if(ex.getConvertMode().equals(ConvertModeEnum.DIRECTEXCHANGERATE))
                        {
                            if(org.signum() == 0)
                                exBefore = GlUtils.zero;
                            else
                                exBefore = loc.divide(org, beforeExScale, 4);
                            locAdj = org.multiply(exAfter).setScale(localCurrency.getPrecision(), 4);
                        } else
                        {
                            if(loc.signum() == 0)
                                exBefore = GlUtils.zero;
                            else
                                exBefore = org.divide(loc, beforeExScale, 4);
                            if(exAfter.signum() == 0)
                                locAdj = GlUtils.zero;
                            else
                                locAdj = org.divide(exAfter, localCurrency.getPrecision(), 4);
                        }
                        delta = locAdj.subtract(loc);
                        abs = delta.abs();
                        int flag = 0;
                        if(isAccountBal)
                        {
                            VoucherInfo vch;
                            EntryDC dc;
                            if(delta.signum() < 0)
                            {
                                flag = 1;
                                vch = preVch2;
                                String curThisid = plSum2.get(curId) != null ? curId : localCurrencyID;
                                BigDecimal plSum = (BigDecimal)plSum2.get(curThisid);
                                dc = EntryDC.CREDIT;
                                plSum = plSum.add(delta.negate());
                                plSum2.put(curThisid, plSum);
                            } else
                            {
                                flag = 0;
                                vch = preVch1;
                                String curThisid = plSum1.get(curId) != null ? curId : localCurrencyID;
                                BigDecimal plSum = (BigDecimal)plSum1.get(curThisid);
                                dc = EntryDC.DEBIT;
                                plSum = plSum.add(delta.negate());
                                plSum1.put(curThisid, plSum);
                            }
                            preEntry = new VoucherEntryInfo();
                            preEntry.put("delta", delta);
                            preEntry.put("SunYi", Integer.valueOf(flag));
                            if(adjRateInfo.isByBalanceReverse())
                            {
                                if(acctDC == -1)
                                {
                                    dc = EntryDC.DEBIT;
                                    preEntry.setLocalAmount(delta);
                                } else
                                {
                                    dc = EntryDC.CREDIT;
                                    preEntry.setLocalAmount(delta.negate());
                                }
                            } else
                            if(accrualDirection == 10)
                                preEntry.setLocalAmount(abs);
                            else
                            if(accrualDirection == 30)
                            {
                                dc = EntryDC.DEBIT;
                                preEntry.setLocalAmount(delta);
                            } else
                            {
                                dc = EntryDC.CREDIT;
                                preEntry.setLocalAmount(delta.negate());
                            }
                            preEntry.setOprStatus(1);
                            preEntry.setBill(vch);
                            preEntry.setDescription(vchDesc);
                            AccountViewInfo acct = new AccountViewInfo();
                            acct.setId(BOSUuid.read(acctId));
                            if(bookId != null)
                            {
                                AsstAccountInfo book = new AsstAccountInfo();
                                book.setId(BOSUuid.read(bookId));
                                acct.setCAA(book);
                            }
                            acct.setDC(BalanceDirectionEnum.getEnum(acctDC));
                            preEntry.setAccount(acct);
                            CurrencyInfo cur = new CurrencyInfo();
                            cur.setId(BOSUuid.read(curId));
                            preEntry.setCurrency(cur);
                            preEntry.setEntryDC(dc);
                            preEntry.setOriginalAmount(GlUtils.zero);
                            preEntry.setLocalExchangeRate(exAfter);
                            if(isUseReportCurrency && company.getReportCurrency() != null && company.getBaseCurrency() != null && (!isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId) || isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId)))
                                localAdjAmtMap.put((new StringBuilder()).append(acctId).append(curId).toString(), preEntry);
                            if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getBaseCurrency() != null && (!company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId)))
                            {
                                if(RptAdjustExRate.size() > 0 && adjRateInfo.get_RptCur().size() > 0)
                                {
                                    preEntry.setReportingAmount(GlUtils.zero);
                                    preEntry.setReportingExchangeRate(GlUtils.one);
                                } else
                                {
                                    preEntry.setReportingAmount(preEntry.getLocalAmount().multiply(localToRpt.getValue()));
                                    preEntry.setReportingExchangeRate(localToRpt.getValue());
                                }
                            } else
                            {
                                preEntry.setReportingAmount(GlUtils.zero);
                                preEntry.setReportingExchangeRate(GlUtils.one);
                            }
                            if(!isQtyByAsst && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                            {
                                MeasureUnitInfo mu = new MeasureUnitInfo();
                                mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                                preEntry.setMeasureUnit(mu);
                                preEntry.setQuantity(GlUtils.zero);
                                preEntry.setPrice(GlUtils.zero);
                            }
                            max = GlUtils.zero;
                            maxRecord = null;
                            maxHis = null;
                        } else
                        {
                            if(!onlyAssistBal && entryHasChanged)
                            {
                                onlyAssistBal = true;
                                assistDebitBal = GlUtils.zero;
                                preEntry = new VoucherEntryInfo();
                                preEntry.setOprStatus(1);
                                preEntry.setDescription(vchDesc);
                                AccountViewInfo acct = new AccountViewInfo();
                                acct.setId(BOSUuid.read(acctId));
                                if(bookId != null)
                                {
                                    AsstAccountInfo book = new AsstAccountInfo();
                                    book.setId(BOSUuid.read(bookId));
                                    acct.setCAA(book);
                                }
                                acct.setDC(BalanceDirectionEnum.getEnum(acctDC));
                                acct.setAccrualDirection(AccrualDirectionEnum.getEnum(accrualDirection));
                                preEntry.setAccount(acct);
                                CurrencyInfo cur = new CurrencyInfo();
                                cur.setId(BOSUuid.read(curId));
                                preEntry.setCurrency(cur);
                                preEntry.setOriginalAmount(GlUtils.zero);
                                preEntry.setLocalAmount(GlUtils.zero);
                                preEntry.setLocalExchangeRate(exAfter);
                                if(isUseReportCurrency && company.getReportCurrency() != null && company.getBaseCurrency() != null && (!isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId) || isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId)))
                                    localAdjAmtMap.put((new StringBuilder()).append(acctId).append(curId).toString(), preEntry);
                                if(!isQtyByAsst && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                                {
                                    MeasureUnitInfo mu = new MeasureUnitInfo();
                                    mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                                    preEntry.setMeasureUnit(mu);
                                    preEntry.setQuantity(GlUtils.zero);
                                    preEntry.setPrice(GlUtils.zero);
                                }
                                max = GlUtils.zero;
                                maxRecord = null;
                                maxHis = null;
                            }
                            if(onlyAssistBal)
                                assistDebitBal = assistDebitBal.add(delta);
                            VoucherAssistRecordInfo rec = new VoucherAssistRecordInfo();
                            rec.setOprStatus(1);
                            rec.setDescription(vchDesc);
                            rec.setBizDate(bizDate);
                            rec.setEndDate(bizDate);
                            AssistantHGInfo hg = new AssistantHGInfo();
                            hg.setId(BOSUuid.read(grpId));
                            rec.setAssGrp(hg);
                            rec.setOriginalAmount(GlUtils.zero);
                            if(EntryDC.CREDIT.equals(preEntry.getEntryDC()))
                                rec.setLocalAmount(delta.negate());
                            else
                                rec.setLocalAmount(delta);
                            rec.setEntry(preEntry);
                            if(isUseReportCurrency && company.getReportCurrency() != null && company.getBaseCurrency() != null && (!isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId) || isRptByLocal || !company.getReportCurrency().getId().toString().equals(curId)))
                                localAdjAmtMap.put((new StringBuilder()).append(acctId).append(curId).append(grpId).toString(), rec);
                            if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && (!company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId)))
                            {
                                if(RptAdjustExRate.size() > 0 && adjRateInfo.get_RptCur().size() > 0)
                                    rec.setReportingAmount(GlUtils.zero);
                                else
                                    rec.setReportingAmount(rec.getLocalAmount().multiply(localToRpt.getValue()));
                            } else
                            {
                                rec.setReportingAmount(GlUtils.zero);
                            }
                            if(isQty)
                                rec.setQuantity(GlUtils.zero);
                            if(maxRecord == null || abs.compareTo(max) > 0)
                            {
                                max = abs;
                                maxRecord = rec;
                            }
                            if(delta.signum() != 0)
                            {
                                preEntry.getAssistRecords().add(rec);
                                AdjExchRateHistoryInfo his = getAdjExHis(preEntry, hg, exBefore, exAfter, org, loc, locAdj, delta, AdjExchRateTypeEnum.LOCALCURRENCY);
                                AdjExchRateHistoryCollection col = preEntry.getBill() != preVch1 ? adjHisCol2 : adjHisCol1;
                                col.add(his);
                                if(maxRecord == rec)
                                    maxHis = his;
                            } else
                            if(maxRecord == rec)
                                maxHis = getAdjExHis(preEntry, hg, exBefore, exAfter, org, loc, locAdj, delta, AdjExchRateTypeEnum.LOCALCURRENCY);
                            if(isQtyByAsst && isQty && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                            {
                                MeasureUnitInfo mu = new MeasureUnitInfo();
                                String defid = rs.getString("FDefaultUnitID");
                                if(defid != null)
                                    mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                                else
                                    throw new GLPeriodEndException(GLPeriodEndException.TRANSPL_NO_PLBAL);
                                rec.setMeasureUnit(mu);
                                rec.setQuantity(GlUtils.zero);
                                rec.setPrice(GlUtils.zero);
                            }
                        }
                        preOrg = org;
                        preLoc = loc;
                    }
                }
            } while(true);
            if(onlyAssistBal && preEntry != null)
                fillEntryInfo4OnlyAssistBal(preEntry, assistDebitBal, localCurrencyID, preVch1, preVch2, plSum1, plSum2);
            if(preEntry != null)
            {
                if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
                {
                    VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                    BigDecimal total = GlUtils.zero;
                    for(Iterator itr = records.iterator(); itr.hasNext();)
                    {
                        VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                        total = total.add(rec.getLocalAmount());
                    }

                    if(preEntry.getLocalAmount().abs().subtract(total.abs()).signum() != 0)
                    {
                        int flag = preEntry.getInt("SunYi");
                        BigDecimal delta0 = (BigDecimal)preEntry.get("delta");
                        if(flag == 1)
                        {
                            String curThisid = preEntry.getCurrency().getId().toString();
                            curThisid = plSum2.get(curThisid) != null ? curThisid : localCurrencyID;
                            BigDecimal plSum = (BigDecimal)plSum2.get(curThisid);
                            plSum = plSum.subtract(delta0.negate());
                            if(delta0.multiply(total).signum() < 0)
                                plSum = plSum.add(total);
                            else
                                plSum = plSum.add(total.negate());
                            plSum2.put(curThisid, plSum);
                        } else
                        {
                            String curThisid = preEntry.getCurrency().getId().toString();
                            curThisid = plSum1.get(curThisid) != null ? curThisid : localCurrencyID;
                            BigDecimal plSum = (BigDecimal)plSum1.get(curThisid);
                            plSum = plSum.subtract(delta0.negate());
                            if(delta0.multiply(total).signum() < 0)
                                plSum = plSum.add(total);
                            else
                                plSum = plSum.add(total.negate());
                            plSum1.put(curThisid, plSum);
                        }
                        if(preEntry.getLocalAmount().multiply(total).signum() < 0)
                        {
                            preEntry.setLocalAmount(total.negate());
                            if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getReportCurrency().getId().toString().equals(localCurrencyID))
                                preEntry.setReportingAmount(preEntry.getLocalAmount());
                        } else
                        {
                            preEntry.setLocalAmount(total);
                            if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getReportCurrency().getId().toString().equals(localCurrencyID))
                                preEntry.setReportingAmount(preEntry.getLocalAmount());
                        }
                    }
                }
                AdjExchRateHistoryCollection col = preEntry.getBill() != preVch1 ? adjHisCol2 : adjHisCol1;
                if(dealWithAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
                {
                    AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, org, loc, locAdj, delta, AdjExchRateTypeEnum.LOCALCURRENCY);
                    col.add(his);
                }
            }
            if(vchGenProfitOrLoss == 1)
            {
                preVch2.getEntries().clear();
                adjHisCol2.clear();
            } else
            if(vchGenProfitOrLoss == 2)
            {
                preVch1.getEntries().clear();
                adjHisCol1.clear();
            }
            if(RptAdjustExRate.size() <= 0 && preVch1.getEntries().size() == 0 && preVch2.getEntries().size() == 0)
                throw new GLPeriodEndException(GLPeriodEndException.ADJ_NO_FOREIGN_BAL);
        }
        catch(SQLException sqle)
        {
            throw new BOSException(sqle);
        }
        if(vchGenPLSeparate)
        {
            if(preVch1.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addAdjExEntry(ctx, preVch1, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, isRptByLocal, localToRpt, localCurrencyID, plSumCurrency, company, adjRateInfo.isByBalanceReverse()))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)plSum1.get(currencyid);
                }

                preVch1 = lazyLoad(ctx, preVch1, plAcct);
            }
            if(preVch2.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addAdjExEntry(ctx, preVch2, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, isRptByLocal, localToRpt, localCurrencyID, plSumCurrency, company, adjRateInfo.isByBalanceReverse()))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)plSum2.get(currencyid);
                }

                preVch2 = lazyLoad(ctx, preVch2, plAcct);
            }
        } else
        {
            preVch1.getEntries().addCollection(preVch2.getEntries());
            combineSumDC(preVch1, preVch2);
            if(preVch1.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addAdjExEntry(ctx, preVch1, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, isRptByLocal, localToRpt, localCurrencyID, plSumCurrency, company, adjRateInfo.isByBalanceReverse()))
                {
                    currencyid = (String)it.next();
                    plsum = ((BigDecimal)plSum1.get(currencyid)).add((BigDecimal)plSum2.get(currencyid));
                }

                adjHisCol1.addCollection(adjHisCol2);
                preVch1 = lazyLoad(ctx, preVch1, plAcct);
            }
        }
        if(RptAdjustExRate.size() > 0 && adjRateInfo.get_RptCur().size() > 0)
        {
            ReportCurrencyConvertMode mode = company.getReportConvertMode();
            Map result = null;
            if(ReportCurrencyConvertMode.Base.equals(mode))
                try
                {
                    result = rptAdjustUnderBaseConvertMode(localAdjAmtMap, preVch1, preVch2, curplAcctCol);
                }
                catch(SQLException e)
                {
                    throw new BOSException(e);
                }
            else
                try
                {
                    result = rptAdjustUnderOrigConvertMode(curplAcctCol);
                }
                catch(SQLException e)
                {
                    throw new BOSException(e);
                }
            if(vchGenPLSeparate)
            {
                adjHisCol1.addCollection((AdjExchRateHistoryCollection)result.get("ProfitAdjHist"));
                adjHisCol2.addCollection((AdjExchRateHistoryCollection)result.get("LossAdjHist"));
                combineVch(preVch1, (VoucherInfo)result.get("ProfitVch"), mode);
                combineVch(preVch2, (VoucherInfo)result.get("LossVch"), mode);
            } else
            {
                adjHisCol1.addCollection((AdjExchRateHistoryCollection)result.get("ProfitAdjHist"));
                combineVch(preVch1, (VoucherInfo)result.get("ProfitVch"), mode);
            }
        } else
        if(RptAdjustExRate.size() != 0 && isUseReportAdj)
        {
            for(int i = 0; i < preVch1.getEntries().size(); i++)
            {
                VoucherEntryInfo vchEntry = preVch1.getEntries().get(i);
                vchEntry.setReportingAmount(GlUtils.zero);
                for(int j = 0; j < vchEntry.getAssistRecords().size(); j++)
                    vchEntry.getAssistRecords().get(j).setReportingAmount(GlUtils.zero);

            }

            for(int i = 0; i < preVch2.getEntries().size(); i++)
            {
                VoucherEntryInfo vchEntry = preVch1.getEntries().get(i);
                if(vchEntry == null)
                    continue;
                vchEntry.setReportingAmount(GlUtils.zero);
                for(int j = 0; j < vchEntry.getAssistRecords().size(); j++)
                    vchEntry.getAssistRecords().get(j).setReportingAmount(GlUtils.zero);

            }

        }
        if(preVch1.getEntries().size() == 0 && preVch2.getEntries().size() == 0)
            throw new GLPeriodEndException(GLPeriodEndException.ADJ_NO_FOREIGN_BAL);
        if(vchGenPLSeparate)
        {
            int count = 0;
            if(preVch1.getEntries().size() > 0)
            {
                resultMap.put("vch1", preVch1);
                sortEntry(preVch1);
                saveVoucher(preVch1);
                saveAdjExchRateHistory(preVch1, adjHisCol1);
                count++;
            }
            if(preVch2.getEntries().size() > 0)
            {
                resultMap.put("vch2", preVch2);
                sortEntry(preVch2);
                saveVoucher(preVch2);
                saveAdjExchRateHistory(preVch2, adjHisCol2);
                count++;
            }
            resultMap.put("count", Integer.valueOf(count));
        } else
        {
            resultMap.put("vch1", preVch1);
            sortEntry(preVch1);
            saveVoucher(preVch1);
            saveAdjExchRateHistory(preVch1, adjHisCol1);
            resultMap.put("count", Integer.valueOf(1));
        }
        return resultMap;
    }

    private void combineSumDC(VoucherInfo preVch1, VoucherInfo preVch2)
    {
        Map sumMap2 = (Map)preVch2.get("SumMap");
        if(sumMap2 != null)
        {
            Map sumMap1 = (Map)preVch1.get("SumMap");
            for(Iterator it = sumMap2.keySet().iterator(); it.hasNext();)
            {
                String key = (String)it.next();
                BigDecimal value2 = (BigDecimal)sumMap2.get(key);
                if(sumMap1 == null)
                {
                    sumMap1 = new HashMap();
                    preVch1.put("SumMap", sumMap1);
                }
                if(sumMap1.get(key) == null)
                {
                    sumMap1.put(key, value2);
                } else
                {
                    BigDecimal value1 = (BigDecimal)sumMap1.get(key);
                    sumMap1.put(key, value1.add(value2));
                }
            }

        }
    }

    private List getBalanceSqlParam()
    {
        CurrencyInfo localCurrency = company.getBaseCurrency();
        String localCurrencyID = localCurrency.getId().toString();
        List params = new ArrayList();
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        params.add(localCurrencyID);
        params.add(company.getAccountTable().getId().toString());
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        params.add(localCurrencyID);
        params.add(company.getAccountTable().getId().toString());
        return params;
    }

    private String getBalanceSql()
    {
        int bw = adjRateInfo.getPLAccount().isBw() ? 1 : 0;
        StringBuffer sql = new StringBuffer();
        sql.append(" select vbal.*                                                                     \t\t\t\r\n");
        sql.append(" from                                                                                       \r\n");
        sql.append(" (                                                                                          \r\n");
        sql.append("                                                                                            \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC, acct.FAccrualDirection as FAccrualDirection,acct.FCAA,acct.FAC, bal.FAccountID, \t\t\t\t\t\t\t\t\t\r\n");
        sql.append(" \t' ' as FAssistGrpID, \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,               \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FEndBalanceFor, bal.FEndBalanceLocal, bal.FEndBalanceRpt                \t\t\t\t\t\t\t\t\r\n");
        sql.append("                                                                                            \r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAccountBalanceTable(5)).append(" bal                                                               \r\n").toString());
        sql.append(" \tinner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append("                                                                                            \r\n");
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceFor <> 0 or bal.FEndBalanceLocal <> 0 or acct.FCAA is not null)\t\t\r\n");
        sql.append(" \tand bal.FCurrencyID <> ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        appendAeAccountFilterSql(sql);
        sql.append(" \tand acct.FaccounttableID = ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append("                                                                                          \r\n");
        sql.append(" union                                                                                      \r\n");
        sql.append("                                                                                            \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC,acct.FAccrualDirection as FAccrualDirection, acct.FCAA, acct.FAC,bal.FAccountID, \t\t\t\t \t        \t\t\r\n");
        sql.append(" \tbal.FAssistGrpID, bal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,                   \r\n");
        sql.append(" \tbal.FEndBalanceFor, bal.FEndBalanceLocal, bal.FEndBalanceRpt               \t\t\t\t\t\t\t\t\t\r\n");
        sql.append("                                                                                            \r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAssistBalanceTable(5)).append(" bal                                                                \r\n").toString());
        sql.append(" \tinner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append("                                                                                            \r\n");
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FCAA is not null                                                               \r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceFor <> 0 or bal.FEndBalanceLocal <> 0)                              \r\n");
        sql.append(" \tand bal.FCurrencyID <> ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        appendAeAccountFilterSql(sql);
        sql.append(" \tand acct.FaccounttableID = ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append(" )vbal                                                                                      \r\n");
        sql.append("                                                                                            \r\n");
        sql.append(" order by  vbal.fnumber,vbal.FAccountID, vbal.FCurrencyID, vbal.FAssistGrpID                             \r\n");
        return sql.toString();
    }

    private void appendAeAccountFilterSql(StringBuffer sql)
    {
        AdjustExchangeRate_AeAccCollection aeAccColl = adjRateInfo.get_AeAcc();
        if(adjRateInfo.isIsSetAccount() && aeAccColl != null && aeAccColl.size() > 0)
        {
            sql.append(" and acct.fid in(");
            int i = 0;
            for(int j = aeAccColl.size(); i < j; i++)
            {
                AdjustExchangeRate_AeAccInfo info = aeAccColl.get(i);
                sql.append((new StringBuilder()).append("'").append(info.getAccID()).append("',").toString());
            }

            sql.deleteCharAt(sql.length() - 1);
            sql.append(") \r\n");
        }
    }

    private void saveVoucher(VoucherInfo info)
        throws EASBizException, BOSException
    {
        if(isSaveVoucher)
        {
            IObjectPK voucherPK = vchCtrl.save(info);
            SelectorItemCollection selectors = new SelectorItemCollection();
            selectors.add(new SelectorItemInfo("id"));
            selectors.add(new SelectorItemInfo("number"));
            BillBaseInfo bill = vchCtrl.getBillBaseInfo(voucherPK, selectors);
            info.setId(bill.getId());
            info.setNumber(bill.getNumber());
        }
    }

    private void saveAdjExchRateHistory(VoucherInfo voucher, AdjExchRateHistoryCollection coll)
        throws EASBizException, BOSException
    {
        AdjustExchangeRateFactory.getLocalInstance(ctx).saveAdjHistory(voucher.getId().toString(), voucher.getCompany().getId().toString(), coll);
    }

    private UserInfo getCurrentUser()
        throws BOSException
    {
        UserInfo user = (UserInfo)ctx.get("UserInfo");
        return user;
    }

    private com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue getLocalToRptExRate()
    {
        com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue localToRpt = null;
        if(company.getReportConvertMode() != null && company.getReportCurrency() != null && company.getReportExchangeTable() != null && isRptByLocal)
        {
            localToRpt = GlUtils.getLocalToReportingExchangeRate(company.getReportCurrency(), company.getAdjustExchangeTable().getId().toString(), company.getBaseCurrency(), company.getBaseExchangeTable().getId().toString(), period.getEndDate(), period, false, ctx);
            if(localToRpt == null)
                localToRpt = com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue.STANDARD_EXCHANGERATE;
        }
        return localToRpt;
    }

    private VoucherInfo getNewAdjExVoucher()
        throws BOSException
    {
        VoucherInfo vch = getNewVoucher();
        vch.setSourceType(SourceType.PERIOD_END_EXCHANGERATE_ADJUSTMENT);
        return vch;
    }

    private VoucherInfo getNewVoucher()
        throws BOSException
    {
        VoucherInfo vch = new VoucherInfo();
        vch.setDescription(adjRateInfo.getDescription());
        vch.setBizDate(bizDate);
        vch.setBookedDate(bizDate);
        vch.setCompany(company);
        vch.setPeriod(period);
        vch.setCreator(user);
        vch.setHandler(user);
        vch.setAttachments(0);
        vch.setSourceSys(SystemEnum.GENERALLEDGER);
        vch.setVoucherType(adjRateInfo.getVoucherType());
        vch.put("adjRateId", adjRateInfo.getId().toString());
        return vch;
    }

    private boolean dealWithAdjExEntry(VoucherEntryInfo preEntry, VoucherAssistRecordInfo maxRecord, AdjExchRateHistoryCollection hisCol, AdjExchRateHistoryInfo maxHis)
    {
        VoucherAssistRecordCollection records = preEntry.getAssistRecords();
        if(preEntry.getAccount().getCAA() != null)
        {
            boolean needChangeEntry = false;
            BigDecimal total = GlUtils.zero;
            Iterator itr = records.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                total = total.add(rec.getLocalAmount());
                if(rec.getLocalAmount().signum() != 0)
                    needChangeEntry = true;
            } while(true);
            BigDecimal diff = preEntry.getLocalAmount().subtract(total);
            if(needChangeEntry)
            {
                if(diff.signum() != 0)
                {
                    maxRecord.setLocalAmount(maxRecord.getLocalAmount().add(diff));
                    if(isRptByLocal)
                        maxRecord.setReportingAmount(maxRecord.getLocalAmount().multiply(localToRpt.getValue()));
                    if(EntryDC.DEBIT.equals(preEntry.getEntryDC()))
                    {
                        maxHis.setBalanceAfter(maxHis.getBalanceAfter().add(diff));
                        maxHis.setBalanceAdjust(maxHis.getBalanceAdjust().add(diff));
                    } else
                    {
                        maxHis.setBalanceAfter(maxHis.getBalanceAfter().subtract(diff));
                        maxHis.setBalanceAdjust(maxHis.getBalanceAdjust().subtract(diff));
                    }
                    if(records.contains(maxRecord))
                    {
                        if(maxRecord.getLocalAmount().signum() == 0)
                        {
                            records.remove(maxRecord);
                            hisCol.remove(maxHis);
                        }
                    } else
                    if(maxRecord.getLocalAmount().signum() != 0)
                    {
                        records.add(maxRecord);
                        hisCol.add(maxHis);
                    }
                }
            } else
            {
                preEntry.setLocalAmount(GlUtils.zero);
                if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getReportCurrency().getId().toString().equals(company.getBaseCurrency().getId().toString()))
                    preEntry.setReportingAmount(preEntry.getLocalAmount());
            }
        }
        VoucherInfo vch = preEntry.getBill();
        if(preEntry.getLocalAmount().signum() != 0 || preEntry.getReportingAmount().signum() != 0 || records.size() > 0)
        {
            dcSum(preEntry, vch);
            vch.getEntries().add(preEntry);
            return true;
        } else
        {
            dcSum(preEntry, vch);
            return false;
        }
    }

    private void dcSum(VoucherEntryInfo preEntry, VoucherInfo vch)
    {
        String currencyID = company.getBaseCurrency().getId().toString();
        if(plSumCurrency.get(preEntry.getCurrency().getId().toString()) != null)
            currencyID = preEntry.getCurrency().getId().toString();
        String key;
        if(EntryDC.CREDIT.equals(preEntry.getEntryDC()))
            key = (new StringBuilder()).append(currencyID).append(EntryDC.CREDIT).toString();
        else
            key = (new StringBuilder()).append(currencyID).append(EntryDC.DEBIT).toString();
        Map sumMap = (Map)vch.get("SumMap");
        if(sumMap == null)
        {
            sumMap = new HashMap();
            vch.put("SumMap", sumMap);
        }
        if(sumMap.get(key) != null)
        {
            BigDecimal sum = ((BigDecimal)sumMap.get(key)).add(preEntry.getLocalAmount());
            sumMap.put(key, sum);
        } else
        {
            sumMap.put(key, preEntry.getLocalAmount());
        }
    }

    private AdjExchRateHistoryInfo getAdjExHis(VoucherEntryInfo preEntry, AssistantHGInfo hg, BigDecimal exBefore, BigDecimal exAfter, BigDecimal org, BigDecimal loc, BigDecimal locAdj, 
            BigDecimal delta, AdjExchRateTypeEnum type)
    {
        AdjExchRateHistoryInfo his = new AdjExchRateHistoryInfo();
        his.setCompany(company);
        his.setPeriod(period);
        his.setAdjExchRateType(type);
        his.setAccount(preEntry.getAccount());
        his.setCurrency(preEntry.getCurrency());
        his.setAssistHG(hg);
        his.setExchRateBefore(exBefore);
        his.setExchRateAfter(exAfter);
        his.setBalanceFor(org);
        his.setBalanceBefore(loc);
        his.setBalanceAfter(locAdj);
        his.setBalanceAdjust(delta);
        return his;
    }

    private void addAdjExEntry(Context ctx, VoucherInfo vch, AccountViewInfo acct, CurrencyInfo cur, BigDecimal loc, boolean isRptByLocal, com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue localToRpt, 
            String localCurrencyID, HashMap plSumCurrency, CompanyOrgUnitInfo company, boolean isByBalanceReverse)
        throws EASBizException, BOSException
    {
        VoucherEntryInfo entry = new VoucherEntryInfo();
        entry.setOprStatus(1);
        entry.setDescription(vch.getDescription());
        entry.setAccount(acct);
        entry.setCurrency(cur);
        entry.setLocalExchangeRate(GlUtils.one);
        entry.setReportingAmount(GlUtils.zero);
        entry.setReportingExchangeRate(GlUtils.one);
        if(company.getReportExchangeTable() != null && company.getReportCurrency() != null)
            if(isRptByLocal)
                entry.setReportingExchangeRate(localToRpt.getValue());
            else
            if(!cur.getId().equals(company.getReportCurrency().getId()) && needAdjustFromBalanceCurIdSet.contains(cur.getId().toString()))
                try
                {
                    String exRateTableId = company.getReportExchangeTable().getId().toString();
                    String adjustExRateTableId = company.getAdjustExchangeTable().getId().toString();
                    Set sourceCurrencies = new HashSet();
                    sourceCurrencies.add(cur.getId().toString());
                    PeriodInfo period = GlUtils.getCurrentPeriod(ctx, company.getId().toString());
                    java.sql.Date prdEnd = new java.sql.Date(period.getEndDate().getTime());
                    Map map = getAdjustExchange(ctx, exRateTableId, adjustExRateTableId, sourceCurrencies, company.getReportCurrency().getId().toString(), prdEnd);
                    com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest ex = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)map.get(cur.getId().toString());
                    if(ex == null)
                        throw new GLPeriodEndException(GLPeriodEndException.NO_RPT_EXC_RATE);
                    entry.setReportingExchangeRate(ex.getConvertRate());
                }
                catch(SQLException e)
                {
                    throw new BOSException(e);
                }
        setPLEntryDC(vch, cur, loc, entry, isByBalanceReverse);
        if(!localCurrencyID.equals(cur.getId().toString()))
            entry.setOriginalAmount(GlUtils.zero);
        if(acct.isIsQty())
        {
            entry.setMeasureUnit(acct.getMeasureUnitGroupID().getDefaultUnit());
            entry.setQuantity(GlUtils.zero);
            entry.setPrice(GlUtils.zero);
        }
        BigDecimal totalRptDebitAmt = GlUtils.zero;
        BigDecimal totalRptCreditAmt = GlUtils.zero;
        for(int i = 0; i < vch.getEntries().size(); i++)
        {
            VoucherEntryInfo tempEntry = vch.getEntries().get(i);
            boolean isAdd = false;
            if(cur.getId().equals(tempEntry.getCurrency().getId()))
            {
                entry.setLocalExchangeRate(tempEntry.getLocalExchangeRate());
                entry.setReportingExchangeRate(tempEntry.getReportingExchangeRate());
            }
            if(localCurrencyID.equals(cur.getId().toString()))
            {
                if(plSumCurrency.get(tempEntry.getCurrency().getId().toString()) == null)
                    isAdd = true;
            } else
            if(cur.getId().equals(tempEntry.getCurrency().getId()) && plSumCurrency.get(tempEntry.getCurrency().getId().toString()) != null)
                isAdd = true;
            if(!isAdd || tempEntry.getReportingAmount() == null || company.getReportCurrency() == null)
                continue;
            if(EntryDC.CREDIT.equals(tempEntry.getEntryDC()))
                totalRptCreditAmt = totalRptCreditAmt.add(tempEntry.getReportingAmount());
            else
                totalRptDebitAmt = totalRptDebitAmt.add(tempEntry.getReportingAmount());
        }

        if(EntryDC.CREDIT.equals(entry.getEntryDC()))
            entry.setReportingAmount(totalRptDebitAmt.subtract(totalRptCreditAmt));
        else
            entry.setReportingAmount(totalRptCreditAmt.subtract(totalRptDebitAmt));
        if(acct.getCAA() != null)
        {
            VoucherAssistRecordInfo rec = new VoucherAssistRecordInfo();
            rec.setOprStatus(1);
            rec.setDescription(vch.getDescription());
            rec.setBizDate(vch.getBizDate());
            rec.setEndDate(vch.getBizDate());
            rec.setQuantity(entry.getQuantity());
            rec.setReportingAmount(entry.getReportingAmount());
            rec.setOriginalAmount(entry.getOriginalAmount());
            rec.setLocalAmount(entry.getLocalAmount());
            entry.getAssistRecords().add(rec);
        }
        entry.put("IsAdjEntry", Boolean.TRUE);
        if(entry.getLocalAmount().signum() != 0 || entry.getReportingAmount().signum() != 0)
            vch.getEntries().add(entry);
        if(entry.getLocalAmount().signum() == 0 && vch.getEntries().size() == 1)
            if(!adjRateInfo.isIsSplitCur())
                vch.getEntries().add(entry);
            else
            if(entry.getCurrency().getId().toString().equals(vch.getEntries().get(0).getCurrency().getId().toString()))
                vch.getEntries().add(entry);
            else
            if(acct.getAccountingcurrency().equals(AccountingCurrencyEnum.NOCURRENCY))
                vch.getEntries().add(entry);
    }

    private boolean checkNullAssistRecords(VoucherAssistRecordCollection assistRecords)
    {
        if(assistRecords != null && assistRecords.size() > 0)
        {
            for(int i = 0; i < assistRecords.size(); i++)
            {
                VoucherAssistRecordInfo recordInfo = assistRecords.get(i);
                if(!recordInfo.getLocalAmount().equals(BigDecimal.ZERO) || !recordInfo.getOriginalAmount().equals(BigDecimal.ZERO) || !recordInfo.getReportingAmount().equals(BigDecimal.ZERO))
                    return true;
            }

        }
        return false;
    }

    private void setPLEntryDC(VoucherInfo vch, CurrencyInfo cur, BigDecimal loc, VoucherEntryInfo entry, boolean isByBalanceReverse)
    {
        if(loc.signum() == 0)
        {
            EntryDC dc = vch.getEntries().get(0).getEntryDC();
            dc = EntryDC.DEBIT.equals(dc) ? EntryDC.CREDIT : EntryDC.DEBIT;
            entry.setEntryDC(dc);
            entry.setOriginalAmount(loc);
            entry.setLocalAmount(loc);
        } else
        {
            Map sumMap = (Map)vch.get("SumMap");
            if(sumMap == null)
            {
                sumMap = new HashMap();
                vch.put("SumMap", sumMap);
            }
            BigDecimal vchCre = (BigDecimal)sumMap.get((new StringBuilder()).append(cur.getId().toString()).append(EntryDC.CREDIT).toString());
            BigDecimal vchDeb = (BigDecimal)sumMap.get((new StringBuilder()).append(cur.getId().toString()).append(EntryDC.DEBIT).toString());
            if(isByBalanceReverse || entry.getAccount().getAccrualDirection() == AccrualDirectionEnum.NOCONTROL)
            {
                if(vchCre != null && vchDeb != null)
                {
                    if(vchCre.abs().compareTo(vchDeb.abs()) > 0)
                    {
                        entry.setEntryDC(EntryDC.DEBIT);
                        entry.setOriginalAmount(loc);
                        entry.setLocalAmount(loc);
                    } else
                    {
                        entry.setEntryDC(EntryDC.CREDIT);
                        entry.setOriginalAmount(loc.negate());
                        entry.setLocalAmount(loc.negate());
                    }
                } else
                if(vchCre == null)
                {
                    entry.setEntryDC(EntryDC.CREDIT);
                    entry.setOriginalAmount(loc.negate());
                    entry.setLocalAmount(loc.negate());
                } else
                {
                    entry.setEntryDC(EntryDC.DEBIT);
                    entry.setOriginalAmount(loc);
                    entry.setLocalAmount(loc);
                }
            } else
            if(entry.getAccount().getAccrualDirection() == AccrualDirectionEnum.DEBIT)
            {
                entry.setEntryDC(EntryDC.DEBIT);
                entry.setOriginalAmount(loc);
                entry.setLocalAmount(loc);
            } else
            {
                entry.setEntryDC(EntryDC.CREDIT);
                entry.setOriginalAmount(loc.negate());
                entry.setLocalAmount(loc.negate());
            }
        }
    }

    private Map getAdjustExchange(Context ctx, String exRateTableId, String adjustExRateTableId, Set sourceCurrencies, String targetCurrencyId, Date availTime)
        throws BOSException, SQLException
    {
        if(sourceCurrencies.size() == 0)
            return new HashMap();
        StringBuffer sql = new StringBuffer();
        sql.append("select currency.fid,currency.fnumber,currency.FName_");
        sql.append(ctx.getLocale().getLanguage());
        sql.append(" as FName,\r\n");
        sql.append("       exRate.FExchangeTableId,exRate.FSourceCurrencyID, \r\n");
        sql.append("       exRate.FTargetCurrencyID,exRate.FConvertMode,\r\n");
        sql.append("       exRate.FPrecision,exRate.FExchangeRateType, \r\n");
        sql.append("\t   exRate.FConvertRate,exRate.FAvailTime, \r\n");
        sql.append("       adjust.FConvertRate FConvertRateAdjust \r\n");
        sql.append("from t_bd_currency currency \r\n");
        sql.append("inner join ( \r\n");
        sql.append("select outerAux.FExchangeTableId,outerAux.FSourceCurrencyID, \r\n");
        sql.append("       outerAux.FTargetCurrencyID,outerAux.FConvertMode,\r\n");
        sql.append("       outerAux.FPrecision,outerAux.FExchangeRateType, \r\n");
        sql.append("\t   exch.FConvertRate,exch.FAvailTime \r\n");
        sql.append("from T_BD_ExchangeAux outerAux \r\n");
        sql.append("inner join T_BD_ExchangeRate exch on exch.FExchangeAuxID = outerAux.FID \r\n");
        sql.append("where exch.FAvailTime=( \r\n");
        sql.append("\t\t\t  select max(exch.FAvailTime) \r\n");
        sql.append("\t\t\t\tfrom T_BD_ExchangeAux aux \r\n");
        sql.append("\t\t\t\tinner join T_BD_ExchangeRate exch on exch.FExchangeAuxID = aux.FID \r\n");
        sql.append("\t\t\t\twhere aux.FExchangeTableId=outerAux.FExchangeTableId \r\n");
        sql.append("\t\t\t\t\t\t  and aux.FTargetCurrencyID=outerAux.FTargetCurrencyID \r\n");
        sql.append("\t\t\t\t\t\t  and aux.FSourceCurrencyID=outerAux.FSourceCurrencyID \r\n");
        sql.append("\t\t\t\t\t\t  and exch.FIsUsedBG=0 \r\n");
        sql.append("\t\t\t\t\t\t  and exch.FAvailTime<=? \r\n");
        sql.append("\t\t\t) \r\n");
        sql.append("\t\t\tand outerAux.FExchangeTableId=? \r\n");
        sql.append("\t\t\tand outerAux.FTargetCurrencyID=? \r\n");
        sql.append("\t\t\tand exch.FIsUsedBG=0 \r\n");
        sql.append("\t\t\tand exch.fquoteprice=1 \r\n");
        sql.append("\t\t\tand exch.FAvailTime<=? \r\n");
        sql.append("      and outerAux.FSourceCurrencyID in (\r\n");
        Iterator it = sourceCurrencies.iterator();
        String currencyId = null;
        for(; it.hasNext(); sql.append("'").append(currencyId).append("',"))
            currencyId = (String)it.next();

        sql.append("'') \r\n");
        sql.append(") exRate on currency.fid=exRate.FSourceCurrencyID\r\n");
        sql.append("inner join ( \r\n");
        sql.append("select outerAux.FSourceCurrencyID,outerAux.FTargetCurrencyID,exch.FConvertRate \r\n");
        sql.append("from T_BD_ExchangeAux outerAux \r\n");
        sql.append("inner join T_BD_ExchangeRate exch on exch.FExchangeAuxID = outerAux.FID \r\n");
        sql.append("where exch.FAvailTime=( \r\n");
        sql.append("\t\t\t  select max(exch.FAvailTime) \r\n");
        sql.append("\t\t\t\tfrom T_BD_ExchangeAux aux \r\n");
        sql.append("\t\t\t\tinner join T_BD_ExchangeRate exch on exch.FExchangeAuxID = aux.FID \r\n");
        sql.append("\t\t\t\twhere aux.FExchangeTableId=outerAux.FExchangeTableId \r\n");
        sql.append("\t\t\t\t\t\t  and aux.FTargetCurrencyID=outerAux.FTargetCurrencyID \r\n");
        sql.append("\t\t\t\t\t\t  and aux.FSourceCurrencyID=outerAux.FSourceCurrencyID \r\n");
        sql.append("\t\t\t\t\t\t  and exch.FIsUsedBG=0 \r\n");
        sql.append("\t\t\t\t\t\t  and exch.FAvailTime<=? \r\n");
        sql.append("\t\t\t) \r\n");
        sql.append("\t\t\tand outerAux.FExchangeTableId=? \r\n");
        sql.append("\t\t\tand outerAux.FTargetCurrencyID=? \r\n");
        sql.append("\t\t\tand exch.FIsUsedBG=0 \r\n");
        sql.append("\t\t\tand exch.fquoteprice=1 \r\n");
        sql.append("\t\t\tand exch.FAvailTime<=? \r\n");
        sql.append("      and outerAux.FSourceCurrencyID in (\r\n");
        Iterator itAdjust = sourceCurrencies.iterator();
        String adjustCurrencyId = null;
        for(; itAdjust.hasNext(); sql.append("'").append(adjustCurrencyId).append("',"))
            adjustCurrencyId = (String)itAdjust.next();

        sql.append("'') \r\n");
        sql.append(") adjust on exRate.FSourceCurrencyID=adjust.FSourceCurrencyID \r\n");
        sql.append("and exRate.FTargetCurrencyID=adjust.FTargetCurrencyID \r\n");
        IRowSet rs = DbUtil.executeQuery(ctx, sql.toString(), new Object[] {
            availTime, exRateTableId, targetCurrencyId, availTime, availTime, adjustExRateTableId, targetCurrencyId, availTime
        });
        Map result = new HashMap();
        String cyID;
        com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest lex;
        for(; rs.next(); result.put(cyID, lex))
        {
            cyID = rs.getString("FSourceCurrencyID");
            String cyNumber = rs.getString("FNumber");
            String cyName = rs.getString("FName");
            ExchangeTypeEnum type = ExchangeTypeEnum.getEnum(rs.getInt("FExchangeRateType"));
            ConvertModeEnum cm = ConvertModeEnum.getEnum(rs.getInt("FConvertMode"));
            int pre = rs.getInt("FPrecision");
            BigDecimal rate = rs.getBigDecimal("FConvertRate");
            BigDecimal rateAdjust = rs.getBigDecimal("FConvertRateAdjust");
            lex = new com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest(cyID, cyNumber, cyName, type, cm, pre, rate, rateAdjust);
        }

        return result;
    }

    private VoucherInfo lazyLoad(Context ctx, VoucherInfo vchinfo, AccountViewInfo plAccount)
        throws BOSException, VoucherException, EASBizException
    {
        SelectorItemCollection selector = VoucherInfo.getDefaultSelector();
        VoucherInfo vch = new VoucherInfo();
        vch = vchCtrl.exteriorLazyLoad(vchinfo, selector);
        VoucherEntryInfo ve = null;
        AccountViewInfo acct = null;
        VoucherEntryCollection veColl = vch.getEntries();
        VoucherEntryCollection newVeColl = new VoucherEntryCollection();
        for(int i = 0; i < veColl.size(); i++)
        {
            ve = veColl.get(i);
            acct = ve.getAccount();
            boolean isPlAccount = acct != null && plAccount != null && acct.getId().toString().equals(plAccount.getId().toString());
            if(acct.getCAA() != null)
            {
                int rtnFlag = fillEntryHasAssist1(ctx, ve, acct);
                if(rtnFlag == 1 || isPlAccount)
                    newVeColl.add(ve);
                continue;
            }
            if(ve.getLocalAmount().doubleValue() != 0.0D || ve.getReportingAmount().doubleValue() != 0.0D || ve.getOriginalAmount().doubleValue() != 0.0D || isPlAccount)
                newVeColl.add(ve);
        }

        vchinfo.setEntries(newVeColl);
        return vch;
    }

    private int fillEntryHasAssist1(Context ctx, VoucherEntryInfo ve, AccountViewInfo acct)
        throws BOSException, VoucherException, EASBizException
    {
        int rtnFlag = 0;
        AsstAccountInfo asstAct = null;
        String typeGroupId = null;
        if(acct.getCAA() != null)
        {
            asstAct = acct.getCAA();
            typeGroupId = asstAct.getId().toString();
        } else
        {
            return rtnFlag;
        }
        EntityViewInfo view = new EntityViewInfo();
        SelectorItemCollection sic = view.getSelector();
        sic.add(new SelectorItemInfo("asstActType.name"));
        sic.add(new SelectorItemInfo("asstActType.asstHGAttribute"));
        sic.add(new SelectorItemInfo("asstActType.defaultQueryName"));
        SorterItemCollection sorters = view.getSorter();
        sorters.add(new SorterItemInfo("asstActType.number"));
        FilterInfo filter = new FilterInfo();
        view.setFilter(filter);
        FilterItemCollection fic = filter.getFilterItems();
        fic.add(new FilterItemInfo("asstAccount.id", typeGroupId));
        IAsstActGroupDetail relCtrl = AsstActGroupDetailFactory.getLocalInstance(ctx);
        AsstActGroupDetailCollection asstDeColl = relCtrl.getAsstActGroupDetailCollection(view);
        SelectorItemCollection sicHG = new SelectorItemCollection();
        Iterator itr = asstDeColl.iterator();
        do
        {
            if(!itr.hasNext())
                break;
            AsstActGroupDetailInfo asstDe = (AsstActGroupDetailInfo)itr.next();
            AsstActTypeInfo asstType = asstDe.getAsstActType();
            String attribute = asstType.getAsstHGAttribute();
            sicHG.add(new SelectorItemInfo((new StringBuilder()).append(attribute).append(".id").toString()));
            sicHG.add(new SelectorItemInfo((new StringBuilder()).append(attribute).append(".number").toString()));
            sicHG.add(new SelectorItemInfo((new StringBuilder()).append(attribute).append(".name").toString()));
            if(attribute.equalsIgnoreCase("companyOrg") || attribute.equalsIgnoreCase("saleOrg") || attribute.equalsIgnoreCase("profitOrg") || attribute.equalsIgnoreCase("purchaseOrg") || attribute.equalsIgnoreCase("storeageOrg") || attribute.equalsIgnoreCase("costOrg"))
                sicHG.add(new SelectorItemInfo((new StringBuilder()).append(attribute).append(".isBizUnit").toString()));
            else
            if(attribute.equalsIgnoreCase("adminOrg"))
                sicHG.add(new SelectorItemInfo((new StringBuilder()).append(attribute).append(".isLeaf").toString()));
        } while(true);
        IAssistantHG hgCtrl = AssistantHGFactory.getLocalInstance(ctx);
        VoucherAssistRecordCollection asstColl = ve.getAssistRecords();
        VoucherAssistRecordInfo asst = null;
        for(int i = 0; i < asstColl.size(); i++)
        {
            VoucherAssistRecordInfo assistRecord = asstColl.get(i);
            if(assistRecord.getLocalAmount().doubleValue() != 0.0D || assistRecord.getReportingAmount().doubleValue() != 0.0D || assistRecord.getOriginalAmount().doubleValue() != 0.0D)
                rtnFlag = 1;
            AssistantHGInfo hg = null;
            asst = asstColl.get(i);
            hg = asst.getAssGrp();
            if(hg == null)
                continue;
            String hgId = hg.getId().toString();
            IObjectPK hgPK = new ObjectUuidPK(BOSUuid.read(hgId));
            hg = hgCtrl.getAssistantHGInfo(hgPK, sicHG);
            itr = asstDeColl.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                AsstActGroupDetailInfo asstDe = (AsstActGroupDetailInfo)itr.next();
                AsstActTypeInfo asstType = asstDe.getAsstActType();
                String attribute = asstType.getAsstHGAttribute();
                if(hg.get(attribute) != null)
                {
                    DataBaseInfo info = (DataBaseInfo)hg.get(attribute);
                    if(info != null && info.getString("displayName") == null)
                        if(info.getDisplayName() != null)
                            info.setString("displayName", info.getDisplayName().trim());
                        else
                            info.setString("displayName", info.getName());
                }
            } while(true);
            asst.setAssGrp(hg);
        }

        return rtnFlag;
    }

    private void combineVch(VoucherInfo localVch, VoucherInfo rptVch, ReportCurrencyConvertMode mode)
        throws BOSException
    {
        Map rptMap = new HashMap();
        Iterator itRpt = rptVch.getEntries().iterator();
        VoucherEntryInfo entryRpt = null;
        String key;
        for(; itRpt.hasNext(); rptMap.put(key, entryRpt))
        {
            entryRpt = (VoucherEntryInfo)itRpt.next();
            key = (new StringBuilder()).append(entryRpt.getAccount().getId().toString()).append(entryRpt.getCurrency().getId().toString()).toString();
            if(entryRpt.get("IsAdjEntry") != null)
                key = (new StringBuilder()).append(key).append("AdjEntry").toString();
        }

        Map localMap = new HashMap();
        Iterator itLocal = localVch.getEntries().iterator();
        VoucherEntryInfo entryLocal = null;
        do
        {
            if(!itLocal.hasNext())
                break;
            entryLocal = (VoucherEntryInfo)itLocal.next();
            key = (new StringBuilder()).append(entryLocal.getAccount().getId().toString()).append(entryLocal.getCurrency().getId().toString()).toString();
            if(entryLocal.get("IsAdjEntry") != null)
                key = (new StringBuilder()).append(key).append("AdjEntry").toString();
            localMap.put(key, entryLocal);
            if(rptMap.get(key) == null)
            {
                entryLocal.setReportingAmount(GlUtils.zero);
                if(entryLocal.getAssistRecords() != null)
                {
                    Iterator it = entryLocal.getAssistRecords().iterator();
                    while(it.hasNext()) 
                        ((VoucherAssistRecordInfo)it.next()).setReportingAmount(GlUtils.zero);
                }
            }
        } while(true);
        VoucherAssistRecordInfo assistRpt = null;
        VoucherAssistRecordInfo assistLocal = null;
        String acctId = null;
        itRpt = rptVch.getEntries().iterator();
        do
        {
            if(!itRpt.hasNext())
                break;
            entryRpt = (VoucherEntryInfo)itRpt.next();
            if(entryRpt.get("IsAdjEntry") != null)
                acctId = (new StringBuilder()).append(entryRpt.getAccount().getId().toString()).append(entryRpt.getCurrency().getId()).append("AdjEntry").toString();
            else
                acctId = (new StringBuilder()).append(entryRpt.getAccount().getId().toString()).append(entryRpt.getCurrency().getId()).toString();
            entryLocal = (VoucherEntryInfo)localMap.get(acctId);
            if(entryLocal != null && entryLocal.getCurrency().equals(entryRpt.getCurrency()))
            {
                boolean dcIsSame = entryLocal.getEntryDC().equals(entryRpt.getEntryDC());
                if(dcIsSame)
                    entryLocal.setReportingAmount(entryRpt.getReportingAmount());
                else
                    entryLocal.setReportingAmount(entryRpt.getReportingAmount().negate());
                entryLocal.setReportingExchangeRate(entryRpt.getReportingExchangeRate());
                Iterator itAssistRpt = entryRpt.getAssistRecords().iterator();
                do
                {
                    if(!itAssistRpt.hasNext())
                        break;
                    assistRpt = (VoucherAssistRecordInfo)itAssistRpt.next();
                    Iterator itAssistLocal = entryLocal.getAssistRecords().iterator();
                    boolean bFound = false;
                    do
                    {
                        if(!itAssistLocal.hasNext())
                            break;
                        assistLocal = (VoucherAssistRecordInfo)itAssistLocal.next();
                        if(entryRpt.get("IsAdjEntry") == null && (assistLocal.getAssGrp() == null || assistRpt.getAssGrp() == null || assistLocal.getAssGrp().getId() == null || assistRpt.getAssGrp().getId() == null || !assistRpt.getAssGrp().getId().toString().equals(assistLocal.getAssGrp().getId().toString())))
                            continue;
                        if(dcIsSame)
                            assistLocal.setReportingAmount(assistRpt.getReportingAmount());
                        else
                            assistLocal.setReportingAmount(assistRpt.getReportingAmount().negate());
                        bFound = true;
                        break;
                    } while(true);
                    if(!bFound)
                    {
                        assistRpt.setEntry(entryLocal);
                        assistRpt.setBill(entryLocal.getBill());
                        entryLocal.getAssistRecords().add(assistRpt);
                        if(!dcIsSame)
                            assistRpt.setReportingAmount(assistRpt.getReportingAmount().negate());
                    }
                } while(true);
                if(entryRpt.getAssistRecords().size() == entryLocal.getAssistRecords().size())
                {
                    if(dcIsSame)
                        entryLocal.setReportingAmount(entryRpt.getReportingAmount());
                    else
                        entryLocal.setReportingAmount(entryRpt.getReportingAmount().negate());
                } else
                {
                    BigDecimal reportAmount = GlUtils.zero;
                    for(Iterator itAssistLocal = entryLocal.getAssistRecords().iterator(); itAssistLocal.hasNext();)
                    {
                        assistLocal = (VoucherAssistRecordInfo)itAssistLocal.next();
                        reportAmount = reportAmount.add(assistLocal.getReportingAmount());
                    }

                    entryLocal.setReportingAmount(reportAmount);
                }
                continue;
            }
            localVch.getEntries().add(entryRpt);
            entryRpt.setBill(localVch);
            for(Iterator itAssistRpt = entryRpt.getAssistRecords().iterator(); itAssistRpt.hasNext(); assistRpt.setBill(localVch))
                assistRpt = (VoucherAssistRecordInfo)itAssistRpt.next();

            localMap.put(acctId, entryRpt);
        } while(true);
    }

    private void sortEntry(VoucherInfo vch)
    {
        VoucherEntryInfo entry = null;
        BigDecimal totalDebitAmt = GlUtils.zero;
        BigDecimal totalCreditAmt = GlUtils.zero;
        BigDecimal totalDebitRptAmt = GlUtils.zero;
        BigDecimal totalCreditRptAmt = GlUtils.zero;
        for(int i = 0; i < vch.getEntries().size(); i++)
        {
            entry = vch.getEntries().get(i);
            if(EntryDC.CREDIT.equals(entry.getEntryDC()))
            {
                totalCreditAmt = totalCreditAmt.add(entry.getLocalAmount());
                totalCreditRptAmt = totalCreditRptAmt.add(entry.getReportingAmount());
            } else
            {
                totalDebitAmt = totalDebitAmt.add(entry.getLocalAmount());
                totalDebitRptAmt = totalDebitRptAmt.add(entry.getReportingAmount());
            }
        }

        vch.setLocalCreditAmount(totalCreditAmt);
        vch.setLocalDebitAmount(totalDebitAmt);
        vch.setReportingCreditAmount(totalCreditRptAmt);
        vch.setReportingDebitAmount(totalDebitRptAmt);
        ArrayList adjEntrySortListCache = new ArrayList();
        Iterator it = vch.getEntries().iterator();
        VoucherEntryInfo adjEntry = null;
        boolean bFound = false;
        do
        {
            if(!it.hasNext())
                break;
            adjEntry = (VoucherEntryInfo)it.next();
            if(adjEntry.get("IsAdjEntry") != null)
            {
                bFound = true;
                adjEntrySortListCache.add(adjEntry);
                it.remove();
            }
        } while(true);
        Iterator i$ = adjEntrySortListCache.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            VoucherEntryInfo info = (VoucherEntryInfo)i$.next();
            if(bFound && (info.getLocalAmount().signum() != 0 || info.getReportingAmount().signum() != 0))
                vch.getEntries().add(info);
            if(info.getLocalAmount().signum() == 0 && vch.getEntries().size() == 1)
                if(!adjRateInfo.isIsSplitCur())
                    vch.getEntries().add(info);
                else
                if(info.getCurrency().getId().toString().equals(vch.getEntries().get(0).getCurrency().getId().toString()))
                    vch.getEntries().add(info);
                else
                if(info.getAccount().getAccountingcurrency().equals(AccountingCurrencyEnum.NOCURRENCY))
                    vch.getEntries().add(entry);
        } while(true);
    }

    private Map rptAdjustUnderBaseConvertMode(Map localAdjAmtMap, VoucherInfo localProfitVch, VoucherInfo localLossVch, CurrencyCollection curplAcctCol)
        throws BOSException, SQLException, GLPeriodEndException, EASBizException
    {
        int bw = adjRateInfo.getPLAccount().isBw() ? 1 : 0;
        CurrencyInfo rptCurrency = company.getReportCurrency();
        CurrencyInfo localCurrency = company.getBaseCurrency();
        String localCurrencyID = localCurrency.getId().toString();
        String vchDesc = adjRateInfo.getDescription();
        boolean vchGenPLSeparate = adjRateInfo.isByPL();
        int vchGenProfitOrLoss = 3;
        AccountViewInfo plAcct = adjRateInfo.getPLAccount();
        String rptBaseId = company.getBaseCurrency().getId().toString();
        String rptCurrencyId = company.getReportCurrency().getId().toString();
        com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest ex = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)RptAdjustExRate.get(rptBaseId);
        Date prdEnd = period.getEndDate();
        if(bizDate.compareTo(prdEnd) != 0)
        {
            Object info[] = new Object[8];
            info[0] = company.getBaseExchangeTable().getId().toString();
            info[1] = company.getReportExchangeTable().getId().toString();
            info[2] = rptBaseId;
            info[3] = rptBaseId;
            info[4] = rptCurrencyId;
            info[5] = bizDate;
            info[6] = period.getBeginDate();
            Object exes[] = VoucherFacadeFactory.getLocalInstance(ctx).fetchExchangeRate(info);
            com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue exRpt = (com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue)exes[1];
            if(exRpt == null)
                if(exchangeRateMustSameDate)
                {
                    DateFormat df = DateFormat.getDateInstance(1, Locale.CHINESE);
                    String param[] = {
                        GlUtils.formatDate(df, bizDate)
                    };
                    throw new GLException(GLException.NOREPORTTHISDATE, param);
                } else
                {
                    throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_RPT_EXCHAUX, new Object[] {
                        allCurrencyNameMap.get(rptBaseId)
                    });
                }
            ex.setConvertMode(exRpt.getConvertMode());
            ex.setConvertRatea(exRpt.getValue());
        }
        if(ex == null)
            throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_RPT_EXCHAUX, new Object[] {
                allCurrencyNameMap.get(rptCurrencyId)
            });
        StringBuffer sql = new StringBuffer();
        sql.append(" select vbal.*                                                                     \t\t\t\r\n");
        sql.append(" from                                                                                       \r\n");
        sql.append(" (                                                                                          \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC, acct.FCAA,acct.FAC, bal.FAccountID, \t\t\t\t\t\t\t\t\t\r\n");
        sql.append(" \t' ' as FAssistGrpID, \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,               \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FEndBalanceLocal, bal.FEndBalanceRpt                \t\t\t\t\t\t\t\t\r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAccountBalanceTable(5)).append(" bal                                                               \r\n").toString());
        sql.append(" inner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceLocal <> 0 or bal.FEndBalanceRpt <> 0 or acct.FCAA is not null)\t\t\r\n");
        appendAeAccountFilterSql(sql);
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append(" union                                                                                      \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC, acct.FCAA, acct.FAC,bal.FAccountID, \t\t\t\t \t        \t\t\r\n");
        sql.append(" \tbal.FAssistGrpID, bal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,                   \r\n");
        sql.append(" \tbal.FEndBalanceLocal,  bal.FEndBalanceRpt               \t\t\t\t\t\t\t\t\t\r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAssistBalanceTable(5)).append(" bal                                                                \r\n").toString());
        sql.append(" \tinner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FCAA is not null                                                               \r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceLocal <> 0 or bal.FEndBalanceRpt <>0)                    \r\n");
        appendAeAccountFilterSql(sql);
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append(" )vbal                                                                                      \r\n");
        sql.append(" order by  vbal.fnumber,vbal.FAccountID, vbal.FCurrencyID, vbal.FAssistGrpID                             \r\n");
        List params = new ArrayList();
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        IRowSet rs = DbUtil.executeQuery(ctx, sql.toString(), params.toArray());
        VoucherInfo profitVch = getNewAdjExVoucher();
        VoucherInfo lossVch = getNewAdjExVoucher();
        HashMap debitSum = new HashMap();
        HashMap creditSum = new HashMap();
        HashMap plSumCurrency = new HashMap();
        for(int i = 0; i < curplAcctCol.size(); i++)
        {
            debitSum.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
            plSumCurrency.put(curplAcctCol.get(i).getId().toString(), curplAcctCol.get(i));
            creditSum.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
        }

        VoucherEntryInfo preEntry = null;
        BigDecimal max = GlUtils.zero;
        VoucherAssistRecordInfo maxRecord = null;
        AdjExchRateHistoryInfo maxHis = null;
        AdjExchRateHistoryCollection adjHisCol1 = new AdjExchRateHistoryCollection();
        AdjExchRateHistoryCollection adjHisCol2 = new AdjExchRateHistoryCollection();
        BigDecimal exBefore = null;
        BigDecimal assistDebitBal = GlUtils.zero;
        boolean onlyAssistBal = false;
        BigDecimal exAfter = ex.getConvertRatea();
        BigDecimal local = null;
        BigDecimal rpt = null;
        BigDecimal rptAdj = null;
        BigDecimal delta = null;
        BigDecimal abs = null;
        BigDecimal localAdjAmt = null;
        do
        {
            if(!rs.next())
                break;
            String grpId = rs.getString("FAssistGrpID");
            String curId = rs.getString("FCurrencyID");
            String acctId = rs.getString("FAccountID");
            boolean newEntry = StringUtils.isEmpty(grpId);
            boolean entryHasChanged = preEntry == null || !preEntry.getAccount().getId().toString().equals(acctId) || !preEntry.getCurrency().getId().toString().equals(curId);
            if(onlyAssistBal && preEntry != null && entryHasChanged)
            {
                fillEntryInfo4OnlyAssistBal(preEntry, assistDebitBal, localCurrencyID, profitVch, lossVch, debitSum, creditSum);
                onlyAssistBal = false;
                assistDebitBal = GlUtils.zero;
            }
            if((newEntry || entryHasChanged) && preEntry != null)
            {
                if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
                {
                    VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                    BigDecimal total = GlUtils.zero;
                    for(Iterator itr = records.iterator(); itr.hasNext();)
                    {
                        VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                        total = total.add(rec.getReportingAmount());
                    }

                    if(preEntry.getReportingAmount().abs().subtract(total.abs()).signum() != 0)
                    {
                        int flag = preEntry.getInt("SunYi");
                        BigDecimal abs0 = (BigDecimal)preEntry.get("abs");
                        if(flag == 1)
                        {
                            String curThisid = preEntry.getCurrency().getId().toString();
                            curThisid = creditSum.get(curThisid) != null ? curThisid : localCurrencyID;
                            BigDecimal plSum = (BigDecimal)creditSum.get(curThisid);
                            plSum = plSum.subtract(abs0);
                            plSum = plSum.add(total.abs());
                            creditSum.put(curThisid, plSum);
                        } else
                        {
                            String curThisid = preEntry.getCurrency().getId().toString();
                            curThisid = debitSum.get(curThisid) != null ? curThisid : localCurrencyID;
                            BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                            plSum = plSum.subtract(abs0.negate());
                            plSum = plSum.add(total.abs().negate());
                            debitSum.put(curThisid, plSum);
                        }
                        if(preEntry.getReportingAmount().multiply(total).signum() < 0)
                            preEntry.setReportingAmount(total.negate());
                        else
                            preEntry.setReportingAmount(total);
                    }
                }
                AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
                if(dealWithRptAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
                {
                    AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, local, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                    col.add(his);
                }
                preEntry = null;
            }
            local = rs.getBigDecimal("FEndBalanceLocal");
            rpt = rs.getBigDecimal("FEndBalanceRpt");
            int acctDC = rs.getInt("FAccountDC");
            boolean isQty = rs.getInt("FIsQty") != 0;
            String asstTypeId = rs.getString("FCAA");
            if(ex.getConvertMode().equals(ConvertModeEnum.DIRECTEXCHANGERATE))
            {
                if(local.signum() == 0)
                    exBefore = GlUtils.zero;
                else
                    exBefore = rpt.divide(local, 6, 4);
                if(newEntry)
                {
                    VoucherEntryInfo entry = (VoucherEntryInfo)localAdjAmtMap.remove((new StringBuilder()).append(acctId).append(curId).toString());
                    if(entry != null)
                    {
                        if(EntryDC.CREDIT.equals(entry.getEntryDC()))
                            localAdjAmt = entry.getLocalAmount().negate();
                        else
                            localAdjAmt = entry.getLocalAmount();
                    } else
                    {
                        localAdjAmt = null;
                    }
                } else
                {
                    VoucherAssistRecordInfo assist = (VoucherAssistRecordInfo)localAdjAmtMap.remove((new StringBuilder()).append(acctId).append(curId).append(grpId).toString());
                    if(assist != null)
                    {
                        if(EntryDC.CREDIT.equals(assist.getEntry().getEntryDC()))
                            localAdjAmt = assist.getLocalAmount().negate();
                        else
                            localAdjAmt = assist.getLocalAmount();
                    } else
                    {
                        localAdjAmt = null;
                    }
                }
                if(localAdjAmt != null)
                    rptAdj = local.add(localAdjAmt).multiply(exAfter).setScale(rptCurrency.getPrecision(), 4);
                else
                    rptAdj = local.multiply(exAfter).setScale(rptCurrency.getPrecision(), 4);
            } else
            {
                if(rpt.signum() == 0)
                    exBefore = GlUtils.zero;
                else
                    exBefore = local.divide(rpt, 6, 4);
                if(exAfter.signum() == 0)
                {
                    rptAdj = GlUtils.zero;
                } else
                {
                    if(newEntry)
                    {
                        VoucherEntryInfo entry = (VoucherEntryInfo)localAdjAmtMap.remove((new StringBuilder()).append(acctId).append(curId).toString());
                        if(entry != null)
                            if(EntryDC.CREDIT.equals(entry.getEntryDC()))
                                localAdjAmt = entry.getLocalAmount().negate();
                            else
                                localAdjAmt = entry.getLocalAmount();
                    } else
                    {
                        VoucherAssistRecordInfo assist = (VoucherAssistRecordInfo)localAdjAmtMap.remove((new StringBuilder()).append(acctId).append(curId).append(grpId).toString());
                        if(assist != null)
                            if(EntryDC.CREDIT.equals(assist.getEntry().getEntryDC()))
                                localAdjAmt = assist.getLocalAmount().negate();
                            else
                                localAdjAmt = assist.getLocalAmount();
                    }
                    if(localAdjAmt != null)
                        rptAdj = local.add(localAdjAmt).divide(exAfter, rptCurrency.getPrecision(), 4);
                    else
                        rptAdj = local.divide(exAfter, rptCurrency.getPrecision(), 4);
                }
            }
            delta = rptAdj.subtract(rpt);
            abs = delta.abs();
            int flag = 0;
            if(newEntry)
            {
                VoucherInfo vch = profitVch;
                String curThisid = debitSum.get(curId) != null ? curId : localCurrencyID;
                BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                EntryDC dc = EntryDC.DEBIT;
                if(delta.signum() < 0)
                {
                    vch = lossVch;
                    curThisid = creditSum.get(curId) != null ? curId : localCurrencyID;
                    plSum = (BigDecimal)creditSum.get(curThisid);
                    dc = EntryDC.CREDIT;
                    plSum = plSum.add(abs);
                } else
                {
                    plSum = plSum.add(abs.negate());
                }
                if(localAdjAmt != null && localAdjAmt.compareTo(GlUtils.zero) != 0 || delta.signum() != 0)
                {
                    if(delta.signum() < 0)
                    {
                        flag = 1;
                        creditSum.put(curThisid, plSum);
                    } else
                    {
                        flag = 0;
                        debitSum.put(curThisid, plSum);
                    }
                    preEntry = new VoucherEntryInfo();
                    preEntry.put("SunYi", Integer.valueOf(flag));
                    preEntry.put("abs", abs);
                    if(adjRateInfo.isByBalanceReverse())
                    {
                        if(acctDC == -1)
                        {
                            dc = EntryDC.DEBIT;
                            preEntry.setReportingAmount(delta);
                        } else
                        {
                            dc = EntryDC.CREDIT;
                            preEntry.setReportingAmount(delta.negate());
                        }
                    } else
                    {
                        preEntry.setReportingAmount(abs);
                    }
                    preEntry.setOprStatus(1);
                    preEntry.setBill(vch);
                    preEntry.setDescription(vchDesc);
                    AccountViewInfo acct = new AccountViewInfo();
                    acct.setId(BOSUuid.read(acctId));
                    if(asstTypeId != null)
                    {
                        AsstAccountInfo asstType = new AsstAccountInfo();
                        asstType.setId(BOSUuid.read(asstTypeId));
                        acct.setCAA(asstType);
                    }
                    acct.setDC(BalanceDirectionEnum.getEnum(acctDC));
                    preEntry.setAccount(acct);
                    CurrencyInfo cur = new CurrencyInfo();
                    cur.setId(BOSUuid.read(curId));
                    preEntry.setCurrency(cur);
                    preEntry.setEntryDC(dc);
                    preEntry.setOriginalAmount(GlUtils.zero);
                    preEntry.setLocalAmount(GlUtils.zero);
                    com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest exLocal = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)localAdjustExRate.get(curId);
                    if(exLocal != null)
                        preEntry.setLocalExchangeRate(exLocal.getConvertRatea());
                    else
                        preEntry.setLocalExchangeRate(GlUtils.one);
                    preEntry.setReportingExchangeRate(exAfter);
                    if(curId.equals(localCurrencyID))
                        preEntry.setLocalExchangeRate(GlUtils.one);
                    if(!isQtyByAsst && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                    {
                        MeasureUnitInfo mu = new MeasureUnitInfo();
                        mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                        preEntry.setMeasureUnit(mu);
                        preEntry.setQuantity(GlUtils.zero);
                        preEntry.setPrice(GlUtils.zero);
                    }
                    max = GlUtils.zero;
                    maxRecord = null;
                    maxHis = null;
                }
            } else
            {
                if(!onlyAssistBal && entryHasChanged)
                {
                    onlyAssistBal = true;
                    assistDebitBal = GlUtils.zero;
                    preEntry = new VoucherEntryInfo();
                    preEntry.setOprStatus(1);
                    preEntry.setDescription(vchDesc);
                    AccountViewInfo acct = new AccountViewInfo();
                    acct.setId(BOSUuid.read(acctId));
                    acct.setDC(BalanceDirectionEnum.getEnum(acctDC));
                    if(asstTypeId != null)
                    {
                        AsstAccountInfo asstType = new AsstAccountInfo();
                        asstType.setId(BOSUuid.read(asstTypeId));
                        acct.setCAA(asstType);
                    }
                    preEntry.setAccount(acct);
                    CurrencyInfo cur = new CurrencyInfo();
                    cur.setId(BOSUuid.read(curId));
                    preEntry.setCurrency(cur);
                    preEntry.setOriginalAmount(GlUtils.zero);
                    preEntry.setLocalAmount(GlUtils.zero);
                    com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest exLocal = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)localAdjustExRate.get(curId);
                    if(exLocal != null)
                        preEntry.setLocalExchangeRate(exLocal.getConvertRatea());
                    else
                        preEntry.setLocalExchangeRate(GlUtils.one);
                    preEntry.setReportingExchangeRate(exAfter);
                    if(curId.equals(localCurrencyID))
                        preEntry.setLocalExchangeRate(GlUtils.one);
                    if(!isQtyByAsst && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                    {
                        MeasureUnitInfo mu = new MeasureUnitInfo();
                        mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                        preEntry.setMeasureUnit(mu);
                        preEntry.setQuantity(GlUtils.zero);
                        preEntry.setPrice(GlUtils.zero);
                    }
                    max = GlUtils.zero;
                    maxRecord = null;
                    maxHis = null;
                }
                if(onlyAssistBal)
                    assistDebitBal = assistDebitBal.add(delta);
                VoucherAssistRecordInfo rec = new VoucherAssistRecordInfo();
                rec.setOprStatus(1);
                rec.setDescription(vchDesc);
                rec.setBizDate(bizDate);
                rec.setEndDate(bizDate);
                AssistantHGInfo hg = new AssistantHGInfo();
                hg.setId(BOSUuid.read(grpId));
                rec.setAssGrp(hg);
                rec.setLocalAmount(GlUtils.zero);
                rec.setOriginalAmount(GlUtils.zero);
                if(preEntry != null)
                {
                    if(EntryDC.CREDIT.equals(preEntry.getEntryDC()))
                        rec.setReportingAmount(delta.negate());
                    else
                        rec.setReportingAmount(delta);
                    rec.setEntry(preEntry);
                    if(isQty)
                        rec.setQuantity(GlUtils.zero);
                    if(maxRecord == null || abs.compareTo(max) > 0)
                    {
                        max = abs;
                        maxRecord = rec;
                    }
                    if(localAdjAmt != null && localAdjAmt.compareTo(GlUtils.zero) != 0 || delta != null && delta.signum() != 0 || preEntry != null && preEntry.getReportingAmount() != null && preEntry.getReportingAmount().signum() != 0)
                    {
                        preEntry.getAssistRecords().add(rec);
                        if(localAdjAmt != null && localAdjAmt.compareTo(GlUtils.zero) != 0 || delta.signum() != 0)
                        {
                            AdjExchRateHistoryInfo his = getAdjExHis(preEntry, hg, exBefore, exAfter, local, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                            AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
                            col.add(his);
                            if(maxRecord == rec)
                                maxHis = his;
                        }
                    } else
                    if(maxRecord == rec)
                        maxHis = getAdjExHis(preEntry, hg, exBefore, exAfter, local, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                    if(isQtyByAsst && isQty && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                    {
                        MeasureUnitInfo mu = new MeasureUnitInfo();
                        String defid = rs.getString("FDefaultUnitID");
                        if(defid != null)
                            mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                        else
                            throw new GLPeriodEndException(GLPeriodEndException.TRANSPL_NO_PLBAL);
                        rec.setMeasureUnit(mu);
                        rec.setQuantity(GlUtils.zero);
                        rec.setPrice(GlUtils.zero);
                    }
                }
            }
        } while(true);
        if(onlyAssistBal && preEntry != null)
            fillEntryInfo4OnlyAssistBal(preEntry, assistDebitBal, localCurrencyID, profitVch, lossVch, debitSum, creditSum);
        if(preEntry != null)
        {
            if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
            {
                VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                BigDecimal total = GlUtils.zero;
                for(Iterator itr = records.iterator(); itr.hasNext();)
                {
                    VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                    total = total.add(rec.getReportingAmount());
                }

                if(preEntry.getReportingAmount().abs().subtract(total.abs()).signum() != 0)
                {
                    int flag = preEntry.getInt("SunYi");
                    BigDecimal abs0 = (BigDecimal)preEntry.get("abs");
                    if(flag == 1)
                    {
                        String curThisid = preEntry.getCurrency().getId().toString();
                        curThisid = creditSum.get(curThisid) != null ? curThisid : localCurrencyID;
                        BigDecimal plSum = (BigDecimal)creditSum.get(curThisid);
                        plSum = plSum.subtract(abs0);
                        plSum = plSum.add(total.abs());
                        creditSum.put(curThisid, plSum);
                    } else
                    {
                        String curThisid = preEntry.getCurrency().getId().toString();
                        curThisid = debitSum.get(curThisid) != null ? curThisid : localCurrencyID;
                        BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                        plSum = plSum.subtract(abs0.negate());
                        plSum = plSum.add(total.abs().negate());
                        debitSum.put(curThisid, plSum);
                    }
                    if(preEntry.getReportingAmount().multiply(total).signum() < 0)
                        preEntry.setReportingAmount(total.negate());
                    else
                        preEntry.setReportingAmount(total);
                }
            }
            AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
            if(dealWithRptAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
            {
                AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, local, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                col.add(his);
            }
        }
        if(localAdjAmtMap.size() > 0)
        {
            Object objs[] = localAdjAmtMap.values().toArray();
            Map adjustEntry = new HashMap();
            int i = 0;
            for(int len = objs.length; i < len; i++)
            {
                Object obj = objs[i];
                if(!(obj instanceof VoucherAssistRecordInfo))
                    continue;
                VoucherAssistRecordInfo assist = (VoucherAssistRecordInfo)obj;
                BigDecimal localAmt = assist.getLocalAmount();
                if(localAmt == null)
                    localAmt = GlUtils.zero;
                BigDecimal rptAdjAmt = null;
                if(ex.getConvertMode().equals(ConvertModeEnum.DIRECTEXCHANGERATE))
                    rptAdjAmt = localAmt.multiply(exAfter).setScale(rptCurrency.getPrecision(), 4);
                else
                if(exAfter.signum() == 0)
                    rptAdjAmt = GlUtils.zero;
                else
                    rptAdjAmt = localAmt.divide(exAfter, rptCurrency.getPrecision(), 4);
                assist.setReportingAmount(rptAdjAmt);
                AdjExchRateHistoryInfo his = getAdjExHis(assist.getEntry(), assist.getAssGrp(), GlUtils.zero, exAfter, GlUtils.zero, assist.getLocalAmount(), assist.getReportingAmount(), assist.getReportingAmount(), AdjExchRateTypeEnum.REPORTCURRENCY);
                AdjExchRateHistoryCollection col = assist.getBill() != localProfitVch ? adjHisCol2 : adjHisCol1;
                col.add(his);
            }

            i = 0;
            for(int len = objs.length; i < len; i++)
            {
                Object obj = objs[i];
                if(!(obj instanceof VoucherEntryInfo))
                    continue;
                VoucherEntryInfo entry = (VoucherEntryInfo)obj;
                BigDecimal localAmt = entry.getLocalAmount();
                if(localAmt == null)
                    localAmt = GlUtils.zero;
                BigDecimal rptAdjAmt = null;
                if(ex.getConvertMode().equals(ConvertModeEnum.DIRECTEXCHANGERATE))
                    rptAdjAmt = localAmt.multiply(exAfter).setScale(rptCurrency.getPrecision(), 4);
                else
                if(exAfter.signum() == 0)
                    rptAdjAmt = GlUtils.zero;
                else
                    rptAdjAmt = localAmt.divide(exAfter, rptCurrency.getPrecision(), 4);
                entry.setReportingExchangeRate(exAfter);
                entry.setReportingAmount(rptAdjAmt);
                AdjExchRateHistoryCollection col = entry.getBill() != localProfitVch ? adjHisCol2 : adjHisCol1;
                AdjExchRateHistoryInfo his = getAdjExHis(entry, null, GlUtils.zero, exAfter, GlUtils.zero, entry.getLocalAmount(), entry.getReportingAmount(), entry.getReportingAmount(), AdjExchRateTypeEnum.REPORTCURRENCY);
                col.add(his);
                reAdjustAssist(exAfter, entry, col);
                adjustEntry.put(entry, entry);
            }

            i = 0;
            for(int len = objs.length; i < len; i++)
            {
                Object obj = objs[i];
                if(!(obj instanceof VoucherAssistRecordInfo))
                    continue;
                VoucherAssistRecordInfo assist = (VoucherAssistRecordInfo)obj;
                VoucherEntryInfo entry = assist.getEntry();
                if(adjustEntry.get(entry) == null)
                {
                    AdjExchRateHistoryCollection col = entry.getBill() != localProfitVch ? adjHisCol2 : adjHisCol1;
                    reAdjustAssist(exAfter, entry, col);
                    adjustEntry.put(entry, entry);
                }
            }

        }
        if(vchGenProfitOrLoss == 1)
        {
            lossVch.getEntries().clear();
            adjHisCol2.clear();
        } else
        if(vchGenProfitOrLoss == 2)
        {
            profitVch.getEntries().clear();
            adjHisCol1.clear();
        }
        if(vchGenPLSeparate)
        {
            int count = 0;
            if(profitVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(profitVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)debitSum.get(currencyid);
                }

                profitVch = lazyLoad(ctx, profitVch, plAcct);
                resultMap.put("vch1", profitVch);
                resultMap.put("hisColl1", adjHisCol1);
                count++;
            }
            if(lossVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(lossVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)creditSum.get(currencyid);
                }

                lossVch = lazyLoad(ctx, lossVch, plAcct);
                resultMap.put("vch2", lossVch);
                resultMap.put("hisColl2", adjHisCol2);
                count++;
            }
        } else
        {
            profitVch.getEntries().addCollection(lossVch.getEntries());
            combineSumDC(profitVch, lossVch);
            if(profitVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(profitVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = ((BigDecimal)debitSum.get(currencyid)).add((BigDecimal)creditSum.get(currencyid));
                }

                adjHisCol1.addCollection(adjHisCol2);
                profitVch = lazyLoad(ctx, profitVch, plAcct);
            }
        }
        Map result = new HashMap();
        result.put("ProfitVch", profitVch);
        result.put("LossVch", lossVch);
        result.put("ProfitAdjHist", adjHisCol1);
        result.put("LossAdjHist", adjHisCol2);
        return result;
    }

    private boolean dealWithRptAdjExEntry(VoucherEntryInfo preEntry, VoucherAssistRecordInfo maxRecord, AdjExchRateHistoryCollection hisCol, AdjExchRateHistoryInfo maxHis)
    {
        VoucherAssistRecordCollection records = preEntry.getAssistRecords();
        if(preEntry.getAccount().getCAA() != null)
        {
            boolean needChangeEntry = false;
            BigDecimal total = GlUtils.zero;
            Iterator itr = records.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                total = total.add(rec.getReportingAmount());
                if(rec.getReportingAmount().signum() != 0)
                    needChangeEntry = true;
            } while(true);
            BigDecimal diff = preEntry.getReportingAmount().subtract(total);
            if(needChangeEntry)
            {
                if(diff.signum() != 0)
                {
                    maxRecord.setReportingAmount(maxRecord.getReportingAmount().add(diff));
                    if(EntryDC.DEBIT.equals(preEntry.getEntryDC()))
                    {
                        maxHis.setBalanceAfter(maxHis.getBalanceAfter().add(diff));
                        maxHis.setBalanceAdjust(maxHis.getBalanceAdjust().add(diff));
                    } else
                    {
                        maxHis.setBalanceAfter(maxHis.getBalanceAfter().subtract(diff));
                        maxHis.setBalanceAdjust(maxHis.getBalanceAdjust().subtract(diff));
                    }
                    if(records.contains(maxRecord))
                    {
                        if(maxRecord.getReportingAmount().signum() == 0)
                        {
                            records.remove(maxRecord);
                            hisCol.remove(maxHis);
                        }
                    } else
                    if(maxRecord.getReportingAmount().signum() != 0)
                    {
                        records.add(maxRecord);
                        hisCol.add(maxHis);
                    }
                }
            } else
            {
                preEntry.setReportingAmount(GlUtils.zero);
            }
        }
        VoucherInfo vch = preEntry.getBill();
        if(preEntry.getReportingAmount().signum() != 0 || records.size() > 0)
        {
            dcSum(preEntry, vch);
            vch.getEntries().add(preEntry);
            return true;
        } else
        {
            dcSum(preEntry, vch);
            return false;
        }
    }

    private void reAdjustAssist(BigDecimal exAfter, VoucherEntryInfo entry, AdjExchRateHistoryCollection col)
    {
        VoucherAssistRecordCollection records = entry.getAssistRecords();
        VoucherAssistRecordInfo maxAmtRecord = null;
        if(entry.getAccount().getCAA() != null && records != null)
        {
            BigDecimal total = GlUtils.zero;
            for(Iterator itr = records.iterator(); itr.hasNext();)
            {
                VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                if(maxAmtRecord == null || maxAmtRecord.getReportingAmount().abs().compareTo(rec.getReportingAmount().abs()) < 0)
                    maxAmtRecord = rec;
                total = total.add(rec.getReportingAmount());
            }

            BigDecimal diff = entry.getReportingAmount().subtract(total);
            if(diff.signum() != 0)
            {
                maxAmtRecord.setReportingAmount(maxAmtRecord.getReportingAmount().add(diff));
                AdjExchRateHistoryInfo asstHis = getAdjExHis(entry, null, GlUtils.zero, exAfter, GlUtils.zero, total, entry.getReportingAmount(), diff, AdjExchRateTypeEnum.REPORTCURRENCY);
                col.add(asstHis);
            }
        }
    }

    private Map rptAdjustUnderOrigConvertMode(CurrencyCollection curplAcctCol)
        throws BOSException, SQLException, GLPeriodEndException, EASBizException
    {
        int bw = adjRateInfo.getPLAccount().isBw() ? 1 : 0;
        CurrencyInfo rptCurrency = company.getReportCurrency();
        CurrencyInfo localCurrency = company.getBaseCurrency();
        String localCurrencyID = localCurrency.getId().toString();
        String vchDesc = adjRateInfo.getDescription();
        boolean vchGenPLSeparate = adjRateInfo.isByPL();
        int vchGenProfitOrLoss = 3;
        AccountViewInfo plAcct = adjRateInfo.getPLAccount();
        StringBuffer sql = new StringBuffer();
        sql.append(" select vbal.*                                                                     \t\t\t\r\n");
        sql.append(" from                                                                                       \r\n");
        sql.append(" (                                                                                          \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC, acct.FCAA,acct.FAC, bal.FAccountID, \t\t\t\t\t\t\t\t\t\r\n");
        sql.append(" \t' ' as FAssistGrpID, \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,               \t\t\t\t\t\t\r\n");
        sql.append(" \tbal.FEndBalanceFor, bal.FEndBalanceRpt                \t\t\t\t\t\t\t\t\r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAccountBalanceTable(5)).append(" bal                                                               \r\n").toString());
        sql.append(" inner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceFor <> 0 or bal.FEndBalanceRpt <> 0 or acct.FCAA is not null)\t\t\r\n");
        sql.append(" \tand bal.FCurrencyID <> ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        appendAeAccountFilterSql(sql);
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append(" union                                                                                      \r\n");
        sql.append(" select acct.fnumber,acct.FDC as FAccountDC, acct.FCAA, acct.FAC,bal.FAccountID, \t\t\t\t \t        \t\t\r\n");
        sql.append(" \tbal.FAssistGrpID, bal.FCurrencyID, acct.FIsQty, mugrp.FDefaultUnitID,                   \r\n");
        sql.append(" \tbal.FEndBalanceFor,  bal.FEndBalanceRpt               \t\t\t\t\t\t\t\t\t\r\n");
        sql.append((new StringBuilder()).append(" from ").append(GLBalanceUtils.getAssistBalanceTable(5)).append(" bal                                                                \r\n").toString());
        sql.append(" \tinner join t_bd_accountview acct on acct.FID = bal.FAccountID                           \r\n");
        if(isQtyByAsst)
        {
            sql.append(" \tleft join T_BD_AsstAccount asst on asst.FID = acct.FCAA           \r\n");
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = asst.FMeasureUnitGroupID           \r\n");
        } else
        {
            sql.append(" \tleft join t_BD_MeasureUnitGroup mugrp on mugrp.FID = acct.FMeasureUnitGroupID           \r\n");
        }
        sql.append(" Where acct.FIsChangeCurrency = 1                                         \t\t\t\t\t\r\n");
        sql.append(" \tand acct.FCAA is not null                                                               \r\n");
        sql.append(" \tand acct.FIsLeaf = 1                                                                    \r\n");
        sql.append(" \tand bal.FOrgUnitID = ?                                                                  \r\n");
        sql.append(" \tand bal.FPeriod = ?                                                                   \r\n");
        sql.append(" \tand (bal.FEndBalanceLocal <> 0 or bal.FEndBalanceRpt <>0) \r\n");
        sql.append(" \tand bal.FCurrencyID <> ?         \t\t\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
        appendAeAccountFilterSql(sql);
        sql.append("    and acct.fbw=");
        sql.append(bw);
        sql.append(" )vbal                                                                                      \r\n");
        sql.append(" order by  vbal.fnumber,vbal.FAccountID, vbal.FCurrencyID, vbal.FAssistGrpID                             \r\n");
        List params = new ArrayList();
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        params.add(company.getReportCurrency().getId().toString());
        params.add(company.getId().toString());
        params.add(Integer.valueOf(period.getNumber()));
        params.add(company.getReportCurrency().getId().toString());
        IRowSet rs = DbUtil.executeQuery(ctx, sql.toString(), params.toArray());
        VoucherInfo profitVch = getNewAdjExVoucher();
        VoucherInfo lossVch = getNewAdjExVoucher();
        HashMap debitSum = new HashMap();
        HashMap creditSum = new HashMap();
        HashMap plSumCurrency = new HashMap();
        for(int i = 0; i < curplAcctCol.size(); i++)
        {
            debitSum.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
            plSumCurrency.put(curplAcctCol.get(i).getId().toString(), curplAcctCol.get(i));
            creditSum.put(curplAcctCol.get(i).getId().toString(), GlUtils.zero);
        }

        VoucherEntryInfo preEntry = null;
        BigDecimal max = GlUtils.zero;
        VoucherAssistRecordInfo maxRecord = null;
        AdjExchRateHistoryInfo maxHis = null;
        AdjExchRateHistoryCollection adjHisCol1 = new AdjExchRateHistoryCollection();
        AdjExchRateHistoryCollection adjHisCol2 = new AdjExchRateHistoryCollection();
        BigDecimal exBefore = null;
        BigDecimal exAfter = null;
        BigDecimal org = null;
        BigDecimal rpt = null;
        BigDecimal rptAdj = null;
        BigDecimal delta = null;
        BigDecimal abs = null;
        do
        {
            if(!rs.next())
                break;
            String grpId = rs.getString("FAssistGrpID");
            String curId = rs.getString("FCurrencyID");
            if(rptCurrencyIDSet.contains(curId))
            {
                boolean newEntry = StringUtils.isEmpty(grpId);
                if(newEntry && preEntry != null)
                {
                    if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
                    {
                        VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                        BigDecimal total = GlUtils.zero;
                        for(Iterator itr = records.iterator(); itr.hasNext();)
                        {
                            VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                            total = total.add(rec.getReportingAmount());
                        }

                        if(preEntry.getReportingAmount().abs().subtract(total.abs()).signum() != 0)
                        {
                            int flag = preEntry.getInt("SunYi");
                            BigDecimal abs0 = (BigDecimal)preEntry.get("abs");
                            if(flag == 1)
                            {
                                String curThisid = preEntry.getCurrency().getId().toString();
                                curThisid = creditSum.get(curThisid) != null ? curThisid : localCurrencyID;
                                BigDecimal plSum = (BigDecimal)creditSum.get(curThisid);
                                plSum = plSum.subtract(abs0);
                                plSum = plSum.add(total.abs());
                                creditSum.put(curThisid, plSum);
                            } else
                            {
                                String curThisid = preEntry.getCurrency().getId().toString();
                                curThisid = debitSum.get(curThisid) != null ? curThisid : localCurrencyID;
                                BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                                plSum = plSum.subtract(abs0.negate());
                                plSum = plSum.add(total.abs().negate());
                                debitSum.put(curThisid, plSum);
                            }
                            if(preEntry.getReportingAmount().multiply(total).signum() < 0)
                                preEntry.setReportingAmount(total.negate());
                            else
                                preEntry.setReportingAmount(total);
                        }
                    }
                    AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
                    if(dealWithRptAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
                    {
                        AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, org, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                        col.add(his);
                    }
                    preEntry = null;
                }
                com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest ex = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)RptAdjustExRate.get(curId);
                if(ex != null)
                {
                    String acctId = rs.getString("FAccountID");
                    org = rs.getBigDecimal("FEndBalanceFor");
                    rpt = rs.getBigDecimal("FEndBalanceRpt");
                    int acctDC = rs.getInt("FAccountDC");
                    boolean isQty = rs.getInt("FIsQty") != 0;
                    String asstTypeId = rs.getString("FCAA");
                    Date prdEnd = period.getEndDate();
                    if(bizDate.compareTo(prdEnd) != 0)
                    {
                        Object info[] = new Object[8];
                        info[0] = company.getBaseExchangeTable().getId().toString();
                        info[1] = company.getReportExchangeTable().getId().toString();
                        info[2] = curId;
                        info[3] = company.getBaseCurrency().getId().toString();
                        info[4] = company.getReportCurrency().getId().toString();
                        info[5] = bizDate;
                        info[6] = period.getBeginDate();
                        Object exes[] = VoucherFacadeFactory.getLocalInstance(ctx).fetchExchangeRate(info);
                        com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue exRpt = (com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue)exes[1];
                        if(exRpt == null)
                            if(exchangeRateMustSameDate)
                            {
                                DateFormat df = DateFormat.getDateInstance(1, Locale.CHINESE);
                                String param[] = {
                                    GlUtils.formatDate(df, bizDate)
                                };
                                throw new GLException(GLException.NOREPORTTHISDATE, param);
                            } else
                            {
                                throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_RPT_EXCHAUX, new Object[] {
                                    allCurrencyNameMap.get(curId)
                                });
                            }
                        ex.setConvertMode(exRpt.getConvertMode());
                        ex.setConvertRatea(exRpt.getValue());
                    }
                    if(ex == null)
                        throw new GLPeriodEndException(GLPeriodEndException.TRANS_CY_NO_RPT_EXCHAUX, new Object[] {
                            allCurrencyNameMap.get(curId)
                        });
                    exAfter = ex.getConvertRatea();
                    if(ex.getConvertMode().equals(ConvertModeEnum.DIRECTEXCHANGERATE))
                    {
                        if(org.signum() == 0)
                            exBefore = GlUtils.zero;
                        else
                            exBefore = rpt.divide(org, 6, 4);
                        rptAdj = org.multiply(exAfter).setScale(rptCurrency.getPrecision(), 4);
                    } else
                    {
                        if(rpt.signum() == 0)
                            exBefore = GlUtils.zero;
                        else
                            exBefore = org.divide(rpt, 6, 4);
                        if(exAfter.signum() == 0)
                            rptAdj = GlUtils.zero;
                        else
                            rptAdj = org.divide(exAfter, rptCurrency.getPrecision(), 4);
                    }
                    delta = rptAdj.subtract(rpt);
                    abs = delta.abs();
                    int flag = 0;
                    if(newEntry)
                    {
                        VoucherInfo vch = profitVch;
                        String curThisid = debitSum.get(curId) != null ? curId : localCurrencyID;
                        BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                        EntryDC dc = EntryDC.DEBIT;
                        if(delta.signum() < 0)
                        {
                            flag = 1;
                            vch = lossVch;
                            curThisid = creditSum.get(curId) != null ? curId : localCurrencyID;
                            plSum = (BigDecimal)creditSum.get(curThisid);
                            dc = EntryDC.CREDIT;
                            plSum = plSum.add(abs);
                            creditSum.put(curThisid, plSum);
                        } else
                        {
                            flag = 0;
                            plSum = plSum.add(abs.negate());
                            debitSum.put(curThisid, plSum);
                        }
                        preEntry = new VoucherEntryInfo();
                        preEntry.put("SunYi", Integer.valueOf(flag));
                        preEntry.put("abs", abs);
                        if(adjRateInfo.isByBalanceReverse())
                        {
                            if(acctDC == -1)
                            {
                                dc = EntryDC.DEBIT;
                                preEntry.setReportingAmount(delta);
                            } else
                            {
                                dc = EntryDC.CREDIT;
                                preEntry.setReportingAmount(delta.negate());
                            }
                        } else
                        {
                            preEntry.setReportingAmount(abs);
                        }
                        preEntry.setOprStatus(1);
                        preEntry.setBill(vch);
                        preEntry.setDescription(vchDesc);
                        AccountViewInfo acct = new AccountViewInfo();
                        acct.setId(BOSUuid.read(acctId));
                        if(asstTypeId != null)
                        {
                            AsstAccountInfo asstType = new AsstAccountInfo();
                            asstType.setId(BOSUuid.read(asstTypeId));
                            acct.setCAA(asstType);
                        }
                        acct.setDC(BalanceDirectionEnum.getEnum(acctDC));
                        preEntry.setAccount(acct);
                        CurrencyInfo cur = new CurrencyInfo();
                        cur.setId(BOSUuid.read(curId));
                        preEntry.setCurrency(cur);
                        preEntry.setEntryDC(dc);
                        preEntry.setOriginalAmount(GlUtils.zero);
                        preEntry.setLocalAmount(GlUtils.zero);
                        com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest exLocal = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)localAdjustExRate.get(curId);
                        if(exLocal != null)
                            preEntry.setLocalExchangeRate(exLocal.getConvertRatea());
                        else
                            preEntry.setLocalExchangeRate(GlUtils.one);
                        preEntry.setReportingExchangeRate(exAfter);
                        if(!isQtyByAsst && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                        {
                            MeasureUnitInfo mu = new MeasureUnitInfo();
                            mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                            preEntry.setMeasureUnit(mu);
                            preEntry.setQuantity(GlUtils.zero);
                            preEntry.setPrice(GlUtils.zero);
                        }
                        max = GlUtils.zero;
                        maxRecord = null;
                        maxHis = null;
                    } else
                    {
                        VoucherAssistRecordInfo rec = new VoucherAssistRecordInfo();
                        rec.setOprStatus(1);
                        rec.setDescription(vchDesc);
                        rec.setBizDate(bizDate);
                        rec.setEndDate(bizDate);
                        AssistantHGInfo hg = new AssistantHGInfo();
                        hg.setId(BOSUuid.read(grpId));
                        rec.setAssGrp(hg);
                        rec.setLocalAmount(GlUtils.zero);
                        rec.setOriginalAmount(GlUtils.zero);
                        if(EntryDC.CREDIT.equals(preEntry.getEntryDC()))
                            rec.setReportingAmount(delta.negate());
                        else
                            rec.setReportingAmount(delta);
                        rec.setEntry(preEntry);
                        if(isQty)
                            rec.setQuantity(GlUtils.zero);
                        if(maxRecord == null || abs.compareTo(max) > 0)
                        {
                            max = abs;
                            maxRecord = rec;
                        }
                        if(delta != null && delta.signum() != 0 || preEntry != null && preEntry.getReportingAmount() != null && preEntry.getReportingAmount().signum() != 0)
                        {
                            preEntry.getAssistRecords().add(rec);
                            if(delta.signum() != 0)
                            {
                                AdjExchRateHistoryInfo his = getAdjExHis(preEntry, hg, exBefore, exAfter, org, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                                AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
                                col.add(his);
                                if(maxRecord == rec)
                                    maxHis = his;
                            }
                        } else
                        if(maxRecord == rec)
                            maxHis = getAdjExHis(preEntry, hg, exBefore, exAfter, org, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                        if(isQtyByAsst && isQty && rs.getString("FDefaultUnitID") != null && !rs.getString("FDefaultUnitID").equals("00000000-0000-0000-0000-0000000000005B825C57"))
                        {
                            MeasureUnitInfo mu = new MeasureUnitInfo();
                            String defid = rs.getString("FDefaultUnitID");
                            if(defid != null)
                                mu.setId(BOSUuid.read(rs.getString("FDefaultUnitID")));
                            else
                                throw new GLPeriodEndException(GLPeriodEndException.TRANSPL_NO_PLBAL);
                            rec.setMeasureUnit(mu);
                            rec.setQuantity(GlUtils.zero);
                            rec.setPrice(GlUtils.zero);
                        }
                    }
                }
            }
        } while(true);
        if(preEntry != null)
        {
            if(preEntry.getAssistRecords() != null && preEntry.getAssistRecords().size() > 0)
            {
                VoucherAssistRecordCollection records = preEntry.getAssistRecords();
                BigDecimal total = GlUtils.zero;
                for(Iterator itr = records.iterator(); itr.hasNext();)
                {
                    VoucherAssistRecordInfo rec = (VoucherAssistRecordInfo)itr.next();
                    total = total.add(rec.getReportingAmount());
                }

                if(preEntry.getReportingAmount().abs().subtract(total.abs()).signum() != 0)
                {
                    int flag = preEntry.getInt("SunYi");
                    BigDecimal abs0 = (BigDecimal)preEntry.get("abs");
                    if(flag == 1)
                    {
                        String curThisid = preEntry.getCurrency().getId().toString();
                        curThisid = creditSum.get(curThisid) != null ? curThisid : localCurrencyID;
                        BigDecimal plSum = (BigDecimal)creditSum.get(curThisid);
                        plSum = plSum.subtract(abs0);
                        plSum = plSum.add(total.abs());
                        creditSum.put(curThisid, plSum);
                    } else
                    {
                        String curThisid = preEntry.getCurrency().getId().toString();
                        curThisid = debitSum.get(curThisid) != null ? curThisid : localCurrencyID;
                        BigDecimal plSum = (BigDecimal)debitSum.get(curThisid);
                        plSum = plSum.subtract(abs0.negate());
                        plSum = plSum.add(total.abs().negate());
                        debitSum.put(curThisid, plSum);
                    }
                    if(preEntry.getReportingAmount().multiply(total).signum() < 0)
                        preEntry.setReportingAmount(total.negate());
                    else
                        preEntry.setReportingAmount(total);
                }
            }
            AdjExchRateHistoryCollection col = preEntry.getBill() != profitVch ? adjHisCol2 : adjHisCol1;
            if(dealWithRptAdjExEntry(preEntry, maxRecord, col, maxHis) && preEntry.getAccount().getCAA() == null)
            {
                AdjExchRateHistoryInfo his = getAdjExHis(preEntry, null, exBefore, exAfter, org, rpt, rptAdj, delta, AdjExchRateTypeEnum.REPORTCURRENCY);
                col.add(his);
            }
        }
        if(vchGenProfitOrLoss == 1)
        {
            lossVch.getEntries().clear();
            adjHisCol2.clear();
        } else
        if(vchGenProfitOrLoss == 2)
        {
            profitVch.getEntries().clear();
            adjHisCol1.clear();
        }
        if(vchGenPLSeparate)
        {
            int count = 0;
            if(profitVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(profitVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)debitSum.get(currencyid);
                }

                profitVch = lazyLoad(ctx, profitVch, plAcct);
                resultMap.put("vch1", profitVch);
                resultMap.put("hisColl1", adjHisCol1);
                count++;
            }
            if(lossVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(lossVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = (BigDecimal)creditSum.get(currencyid);
                }

                lossVch = lazyLoad(ctx, lossVch, plAcct);
                resultMap.put("vch2", lossVch);
                resultMap.put("hisColl2", adjHisCol2);
                count++;
            }
        } else
        {
            profitVch.getEntries().addCollection(lossVch.getEntries());
            combineSumDC(profitVch, lossVch);
            if(profitVch.getEntries().size() > 0)
            {
                Set set = plSumCurrency.keySet();
                String currencyid;
                BigDecimal plsum;
                for(Iterator it = set.iterator(); it.hasNext(); addRptAdjExEntry(profitVch, plAcct, (CurrencyInfo)plSumCurrency.get(currencyid), plsum, localToRpt))
                {
                    currencyid = (String)it.next();
                    plsum = ((BigDecimal)debitSum.get(currencyid)).add((BigDecimal)creditSum.get(currencyid));
                }

                adjHisCol1.addCollection(adjHisCol2);
                profitVch = lazyLoad(ctx, profitVch, plAcct);
            }
        }
        Map result = new HashMap();
        result.put("ProfitVch", profitVch);
        result.put("LossVch", lossVch);
        result.put("ProfitAdjHist", adjHisCol1);
        result.put("LossAdjHist", adjHisCol2);
        return result;
    }

    private void addRptAdjExEntry(VoucherInfo vch, AccountViewInfo acct, CurrencyInfo cur, BigDecimal rpt, com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue localToRpt)
        throws BOSException
    {
        VoucherEntryInfo entry = new VoucherEntryInfo();
        entry.setOprStatus(1);
        entry.setDescription(vch.getDescription());
        entry.setAccount(acct);
        entry.setCurrency(cur);
        entry.setLocalExchangeRate(GlUtils.one);
        entry.setLocalAmount(GlUtils.zero);
        com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest exRate = (com.kingdee.eas.fi.gl.GLPeriodEndFilter.AdjExchRateLatest)RptAdjustExRate.get(cur.getId().toString());
        BigDecimal reportEx = GlUtils.one;
        if(localToRpt != null)
            reportEx = localToRpt.getValue();
        else
        if(exRate != null)
            reportEx = exRate.getConvertRatea();
        entry.setReportingExchangeRate(reportEx);
        entry.setLocalExchangeRate(exRate != null ? exRate.getConvertRatea() : GlUtils.one);
        if(cur.getId().equals(company.getBaseCurrency().getId()))
            entry.setLocalExchangeRate(GlUtils.one);
        if(rpt.signum() == 0)
        {
            EntryDC dc = vch.getEntries().get(0).getEntryDC();
            dc = EntryDC.DEBIT.equals(dc) ? EntryDC.CREDIT : EntryDC.DEBIT;
            entry.setEntryDC(dc);
            entry.setReportingAmount(rpt);
        } else
        {
            Map sumMap = (Map)vch.get("SumMap");
            if(sumMap == null)
            {
                sumMap = new HashMap();
                vch.put("SumMap", sumMap);
            }
            BigDecimal vchCre = (BigDecimal)sumMap.get((new StringBuilder()).append(cur.getId().toString()).append(EntryDC.CREDIT).toString());
            BigDecimal vchDeb = (BigDecimal)sumMap.get((new StringBuilder()).append(cur.getId().toString()).append(EntryDC.DEBIT).toString());
            if(vchCre != null && vchDeb != null)
            {
                if(vchCre.abs().compareTo(vchDeb.abs()) > 0)
                {
                    entry.setEntryDC(EntryDC.DEBIT);
                    entry.setReportingAmount(rpt);
                } else
                {
                    entry.setEntryDC(EntryDC.CREDIT);
                    entry.setReportingAmount(rpt.negate());
                }
            } else
            if(vchCre == null)
            {
                entry.setEntryDC(EntryDC.CREDIT);
                entry.setReportingAmount(rpt.negate());
            } else
            {
                entry.setEntryDC(EntryDC.DEBIT);
                entry.setReportingAmount(rpt);
            }
        }
        if(acct.isIsQty())
        {
            entry.setMeasureUnit(acct.getMeasureUnitGroupID().getDefaultUnit());
            entry.setQuantity(GlUtils.zero);
            entry.setPrice(GlUtils.zero);
        }
        if(acct.getCAA() != null)
        {
            VoucherAssistRecordInfo rec = new VoucherAssistRecordInfo();
            rec.setOprStatus(1);
            rec.setDescription(vch.getDescription());
            rec.setBizDate(vch.getBizDate());
            rec.setEndDate(vch.getBizDate());
            rec.setQuantity(entry.getQuantity());
            rec.setReportingAmount(entry.getReportingAmount());
            entry.getAssistRecords().add(rec);
        }
        entry.put("IsAdjEntry", Boolean.TRUE);
        vch.getEntries().add(entry);
    }

    protected int _checkCanAdjRate()
        throws GLPeriodEndException, BOSException, EASBizException
    {
        String curCompanyID;
        String curPeriodID;
        Connection con;
        PreparedStatement stmt;
        ResultSet rs;
        if(company.getBaseExchangeTable() == null)
            throw new GLException(GLException.NOLOCALEXTABLE);
        if(company.getAdjustExchangeTable() == null)
            throw new GLException(GLException.NOADJEXTABLE, new Object[] {
                company.getName()
            });
        curCompanyID = company.getId().toString();
        PeriodInfo period = GlUtils.getCurrentPeriod(ctx, curCompanyID);
        curPeriodID = period.getId().toString();
        IObjectPK comPK = new ObjectUuidPK(BOSUuid.read(curCompanyID));
        int result = 0;
        if(isForeignCurrencySU(ctx, comPK))
            throw new GLPeriodEndException(GLPeriodEndException.ADJ_FOREIGN_CURRENCY_SU);
        con = null;
        stmt = null;
        rs = null;
        try
        {
            con = EJBFactory.getConnection(ctx);
            StringBuffer sql = new StringBuffer();
            sql.append("Select 1 where exists (Select 1 \t\t\t\t\t   \t\t\t\t\t\t\t\t\t\t\r\n");
            sql.append("From t_bd_accountview acct\t\t\t\t\t\t\t\t\t\t\t\t\r\n");
            sql.append("Where acct.FIsChangeCurrency = 1                                        \r\n");
            sql.append("\t and acct.FIsLeaf = 1                                               \r\n");
            sql.append("\t and acct.FIsGFreeze = 0 and acct.FIsCFreeze = 0\t       \t        \r\n");
            sql.append("\t and acct.Fcompanyid = ?\t\t\t\t\t\t\t\t            \r\n");
            sql.append(")                                               \t\t\t\t\t\t\r\n");
            sql.append(";\r\n");
            stmt = con.prepareStatement(sql.toString());
            int index = 1;
            DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
            rs = stmt.executeQuery();
            if(!rs.next())
                throw new GLPeriodEndException(GLPeriodEndException.NO_ACCOUNT_ISCHANGECURRENCY);
            SQLUtils.cleanup(rs, stmt);
            sql = new StringBuffer();
            sql.append("Select 1 where exists (Select 1 \t\t\t\t\t   \t\t\t\t\t\t\t\t\r\n");
            sql.append("From t_GL_VoucherEntry ve                                              \t\r\n");
            sql.append("\t inner join t_GL_Voucher vch on vch.FID = ve.FBillID                \r\n");
            sql.append("\t inner join t_bd_accountview acct on acct.FID = ve.FAccountID       \r\n");
            sql.append("Where acct.FIsChangeCurrency = 1                                        \r\n");
            sql.append("\t and acct.FIsLeaf = 1                                               \r\n");
            appendAeAccountFilterSql(sql);
            sql.append("\t and vch.FBizStatus <> 5 and vch.FBizStatus <> 0 and vch.FBizStatus <> 2 \r\n");
            sql.append("\t and vch.FCompanyID = ?\t\t\t\t\t\t                         \r\n");
            sql.append("\t and vch.FPeriodID = ?\t\t\t\t\t                             \r\n");
            sql.append(")                                               \t\t\t\t\t\t\r\n");
            sql.append(";\r\n");
            stmt = con.prepareStatement(sql.toString());
            index = 1;
            DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
            DbUtil.prepareVarcharParam(stmt, index++, curPeriodID);
            rs = stmt.executeQuery();
            //TODO 20250102注释 取消过账所有期末调汇科目凭证后才能结转损益
//            if(rs.next())
//                throw new GLPeriodEndException(GLPeriodEndException.HAS_VOUCHER_NOT_POSTED);
            SQLUtils.cleanup(rs, stmt, con);
            if(checkCloseInit(true, true, true, -1) != 0)
                throw new GLPeriodEndException(GLPeriodEndException.GL_INIT_NOT_CLOSED);
        }
        catch(SQLException sqle)
        {
            throw new BOSException(sqle);
        }
        result = 1;
        return result;
    }

    private boolean isForeignCurrencySU(Context ctx, IObjectPK comPK)
        throws BOSException, EASBizException
    {
        HashMap hmParamIn = new HashMap();
        hmParamIn.put("GL_008", comPK);
        IParamControl pc = ParamControlFactory.getLocalInstance(ctx);
        HashMap hmAllParam = pc.getParamHashMap(hmParamIn);
        Boolean bParam = Boolean.valueOf(hmAllParam.get("GL_008").toString());
        return bParam.booleanValue();
    }

    protected int checkCloseInit(boolean isCheckAccount, boolean isCheckAssist, boolean isCheckCussent, int accountType)
        throws BOSException, EASBizException
    {
        String curCompanyID;
        String accounttableid;
        Connection con;
        PreparedStatement stmt;
        ResultSet rs;
        String loc;
        boolean isGLAcctCussent;
        boolean isClosed = VoucherUtil.closeInit(ctx, company);
        if(isClosed)
            return 0;
        curCompanyID = company.getId().toString();
        accounttableid = company.getAccountTable().getId().toString();
        IObjectPK comPK = new ObjectUuidPK(company.getId());
        con = null;
        stmt = null;
        rs = null;
        StringBuffer sql = new StringBuffer();
        int index = 0;
        loc = (new StringBuilder()).append("_").append(LocaleUtils.getLocaleString(ctx.getLocale())).toString();
        StringBuffer errMsg = null;
        isGLAcctCussent = isAllowCussent(ctx, comPK);
        try
        {
            con = EJBFactory.getConnection(ctx);
            if(isCheckAccount)
            {
                sql = new StringBuffer();
                sql.append("select 1 where exists          \t\t\r\n");
                sql.append("(select 1 from t_GL_Flag          \t\r\n");
                sql.append("where FOrgUnitID = ?                \r\n");
                sql.append("\tand FName = 'glinit'  \t        \r\n");
                sql.append("\tand FValue = 'true'            \t\r\n");
                sql.append(")\t\t\t\t\t\t\t\t\t\r\n");
                sql.append(";");
                stmt = con.prepareStatement(sql.toString());
                index = 1;
                DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
                rs = stmt.executeQuery();
                if(!rs.next())
                    throw new GLPeriodEndException(GLPeriodEndException.GL_INIT_NOT_CLOSED);
                SQLUtils.cleanup(rs, stmt);
            }
            if(isCheckAssist)
            {
                sql = new StringBuffer();
                sql.append("select top 10 v1.*\t\t\t\t\t\t\t\r\n");
                sql.append("from                                \r\n");
                sql.append("(                                   \r\n");
                sql.append("select distinct acct.FID as FAccountID,     \r\n");
                sql.append("\tacct.FNumber as FAccountNumber, \t\t\r\n");
                sql.append("\tacct.FName");
                sql.append(loc);
                sql.append(" as FAccountName\t\t\t\t\t\t\t\r\n");
                sql.append("from t_bd_accountview acct,          \t\t\r\n");
                sql.append("\tt_bd_AccountType actype               \t\r\n");
                sql.append("where actype.FID = acct.FAccountTypeID    \t\r\n");
                if(accountType != -1)
                    sql.append("\tand actype.FProperty = ").append(accountType).append("   \t\r\n");
                sql.append("\tand acct.FCAA is not null       \t\t\r\n");
                sql.append("\tand acct.Fcompanyid = ?   and acct.FaccountTableId=?        \t\t\r\n");
                sql.append("\tand acct.FIsLeaf = 1           \t\t\t\r\n");
                sql.append(")v1                                 \r\n");
                sql.append("left join                           \r\n");
                sql.append("(                                   \r\n");
                sql.append("select FKey from t_GL_Flag          \r\n");
                sql.append("where FOrgUnitID = ?                \r\n");
                sql.append("\tand FName = 'astinit'           \r\n");
                sql.append("\tand FValue = 'true'            \t\r\n");
                sql.append(")v2                                 \r\n");
                sql.append("on v1.FAccountID = v2.FKey          \r\n");
                sql.append("                                    \r\n");
                sql.append("where v2.FKey is null               \r\n");
                sql.append("order by v1.FAccountNumber          \r\n");
                sql.append(";");
                stmt = con.prepareStatement(sql.toString());
                index = 1;
                DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
                DbUtil.prepareVarcharParam(stmt, index++, accounttableid);
                DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
                rs = stmt.executeQuery();
                for(; rs.next(); errMsg.append(";"))
                {
                    errMsg.append(rs.getString("FAccountNumber"));
                    errMsg.append(" ");
                    errMsg.append(rs.getString("FAccountName"));
                }

                if(errMsg.length() > 0)
                {
                    errMsg.delete(errMsg.length() - 1, errMsg.length());
                    String info[] = {
                        errMsg.toString()
                    };
                    throw new GLPeriodEndException(GLPeriodEndException.ASST_INIT_NOT_CLOSED, info);
                }
                SQLUtils.cleanup(rs, stmt);
            }
            if(isCheckCussent && isGLAcctCussent)
            {
                sql = new StringBuffer();
                sql.append("select top 10 v1.*\t\t\t\t\t\t\t\r\n");
                sql.append("from                                \r\n");
                sql.append("(                                   \r\n");
                sql.append("select distinct acct.FID as FAccountID,     \r\n");
                sql.append("\tacct.FNumber as FAccountNumber, \t\t\r\n");
                sql.append("\tacct.FName");
                sql.append(loc);
                sql.append(" as FAccountName\t\t\t\t\t\t\t\r\n");
                sql.append("from t_bd_accountview acct,          \t\t\r\n");
                sql.append("\tt_bd_AccountType actype               \t\r\n");
                sql.append("where actype.FID = acct.FAccountTypeID    \t\r\n");
                sql.append("\t--and actype.FProperty = 4              \r\n");
                sql.append("\tand acct.FCAA is not null       \t\t\r\n");
                sql.append("\tand acct.Fcompanyid = ?   and acct.FaccountTableId=?          \t\t\r\n");
                sql.append("\tand acct.FIsLeaf = 1           \t\t\t\r\n");
                sql.append("\tand acct.FAC = 1      \t\t\t\r\n");
                sql.append(")v1                                 \r\n");
                sql.append("left join                           \r\n");
                sql.append("(                                   \r\n");
                sql.append("select FKey from t_GL_Flag          \r\n");
                sql.append("where FOrgUnitID = ?                \r\n");
                sql.append("\tand FName = 'cussentinit'       \r\n");
                sql.append("\tand FValue = 'true'            \t\r\n");
                sql.append(")v2                                 \r\n");
                sql.append("on v1.FAccountID = v2.FKey          \r\n");
                sql.append("                                    \r\n");
                sql.append("where v2.FKey is null               \r\n");
                sql.append("order by v1.FAccountNumber          \r\n");
                sql.append(";");
                stmt = con.prepareStatement(sql.toString());
                index = 1;
                DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
                DbUtil.prepareVarcharParam(stmt, index++, accounttableid);
                DbUtil.prepareVarcharParam(stmt, index++, curCompanyID);
                rs = stmt.executeQuery();
                errMsg = new StringBuffer();
                for(; rs.next(); errMsg.append(";"))
                {
                    errMsg.append(rs.getString("FAccountNumber"));
                    errMsg.append(" ");
                    errMsg.append(rs.getString("FAccountName"));
                }

                if(errMsg.length() > 0)
                {
                    String info[] = {
                        errMsg.toString()
                    };
                    throw new GLPeriodEndException(GLPeriodEndException.CUSSENT_INIT_NOT_CLOSED, info);
                }
                SQLUtils.cleanup(rs, stmt, con);
            }
        }
        catch(SQLException sqle)
        {
            throw new BOSException(sqle);
        }
        return 0;
    }

    private boolean isAllowCussent(Context ctx, IObjectPK comPK)
        throws BOSException, EASBizException
    {
        HashMap hmParamIn = new HashMap();
        hmParamIn.put("GL_028", comPK);
        IParamControl pc = ParamControlFactory.getLocalInstance(ctx);
        HashMap hmAllParam = pc.getParamHashMap(hmParamIn);
        Boolean bParam = Boolean.valueOf(hmAllParam.get("GL_028").toString());
        return bParam.booleanValue();
    }

    private void fillEntryInfo4OnlyAssistBal(VoucherEntryInfo entry, BigDecimal locAmount, String localCurrencyID, VoucherInfo profitVch, VoucherInfo lossVch, HashMap profitSum, HashMap lossSum)
    {
        AccountViewInfo account = entry.getAccount();
        BalanceDirectionEnum acctDC = account.getDC();
        AccrualDirectionEnum accrualDirection = account.getAccrualDirection();
        CurrencyInfo currency = entry.getCurrency();
        String curId = currency.getId().toString();
        VoucherInfo vch;
        EntryDC dc;
        int flag;
        if(locAmount.signum() < 0)
        {
            flag = 1;
            vch = lossVch;
            String curThisId = lossSum.get(curId) != null ? curId : localCurrencyID;
            BigDecimal plSum = (BigDecimal)lossSum.get(curThisId);
            dc = EntryDC.CREDIT;
            plSum = plSum.add(locAmount.negate());
            lossSum.put(curThisId, plSum);
        } else
        {
            flag = 0;
            vch = profitVch;
            String curThisId = profitSum.get(curId) != null ? curId : localCurrencyID;
            BigDecimal plSum = (BigDecimal)profitSum.get(curThisId);
            dc = EntryDC.DEBIT;
            plSum = plSum.add(locAmount.negate());
            profitSum.put(curThisId, plSum);
        }
        if(adjRateInfo.isByBalanceReverse())
        {
            if(acctDC == BalanceDirectionEnum.CREDIT)
            {
                dc = EntryDC.DEBIT;
                entry.setLocalAmount(GlUtils.zero);
            } else
            {
                dc = EntryDC.CREDIT;
                entry.setLocalAmount(GlUtils.zero);
            }
        } else
        if(accrualDirection == AccrualDirectionEnum.NOCONTROL)
            entry.setLocalAmount(locAmount.abs());
        else
        if(accrualDirection == AccrualDirectionEnum.DEBIT)
        {
            dc = EntryDC.DEBIT;
            entry.setLocalAmount(GlUtils.zero);
        } else
        {
            dc = EntryDC.CREDIT;
            entry.setLocalAmount(GlUtils.zero);
        }
        entry.setLocalAmount(locAmount);
        if(isUseReportCurrency && isRptByLocal && company.getReportCurrency() != null && company.getBaseCurrency() != null && (!company.getReportCurrency().getId().toString().equals(curId) || !company.getBaseCurrency().getId().toString().equals(curId)))
        {
            entry.setReportingAmount(entry.getLocalAmount().multiply(localToRpt.getValue()));
            entry.setReportingExchangeRate(localToRpt.getValue());
        } else
        {
            entry.setReportingAmount(GlUtils.zero);
            entry.setReportingExchangeRate(GlUtils.one);
        }
        entry.put("delta", locAmount);
        entry.put("SunYi", Integer.valueOf(flag));
        entry.setBill(vch);
        entry.setEntryDC(dc);
    }

    private static final String SUM_MAP = "SumMap";
    private Context ctx;
    private AdjustExchangeRateInfo adjRateInfo;
    private boolean isSaveVoucher;
    private CompanyOrgUnitInfo company;
    private boolean isQtyByAsst;
    private PeriodInfo period;
    private UserInfo user;
    private Date bizDate;
    private boolean isUseReportCurrency;
    private boolean isUseReportAdj;
    private boolean exchangeRateMustSameDate;
    private HashMap localAdjustExRate;
    private HashMap RptAdjustExRate;
    private Set locCurrencyIDSet;
    private Set rptCurrencyIDSet;
    private Set needAdjustFromBalanceCurIdSet;
    private boolean isRptByLocal;
    private com.kingdee.eas.fi.gl.VoucherInfo.ExchangeRateWithValue localToRpt;
    private Map resultMap;
    private IVoucher vchCtrl;
    HashMap plSumCurrency;
    Map allCurrencyNameMap;
    CurrencyCollection allCurrency;
}
