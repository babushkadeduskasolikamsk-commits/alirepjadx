package io.appmetrica.analytics.network.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.network.impl.AbstractC16805e;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class Request {

    /* renamed from: a */
    private final String f49053a;

    /* renamed from: b */
    private final String f49054b;

    /* renamed from: c */
    private final byte[] f49055c;

    /* renamed from: d */
    private final Map f49056d;

    public static class Builder {

        /* renamed from: a */
        private final String f49057a;

        /* renamed from: b */
        private String f49058b;

        /* renamed from: c */
        private byte[] f49059c = new byte[0];

        /* renamed from: d */
        private final HashMap f49060d = new HashMap();

        public Builder(@NonNull String str) {
            this.f49057a = str;
        }

        @NonNull
        public Builder addHeader(@NonNull String str, @Nullable String str2) {
            this.f49060d.put(str, str2);
            return this;
        }

        public Request build() {
            return new Request(this.f49057a, this.f49058b, this.f49059c, this.f49060d, 0);
        }

        @NonNull
        public Builder post(@NonNull byte[] bArr) {
            this.f49059c = bArr;
            return withMethod("POST");
        }

        @NonNull
        public Builder withMethod(@NonNull String str) {
            this.f49058b = str;
            return this;
        }
    }

    public /* synthetic */ Request(String str, String str2, byte[] bArr, HashMap map, int i11) {
        this(str, str2, bArr, map);
    }

    @NonNull
    public byte[] getBody() {
        return this.f49055c;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        return this.f49056d;
    }

    @NonNull
    public String getMethod() {
        return this.f49054b;
    }

    @NonNull
    public String getUrl() {
        return this.f49053a;
    }

    public String toString() {
        return "Request{url=" + this.f49053a + ", method='" + this.f49054b + "', bodyLength=" + this.f49055c.length + ", headers=" + this.f49056d + '}';
    }

    private Request(String str, String str2, byte[] bArr, HashMap map) {
        this.f49053a = str;
        this.f49054b = TextUtils.isEmpty(str2) ? "GET" : str2;
        this.f49055c = bArr;
        this.f49056d = AbstractC16805e.m55674a(map);
    }
}
