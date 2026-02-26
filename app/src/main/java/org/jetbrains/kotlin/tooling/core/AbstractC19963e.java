package org.jetbrains.kotlin.tooling.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import p315j$.util.Optional;

/* renamed from: org.jetbrains.kotlin.tooling.core.e */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19963e {
    /* renamed from: b */
    public static Object m64208b(NullableExtrasLazyProperty nullableExtrasLazyProperty, HasMutableExtras thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        MutableExtras extras = thisRef.getExtras();
        Object key = nullableExtrasLazyProperty.getKey();
        Object objOfNullable = extras.get(key);
        if (objOfNullable == null) {
            objOfNullable = Optional.ofNullable(nullableExtrasLazyProperty.getFactory().invoke(thisRef));
            Intrinsics.checkNotNullExpressionValue(objOfNullable, "ofNullable(thisRef.factory())");
            extras.set(key, objOfNullable);
        }
        Optional optional = (Optional) objOfNullable;
        if (optional.isPresent()) {
            return optional.get();
        }
        return null;
    }
}
