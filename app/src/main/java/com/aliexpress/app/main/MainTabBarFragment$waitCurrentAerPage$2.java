package com.aliexpress.app.main;

import androidx.fragment.app.Fragment;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import kotlin.Metadata;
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
import p764y.C23082f;
import pe.C20167d;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lpe/d;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lpe/d;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2", m58029f = "MainTabBarFragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMainTabBarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment$waitCurrentAerPage$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,339:1\n17#2:340\n19#2:344\n46#3:341\n51#3:343\n105#4:342\n*S KotlinDebug\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment$waitCurrentAerPage$2\n*L\n304#1:340\n304#1:344\n304#1:341\n304#1:343\n304#1:342\n*E\n"})
/* loaded from: classes4.dex */
public final class MainTabBarFragment$waitCurrentAerPage$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C20167d>, Object> {
    final /* synthetic */ Fragment $fragment;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabBarFragment$waitCurrentAerPage$2(Fragment fragment, Continuation<? super MainTabBarFragment$waitCurrentAerPage$2> continuation) {
        super(2, continuation);
        this.$fragment = fragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainTabBarFragment$waitCurrentAerPage$2(this.$fragment, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C4777h analytics;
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
        Fragment fragment = this.$fragment;
        AbstractC4774e abstractC4774e = fragment instanceof AbstractC4774e ? (AbstractC4774e) fragment : null;
        if (abstractC4774e == null || (analytics = abstractC4774e.getAnalytics()) == null) {
            return null;
        }
        final InterfaceC18294d interfaceC18294dM58839z = AbstractC18300f.m58839z(analytics.m19966w());
        InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1

            /* renamed from: com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f23877a;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2", m58029f = "MainTabBarFragment.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC18297e interfaceC18297e) {
                    this.f23877a = interfaceC18297e;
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
                        boolean r0 = r6 instanceof com.aliexpress.app.main.C7774x1862c6a2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.aliexpress.app.main.C7774x1862c6a2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2$invokeSuspend$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4c
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f23877a
                        r2 = r5
                        pe.d r2 = (pe.C20167d) r2
                        java.util.Map r2 = r2.m75830unboximpl()
                        java.lang.String r2 = pe.C20167d.m75821getPageLoadIdimpl(r2)
                        if (r2 == 0) goto L4c
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4c
                        return r1
                    L4c:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.main.C7774x1862c6a2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18294dM58839z.mo7947a(new AnonymousClass2(interfaceC18297e), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
        this.label = 1;
        Object objM58777A = AbstractC18300f.m58777A(interfaceC18294d, this);
        return objM58777A == coroutine_suspended ? coroutine_suspended : objM58777A;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C20167d> continuation) {
        return ((MainTabBarFragment$waitCurrentAerPage$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
