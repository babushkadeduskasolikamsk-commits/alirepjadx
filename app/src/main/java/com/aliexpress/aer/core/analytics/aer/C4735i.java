package com.aliexpress.aer.core.analytics.aer;

import android.app.Application;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pe.AbstractC20164a;

/* renamed from: com.aliexpress.aer.core.analytics.aer.i */
/* loaded from: classes.dex */
public final class C4735i {

    /* renamed from: a */
    public static final C4735i f17063a = new C4735i();

    /* renamed from: b */
    public static final Map f17064b = new LinkedHashMap();

    /* renamed from: c */
    public static final Map f17065c = new LinkedHashMap();

    /* renamed from: d */
    public static final void m19779d(final Application application, final AbstractC4733g key, final InterfaceC4754a networkRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(networkRepository, "networkRepository");
        f17063a.m19783f(key);
        InterfaceC4743n interfaceC4743n = new InterfaceC4743n() { // from class: com.aliexpress.aer.core.analytics.aer.h
            @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4743n
            /* renamed from: a */
            public final void mo19777a(AbstractC20164a abstractC20164a, boolean z11) {
                C4735i.m19780e(key, application, networkRepository, abstractC20164a, z11);
            }
        };
        C4736j.f17066a.m19785a(key, interfaceC4743n);
        f17065c.put(key, interfaceC4743n);
    }

    /* renamed from: e */
    public static final void m19780e(AbstractC4733g abstractC4733g, Application application, InterfaceC4754a interfaceC4754a, AbstractC20164a event, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        C4735i c4735i = f17063a;
        AerAnalyticsTracker aerAnalyticsTrackerM19782c = c4735i.m19782c(abstractC4733g);
        boolean z12 = aerAnalyticsTrackerM19782c != null;
        if (!abstractC4733g.mo19776b()) {
            if (z12) {
                application.unregisterActivityLifecycleCallbacks(aerAnalyticsTrackerM19782c != null ? aerAnalyticsTrackerM19782c.m19681j() : null);
                f17064b.remove(abstractC4733g);
                return;
            }
            return;
        }
        if (!z12) {
            aerAnalyticsTrackerM19782c = c4735i.m19781b(application, abstractC4733g, interfaceC4754a);
        }
        if (aerAnalyticsTrackerM19782c != null) {
            aerAnalyticsTrackerM19782c.m19685o(event, z11);
        }
    }

    /* renamed from: b */
    public final AerAnalyticsTracker m19781b(Application application, AbstractC4733g abstractC4733g, InterfaceC4754a interfaceC4754a) {
        AerAnalyticsTracker aerAnalyticsTrackerM19771f = C4731e.f17052a.m19771f(application, abstractC4733g, interfaceC4754a);
        if (aerAnalyticsTrackerM19771f == null) {
            return null;
        }
        application.registerActivityLifecycleCallbacks(aerAnalyticsTrackerM19771f.m19681j());
        f17064b.put(abstractC4733g, aerAnalyticsTrackerM19771f);
        return aerAnalyticsTrackerM19771f;
    }

    /* renamed from: c */
    public final AerAnalyticsTracker m19782c(AbstractC4733g abstractC4733g) {
        Object obj = f17064b.get(abstractC4733g);
        if (obj instanceof AerAnalyticsTracker) {
            return (AerAnalyticsTracker) obj;
        }
        return null;
    }

    /* renamed from: f */
    public final void m19783f(AbstractC4733g abstractC4733g) {
        Object objRemove = f17065c.remove(abstractC4733g);
        InterfaceC4743n interfaceC4743n = objRemove instanceof InterfaceC4743n ? (InterfaceC4743n) objRemove : null;
        if (interfaceC4743n != null) {
            C4736j.f17066a.m19786b(abstractC4733g, interfaceC4743n);
        }
    }
}
