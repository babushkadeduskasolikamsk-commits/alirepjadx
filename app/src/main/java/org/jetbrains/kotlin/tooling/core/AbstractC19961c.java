package org.jetbrains.kotlin.tooling.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: org.jetbrains.kotlin.tooling.core.c */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19961c {
    /* renamed from: b */
    public static Object m64202b(NotNullExtrasReadOnlyProperty notNullExtrasReadOnlyProperty, HasExtras thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj = thisRef.getExtras().get(notNullExtrasReadOnlyProperty.getKey());
        return obj == null ? notNullExtrasReadOnlyProperty.getDefaultValue() : obj;
    }
}
