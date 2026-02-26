package com.aliexpress.aer.core.network.shared.headers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* renamed from: com.aliexpress.aer.core.network.shared.headers.c */
/* loaded from: classes4.dex */
public final class C5197c {

    /* renamed from: a */
    public static final C5197c f18042a = new C5197c();

    /* renamed from: b */
    public static final Lazy f18043b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.headers.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5197c.m21172c();
        }
    });

    /* renamed from: c */
    public static final NetworkHeadersRepositoryImpl m21172c() {
        return new NetworkHeadersRepositoryImpl(null, 1, null);
    }

    /* renamed from: b */
    public final InterfaceC5195a m21173b() {
        return (InterfaceC5195a) f18043b.getValue();
    }

    /* renamed from: d */
    public final InterfaceC5195a m21174d() {
        return m21173b();
    }
}
