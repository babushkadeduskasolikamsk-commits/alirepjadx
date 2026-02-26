package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes4.dex */
public final class BindPhoneWithRegistrationDelegateImpl {

    /* renamed from: a */
    public final C5723a f20591a;

    /* renamed from: b */
    public final BindPhoneUseCase f20592b;

    /* renamed from: c */
    public final InterfaceC6173a f20593c;

    /* renamed from: d */
    public final InterfaceC18448n0 f20594d;

    public BindPhoneWithRegistrationDelegateImpl(C5723a bindPhoneUseCaseLegacy, BindPhoneUseCase bindPhoneUseCase, InterfaceC6173a analytics) {
        Intrinsics.checkNotNullParameter(bindPhoneUseCaseLegacy, "bindPhoneUseCaseLegacy");
        Intrinsics.checkNotNullParameter(bindPhoneUseCase, "bindPhoneUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20591a = bindPhoneUseCaseLegacy;
        this.f20592b = bindPhoneUseCase;
        this.f20593c = analytics;
        this.f20594d = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0()));
    }

    /* renamed from: e */
    public void m24487e() {
        AbstractC18452o0.m59184e(this.f20594d, null, 1, null);
    }

    /* renamed from: f */
    public void m24488f(InterfaceC6263z0 view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC18431j.m59116d(this.f20594d, null, null, new BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequest$1(this, view, str, null), 3, null);
    }

    /* renamed from: g */
    public void m24489g(InterfaceC6263z0 view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC18431j.m59116d(this.f20594d, null, null, new BindPhoneWithRegistrationDelegateImpl$sendBindPhoneRequestV2$1(this, view, str, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aliexpress.aer.core.utils.summer.f, com.aliexpress.aer.login.ui.loginByPhone.bind.z0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.aer.core.utils.summer.f] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Unit] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24490h(com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0 r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$withLoading$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$withLoading$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$withLoading$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$withLoading$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl$withLoading$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.login.ui.loginByPhone.bind.z0 r6 = (com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2e
            goto L49
        L2e:
            r7 = move-exception
            goto L4f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            r6.setLoading(r4)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2e
            r0.label = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2e
            if (r7 != r1) goto L49
            return r1
        L49:
            r6.setLoading(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L4f:
            r6.setLoading(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl.m24490h(com.aliexpress.aer.login.ui.loginByPhone.bind.z0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
