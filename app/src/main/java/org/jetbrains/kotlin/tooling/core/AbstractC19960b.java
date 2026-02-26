package org.jetbrains.kotlin.tooling.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.kotlin.tooling.core.Extras;

/* renamed from: org.jetbrains.kotlin.tooling.core.b */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19960b {
    /* renamed from: b */
    public static Object m64198b(ExtrasLazyProperty extrasLazyProperty, HasMutableExtras thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        MutableExtras extras = thisRef.getExtras();
        Extras.Key<T> key = extrasLazyProperty.getKey();
        if (extras.contains((Extras.Key<?>) key)) {
            return extras.get(key);
        }
        Object objInvoke = extrasLazyProperty.getFactory().invoke(thisRef);
        extras.set(key, objInvoke);
        return objInvoke;
    }

    /* renamed from: d */
    public static void m64200d(ExtrasLazyProperty extrasLazyProperty, HasMutableExtras thisRef, KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        thisRef.getExtras().set(extrasLazyProperty.getKey(), obj);
    }
}
