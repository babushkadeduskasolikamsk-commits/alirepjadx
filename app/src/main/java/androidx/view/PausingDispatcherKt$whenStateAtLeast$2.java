package androidx.view;

import androidx.view.Lifecycle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", m58029f = "PausingDispatcher.kt", m58030i = {0}, m58031l = {203}, m58032m = "invokeSuspend", m58033n = {"controller"}, m58034s = {"L$0"})
/* loaded from: classes.dex */
public final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<Object>, Object> {
    final /* synthetic */ Function2<InterfaceC18448n0, Continuation<Object>, Object> $block;
    final /* synthetic */ Lifecycle.State $minState;
    final /* synthetic */ Lifecycle $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, Function2<? super InterfaceC18448n0, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super PausingDispatcherKt$whenStateAtLeast$2> continuation) {
        super(2, continuation);
        this.$this_whenStateAtLeast = lifecycle;
        this.$minState = state;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, continuation);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        C2168q c2168q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2168q = (C2168q) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                c2168q.m10404b();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                c2168q.m10404b();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) ((InterfaceC18448n0) this.L$0).getCoroutineContext().get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 == null) {
            throw new IllegalStateException("when[State] methods should have a parent job");
        }
        C2145e0 c2145e0 = new C2145e0();
        C2168q c2168q2 = new C2168q(this.$this_whenStateAtLeast, this.$minState, c2145e0.f7807b, interfaceC18512v1);
        try {
            Function2<InterfaceC18448n0, Continuation<Object>, Object> function2 = this.$block;
            this.L$0 = c2168q2;
            this.label = 1;
            obj = AbstractC18380h.m58946g(c2145e0, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            c2168q = c2168q2;
            c2168q.m10404b();
            return obj;
        } catch (Throwable th3) {
            th = th3;
            c2168q = c2168q2;
            c2168q.m10404b();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<Object> continuation) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
