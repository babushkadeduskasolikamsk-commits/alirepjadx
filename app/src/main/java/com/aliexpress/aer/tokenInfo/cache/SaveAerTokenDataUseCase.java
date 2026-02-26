package com.aliexpress.aer.tokenInfo.cache;

import com.aliexpress.aer.core.security.InterfaceC5281k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SaveAerTokenDataUseCase {

    /* renamed from: a */
    public final InterfaceC5281k f23224a;

    public SaveAerTokenDataUseCase(InterfaceC5281k cacheWithSecurityRepository) {
        Intrinsics.checkNotNullParameter(cacheWithSecurityRepository, "cacheWithSecurityRepository");
        this.f23224a = cacheWithSecurityRepository;
    }

    /* renamed from: a */
    public final Object m28386a(boolean z11, Continuation continuation) {
        Object objMo21447e = this.f23224a.mo21447e("is_confirmed", z11, continuation);
        return objMo21447e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo21447e : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
    
        if (r12.mo21447e("is_confirmed", r11, r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2 A[PHI: r11 r12
  0x00b2: PHI (r11v4 boolean) = (r11v3 boolean), (r11v11 boolean) binds: [B:30:0x00af, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r12v4 com.aliexpress.aer.tokenInfo.AerTokenData) = (r12v3 com.aliexpress.aer.tokenInfo.AerTokenData), (r12v12 com.aliexpress.aer.tokenInfo.AerTokenData) binds: [B:30:0x00af, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[PHI: r11
  0x00ce: PHI (r11v5 boolean) = (r11v4 boolean), (r11v12 boolean) binds: [B:33:0x00cb, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28387b(com.aliexpress.aer.tokenInfo.AerTokenData r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.tokenInfo.cache.SaveAerTokenDataUseCase.m28387b(com.aliexpress.aer.tokenInfo.AerTokenData, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
