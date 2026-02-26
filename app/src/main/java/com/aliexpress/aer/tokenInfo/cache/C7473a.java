package com.aliexpress.aer.tokenInfo.cache;

import com.aliexpress.aer.core.security.InterfaceC5281k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.tokenInfo.cache.a */
/* loaded from: classes.dex */
public final class C7473a {

    /* renamed from: a */
    public final InterfaceC5281k f23225a;

    public C7473a(InterfaceC5281k cacheWithSecurityRepository) {
        Intrinsics.checkNotNullParameter(cacheWithSecurityRepository, "cacheWithSecurityRepository");
        this.f23225a = cacheWithSecurityRepository;
    }

    /* renamed from: a */
    public final Object m28388a(Continuation continuation) {
        Object objMo21444b = this.f23225a.mo21444b(continuation);
        return objMo21444b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo21444b : Unit.INSTANCE;
    }
}
