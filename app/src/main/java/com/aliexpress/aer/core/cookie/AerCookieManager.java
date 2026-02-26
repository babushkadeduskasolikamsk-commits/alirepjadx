package com.aliexpress.aer.core.cookie;

import android.os.Handler;
import android.os.HandlerThread;
import android.webkit.CookieManager;
import com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase;
import com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import gb.AbstractC14807a;
import ka0.AbstractC17716g;
import ka0.AbstractC17717h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class AerCookieManager {

    /* renamed from: a */
    public final CookieManager f17334a;

    /* renamed from: b */
    public final LoadChinaCookiesAndSetUseCase f17335b;

    /* renamed from: c */
    public final ClearUserCookiesUseCase f17336c;

    /* renamed from: d */
    public final InterfaceC18492a f17337d;

    /* renamed from: e */
    public final AbstractC17716g f17338e;

    public AerCookieManager(CookieManager androidCookieManager, LoadChinaCookiesAndSetUseCase loadChinaCookieUseCase, ClearUserCookiesUseCase clearUserCookiesUseCase) {
        Intrinsics.checkNotNullParameter(androidCookieManager, "androidCookieManager");
        Intrinsics.checkNotNullParameter(loadChinaCookieUseCase, "loadChinaCookieUseCase");
        Intrinsics.checkNotNullParameter(clearUserCookiesUseCase, "clearUserCookiesUseCase");
        this.f17334a = androidCookieManager;
        this.f17335b = loadChinaCookieUseCase;
        this.f17336c = clearUserCookiesUseCase;
        this.f17337d = MutexKt.m59323b(false, 1, null);
        this.f17338e = m20226g();
    }

    /* renamed from: l */
    public static /* synthetic */ InterfaceC18512v1 m20223l(AerCookieManager aerCookieManager, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function1 = null;
        }
        return aerCookieManager.m20230k(function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20224e(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$1 r0 = (com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$1 r0 = new com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.InterfaceC18492a) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L31
            goto L67
        L31:
            r8 = move-exception
            goto L71
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.InterfaceC18492a) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L54
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.a r8 = r7.f17337d
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo12825g(r5, r0)
            if (r2 != r1) goto L54
            goto L65
        L54:
            ka0.g r2 = r7.f17338e     // Catch: java.lang.Throwable -> L6d
            com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$2$1 r4 = new com.aliexpress.aer.core.cookie.AerCookieManager$clearUserCookies$2$1     // Catch: java.lang.Throwable -> L6d
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L6d
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L6d
            r0.label = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = kotlinx.coroutines.AbstractC18380h.m58946g(r2, r4, r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != r1) goto L66
        L65:
            return r1
        L66:
            r0 = r8
        L67:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            r0.mo12826h(r5)
            return r8
        L6d:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L71:
            r0.mo12826h(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.AerCookieManager.m20224e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final void m20225f() {
        AbstractC18384i.m58950b(null, new AerCookieManager$clearUserCookiesBlocking$1(this, null), 1, null);
    }

    /* renamed from: g */
    public final AbstractC17716g m20226g() {
        HandlerThread handlerThread = new HandlerThread("CookieManagerThread");
        handlerThread.start();
        return AbstractC17717h.m57686c(new Handler(handlerThread.getLooper()), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20227h(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.cookie.AerCookieManager$getCookie$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.cookie.AerCookieManager$getCookie$1 r0 = (com.aliexpress.aer.core.cookie.AerCookieManager$getCookie$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.AerCookieManager$getCookie$1 r0 = new com.aliexpress.aer.core.cookie.AerCookieManager$getCookie$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r0
            goto L4e
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.a r7 = r5.f17337d
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r0 = r7.mo12825g(r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            android.webkit.CookieManager r0 = r5.f17334a     // Catch: java.lang.Throwable -> L5d
            r0.removeExpiredCookie()     // Catch: java.lang.Throwable -> L5d
            android.webkit.CookieManager r0 = r5.f17334a     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = r0.getCookie(r6)     // Catch: java.lang.Throwable -> L5d
            r7.mo12826h(r4)
            return r6
        L5d:
            r6 = move-exception
            r7.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.AerCookieManager.m20227h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final String m20228i(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return (String) AbstractC18384i.m58950b(null, new AerCookieManager$getCookieBlocking$1(this, url, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20229j(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$1 r0 = (com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$1 r0 = new com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.InterfaceC18492a) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L31
            goto L69
        L31:
            r8 = move-exception
            goto L7b
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.InterfaceC18492a) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L54
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.a r8 = r7.f17337d
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r2 = r8.mo12825g(r5, r0)
            if (r2 != r1) goto L54
            goto L65
        L54:
            ka0.g r2 = r7.f17338e     // Catch: java.lang.Throwable -> L77
            com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$2$1 r4 = new com.aliexpress.aer.core.cookie.AerCookieManager$loadChinaCookies$2$1     // Catch: java.lang.Throwable -> L77
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L77
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L77
            r0.label = r3     // Catch: java.lang.Throwable -> L77
            java.lang.Object r0 = kotlinx.coroutines.AbstractC18380h.m58946g(r2, r4, r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != r1) goto L66
        L65:
            return r1
        L66:
            r6 = r0
            r0 = r8
            r8 = r6
        L69:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L31
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L31
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: java.lang.Throwable -> L31
            r0.mo12826h(r5)
            return r8
        L77:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L7b:
            r0.mo12826h(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.AerCookieManager.m20229j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final InterfaceC18512v1 m20230k(Function1 function1) {
        return AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AerCookieManager$loadChinaCookiesAsync$1(this, function1, null), 3, null);
    }

    /* renamed from: m */
    public final void m20231m() {
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 106)));
    }

    /* renamed from: n */
    public final void m20232n(String url, String cookie) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        this.f17334a.setCookie(url, cookie);
    }
}
