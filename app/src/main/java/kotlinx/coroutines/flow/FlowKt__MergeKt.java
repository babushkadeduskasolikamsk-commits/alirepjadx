package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.internal.AbstractC18396d0;
import p764y.C23082f;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class FlowKt__MergeKt {

    /* renamed from: a */
    public static final int f53448a = AbstractC18396d0.m58999b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$a */
    public static final class C18257a implements InterfaceC18294d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18294d f53453a;

        public C18257a(InterfaceC18294d interfaceC18294d) {
            this.f53453a = interfaceC18294d;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18294d
        /* renamed from: a */
        public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
            Object objMo7947a = this.f53453a.mo7947a(new FlowKt__MergeKt$flattenConcat$1$1(interfaceC18297e), continuation);
            return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
        }
    }

    /* renamed from: a */
    public static final InterfaceC18294d m58678a(final InterfaceC18294d interfaceC18294d, int i11, final Function2 function2) {
        return AbstractC18300f.m58785I(new InterfaceC18294d() { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1

            /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2 */
            public static final class C182562 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f53451a;

                /* renamed from: b */
                public final /* synthetic */ Function2 f53452b;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2", m58029f = "Merge.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM, C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C182562.this.emit(null, this);
                    }
                }

                public C182562(InterfaceC18297e interfaceC18297e, Function2 function2) {
                    this.f53451a = interfaceC18297e;
                    this.f53452b = function2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
                
                    if (r7.emit(r8, r0) == r1) goto L22;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.C182562.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.C182562.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3c
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L5d
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        java.lang.Object r7 = r0.L$0
                        kotlinx.coroutines.flow.e r7 = (kotlinx.coroutines.flow.InterfaceC18297e) r7
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L51
                    L3c:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.e r8 = r6.f53451a
                        kotlin.jvm.functions.Function2 r2 = r6.f53452b
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r2.invoke(r7, r0)
                        if (r7 != r1) goto L4e
                        goto L5c
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                    L5c:
                        return r1
                    L5d:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.C182562.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18294d.mo7947a(new C182562(interfaceC18297e, function2), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        }, i11);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18294d m58679b(InterfaceC18294d interfaceC18294d, int i11, Function2 function2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = f53448a;
        }
        return AbstractC18300f.m58782F(interfaceC18294d, i11, function2);
    }

    /* renamed from: c */
    public static final InterfaceC18294d m58680c(InterfaceC18294d interfaceC18294d) {
        return new C18257a(interfaceC18294d);
    }

    /* renamed from: d */
    public static final InterfaceC18294d m58681d(InterfaceC18294d interfaceC18294d, int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i11).toString());
        }
        if (i11 == 1) {
            return AbstractC18300f.m58784H(interfaceC18294d);
        }
        return new ChannelFlowMerge(interfaceC18294d, i11, null, 0, null, 28, null);
    }

    /* renamed from: e */
    public static final InterfaceC18294d m58682e(InterfaceC18294d interfaceC18294d, Function2 function2) {
        return AbstractC18300f.m58822j0(interfaceC18294d, new FlowKt__MergeKt$mapLatest$1(function2, null));
    }

    /* renamed from: f */
    public static final InterfaceC18294d m58683f(Iterable iterable) {
        return new ChannelLimitedFlowMerge(iterable, null, 0, null, 14, null);
    }

    /* renamed from: g */
    public static final InterfaceC18294d m58684g(InterfaceC18294d... interfaceC18294dArr) {
        return AbstractC18300f.m58794R(ArraysKt.asIterable(interfaceC18294dArr));
    }

    /* renamed from: h */
    public static final InterfaceC18294d m58685h(InterfaceC18294d interfaceC18294d, Function3 function3) {
        return new ChannelFlowTransformLatest(function3, interfaceC18294d, null, 0, null, 28, null);
    }
}
