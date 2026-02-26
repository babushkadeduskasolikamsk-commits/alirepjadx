package org.jetbrains.kotlin.tooling.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: org.jetbrains.kotlin.tooling.core.d */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19962d {
    /* renamed from: b */
    public static Object m64204b(NotNullExtrasReadWriteProperty notNullExtrasReadWriteProperty, HasMutableExtras thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj = thisRef.getExtras().get(notNullExtrasReadWriteProperty.getKey());
        return obj == null ? notNullExtrasReadWriteProperty.getDefaultValue() : obj;
    }

    /* renamed from: d */
    public static void m64206d(NotNullExtrasReadWriteProperty notNullExtrasReadWriteProperty, HasMutableExtras thisRef, KProperty property, Object value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        thisRef.getExtras().set(notNullExtrasReadWriteProperty.getKey(), value);
    }
}
