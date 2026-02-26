package coil.intercept;

import coil.C3729a;
import coil.InterfaceC3730b;
import coil.fetch.AbstractC3772g;
import coil.fetch.C3776k;
import coil.intercept.EngineInterceptor;
import coil.request.C3795g;
import coil.request.C3799k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcoil/intercept/EngineInterceptor$b;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcoil/intercept/EngineInterceptor$b;"}, m57992k = 3, m57993mv = {1, 7, 1})
@DebugMetadata(m58028c = "coil.intercept.EngineInterceptor$execute$executeResult$1", m58029f = "EngineInterceptor.kt", m58030i = {}, m58031l = {127}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super EngineInterceptor.C3778b>, Object> {
    final /* synthetic */ Ref.ObjectRef<C3729a> $components;
    final /* synthetic */ InterfaceC3730b $eventListener;
    final /* synthetic */ Ref.ObjectRef<AbstractC3772g> $fetchResult;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ Ref.ObjectRef<C3799k> $options;
    final /* synthetic */ C3795g $request;
    int label;
    final /* synthetic */ EngineInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(EngineInterceptor engineInterceptor, Ref.ObjectRef<AbstractC3772g> objectRef, Ref.ObjectRef<C3729a> objectRef2, C3795g c3795g, Object obj, Ref.ObjectRef<C3799k> objectRef3, InterfaceC3730b interfaceC3730b, Continuation<? super EngineInterceptor$execute$executeResult$1> continuation) {
        super(2, continuation);
        this.this$0 = engineInterceptor;
        this.$fetchResult = objectRef;
        this.$components = objectRef2;
        this.$request = c3795g;
        this.$mappedData = obj;
        this.$options = objectRef3;
        this.$eventListener = interfaceC3730b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EngineInterceptor$execute$executeResult$1(this.this$0, this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, continuation);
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
        EngineInterceptor engineInterceptor = this.this$0;
        C3776k c3776k = (C3776k) this.$fetchResult.element;
        C3729a c3729a = this.$components.element;
        C3795g c3795g = this.$request;
        Object obj2 = this.$mappedData;
        C3799k c3799k = this.$options.element;
        InterfaceC3730b interfaceC3730b = this.$eventListener;
        this.label = 1;
        Object objM16292h = engineInterceptor.m16292h(c3776k, c3729a, c3795g, obj2, c3799k, interfaceC3730b, this);
        return objM16292h == coroutine_suspended ? coroutine_suspended : objM16292h;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super EngineInterceptor.C3778b> continuation) {
        return ((EngineInterceptor$execute$executeResult$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
