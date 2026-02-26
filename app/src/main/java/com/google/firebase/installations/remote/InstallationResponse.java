package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.C12106a;

/* loaded from: classes.dex */
public abstract class InstallationResponse {

    public enum ResponseCode {
        OK,
        BAD_CONFIG
    }

    /* renamed from: com.google.firebase.installations.remote.InstallationResponse$a */
    public static abstract class AbstractC12104a {
        /* renamed from: a */
        public abstract InstallationResponse mo43588a();

        /* renamed from: b */
        public abstract AbstractC12104a mo43589b(TokenResult tokenResult);

        /* renamed from: c */
        public abstract AbstractC12104a mo43590c(String str);

        /* renamed from: d */
        public abstract AbstractC12104a mo43591d(String str);

        /* renamed from: e */
        public abstract AbstractC12104a mo43592e(ResponseCode responseCode);

        /* renamed from: f */
        public abstract AbstractC12104a mo43593f(String str);
    }

    /* renamed from: a */
    public static AbstractC12104a m43582a() {
        return new C12106a.b();
    }

    /* renamed from: b */
    public abstract TokenResult mo43583b();

    /* renamed from: c */
    public abstract String mo43584c();

    /* renamed from: d */
    public abstract String mo43585d();

    /* renamed from: e */
    public abstract ResponseCode mo43586e();

    /* renamed from: f */
    public abstract String mo43587f();
}
