package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.C12107b;

/* loaded from: classes.dex */
public abstract class TokenResult {

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    /* renamed from: com.google.firebase.installations.remote.TokenResult$a */
    public static abstract class AbstractC12105a {
        /* renamed from: a */
        public abstract TokenResult mo43598a();

        /* renamed from: b */
        public abstract AbstractC12105a mo43599b(ResponseCode responseCode);

        /* renamed from: c */
        public abstract AbstractC12105a mo43600c(String str);

        /* renamed from: d */
        public abstract AbstractC12105a mo43601d(long j11);
    }

    /* renamed from: a */
    public static AbstractC12105a m43594a() {
        return new C12107b.b().mo43601d(0L);
    }

    /* renamed from: b */
    public abstract ResponseCode mo43595b();

    /* renamed from: c */
    public abstract String mo43596c();

    /* renamed from: d */
    public abstract long mo43597d();
}
