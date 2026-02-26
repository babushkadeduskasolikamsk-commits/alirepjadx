package com.yandex.pay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2", m58029f = "RedirectionConfigImpl.kt", m58030i = {}, m58031l = {32}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRedirectionConfigImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectionConfigImpl.kt\ncom/yandex/pay/RedirectionConfigImpl$waitForLoadingFinished$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,59:1\n21#2:60\n23#2:64\n50#3:61\n55#3:63\n107#4:62\n*S KotlinDebug\n*F\n+ 1 RedirectionConfigImpl.kt\ncom/yandex/pay/RedirectionConfigImpl$waitForLoadingFinished$2\n*L\n32#1:60\n32#1:64\n32#1:61\n32#1:63\n32#1:62\n*E\n"})
/* loaded from: classes4.dex */
public final class RedirectionConfigImpl$waitForLoadingFinished$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ RedirectionConfigImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectionConfigImpl$waitForLoadingFinished$2(RedirectionConfigImpl redirectionConfigImpl, Continuation<? super RedirectionConfigImpl$waitForLoadingFinished$2> continuation) {
        super(2, continuation);
        this.this$0 = redirectionConfigImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedirectionConfigImpl$waitForLoadingFinished$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        final InterfaceC18369w0 interfaceC18369w0 = this.this$0.f40123c;
        InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1

            /* renamed from: com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f40126a;

                @kotlin.Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2", m58029f = "RedirectionConfigImpl.kt", m58030i = {}, m58031l = {223}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC18297e interfaceC18297e) {
                    this.f40126a = interfaceC18297e;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.yandex.pay.C13431x8b1d96fc.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.yandex.pay.C13431x8b1d96fc.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.yandex.pay.RedirectionConfigImpl$waitForLoadingFinished$2$invokeSuspend$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f40126a
                        r2 = r5
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        boolean r2 = r2.booleanValue()
                        if (r2 == 0) goto L48
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.C13431x8b1d96fc.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18369w0.mo7947a(new AnonymousClass2(interfaceC18297e), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
        this.label = 1;
        Object objM58777A = AbstractC18300f.m58777A(interfaceC18294d, this);
        return objM58777A == coroutine_suspended ? coroutine_suspended : objM58777A;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
        return ((RedirectionConfigImpl$waitForLoadingFinished$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
