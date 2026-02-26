package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Collection;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Mg */
/* loaded from: classes6.dex */
public final class C15798Mg extends C15883Q5 {

    /* renamed from: d */
    public boolean f46521d;

    /* renamed from: e */
    public Location f46522e;

    /* renamed from: f */
    public boolean f46523f;

    /* renamed from: g */
    public int f46524g;

    /* renamed from: h */
    public int f46525h;

    /* renamed from: i */
    public boolean f46526i;

    /* renamed from: j */
    public int f46527j;

    /* renamed from: k */
    public Boolean f46528k;

    /* renamed from: l */
    public InterfaceC15726Jg f46529l;

    /* renamed from: m */
    public final InterfaceC15774Lg f46530m;

    /* renamed from: n */
    public String f46531n;

    /* renamed from: o */
    public boolean f46532o;

    /* renamed from: p */
    public boolean f46533p;

    /* renamed from: q */
    public String f46534q;

    /* renamed from: r */
    public List f46535r;

    /* renamed from: s */
    public int f46536s;

    /* renamed from: t */
    public long f46537t;

    /* renamed from: u */
    public long f46538u;

    /* renamed from: v */
    public boolean f46539v;

    /* renamed from: w */
    public long f46540w;

    /* renamed from: x */
    public List f46541x;

    public C15798Mg(C16348j5 c16348j5) {
        this.f46530m = c16348j5;
    }

    /* renamed from: a */
    public final void m54022a(Location location) {
        this.f46522e = location;
    }

    /* renamed from: b */
    public final void m54028b(List<String> list) {
        this.f46535r = list;
    }

    /* renamed from: c */
    public final String m54030c() {
        return this.f46531n;
    }

    /* renamed from: d */
    public final void m54036d(boolean z11) {
        this.f46521d = z11;
    }

    /* renamed from: e */
    public final void m54038e(boolean z11) {
        this.f46526i = z11;
    }

    /* renamed from: f */
    public final void m54039f(boolean z11) {
        this.f46532o = z11;
    }

    @NonNull
    /* renamed from: g */
    public final String m54041g() {
        return (String) WrapUtils.getOrDefault(this.f46534q, "");
    }

    /* renamed from: h */
    public final boolean m54042h() {
        return this.f46529l.mo53898a(this.f46528k);
    }

    /* renamed from: i */
    public final int m54043i() {
        return this.f46525h;
    }

    /* renamed from: j */
    public final Location m54044j() {
        return this.f46522e;
    }

    /* renamed from: k */
    public final long m54045k() {
        return this.f46540w;
    }

    /* renamed from: l */
    public final int m54046l() {
        return this.f46527j;
    }

    /* renamed from: m */
    public final long m54047m() {
        return this.f46537t;
    }

    /* renamed from: n */
    public final long m54048n() {
        return this.f46538u;
    }

    /* renamed from: o */
    public final List<String> m54049o() {
        return this.f46535r;
    }

    /* renamed from: p */
    public final int m54050p() {
        return this.f46524g;
    }

    /* renamed from: q */
    public final boolean m54051q() {
        return this.f46533p;
    }

    /* renamed from: r */
    public final boolean m54052r() {
        return this.f46523f;
    }

    /* renamed from: s */
    public final boolean m54053s() {
        return this.f46521d;
    }

    /* renamed from: t */
    public final boolean m54054t() {
        return this.f46532o;
    }

    @Override // io.appmetrica.analytics.impl.C15883Q5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return "ReportRequestConfig{mLocationTracking=" + this.f46521d + ", mManualLocation=" + this.f46522e + ", mFirstActivationAsUpdate=" + this.f46523f + ", mSessionTimeout=" + this.f46524g + ", mDispatchPeriod=" + this.f46525h + ", mLogEnabled=" + this.f46526i + ", mMaxReportsCount=" + this.f46527j + ", dataSendingEnabledFromArguments=" + this.f46528k + ", dataSendingStrategy=" + this.f46529l + ", mPreloadInfoSendingStrategy=" + this.f46530m + ", mApiKey='" + this.f46531n + "', mPermissionsCollectingEnabled=" + this.f46532o + ", mFeaturesCollectingEnabled=" + this.f46533p + ", mClidsFromStartupResponse='" + this.f46534q + "', mReportHosts=" + this.f46535r + ", mAttributionId=" + this.f46536s + ", mPermissionsCollectingIntervalSeconds=" + this.f46537t + ", mPermissionsForceSendIntervalSeconds=" + this.f46538u + ", mClidsFromClientMatchClidsFromStartupRequest=" + this.f46539v + ", mMaxReportsInDbCount=" + this.f46540w + ", mCertificates=" + this.f46541x + "} " + super.toString();
    }

    /* renamed from: u */
    public final boolean m54055u() {
        return isIdentifiersValid() && !AbstractC16391kn.m55074a((Collection) this.f46535r) && this.f46539v;
    }

    /* renamed from: v */
    public final boolean m54056v() {
        return ((C16348j5) this.f46530m).m54988B();
    }

    /* renamed from: a */
    public final void m54020a(int i11) {
        this.f46536s = i11;
    }

    /* renamed from: b */
    public final void m54027b(long j11) {
        this.f46537t = j11;
    }

    /* renamed from: c */
    public final void m54032c(long j11) {
        this.f46538u = j11;
    }

    /* renamed from: d */
    public final void m54035d(int i11) {
        this.f46524g = i11;
    }

    @Nullable
    /* renamed from: e */
    public final List<String> m54037e() {
        return this.f46541x;
    }

    /* renamed from: f */
    public final boolean m54040f() {
        return this.f46539v;
    }

    /* renamed from: a */
    public final void m54021a(long j11) {
        this.f46540w = j11;
    }

    /* renamed from: b */
    public final void m54029b(boolean z11) {
        this.f46533p = z11;
    }

    /* renamed from: c */
    public final void m54033c(boolean z11) {
        this.f46523f = z11;
    }

    /* renamed from: d */
    public final int m54034d() {
        return this.f46536s;
    }

    /* renamed from: a */
    public final void m54024a(@NonNull List<String> list) {
        this.f46541x = list;
    }

    /* renamed from: b */
    public final void m54026b(int i11) {
        this.f46525h = i11;
    }

    /* renamed from: c */
    public final void m54031c(int i11) {
        this.f46527j = i11;
    }

    /* renamed from: a */
    public final void m54023a(@Nullable Boolean bool, @NonNull InterfaceC15726Jg interfaceC15726Jg) {
        this.f46528k = bool;
        this.f46529l = interfaceC15726Jg;
    }

    /* renamed from: a */
    public final void m54025a(boolean z11) {
        this.f46539v = z11;
    }
}
