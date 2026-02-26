package ru.aliexpress.mixer.experimental.viewModel;

import he0.C15111b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00060\u0001R\u00020\u0002*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lru/aliexpress/mixer/experimental/viewModel/WidgetControllersManager$b;", "Lru/aliexpress/mixer/experimental/viewModel/WidgetControllersManager;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lru/aliexpress/mixer/experimental/viewModel/WidgetControllersManager$b;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$updateTemplate$4$1", m58029f = "WidgetControllersManager.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class WidgetControllersManager$updateTemplate$4$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super WidgetControllersManager.C20940b>, Object> {
    final /* synthetic */ Function3<C15111b, Duration, Exception, Unit> $measureResultConsumer;
    final /* synthetic */ C15111b $rootWidget;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WidgetControllersManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WidgetControllersManager$updateTemplate$4$1(WidgetControllersManager widgetControllersManager, C15111b c15111b, Function3<? super C15111b, ? super Duration, ? super Exception, Unit> function3, Continuation<? super WidgetControllersManager$updateTemplate$4$1> continuation) {
        super(2, continuation);
        this.this$0 = widgetControllersManager;
        this.$rootWidget = c15111b;
        this.$measureResultConsumer = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        WidgetControllersManager$updateTemplate$4$1 widgetControllersManager$updateTemplate$4$1 = new WidgetControllersManager$updateTemplate$4$1(this.this$0, this.$rootWidget, this.$measureResultConsumer, continuation);
        widgetControllersManager$updateTemplate$4$1.L$0 = obj;
        return widgetControllersManager$updateTemplate$4$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
        WidgetControllersManager widgetControllersManager = this.this$0;
        return widgetControllersManager.m67141l(interfaceC18448n0, this.$rootWidget, widgetControllersManager.f62131g, this.$measureResultConsumer);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super WidgetControllersManager.C20940b> continuation) {
        return ((WidgetControllersManager$updateTemplate$4$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
