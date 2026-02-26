package coil;

import coil.request.AbstractC3796h;
import coil.request.C3795g;
import coil.util.AbstractC3826j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18468s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p410m6.InterfaceC19042b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcoil/request/h;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcoil/request/h;"}, m57992k = 3, m57993mv = {1, 7, 1})
@DebugMetadata(m58028c = "coil.RealImageLoader$execute$2", m58029f = "RealImageLoader.kt", m58030i = {}, m58031l = {141}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class RealImageLoader$execute$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC3796h>, Object> {
    final /* synthetic */ C3795g $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RealImageLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$2(C3795g c3795g, RealImageLoader realImageLoader, Continuation<? super RealImageLoader$execute$2> continuation) {
        super(2, continuation);
        this.$request = c3795g;
        this.this$0 = realImageLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RealImageLoader$execute$2 realImageLoader$execute$2 = new RealImageLoader$execute$2(this.$request, this.this$0, continuation);
        realImageLoader$execute$2.L$0 = obj;
        return realImageLoader$execute$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
        InterfaceC18468s0 interfaceC18468s0M59114b = AbstractC18431j.m59114b((InterfaceC18448n0) this.L$0, C18527z0.m59438c().mo57683w0(), null, new RealImageLoader$execute$2$job$1(this.this$0, this.$request, null), 2, null);
        if (this.$request.m16407M() instanceof InterfaceC19042b) {
            AbstractC3826j.m16540k(((InterfaceC19042b) this.$request.m16407M()).getView()).m16351b(interfaceC18468s0M59114b);
        }
        this.label = 1;
        Object objMo59218k = interfaceC18468s0M59114b.mo59218k(this);
        return objMo59218k == coroutine_suspended ? coroutine_suspended : objMo59218k;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super AbstractC3796h> continuation) {
        return ((RealImageLoader$execute$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
