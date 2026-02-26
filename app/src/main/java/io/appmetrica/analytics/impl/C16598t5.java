package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.t5 */
/* loaded from: classes6.dex */
public final class C16598t5 {

    /* renamed from: a */
    public final C16408lf f48610a;

    public C16598t5(String str) {
        this.f48610a = AbstractC15793Mb.m54012a(str);
    }

    /* renamed from: a */
    public final int m55423a(int i11) {
        if (i11 < 100) {
            this.f48610a.m54081a(5, "Value passed as maxReportsInDatabaseCount is invalid. Should be greater than or equal to 100, but was: " + i11 + ". Default value (100) will be used", new Object[0]);
            return 100;
        }
        if (i11 <= 10000) {
            return i11;
        }
        this.f48610a.m54081a(5, "Value passed as maxReportsInDatabaseCount is invalid. Should be less than or equal to 10000, but was: " + i11 + ". Default value (10000) will be used", new Object[0]);
        return 10000;
    }
}
