package com.aliexpress.aer.aernetwork.businessresult;

import com.aliexpress.service.task.task.BusinessResult;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.C19687a0;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/businessresult/AERBusinessResult;", "Lcom/aliexpress/service/task/task/BusinessResult;", "", "id", "<init>", "(I)V", "responseCode", "I", "getResponseCode", "()I", "setResponseCode", "", "", "responseHeaders", "Ljava/util/Map;", "getResponseHeaders", "()Ljava/util/Map;", "setResponseHeaders", "(Ljava/util/Map;)V", Constants.MessagePayloadKeys.RAW_DATA, "Ljava/lang/String;", "getRawData", "()Ljava/lang/String;", "setRawData", "(Ljava/lang/String;)V", "Lokhttp3/a0;", "okResponse", "Lokhttp3/a0;", "getOkResponse", "()Lokhttp3/a0;", "setOkResponse", "(Lokhttp3/a0;)V", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AERBusinessResult extends BusinessResult {

    @Nullable
    private C19687a0 okResponse;

    @Nullable
    private String rawData;
    private int responseCode;

    @Nullable
    private Map<String, String> responseHeaders;

    public AERBusinessResult(int i11) {
        super(i11);
    }

    @Nullable
    public final C19687a0 getOkResponse() {
        return this.okResponse;
    }

    @Nullable
    public final String getRawData() {
        return this.rawData;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    @Nullable
    public final Map<String, String> getResponseHeaders() {
        return this.responseHeaders;
    }

    public final void setOkResponse(@Nullable C19687a0 c19687a0) {
        this.okResponse = c19687a0;
    }

    public final void setRawData(@Nullable String str) {
        this.rawData = str;
    }

    public final void setResponseCode(int i11) {
        this.responseCode = i11;
    }

    public final void setResponseHeaders(@Nullable Map<String, String> map) {
        this.responseHeaders = map;
    }
}
