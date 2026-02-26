package fusion.biz.yandexMap.runtime;

import java.util.Map;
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
import uy.AbstractC22301e;
import uy.C22302f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "fusion.biz.yandexMap.runtime.YandexMapNode$onMapWindowSizeChanged$1", m58029f = "YandexMapNode.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class YandexMapNode$onMapWindowSizeChanged$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, AbstractC22301e.b.C23849b> $eventParams;
    int label;
    final /* synthetic */ YandexMapNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YandexMapNode$onMapWindowSizeChanged$1(YandexMapNode yandexMapNode, Map<String, AbstractC22301e.b.C23849b> map, Continuation<? super YandexMapNode$onMapWindowSizeChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = yandexMapNode;
        this.$eventParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new YandexMapNode$onMapWindowSizeChanged$1(this.this$0, this.$eventParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C22302f c22302f = this.this$0.f43079s;
        if (c22302f != null) {
            c22302f.m71180c(this.$eventParams);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((YandexMapNode$onMapWindowSizeChanged$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
