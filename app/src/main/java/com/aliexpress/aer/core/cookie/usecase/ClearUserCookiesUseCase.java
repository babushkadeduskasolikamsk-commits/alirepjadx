package com.aliexpress.aer.core.cookie.usecase;

import android.webkit.CookieManager;
import com.aliexpress.aer.core.cookie.InterfaceC4856f;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes.dex */
public final class ClearUserCookiesUseCase {

    /* renamed from: a */
    public final CookieManager f17357a;

    /* renamed from: b */
    public final InterfaceC4856f f17358b;

    /* renamed from: c */
    public final String f17359c;

    public ClearUserCookiesUseCase(CookieManager androidCookieManager, InterfaceC4856f domainsStorage) {
        Intrinsics.checkNotNullParameter(androidCookieManager, "androidCookieManager");
        Intrinsics.checkNotNullParameter(domainsStorage, "domainsStorage");
        this.f17357a = androidCookieManager;
        this.f17358b = domainsStorage;
        this.f17359c = "AerCookies";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20267d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$execute$1 r0 = (com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$execute$1 r0 = new com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L46
        L29:
            r5 = move-exception
            goto L3f
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.m20268e(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L46
            return r1
        L3f:
            s30.i r0 = s30.C21415i.m68740b()
            r0.m68743e(r5)
        L46:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase.m20267d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (kotlinx.coroutines.AbstractC18452o0.m59185f(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20268e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$1 r0 = (com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$1 r0 = new com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L57
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.cookie.f r6 = r5.f17358b
            r0.label = r4
            java.lang.Object r6 = r6.mo20238b(r0)
            if (r6 != r1) goto L46
            goto L56
        L46:
            java.util.Set r6 = (java.util.Set) r6
            com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$2 r2 = new com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$2
            r4 = 0
            r2.<init>(r6, r5, r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.AbstractC18452o0.m59185f(r2, r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            android.webkit.CookieManager r6 = r5.f17357a
            r6.removeExpiredCookie()
            android.webkit.CookieManager r6 = r5.f17357a
            r6.flush()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase.m20268e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final InterfaceC18512v1 m20269f(InterfaceC18448n0 interfaceC18448n0, String str, String str2) {
        return AbstractC18431j.m59116d(interfaceC18448n0, null, null, new ClearUserCookiesUseCase$setCookie$1(this, str, str2, null), 3, null);
    }
}
