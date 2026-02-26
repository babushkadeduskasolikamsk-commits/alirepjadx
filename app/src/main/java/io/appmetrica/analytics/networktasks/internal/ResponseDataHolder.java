package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class ResponseDataHolder {

    /* renamed from: a */
    private int f49121a;

    /* renamed from: b */
    private byte[] f49122b;

    /* renamed from: c */
    private Map f49123c;

    /* renamed from: d */
    private final ResponseValidityChecker f49124d;

    public ResponseDataHolder(@NonNull ResponseValidityChecker responseValidityChecker) {
        this.f49124d = responseValidityChecker;
    }

    public int getResponseCode() {
        return this.f49121a;
    }

    @Nullable
    public byte[] getResponseData() {
        return this.f49122b;
    }

    @Nullable
    public Map<String, List<String>> getResponseHeaders() {
        return this.f49123c;
    }

    public boolean isValidResponse() {
        return this.f49124d.isResponseValid(this.f49121a);
    }

    public void setResponseCode(int i11) {
        this.f49121a = i11;
    }

    public void setResponseData(@Nullable byte[] bArr) {
        this.f49122b = bArr;
    }

    public void setResponseHeaders(@Nullable Map<String, List<String>> map) {
        this.f49123c = map;
    }
}
