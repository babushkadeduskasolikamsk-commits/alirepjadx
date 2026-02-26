package com.aliexpress.aer.debug.mixerAbTests;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* renamed from: com.aliexpress.aer.debug.mixerAbTests.f0 */
/* loaded from: classes4.dex */
public final class C5336f0 {

    /* renamed from: a */
    public static final C5336f0 f18426a = new C5336f0();

    /* renamed from: b */
    public static final Lazy f18427b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.debug.mixerAbTests.e0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5336f0.m21721c();
        }
    });

    /* renamed from: c */
    public static final MixerAbTestsRepositoryImpl m21721c() {
        return new MixerAbTestsRepositoryImpl(null, 1, null);
    }

    /* renamed from: b */
    public final InterfaceC5323a0 m21722b() {
        return (InterfaceC5323a0) f18427b.getValue();
    }

    /* renamed from: d */
    public final InterfaceC5323a0 m21723d() {
        return m21722b();
    }
}
