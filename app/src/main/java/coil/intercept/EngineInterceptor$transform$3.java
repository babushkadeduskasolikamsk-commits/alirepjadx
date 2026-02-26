package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.media.AbstractC0272a;
import coil.InterfaceC3730b;
import coil.intercept.EngineInterceptor;
import coil.request.C3795g;
import coil.request.C3799k;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcoil/intercept/EngineInterceptor$b;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcoil/intercept/EngineInterceptor$b;"}, m57992k = 3, m57993mv = {1, 7, 1})
@DebugMetadata(m58028c = "coil.intercept.EngineInterceptor$transform$3", m58029f = "EngineInterceptor.kt", m58030i = {0, 0, 0}, m58031l = {242}, m58032m = "invokeSuspend", m58033n = {"$this$withContext", "$this$foldIndices$iv", "i$iv"}, m58034s = {"L$0", "L$1", "I$0"})
/* loaded from: classes3.dex */
public final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super EngineInterceptor.C3778b>, Object> {
    final /* synthetic */ InterfaceC3730b $eventListener;
    final /* synthetic */ C3799k $options;
    final /* synthetic */ C3795g $request;
    final /* synthetic */ EngineInterceptor.C3778b $result;
    final /* synthetic */ List<Object> $transformations;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ EngineInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$transform$3(EngineInterceptor engineInterceptor, EngineInterceptor.C3778b c3778b, C3799k c3799k, List<Object> list, InterfaceC3730b interfaceC3730b, C3795g c3795g, Continuation<? super EngineInterceptor$transform$3> continuation) {
        super(2, continuation);
        this.this$0 = engineInterceptor;
        this.$result = c3778b;
        this.$options = c3799k;
        this.$transformations = list;
        this.$eventListener = interfaceC3730b;
        this.$request = c3795g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.this$0, this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, continuation);
        engineInterceptor$transform$3.L$0 = obj;
        return engineInterceptor$transform$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        InterfaceC18448n0 interfaceC18448n0;
        Bitmap bitmapM16291g;
        List<Object> list;
        C3799k c3799k;
        int size;
        int i11;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            bitmapM16291g = this.this$0.m16291g(this.$result.m16300e(), this.$options, this.$transformations);
            this.$eventListener.mo16104l(this.$request, bitmapM16291g);
            list = this.$transformations;
            c3799k = this.$options;
            size = list.size();
            i11 = 0;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = this.I$1;
            int i13 = this.I$0;
            c3799k = (C3799k) this.L$2;
            list = (List) this.L$1;
            interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            ResultKt.throwOnFailure(obj);
            bitmapM16291g = (Bitmap) obj;
            AbstractC18452o0.m59186g(interfaceC18448n0);
            i11 = i13 + 1;
        }
        if (i11 >= size) {
            this.$eventListener.mo16108p(this.$request, bitmapM16291g);
            return EngineInterceptor.C3778b.m16296b(this.$result, new BitmapDrawable(this.$request.m16417l().getResources(), bitmapM16291g), false, null, null, 14, null);
        }
        AbstractC0272a.m854a(list.get(i11));
        c3799k.m16457o();
        this.L$0 = interfaceC18448n0;
        this.L$1 = list;
        this.L$2 = c3799k;
        this.I$0 = i11;
        this.I$1 = size;
        this.label = 1;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super EngineInterceptor.C3778b> continuation) {
        return ((EngineInterceptor$transform$3) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
