package com.aliexpress.module.productdesc.service.netscene;

import p562rp.AbstractC20854a;

/* loaded from: classes4.dex */
public class NSGetProductDescFromCDN extends AbstractC20854a<String> {
    public NSGetProductDescFromCDN() {
        super(null);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public Class<?> getResultType() {
        return String.class;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public boolean isNeedSignature() {
        return super.isNeedSignature();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }
}
