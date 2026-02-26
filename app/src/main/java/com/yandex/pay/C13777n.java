package com.yandex.pay;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.n */
/* loaded from: classes4.dex */
public final class C13777n {

    /* renamed from: a */
    public final String f41074a;

    /* renamed from: b */
    public final C13452c f41075b;

    /* renamed from: c */
    public final YPayApiEnvironment f41076c;

    public C13777n(String sessionId, C13452c merchantId, YPayApiEnvironment environment) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.f41074a = sessionId;
        this.f41075b = merchantId;
        this.f41076c = environment;
    }

    /* renamed from: a */
    public final YPayApiEnvironment m48989a() {
        return this.f41076c;
    }

    /* renamed from: b */
    public final C13452c m48990b() {
        return this.f41075b;
    }

    /* renamed from: c */
    public final String m48991c() {
        return this.f41074a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13777n)) {
            return false;
        }
        C13777n c13777n = (C13777n) obj;
        return Intrinsics.areEqual(this.f41074a, c13777n.f41074a) && Intrinsics.areEqual(this.f41075b, c13777n.f41075b) && this.f41076c == c13777n.f41076c;
    }

    public int hashCode() {
        return (((this.f41074a.hashCode() * 31) + this.f41075b.hashCode()) * 31) + this.f41076c.hashCode();
    }

    public String toString() {
        return "SessionConfig(sessionId=" + this.f41074a + ", merchantId=" + this.f41075b + ", environment=" + this.f41076c + ")";
    }
}
