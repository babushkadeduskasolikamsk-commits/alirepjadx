package com.aliexpress.aer.reviews.product.usecase;

import android.util.Size;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import com.aliexpress.aer.reviews.product.data.pojo.ImageParams;
import com.aliexpress.aer.reviews.product.data.pojo.NoAvailableSlotsException;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.viewmodel.model.PrepareProblem;
import com.aliexpress.aer.reviews.product.viewmodel.repository.C7388g;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.flow.AbstractC18300f;

/* loaded from: classes4.dex */
public final class MediaHandlerUseCaseImpl implements InterfaceC7359d {

    /* renamed from: a */
    public final Function1 f22903a;

    /* renamed from: b */
    public final AbstractC18385i0 f22904b;

    /* renamed from: c */
    public final AbstractC18385i0 f22905c;

    /* renamed from: d */
    public final C7388g f22906d;

    public MediaHandlerUseCaseImpl(Function1 bizEventSender, AbstractC18385i0 cpuDispatcher, AbstractC18385i0 ioDispatcher, C7388g imageProcessor) {
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        Intrinsics.checkNotNullParameter(cpuDispatcher, "cpuDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(imageProcessor, "imageProcessor");
        this.f22903a = bizEventSender;
        this.f22904b = cpuDispatcher;
        this.f22905c = ioDispatcher;
        this.f22906d = imageProcessor;
    }

    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7359d
    /* renamed from: a */
    public Object mo27874a(List list, MediaSource mediaSource, ImageParams imageParams, Function0 function0, Continuation continuation) {
        Object objM27878m = m27878m(list, mediaSource, imageParams, function0, continuation);
        return objM27878m == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM27878m : Unit.INSTANCE;
    }

    /* renamed from: j */
    public final void m27875j(int i11) throws NoAvailableSlotsException {
        if (m27879n(i11)) {
            return;
        }
        m27877l().invoke(InterfaceC7356a.g.b.f22958a);
        throw NoAvailableSlotsException.INSTANCE;
    }

    /* renamed from: k */
    public final PrepareProblem m27876k(ImageParams imageParams, Size size) {
        int iMin = Math.min(size.getWidth(), size.getHeight());
        if (Math.max(size.getWidth(), size.getHeight()) / iMin > imageParams.getAspectRatio()) {
            return PrepareProblem.UNSUPPORTED_ASPECT_RATE;
        }
        if (iMin < imageParams.getSmallSideMinSizePx()) {
            return PrepareProblem.LOW_RESOLUTION;
        }
        return null;
    }

    /* renamed from: l */
    public Function1 m27877l() {
        return this.f22903a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27878m(java.util.List r11, com.aliexpress.aer.core.mediapicker.model.MediaSource r12, final com.aliexpress.aer.reviews.product.data.pojo.ImageParams r13, final kotlin.jvm.functions.Function0 r14, kotlin.coroutines.Continuation r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$1 r0 = (com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$1 r0 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r11 = r0.L$0
            r12 = r11
            com.aliexpress.aer.core.mediapicker.model.MediaSource r12 = (com.aliexpress.aer.core.mediapicker.model.MediaSource) r12
            kotlin.ResultKt.throwOnFailure(r15)
            r6 = r10
            goto L90
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            kotlinx.coroutines.flow.d r11 = kotlinx.coroutines.flow.AbstractC18300f.m58807c(r11)
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$2 r15 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$2
            r2 = 0
            r15.<init>(r10, r14, r2)
            kotlinx.coroutines.flow.d r5 = kotlinx.coroutines.flow.AbstractC18300f.m58800X(r11, r15)
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$$inlined$filter$1 r4 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$$inlined$filter$1
            r6 = r10
            r8 = r14
            r4.<init>()
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$$inlined$filter$2 r11 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$$inlined$filter$2
            r11.<init>()
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$5 r13 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$5
            r13.<init>(r7, r2)
            kotlinx.coroutines.flow.d r11 = kotlinx.coroutines.flow.AbstractC18300f.m58798V(r11, r13)
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$6 r13 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$6
            r13.<init>(r10, r2)
            kotlinx.coroutines.flow.d r11 = kotlinx.coroutines.flow.AbstractC18300f.m58799W(r11, r13)
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$7 r13 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$7
            r13.<init>(r10, r2)
            r14 = 0
            kotlinx.coroutines.flow.d r11 = kotlinx.coroutines.flow.AbstractC18300f.m58783G(r11, r14, r13, r3, r2)
            com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$8 r13 = new com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl$handleMedia$8
            r13.<init>(r10, r9, r2)
            kotlinx.coroutines.flow.d r11 = kotlinx.coroutines.flow.AbstractC18300f.m58797U(r11, r13)
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r15 = kotlinx.coroutines.flow.AbstractC18300f.m58820i0(r11, r2, r0, r3, r2)
            if (r15 != r1) goto L90
            return r1
        L90:
            java.util.List r15 = (java.util.List) r15
            kotlin.jvm.functions.Function1 r11 = r10.m27877l()
            com.aliexpress.aer.reviews.product.usecase.a$g$e r13 = new com.aliexpress.aer.reviews.product.usecase.a$g$e
            r13.<init>(r15, r12)
            r11.invoke(r13)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.MediaHandlerUseCaseImpl.m27878m(java.util.List, com.aliexpress.aer.core.mediapicker.model.MediaSource, com.aliexpress.aer.reviews.product.data.pojo.ImageParams, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: n */
    public final boolean m27879n(int i11) {
        return i11 > 0;
    }

    /* renamed from: o */
    public final PrepareProblem m27880o(MediaFile mediaFile, int i11, int i12) {
        if (i12 - i11 == 0) {
            return m27883r(mediaFile, PrepareProblem.COUNT_LIMIT);
        }
        return null;
    }

    /* renamed from: p */
    public final Object m27881p(MediaFile mediaFile, ImageParams imageParams, Continuation continuation) {
        return AbstractC18380h.m58946g(this.f22905c, new MediaHandlerUseCaseImpl$isProperSized$2(mediaFile, this, imageParams, null), continuation);
    }

    /* renamed from: q */
    public final Object m27882q(MediaFile mediaFile, Continuation continuation) {
        return AbstractC18300f.m58789M(AbstractC18300f.m58786J(new MediaHandlerUseCaseImpl$processFile$2(this, mediaFile, null)), this.f22904b);
    }

    /* renamed from: r */
    public final PrepareProblem m27883r(MediaFile mediaFile, PrepareProblem prepareProblem) {
        mediaFile.getFile().delete();
        return prepareProblem;
    }
}
