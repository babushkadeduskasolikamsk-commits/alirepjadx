package coil;

import android.graphics.Bitmap;
import coil.intercept.RealInterceptorChain;
import coil.request.AbstractC3796h;
import coil.request.C3795g;
import coil.size.C3813g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcoil/request/h;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcoil/request/h;"}, m57992k = 3, m57993mv = {1, 7, 1})
@DebugMetadata(m58028c = "coil.RealImageLoader$executeMain$result$1", m58029f = "RealImageLoader.kt", m58030i = {}, m58031l = {188}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class RealImageLoader$executeMain$result$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC3796h>, Object> {
    final /* synthetic */ InterfaceC3730b $eventListener;
    final /* synthetic */ Bitmap $placeholderBitmap;
    final /* synthetic */ C3795g $request;
    final /* synthetic */ C3813g $size;
    int label;
    final /* synthetic */ RealImageLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeMain$result$1(C3795g c3795g, RealImageLoader realImageLoader, C3813g c3813g, InterfaceC3730b interfaceC3730b, Bitmap bitmap, Continuation<? super RealImageLoader$executeMain$result$1> continuation) {
        super(2, continuation);
        this.$request = c3795g;
        this.this$0 = realImageLoader;
        this.$size = c3813g;
        this.$eventListener = interfaceC3730b;
        this.$placeholderBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RealImageLoader$executeMain$result$1(this.$request, this.this$0, this.$size, this.$eventListener, this.$placeholderBitmap, continuation);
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
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.$request, this.this$0.f12727o, 0, this.$request, this.$size, this.$eventListener, this.$placeholderBitmap != null);
        C3795g c3795g = this.$request;
        this.label = 1;
        Object objM16308g = realInterceptorChain.m16308g(c3795g, this);
        return objM16308g == coroutine_suspended ? coroutine_suspended : objM16308g;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super AbstractC3796h> continuation) {
        return ((RealImageLoader$executeMain$result$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
