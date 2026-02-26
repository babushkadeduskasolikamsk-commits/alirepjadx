package com.alibaba.aliexpress.gundam.ocean.netscene;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import p035b7.C3317h;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.netscene.e */
/* loaded from: classes.dex */
public abstract class AbstractC4077e<T> {
    private InterfaceC4073a dataVerifier;
    private String reqId;
    private long cacheTTL = 0;
    private String customUrl = null;

    /* renamed from: rr */
    public final C4074b f13900rr = new C4074b();

    public abstract String getApiName();

    public abstract String getApiVersion();

    public long getCacheTTL() {
        return this.cacheTTL;
    }

    public String getCustomUrl() {
        return this.customUrl;
    }

    public InterfaceC4073a getDataVerifier() {
        return null;
    }

    public C3317h getExtraHeaders() {
        return null;
    }

    public String getLogReqId() {
        return "[reqID:" + this.reqId + "] ";
    }

    public abstract String getNetType();

    public String getReqId() {
        return this.reqId;
    }

    public abstract String getUrl();

    public abstract boolean isNeedAddMteeHeader();

    public boolean isNeedHandleComException() {
        return false;
    }

    public boolean isNeedSignature() {
        return true;
    }

    public boolean isResponseTrackToTLog() {
        return false;
    }

    public abstract T parseResponse(String str) throws GdmBaseException;

    public final void putRequest(String str, String str2) {
        this.f13900rr.f13893a.m17134d(str, str2);
    }

    public final void removeRequest(String str) {
        this.f13900rr.f13893a.m17135e(str);
    }

    public void setCacheTTL(long j11) {
        this.cacheTTL = j11;
    }

    public void setCustomUrl(String str) {
        this.customUrl = str;
    }

    public void setDataVerifier(InterfaceC4073a interfaceC4073a) {
    }

    public void setReqId(String str) {
        this.reqId = str;
    }
}
