/*jadclipse*/// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) radix(10) lradix(10) 
// Source File Name:   KDNoteWebServerHelper.java

package com.kingdee.eas.custom.businessbills;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.common.util.PathUtil;
import com.kingdee.bos.ctrl.data.meta.MetaClass;
import com.kingdee.bos.ctrl.kdf.data.impl.ICrossPrintDataProvider;
import com.kingdee.bos.ctrl.kdf.form2.ui.INotePrintHelper;
import com.kingdee.bos.ctrl.kdf.form2.ui.NotePrinter;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.IEasVarListener;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper;
import com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.MultiLanguageUtil;
import com.kingdee.bos.ctrl.report.forapp.kdnote.webserver.IContextProvider;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.IBizContext;
import com.kingdee.bos.ctrl.reportone.kdrs.biz.content.IBizContent;
import com.kingdee.bos.ctrl.reportone.kdrs.exception.KDRSException;

// Referenced classes of package com.kingdee.bos.ctrl.report.forapp.kdnote.webserver:
//            IContextProvider

public class KDNoteServerHelper extends KDNoteHelper
{
    private Context _bosCtx;
    private IContextProvider _ctxPrvd;

    public KDNoteServerHelper()
    {
    }

    public void setBosContext(Context bosCtx)
    {
        _bosCtx = bosCtx;
    }

    public void setContextProvider(IContextProvider contextProvider)
    {
        _ctxPrvd = contextProvider;
    }

    public IBizContext getThisBizContext()
    {
        if(_ctxPrvd == null)
            throw new RuntimeException(MultiLanguageUtil.getMLS("webserver.KDNoteWebServerHelper.exception", "\u5FC5\u987B\u5148\u4F20\u5165\u4E00\u4E2AContextProvider\u7684\u5B9E\u4F8B"));
        else
            return _ctxPrvd.getBizContext(_bosCtx);
    }

    public IBizContent getThisBizContent()
        throws KDRSException
    {
        return getThisBizContext().getBizContent();
    }

    protected IEasVarListener getEasVarListener()
    {
        try
        {
            IEasVarListener listener = (IEasVarListener)Class.forName("com.kingdee.eas.basedata.framework.EasVarListener").getConstructor(new Class[] {
                com.kingdee.bos.Context.class
            }).newInstance(new Object[] {
                _bosCtx
            });
            return listener;
        }
        catch(Exception ex)
        {
            log.error("create EasVarListener exception", ex);
        }
        return null;
    }

    public boolean exportPDF(String templatePath, Object dataProvider, OutputStream outputStream)
    {
        log.info((new StringBuilder()).append("Note output PDF start...").append(templatePath).toString());
        String absPath = PathUtil.makeChildPath("/EAS_Note.kdrs", templatePath);
        IBizContent ctn;
        try
        {
            ctn = getThisBizContent();
        }
        catch(KDRSException e)
        {
            log.error("\u83B7\u53D6\u5957\u6253\u73AF\u5883\u5F02\u5E38", e);
            return false;
        }
        byte bs[] = null;
        try
        {
            bs = ctn.readTemplate(absPath);
        }
        catch(KDRSException e)
        {
            log.error("\u8BFB\u5957\u6253\u6A21\u677F\u5F02\u5E38", e);
            return false;
        }
        if(bs == null || bs.length == 0)
        {
            log.error("\u5957\u6253\u6A21\u677F\u65E0\u5185\u5BB9");
            return false;
        }
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteDataUtil.IReferenceResourceLoader refResLoader = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteDataUtil.DefaultReferenceResourceLoader(ctn);
        String categoryMark = getTemplateCategory(templatePath);
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper.Template template = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.KDNoteHelper.Template();
        template.setCategory(categoryMark);
        template.setInputStream(new ByteArrayInputStream(bs));
        template.setTemplatePath(templatePath);
        Object model;
        try
        {
            model = loadTemplateModel(template, dataProvider, refResLoader);
        }
        catch(Exception e)
        {
            log.error("\u6A21\u677F\u4E0D\u80FD\u6B63\u786E\u89E3\u6790", e);
            return false;
        }
        INotePrintHelper printHelper = createPrintHelper(categoryMark, templatePath, new NotePrinter(), _listener, dataProvider);
        printHelper.exportPDF(model, outputStream);
        return true;
    }

    protected InputStream[] generateTemplatesStream(String templatePaths[])
    {
        int len = templatePaths.length;
        InputStream returnStream[] = new InputStream[len];
        for(int i = 0; i < len; i++)
            try
            {
                returnStream[i] = makeInputStream(getThisBizContent().readTemplate(PathUtil.makeChildPath("/EAS_Note.kdrs", templatePaths[i])));
            }
            catch(KDRSException ex)
            {
                log.error("\u4EA4\u53C9\u5957\u6253\u8BFB\u53D6\u6A21\u677F\u5931\u8D25", ex);
            }

        return returnStream;
    }

    public boolean exportPDF(String templatePaths[], ICrossPrintDataProvider dataProviders[], OutputStream outputStream)
        throws IOException
    {
        if(templatePaths == null || dataProviders == null)
            throw new IOException("\u6A21\u677F\u65E0\u6CD5\u8BFB\u53D6");
        IBizContent ctn;
        try
        {
            ctn = getThisBizContent();
        }
        catch(KDRSException e)
        {
            log.error("\u83B7\u53D6\u5957\u6253\u73AF\u5883\u5F02\u5E38", e);
            return false;
        }
        com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteDataUtil.IReferenceResourceLoader refResLoader = new com.kingdee.bos.ctrl.report.forapp.kdnote.client.util.NoteDataUtil.DefaultReferenceResourceLoader(ctn);
        StringBuffer prompt = prepareCrossPrint(templatePaths, dataProviders, refResLoader);
        if(prompt != null)
        {
            prompt.append(MultiLanguageUtil.getMLS("client.KDNoteHelper.templatePathError", " \u4E0D\u6B63\u786E\uFF0C\u8BF7\u91CD\u65B0\u8BBE\u7F6E\u3002"));
            log.error(prompt.toString());
            return false;
        }
        getNotePrinter().getPrinter().getIOManager().exportToPdf(outputStream);
        if(outputStream != null)
            try
            {
                outputStream.close();
            }
            catch(IOException e) { 
            	throw e;
            }
  
        if(outputStream != null)
            try
            {
                outputStream.close();
            }
            catch(IOException e) { 
            	throw e;
            }
        
        return true;
    }

    public void writeMetaClass(MetaClass metaClass, String metaFilePathText)
        throws KDRSException
    {
        innerWriteMetaClass(getThisBizContent(), metaClass, metaFilePathText);
    }


}


