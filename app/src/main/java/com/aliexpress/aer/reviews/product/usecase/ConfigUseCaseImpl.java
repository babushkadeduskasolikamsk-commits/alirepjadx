package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.data.InterfaceC7269a;
import com.aliexpress.aer.reviews.product.data.InterfaceC7273e;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7383b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ConfigUseCaseImpl implements InterfaceC7357b {

    /* renamed from: a */
    public final Function1 f22898a;

    /* renamed from: b */
    public final InterfaceC7269a f22899b;

    /* renamed from: c */
    public final InterfaceC7383b f22900c;

    public ConfigUseCaseImpl(Function1 bizEventSender, InterfaceC7269a configRepository, InterfaceC7383b stateHandler) {
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        Intrinsics.checkNotNullParameter(configRepository, "configRepository");
        Intrinsics.checkNotNullParameter(stateHandler, "stateHandler");
        this.f22898a = bizEventSender;
        this.f22899b = configRepository;
        this.f22900c = stateHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7357b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27861a(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl$loadConfig$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl$loadConfig$1 r0 = (com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl$loadConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl$loadConfig$1 r0 = new com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl$loadConfig$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl r5 = (com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.functions.Function1 r7 = r4.m27862b()
            com.aliexpress.aer.reviews.product.usecase.a$a$b r2 = com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a.a.b.f22945a
            r7.invoke(r2)
            com.aliexpress.aer.reviews.product.viewmodel.repository.b r7 = r4.f22900c
            com.aliexpress.aer.reviews.product.data.pojo.ConfigResult r7 = r7.mo28076f()
            if (r7 == 0) goto L56
            kotlin.jvm.functions.Function1 r5 = r4.m27862b()
            com.aliexpress.aer.reviews.product.usecase.a$a$c r6 = new com.aliexpress.aer.reviews.product.usecase.a$a$c
            r6.<init>(r7)
            r5.invoke(r6)
            goto L71
        L56:
            com.aliexpress.aer.reviews.product.data.a r7 = r4.f22899b
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r7 = r7.mo27623a(r5, r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r5 = r4
        L64:
            com.aliexpress.aer.reviews.product.data.e r7 = (com.aliexpress.aer.reviews.product.data.InterfaceC7273e) r7
            com.aliexpress.aer.reviews.product.usecase.a$a r5 = r5.m27863c(r7)
            kotlin.jvm.functions.Function1 r6 = r4.m27862b()
            r6.invoke(r5)
        L71:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl.mo27861a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public Function1 m27862b() {
        return this.f22898a;
    }

    /* renamed from: c */
    public final InterfaceC7356a.a m27863c(InterfaceC7273e interfaceC7273e) {
        if (interfaceC7273e instanceof InterfaceC7273e.a) {
            return new InterfaceC7356a.a.C23665a(((InterfaceC7273e.a) interfaceC7273e).m27628a());
        }
        if (!(interfaceC7273e instanceof InterfaceC7273e.b)) {
            throw new NoWhenBranchMatchedException();
        }
        ConfigResult configResult = (ConfigResult) ((InterfaceC7273e.b) interfaceC7273e).m27629a();
        return configResult != null ? new InterfaceC7356a.a.d(configResult) : new InterfaceC7356a.a.C23665a(null);
    }
}
