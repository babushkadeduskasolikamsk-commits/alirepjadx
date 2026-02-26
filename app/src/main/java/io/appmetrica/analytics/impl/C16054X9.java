package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.X9 */
/* loaded from: classes6.dex */
public final class C16054X9 {

    /* renamed from: d */
    public static final C16054X9 f47078d = new C16054X9();

    /* renamed from: a */
    public final C16033Wc f47079a = new C16033Wc();

    /* renamed from: b */
    public final ServiceComponentsInitializer f47080b = AbstractC16612tj.m55446a();

    /* renamed from: c */
    public boolean f47081c = false;

    /* renamed from: a */
    public final void m54425a(Context context) {
        Set<String> set;
        C16278ga.m54854a(context);
        this.f47080b.onCreate(context);
        C16033Wc c16033Wc = this.f47079a;
        c16033Wc.getClass();
        C16755zc c16755zc = C16278ga.f47728C.f47749s;
        synchronized (c16755zc) {
            try {
                LinkedHashSet linkedHashSet = c16755zc.f48925a;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC16730yc) it.next()).mo55266a());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                set = CollectionsKt.toSet(arrayList2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (String str : set) {
            c16033Wc.f47021a.getClass();
            ModuleServiceEntryPoint<Object> moduleServiceEntryPoint = (ModuleServiceEntryPoint) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(str, ModuleServiceEntryPoint.class);
            if (moduleServiceEntryPoint != null) {
                C16278ga.f47728C.m54868m().m54093a(moduleServiceEntryPoint);
            }
        }
        new C15554Cj(C16278ga.m54855h().m54881z().m53696b()).m55429a(context);
        C16278ga.f47728C.m54869n().m54496a();
    }

    /* renamed from: b */
    public final void m54426b(Context context) {
        if (this.f47081c) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f47081c) {
                    m54425a(context);
                    this.f47081c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
