package com.p130vk.api.sdk.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: com.vk.api.sdk.utils.d */
/* loaded from: classes5.dex */
public interface InterfaceC13367d {

    /* renamed from: com.vk.api.sdk.utils.d$a */
    public static final class a {
        /* renamed from: a */
        public static Object m47789a(InterfaceC13367d interfaceC13367d, Object obj, KProperty property) {
            Intrinsics.checkNotNullParameter(interfaceC13367d, "this");
            Intrinsics.checkNotNullParameter(property, "property");
            return interfaceC13367d.get();
        }
    }

    Object get();

    Object getValue(Object obj, KProperty kProperty);
}
