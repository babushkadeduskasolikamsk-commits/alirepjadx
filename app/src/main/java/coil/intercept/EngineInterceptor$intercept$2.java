package coil.intercept;

import android.graphics.drawable.Drawable;
import coil.InterfaceC3730b;
import coil.decode.DataSource;
import coil.intercept.EngineInterceptor;
import coil.intercept.InterfaceC3779a;
import coil.memory.MemoryCache;
import coil.request.C3795g;
import coil.request.C3799k;
import coil.request.C3802n;
import coil.util.AbstractC3826j;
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
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcoil/request/n;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcoil/request/n;"}, m57992k = 3, m57993mv = {1, 7, 1})
@DebugMetadata(m58028c = "coil.intercept.EngineInterceptor$intercept$2", m58029f = "EngineInterceptor.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_MAX_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C3802n>, Object> {
    final /* synthetic */ MemoryCache.Key $cacheKey;
    final /* synthetic */ InterfaceC3779a.a $chain;
    final /* synthetic */ InterfaceC3730b $eventListener;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ C3799k $options;
    final /* synthetic */ C3795g $request;
    int label;
    final /* synthetic */ EngineInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(EngineInterceptor engineInterceptor, C3795g c3795g, Object obj, C3799k c3799k, InterfaceC3730b interfaceC3730b, MemoryCache.Key key, InterfaceC3779a.a aVar, Continuation<? super EngineInterceptor$intercept$2> continuation) {
        super(2, continuation);
        this.this$0 = engineInterceptor;
        this.$request = c3795g;
        this.$mappedData = obj;
        this.$options = c3799k;
        this.$eventListener = interfaceC3730b;
        this.$cacheKey = key;
        this.$chain = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM16293i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            EngineInterceptor engineInterceptor = this.this$0;
            C3795g c3795g = this.$request;
            Object obj2 = this.$mappedData;
            C3799k c3799k = this.$options;
            InterfaceC3730b interfaceC3730b = this.$eventListener;
            this.label = 1;
            objM16293i = engineInterceptor.m16293i(c3795g, obj2, c3799k, interfaceC3730b, this);
            if (objM16293i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM16293i = obj;
        }
        EngineInterceptor.C3778b c3778b = (EngineInterceptor.C3778b) objM16293i;
        boolean zM60693h = this.this$0.f12878c.m60693h(this.$cacheKey, this.$request, c3778b);
        Drawable drawableM16300e = c3778b.m16300e();
        C3795g c3795g2 = this.$request;
        DataSource dataSourceM16298c = c3778b.m16298c();
        MemoryCache.Key key = this.$cacheKey;
        if (!zM60693h) {
            key = null;
        }
        return new C3802n(drawableM16300e, c3795g2, dataSourceM16298c, key, c3778b.m16299d(), c3778b.m16301f(), AbstractC3826j.m16548s(this.$chain));
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super C3802n> continuation) {
        return ((EngineInterceptor$intercept$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
