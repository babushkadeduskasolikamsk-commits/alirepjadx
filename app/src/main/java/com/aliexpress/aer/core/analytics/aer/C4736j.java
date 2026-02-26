package com.aliexpress.aer.core.analytics.aer;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pe.AbstractC20164a;

/* renamed from: com.aliexpress.aer.core.analytics.aer.j */
/* loaded from: classes.dex */
public final class C4736j {

    /* renamed from: a */
    public static final C4736j f17066a = new C4736j();

    /* renamed from: b */
    public static final Map f17067b = new LinkedHashMap();

    /* renamed from: d */
    public static /* synthetic */ void m19784d(C4736j c4736j, AbstractC4733g abstractC4733g, AbstractC20164a abstractC20164a, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        c4736j.m19787c(abstractC4733g, abstractC20164a, z11);
    }

    /* renamed from: a */
    public final void m19785a(AbstractC4733g key, InterfaceC4743n listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            try {
                Map map = f17067b;
                Object linkedHashSet = map.get(key);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    map.put(key, linkedHashSet);
                }
                ((Collection) linkedHashSet).add(listener);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m19786b(AbstractC4733g key, InterfaceC4743n listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            Set set = (Set) f17067b.get(key);
            if (set != null) {
                set.remove(listener);
            }
        }
    }

    /* renamed from: c */
    public final void m19787c(AbstractC4733g key, AbstractC20164a event, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            try {
                Set<InterfaceC4743n> set = (Set) f17067b.get(key);
                if (set != null) {
                    for (InterfaceC4743n interfaceC4743n : set) {
                        Intrinsics.checkNotNull(interfaceC4743n, "null cannot be cast to non-null type com.aliexpress.aer.core.analytics.aer.TrackerEventListener<E of com.aliexpress.aer.core.analytics.aer.AerEventHandler.triggerEventListeners>");
                        interfaceC4743n.mo19777a(event, z11);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
