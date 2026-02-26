package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.data.InterfaceC7272d;
import com.aliexpress.aer.reviews.product.data.InterfaceC7273e;
import com.aliexpress.aer.reviews.product.data.pojo.PublishReviewResult;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PublishUseCaseImpl implements InterfaceC7361f {

    /* renamed from: a */
    public final Function1 f22942a;

    /* renamed from: b */
    public final InterfaceC7272d f22943b;

    public PublishUseCaseImpl(Function1 bizEventSender, InterfaceC7272d publishRepository) {
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        Intrinsics.checkNotNullParameter(publishRepository, "publishRepository");
        this.f22942a = bizEventSender;
        this.f22943b = publishRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7361f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27893a(com.aliexpress.aer.reviews.product.data.C7274f r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl$publishReview$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl$publishReview$1 r0 = (com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl$publishReview$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl$publishReview$1 r0 = new com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl$publishReview$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r5 = move-exception
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            com.aliexpress.aer.reviews.product.data.d r6 = r4.f22943b     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r6 = r6.mo27625a(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r6 != r1) goto L43
            return r1
        L43:
            com.aliexpress.aer.reviews.product.data.e r6 = (com.aliexpress.aer.reviews.product.data.InterfaceC7273e) r6     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r6)     // Catch: java.lang.Throwable -> L29
            goto L54
        L4a:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
        L54:
            com.aliexpress.aer.reviews.product.usecase.a$h r5 = r4.m27895c(r5)
            kotlin.jvm.functions.Function1 r6 = r4.m27894b()
            r6.invoke(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.PublishUseCaseImpl.mo27893a(com.aliexpress.aer.reviews.product.data.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public Function1 m27894b() {
        return this.f22942a;
    }

    /* renamed from: c */
    public final InterfaceC7356a.h m27895c(Object obj) {
        if (!Result.m74324isSuccessimpl(obj)) {
            return InterfaceC7356a.h.a.f22966a;
        }
        ResultKt.throwOnFailure(obj);
        return m27896d((InterfaceC7273e) obj);
    }

    /* renamed from: d */
    public final InterfaceC7356a.h m27896d(InterfaceC7273e interfaceC7273e) {
        if (interfaceC7273e instanceof InterfaceC7273e.a) {
            return InterfaceC7356a.h.a.f22966a;
        }
        if (!(interfaceC7273e instanceof InterfaceC7273e.b)) {
            throw new NoWhenBranchMatchedException();
        }
        PublishReviewResult publishReviewResult = (PublishReviewResult) ((InterfaceC7273e.b) interfaceC7273e).m27629a();
        return publishReviewResult != null ? new InterfaceC7356a.h.b(publishReviewResult.getReview().getId()) : InterfaceC7356a.h.a.f22966a;
    }
}
