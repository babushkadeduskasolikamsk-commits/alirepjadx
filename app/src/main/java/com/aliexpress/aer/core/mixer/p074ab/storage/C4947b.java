package com.aliexpress.aer.core.mixer.p074ab.storage;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.ab.storage.b */
/* loaded from: classes.dex */
public final class C4947b {

    /* renamed from: a */
    public static final C4947b f17514a = new C4947b();

    /* renamed from: b */
    public static final Lazy f17515b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.ab.storage.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4947b.m20486b();
        }
    });

    /* renamed from: b */
    public static final C4953h m20486b() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return new C4953h(new SharedPreferencesABValuesStorage(contextM30717b));
    }

    /* renamed from: c */
    public final InterfaceC4948c m20487c() {
        return (InterfaceC4948c) f17515b.getValue();
    }

    /* renamed from: d */
    public final InterfaceC4948c m20488d() {
        return m20487c();
    }
}
