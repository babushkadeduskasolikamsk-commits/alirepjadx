package ru.aliexpress.aer.performance.webview;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld0.AbstractC18915a;
import ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;

/* renamed from: ru.aliexpress.aer.performance.webview.a */
/* loaded from: classes6.dex */
public final class C20879a implements PerformanceAnalyticsWebPage {

    /* renamed from: a */
    public final String f61860a;

    /* renamed from: b */
    public final long f61861b;

    /* renamed from: c */
    public final Map f61862c;

    /* renamed from: d */
    public boolean f61863d;

    public C20879a(String performancePageName) {
        Intrinsics.checkNotNullParameter(performancePageName, "performancePageName");
        this.f61860a = performancePageName;
        this.f61861b = SystemClock.elapsedRealtime();
        this.f61862c = new LinkedHashMap();
    }

    @Override // ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage
    /* renamed from: a */
    public void mo66819a(String url, boolean z11) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM60816b = AbstractC18915a.m60816b(url, 0, 1, null);
        Long l11 = (Long) this.f61862c.remove(m66823e(strM60816b));
        if (l11 != null) {
            long jLongValue = l11.longValue();
            AbstractC21011s.m67327a().mo67293b("time_to_full_cp", this.f61860a, CollectionsKt.listOf((Object[]) new C21009q[]{new C21009q("start_type", m66825g(z11)), new C21009q("url", strM60816b)}), SystemClock.elapsedRealtime() - jLongValue);
        }
    }

    @Override // ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage
    /* renamed from: b */
    public void mo66820b(String url, PerformanceAnalyticsWebPage.ErrorType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        String strM60816b = AbstractC18915a.m60816b(url, 0, 1, null);
        InterfaceC20987c0 interfaceC20987c0M67327a = AbstractC21011s.m67327a();
        C21009q c21009q = new C21009q("url", strM60816b);
        String lowerCase = type.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        InterfaceC20987c0.a.m67295a(interfaceC20987c0M67327a, "page_error", this.f61860a, CollectionsKt.listOf((Object[]) new C21009q[]{c21009q, new C21009q("error_type", lowerCase)}), 0, 8, null);
    }

    @Override // ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage
    /* renamed from: c */
    public void mo66821c(String url, boolean z11) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM60816b = AbstractC18915a.m60816b(url, 0, 1, null);
        String strM66825g = m66825g(z11);
        if (((Long) this.f61862c.remove(m66824f(strM60816b))) != null) {
            AbstractC21011s.m67327a().mo67293b("time_to_lcp", this.f61860a, CollectionsKt.listOf((Object[]) new C21009q[]{new C21009q("start_type", strM66825g), new C21009q("url", strM60816b)}), SystemClock.elapsedRealtime() - r6.longValue());
        }
    }

    /* renamed from: d */
    public void m66822d(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM60816b = AbstractC18915a.m60816b(url, 0, 1, null);
        this.f61862c.put(m66823e(strM60816b), Long.valueOf(SystemClock.elapsedRealtime()));
        this.f61862c.put(m66824f(strM60816b), Long.valueOf(SystemClock.elapsedRealtime()));
    }

    /* renamed from: e */
    public final String m66823e(String str) {
        return "FUCP:" + str;
    }

    /* renamed from: f */
    public final String m66824f(String str) {
        return "LCP:" + str;
    }

    /* renamed from: g */
    public final String m66825g(boolean z11) {
        return z11 ? "cold" : "warm";
    }

    /* renamed from: h */
    public final void m66826h(String str, String str2) {
        if (this.f61863d) {
            return;
        }
        this.f61863d = true;
        AbstractC21011s.m67327a().mo67293b("time_to_request", this.f61860a, CollectionsKt.listOf((Object[]) new C21009q[]{new C21009q("start_type", str2), new C21009q("url", str)}), SystemClock.elapsedRealtime() - this.f61861b);
    }

    /* renamed from: i */
    public void m66827i(String url, boolean z11) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM60816b = AbstractC18915a.m60816b(url, 0, 1, null);
        String strM66825g = m66825g(z11);
        InterfaceC20987c0.a.m67295a(AbstractC21011s.m67327a(), "request", this.f61860a, CollectionsKt.listOf((Object[]) new C21009q[]{new C21009q("start_type", strM66825g), new C21009q("url", strM60816b)}), 0, 8, null);
        m66826h(strM60816b, strM66825g);
    }
}
