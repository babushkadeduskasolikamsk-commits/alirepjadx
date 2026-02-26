package com.aliexpress.aer.core.mixer.experimental.view.functions.permissions;

import com.fusion.functions.InterfaceC8684c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.PermissionRequestFunction$eval$1", m58029f = "PermissionRequestFunction.kt", m58030i = {}, m58031l = {41}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PermissionRequestFunction$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC8684c.a $args;
    final /* synthetic */ InterfaceC8684c.b $uiController;
    int label;
    final /* synthetic */ PermissionRequestFunction this$0;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.PermissionRequestFunction$eval$1$a */
    public static final class C5042a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ PermissionRequestFunction f17789a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC8684c.a f17790b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC8684c.b f17791c;

        public C5042a(PermissionRequestFunction permissionRequestFunction, InterfaceC8684c.a aVar, InterfaceC8684c.b bVar) {
            this.f17789a = permissionRequestFunction;
            this.f17790b = aVar;
            this.f17791c = bVar;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Unit unit, Continuation continuation) {
            PermissionRequestFunction permissionRequestFunction = this.f17789a;
            permissionRequestFunction.m20875g(this.f17790b, this.f17791c, permissionRequestFunction.f17784a);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequestFunction$eval$1(PermissionRequestFunction permissionRequestFunction, InterfaceC8684c.a aVar, InterfaceC8684c.b bVar, Continuation<? super PermissionRequestFunction$eval$1> continuation) {
        super(2, continuation);
        this.this$0 = permissionRequestFunction;
        this.$args = aVar;
        this.$uiController = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermissionRequestFunction$eval$1(this.this$0, this.$args, this.$uiController, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM58802Z = AbstractC18300f.m58802Z(this.this$0.f17785b);
            C5042a c5042a = new C5042a(this.this$0, this.$args, this.$uiController);
            this.label = 1;
            if (interfaceC18294dM58802Z.mo7947a(c5042a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PermissionRequestFunction$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
