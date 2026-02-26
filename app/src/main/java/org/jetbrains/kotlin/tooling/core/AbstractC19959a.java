package org.jetbrains.kotlin.tooling.core;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: org.jetbrains.kotlin.tooling.core.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19959a {
    /* renamed from: b */
    public static Object m64194b(ExtrasFactoryProperty extrasFactoryProperty, HasMutableExtras thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        MutableExtras extras = thisRef.getExtras();
        Object key = extrasFactoryProperty.getKey();
        Function0 factory = extrasFactoryProperty.getFactory();
        Object obj = extras.get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = factory.invoke();
        extras.set(key, objInvoke);
        return objInvoke;
    }

    /* renamed from: d */
    public static void m64196d(ExtrasFactoryProperty extrasFactoryProperty, HasMutableExtras thisRef, KProperty property, Object value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        thisRef.getExtras().set(extrasFactoryProperty.getKey(), value);
    }
}
