package io.appmetrica.analytics.network.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.network.impl.AbstractC16805e;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class Response {

    /* renamed from: a */
    private final boolean f49061a;

    /* renamed from: b */
    private final int f49062b;

    /* renamed from: c */
    private final byte[] f49063c;

    /* renamed from: d */
    private final byte[] f49064d;

    /* renamed from: e */
    private final Map f49065e;

    /* renamed from: f */
    private final Throwable f49066f;

    public Response(@Nullable Throwable th2) {
        this(false, 0, new byte[0], new byte[0], new HashMap(), th2);
    }

    public int getCode() {
        return this.f49062b;
    }

    @NonNull
    public byte[] getErrorData() {
        return this.f49064d;
    }

    @Nullable
    public Throwable getException() {
        return this.f49066f;
    }

    @NonNull
    public Map<String, List<String>> getHeaders() {
        return this.f49065e;
    }

    @NonNull
    public byte[] getResponseData() {
        return this.f49063c;
    }

    public boolean isCompleted() {
        return this.f49061a;
    }

    public String toString() {
        return "Response{completed=" + this.f49061a + ", code=" + this.f49062b + ", responseDataLength=" + this.f49063c.length + ", errorDataLength=" + this.f49064d.length + ", headers=" + this.f49065e + ", exception=" + this.f49066f + '}';
    }

    public Response(boolean z11, int i11, @NonNull byte[] bArr, @NonNull byte[] bArr2, @Nullable Map<String, List<String>> map, @Nullable Throwable th2) {
        this.f49061a = z11;
        this.f49062b = i11;
        this.f49063c = bArr;
        this.f49064d = bArr2;
        this.f49065e = map == null ? Collections.EMPTY_MAP : AbstractC16805e.m55674a(map);
        this.f49066f = th2;
    }
}
