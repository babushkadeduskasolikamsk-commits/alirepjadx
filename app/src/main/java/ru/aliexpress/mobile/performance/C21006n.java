package ru.aliexpress.mobile.performance;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mobile.performance.PageMeasurerImpl;

/* renamed from: ru.aliexpress.mobile.performance.n */
/* loaded from: classes6.dex */
public final class C21006n implements InterfaceC21004l {

    /* renamed from: a */
    public final PageMeasurerImpl f62330a;

    /* renamed from: b */
    public final String f62331b;

    /* renamed from: c */
    public long f62332c;

    public C21006n(PageMeasurerImpl pageMeasurerImpl, String name) {
        Intrinsics.checkNotNullParameter(pageMeasurerImpl, "pageMeasurerImpl");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f62330a = pageMeasurerImpl;
        this.f62331b = name;
        this.f62332c = -1L;
    }

    /* renamed from: d */
    public static final void m67318d(long j11, C21006n c21006n, long j12) {
        c21006n.f62330a.m67245t(c21006n.f62331b, j12 - j11);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21004l
    /* renamed from: a */
    public void mo67315a() {
        final long j11 = this.f62332c;
        this.f62332c = -1L;
        if (j11 != -1) {
            this.f62330a.m67242q(new PageMeasurerImpl.InterfaceC20977d() { // from class: ru.aliexpress.mobile.performance.m
                @Override // ru.aliexpress.mobile.performance.PageMeasurerImpl.InterfaceC20977d
                /* renamed from: a */
                public final void mo67257a(long j12) {
                    C21006n.m67318d(j11, this, j12);
                }
            });
        }
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21004l
    /* renamed from: b */
    public void mo67316b() {
        this.f62332c = SystemClock.elapsedRealtime();
    }
}
