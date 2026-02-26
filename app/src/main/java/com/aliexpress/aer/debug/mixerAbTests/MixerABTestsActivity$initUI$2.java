package com.aliexpress.aer.debug.mixerAbTests;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2", m58029f = "MixerABTestsActivity.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerABTestsActivity$initUI$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MixerABTestsActivity this$0;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m57991d2 = {"<anonymous>", "", "it", "", "Lcom/aliexpress/aer/debug/mixerAbTests/MixerAbTest;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2$1", m58029f = "MixerABTestsActivity.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2$1 */
    public static final class C53181 extends SuspendLambda implements Function2<List<? extends MixerAbTest>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MixerABTestsActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C53181(MixerABTestsActivity mixerABTestsActivity, Continuation<? super C53181> continuation) {
            super(2, continuation);
            this.this$0 = mixerABTestsActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C53181 c53181 = new C53181(this.this$0, continuation);
            c53181.L$0 = obj;
            return c53181;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends MixerAbTest> list, Continuation<? super Unit> continuation) {
            return invoke2((List<MixerAbTest>) list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            C5352u c5352u = this.this$0.adapter;
            if (c5352u == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c5352u = null;
            }
            c5352u.m12438M(list);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<MixerAbTest> list, Continuation<? super Unit> continuation) {
            return ((C53181) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerABTestsActivity$initUI$2(MixerABTestsActivity mixerABTestsActivity, Continuation<? super MixerABTestsActivity$initUI$2> continuation) {
        super(2, continuation);
        this.this$0 = mixerABTestsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerABTestsActivity$initUI$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (kotlinx.coroutines.flow.AbstractC18300f.m58826m(r6, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity r6 = r5.this$0
            com.aliexpress.aer.debug.mixerAbTests.a0 r6 = com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity.m21638x2(r6)
            r5.label = r3
            java.lang.Object r6 = r6.mo21682a(r5)
            if (r6 != r0) goto L30
            goto L46
        L30:
            kotlinx.coroutines.flow.d r6 = (kotlinx.coroutines.flow.InterfaceC18294d) r6
            com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2$1 r1 = new com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2$1
            com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity r3 = r5.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlinx.coroutines.flow.d r6 = kotlinx.coroutines.flow.AbstractC18300f.m58798V(r6, r1)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.AbstractC18300f.m58826m(r6, r5)
            if (r6 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerABTestsActivity$initUI$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
