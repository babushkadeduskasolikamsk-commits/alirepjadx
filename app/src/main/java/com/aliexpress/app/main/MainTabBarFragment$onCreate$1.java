package com.aliexpress.app.main;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.main.MainTabBarFragment$onCreate$1", m58029f = "MainTabBarFragment.kt", m58030i = {}, m58031l = {101, 348}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMainTabBarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment$onCreate$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n111#2,2:340\n154#2,5:342\n161#2:348\n114#2:349\n1#3:347\n*S KotlinDebug\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment$onCreate$1\n*L\n102#1:340,2\n102#1:342,5\n102#1:348\n102#1:349\n*E\n"})
/* loaded from: classes4.dex */
public final class MainTabBarFragment$onCreate$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainTabBarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabBarFragment$onCreate$1(MainTabBarFragment mainTabBarFragment, Continuation<? super MainTabBarFragment$onCreate$1> continuation) {
        super(2, continuation);
        this.this$0 = mainTabBarFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainTabBarFragment$onCreate$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        if (androidx.view.WithLifecycleStateKt.m10313a(r3, r4, r5, r6, r7, r9) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r10)
            goto L93
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3e
        L1f:
            kotlin.ResultKt.throwOnFailure(r10)
            com.aliexpress.app.main.MainTabBarFragment r10 = r9.this$0
            androidx.lifecycle.LiveData r10 = r10.m9553U2()
            java.lang.String r1 = "getViewLifecycleOwnerLiveData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)
            kotlinx.coroutines.flow.d r10 = androidx.view.FlowLiveDataConversions.m10251a(r10)
            kotlinx.coroutines.flow.d r10 = kotlinx.coroutines.flow.AbstractC18300f.m58839z(r10)
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.flow.AbstractC18300f.m58777A(r10, r9)
            if (r10 != r0) goto L3e
            goto L92
        L3e:
            androidx.lifecycle.v r10 = (androidx.view.InterfaceC2178v) r10
            com.aliexpress.app.main.MainTabBarFragment r1 = r9.this$0
            androidx.lifecycle.Lifecycle r3 = r10.mo1133U1()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.CREATED
            kotlinx.coroutines.c2 r10 = kotlinx.coroutines.C18527z0.m59438c()
            kotlinx.coroutines.c2 r6 = r10.mo57683w0()
            kotlin.coroutines.CoroutineContext r10 = r9.get$context()
            boolean r5 = r6.mo10333r0(r10)
            if (r5 != 0) goto L84
            androidx.lifecycle.Lifecycle$State r10 = r3.mo10258b()
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r10 == r7) goto L7e
            androidx.lifecycle.Lifecycle$State r10 = r3.mo10258b()
            int r10 = r10.compareTo(r4)
            if (r10 < 0) goto L84
            com.aliexpress.app.main.MainTabBarFragment.m29272U4(r1)
            com.aliexpress.app.main.MainTabBarFragment.m29273V4(r1)
            android.content.Intent r10 = com.aliexpress.app.main.MainTabBarFragment.m29269R4(r1)
            if (r10 == 0) goto L7b
            com.aliexpress.app.main.MainTabBarFragment.m29270S4(r1, r10)
        L7b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            goto L93
        L7e:
            androidx.lifecycle.LifecycleDestroyedException r10 = new androidx.lifecycle.LifecycleDestroyedException
            r10.<init>()
            throw r10
        L84:
            com.aliexpress.app.main.MainTabBarFragment$onCreate$1$invokeSuspend$$inlined$withCreated$1 r7 = new com.aliexpress.app.main.MainTabBarFragment$onCreate$1$invokeSuspend$$inlined$withCreated$1
            r7.<init>()
            r9.label = r2
            r8 = r9
            java.lang.Object r10 = androidx.view.WithLifecycleStateKt.m10313a(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L93
        L92:
            return r0
        L93:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.main.MainTabBarFragment$onCreate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MainTabBarFragment$onCreate$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
