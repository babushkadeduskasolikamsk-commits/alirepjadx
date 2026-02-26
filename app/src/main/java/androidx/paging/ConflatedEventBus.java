package androidx.paging;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class ConflatedEventBus {

    /* renamed from: a */
    public final InterfaceC18369w0 f8302a;

    /* renamed from: b */
    public final InterfaceC18294d f8303b;

    public ConflatedEventBus(Object obj) {
        final InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new Pair(Integer.MIN_VALUE, obj));
        this.f8302a = interfaceC18369w0M58842a;
        this.f8303b = new InterfaceC18294d() { // from class: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1

            /* renamed from: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2 */
            public static final class C22782 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f8305a;

                /* renamed from: b */
                public final /* synthetic */ ConflatedEventBus$$special$$inlined$mapNotNull$1 f8306b;

                @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@¨\u0006\n"}, m57991d2 = {"emit", "", "T", "value", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3$emit$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$6$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$6$lambda$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$1"}, m57992k = 3, m57993mv = {1, 4, 2})
                @DebugMetadata(m58028c = "androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2", m58029f = "ConflatedEventBus.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        return C22782.this.emit(null, this);
                    }
                }

                public C22782(InterfaceC18297e interfaceC18297e, ConflatedEventBus$$special$$inlined$mapNotNull$1 conflatedEventBus$$special$$inlined$mapNotNull$1) {
                    this.f8305a = interfaceC18297e;
                    this.f8306b = conflatedEventBus$$special$$inlined$mapNotNull$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.C22782.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1 r0 = (androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.C22782.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1 r0 = new androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f8305a
                        kotlin.Pair r5 = (kotlin.Pair) r5
                        java.lang.Object r5 = r5.getSecond()
                        if (r5 == 0) goto L4a
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    L4a:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.C22782.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18369w0M58842a.mo7947a(new C22782(interfaceC18297e, this), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
    }

    /* renamed from: a */
    public final InterfaceC18294d m10961a() {
        return this.f8303b;
    }

    /* renamed from: b */
    public final void m10962b(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC18369w0 interfaceC18369w0 = this.f8302a;
        interfaceC18369w0.setValue(new Pair(Integer.valueOf(((Number) ((Pair) interfaceC18369w0.getValue()).getFirst()).intValue() + 1), data));
    }

    public /* synthetic */ ConflatedEventBus(Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : obj);
    }
}
