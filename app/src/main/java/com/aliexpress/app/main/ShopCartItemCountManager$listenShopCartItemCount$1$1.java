package com.aliexpress.app.main;

import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.main.ShopCartItemCountManager$listenShopCartItemCount$1$1", m58029f = "ShopCartItemCountManager.kt", m58030i = {}, m58031l = {C16177c9.f47433J}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ShopCartItemCountManager$listenShopCartItemCount$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ShopCartItemCountManager $this_apply;
    int label;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.app.main.ShopCartItemCountManager$listenShopCartItemCount$1$1$1", m58029f = "ShopCartItemCountManager.kt", m58030i = {}, m58031l = {28}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.app.main.ShopCartItemCountManager$listenShopCartItemCount$1$1$1 */
    public static final class C77791 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShopCartItemCountManager $this_apply;
        int label;

        /* renamed from: com.aliexpress.app.main.ShopCartItemCountManager$listenShopCartItemCount$1$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ ShopCartItemCountManager f23892a;

            public a(ShopCartItemCountManager shopCartItemCountManager) {
                this.f23892a = shopCartItemCountManager;
            }

            /* renamed from: a */
            public final Object m29322a(int i11, Continuation continuation) {
                this.f23892a.m29321l(i11);
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m29322a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C77791(ShopCartItemCountManager shopCartItemCountManager, Continuation<? super C77791> continuation) {
            super(2, continuation);
            this.$this_apply = shopCartItemCountManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C77791(this.$this_apply, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1 = this.$this_apply.f23891f;
                a aVar = new a(this.$this_apply);
                this.label = 1;
                if (interfaceC18308h1.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C77791) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopCartItemCountManager$listenShopCartItemCount$1$1(ShopCartItemCountManager shopCartItemCountManager, Continuation<? super ShopCartItemCountManager$listenShopCartItemCount$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = shopCartItemCountManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShopCartItemCountManager$listenShopCartItemCount$1$1(this.$this_apply, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2178v interfaceC2178v = this.$this_apply.f23887b;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C77791 c77791 = new C77791(this.$this_apply, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(interfaceC2178v, state, c77791, this) == coroutine_suspended) {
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
        return ((ShopCartItemCountManager$listenShopCartItemCount$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
