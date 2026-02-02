package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class PrefabricatedCertMappingInfo extends AbstractPrefabricatedCertMappingInfo implements Serializable 
{
    public PrefabricatedCertMappingInfo()
    {
        super();
    }
    protected PrefabricatedCertMappingInfo(String pkField)
    {
        super(pkField);
    }
}