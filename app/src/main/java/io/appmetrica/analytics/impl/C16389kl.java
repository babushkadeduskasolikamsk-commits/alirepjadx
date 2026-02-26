package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.kl */
/* loaded from: classes6.dex */
public final class C16389kl extends C15883Q5 {

    /* renamed from: d */
    public List f48062d;

    /* renamed from: e */
    public List f48063e;

    /* renamed from: f */
    public String f48064f;

    /* renamed from: g */
    public String f48065g;

    /* renamed from: h */
    public Map f48066h;

    /* renamed from: i */
    public C15904R3 f48067i;

    /* renamed from: j */
    public List f48068j;

    /* renamed from: k */
    public boolean f48069k;

    /* renamed from: l */
    public boolean f48070l;

    /* renamed from: m */
    public String f48071m;

    /* renamed from: n */
    public long f48072n;

    /* renamed from: o */
    public final C15749Kf f48073o;

    /* renamed from: p */
    public final C15617F7 f48074p;

    public C16389kl() {
        this(C16278ga.m54855h().m54873r(), new C15617F7());
    }

    /* renamed from: a */
    public final long m55050a(long j11) {
        if (this.f48072n == 0) {
            this.f48072n = j11;
        }
        return this.f48072n;
    }

    @NonNull
    /* renamed from: c */
    public final C15904R3 m55054c() {
        return this.f48067i;
    }

    @Nullable
    /* renamed from: d */
    public final Map<String, String> m55055d() {
        return this.f48066h;
    }

    /* renamed from: e */
    public final String m55056e() {
        return this.f48071m;
    }

    @Nullable
    /* renamed from: f */
    public final String m55057f() {
        return this.f48064f;
    }

    /* renamed from: g */
    public final long m55058g() {
        return this.f48072n;
    }

    @Nullable
    /* renamed from: h */
    public final String m55059h() {
        return this.f48065g;
    }

    @Nullable
    /* renamed from: i */
    public final List<String> m55060i() {
        return this.f48068j;
    }

    @NonNull
    /* renamed from: j */
    public final C15749Kf m55061j() {
        return this.f48073o;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.lang.String> m55062k() {
        /*
            r9 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List r1 = r9.f48062d
            boolean r1 = io.appmetrica.analytics.impl.AbstractC16391kn.m55074a(r1)
            if (r1 != 0) goto L12
            java.util.List r1 = r9.f48062d
            r0.addAll(r1)
        L12:
            java.util.List r1 = r9.f48063e
            boolean r1 = io.appmetrica.analytics.impl.AbstractC16391kn.m55074a(r1)
            if (r1 != 0) goto L1f
            java.util.List r1 = r9.f48063e
            r0.addAll(r1)
        L1f:
            io.appmetrica.analytics.impl.F7 r1 = r9.f48074p
            io.appmetrica.analytics.impl.dm r1 = r1.f46101a
            java.lang.Object r1 = r1.m54540a()
            java.lang.String[] r1 = (java.lang.String[]) r1
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L55
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r1.length
            r6 = 0
        L34:
            if (r6 >= r5) goto L4a
            r7 = r1[r6]
            if (r7 == 0) goto L41
            boolean r8 = kotlin.text.StringsKt.isBlank(r7)
            if (r8 != 0) goto L41
            goto L42
        L41:
            r7 = r3
        L42:
            if (r7 == 0) goto L47
            r4.add(r7)
        L47:
            int r6 = r6 + 1
            goto L34
        L4a:
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L51
            goto L52
        L51:
            r4 = r3
        L52:
            if (r4 == 0) goto L55
            goto L73
        L55:
            java.lang.String[] r1 = io.appmetrica.analytics.BuildConfig.DEFAULT_HOSTS
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r1.length
        L5d:
            if (r2 >= r5) goto L73
            r6 = r1[r2]
            if (r6 == 0) goto L6a
            boolean r7 = kotlin.text.StringsKt.isBlank(r6)
            if (r7 != 0) goto L6a
            goto L6b
        L6a:
            r6 = r3
        L6b:
            if (r6 == 0) goto L70
            r4.add(r6)
        L70:
            int r2 = r2 + 1
            goto L5d
        L73:
            r0.addAll(r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16389kl.m55062k():java.util.List");
    }

    /* renamed from: l */
    public final List<String> m55063l() {
        return this.f48063e;
    }

    /* renamed from: m */
    public final List<String> m55064m() {
        return this.f48062d;
    }

    @Nullable
    /* renamed from: n */
    public final boolean m55065n() {
        return this.f48069k;
    }

    /* renamed from: o */
    public final boolean m55066o() {
        return this.f48070l;
    }

    @Override // io.appmetrica.analytics.impl.C15883Q5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return "StartupRequestConfig{mStartupHostsFromStartup=" + this.f48062d + ", mStartupHostsFromClient=" + this.f48063e + ", mDistributionReferrer='" + this.f48064f + "', mInstallReferrerSource='" + this.f48065g + "', mClidsFromClient=" + this.f48066h + ", mNewCustomHosts=" + this.f48068j + ", mHasNewCustomHosts=" + this.f48069k + ", mSuccessfulStartup=" + this.f48070l + ", mCountryInit='" + this.f48071m + "', mFirstStartupTime=" + this.f48072n + "} " + super.toString();
    }

    public C16389kl(C15749Kf c15749Kf, C15617F7 c15617f7) {
        this.f48067i = new C15904R3(null, EnumC15861P7.f46652c);
        this.f48072n = 0L;
        this.f48073o = c15749Kf;
        this.f48074p = c15617f7;
    }

    /* renamed from: a */
    public final void m55052a(@Nullable List<String> list) {
        this.f48068j = list;
    }

    /* renamed from: a */
    public final void m55053a(boolean z11) {
        this.f48069k = z11;
    }

    /* renamed from: a */
    public final void m55051a(String str) {
        this.f48071m = str;
    }
}
