package ru.aliexpress.mobile.performance;

import android.app.Activity;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mobile.performance.state.AppInstallState;
import ru.aliexpress.mobile.performance.state.DurationAppIdle;
import ru.aliexpress.mobile.performance.state.SourceStartApp;
import we0.C22739a;

/* renamed from: ru.aliexpress.mobile.performance.b */
/* loaded from: classes3.dex */
public abstract class AbstractC20984b {

    /* renamed from: a */
    public static InterfaceC21017v f62305a;

    /* renamed from: a */
    public static final void m67286a(Activity firstStartedActivity, long j11, boolean z11, boolean z12) {
        String str;
        Intrinsics.checkNotNullParameter(firstStartedActivity, "firstStartedActivity");
        if (f62305a != null) {
            return;
        }
        if (z11) {
            str = "_cold";
        } else {
            if (z11) {
                throw new NoWhenBranchMatchedException();
            }
            str = "_warm";
        }
        InterfaceC20987c0 interfaceC20987c0M67327a = AbstractC21011s.m67327a();
        Intrinsics.checkNotNull(interfaceC20987c0M67327a, "null cannot be cast to non-null type ru.aliexpress.mobile.performance.PerformanceMetricsImpl");
        PageMeasurerImpl pageMeasurerImpl = new PageMeasurerImpl((C20995g0) interfaceC20987c0M67327a, "app_start" + str, j11);
        pageMeasurerImpl.mo67230b(m67288c(firstStartedActivity, z11, z12));
        pageMeasurerImpl.m67239m(firstStartedActivity);
        f62305a = pageMeasurerImpl;
    }

    /* renamed from: b */
    public static final InterfaceC21017v m67287b() {
        return f62305a;
    }

    /* renamed from: c */
    public static final List m67288c(Activity activity, boolean z11, boolean z12) {
        if (!z11) {
            return CollectionsKt.emptyList();
        }
        SourceStartApp sourceStartAppM67289d = m67289d(activity, z12);
        C22739a c22739a = new C22739a(activity);
        DurationAppIdle durationAppIdleM72358b = c22739a.m72358b();
        AppInstallState appInstallStateM72357a = c22739a.m72357a();
        String strName = sourceStartAppM67289d.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listMutableListOf = CollectionsKt.mutableListOf(new C21009q("source", lowerCase));
        if (durationAppIdleM72358b != null) {
            listMutableListOf.add(new C21009q("idle_duration", String.valueOf(durationAppIdleM72358b.getMinDays())));
        }
        if (appInstallStateM72357a != null) {
            String lowerCase2 = appInstallStateM72357a.name().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            listMutableListOf.add(new C21009q("install_or_update", lowerCase2));
        }
        c22739a.m72359c();
        c22739a.m72360d();
        return listMutableListOf;
    }

    /* renamed from: d */
    public static final SourceStartApp m67289d(Activity activity, boolean z11) {
        return z11 ? SourceStartApp.RESTORE : SourceStartApp.INSTANCE.m67330a(activity.getIntent());
    }
}
