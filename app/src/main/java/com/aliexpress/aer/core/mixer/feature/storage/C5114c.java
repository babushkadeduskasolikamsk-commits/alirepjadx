package com.aliexpress.aer.core.mixer.feature.storage;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.feature.storage.c */
/* loaded from: classes4.dex */
public final class C5114c {

    /* renamed from: a */
    public static final C5114c f17872a = new C5114c();

    /* renamed from: b */
    public static final Lazy f17873b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.feature.storage.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5114c.m20946b();
        }
    });

    /* renamed from: b */
    public static final C5118g m20946b() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return new C5118g(new SharedPreferencesFeatureValuesStorage(contextM30717b));
    }

    /* renamed from: c */
    public final InterfaceC5115d m20947c() {
        return (InterfaceC5115d) f17873b.getValue();
    }

    /* renamed from: d */
    public final InterfaceC5115d m20948d() {
        return m20947c();
    }
}
