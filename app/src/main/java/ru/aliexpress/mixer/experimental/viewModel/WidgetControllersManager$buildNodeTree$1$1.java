package ru.aliexpress.mixer.experimental.viewModel;

import he0.C15111b;
import ie0.InterfaceC15382a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20931i;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager$buildNodeTree$1$1", m58029f = "WidgetControllersManager.kt", m58030i = {0}, m58031l = {371}, m58032m = "invokeSuspend", m58033n = {"defaultKey"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nWidgetControllersManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetControllersManager.kt\nru/aliexpress/mixer/experimental/viewModel/WidgetControllersManager$buildNodeTree$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,474:1\n1#2:475\n*E\n"})
/* loaded from: classes3.dex */
public final class WidgetControllersManager$buildNodeTree$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<C15111b, Duration, Exception, Unit> $measurer;
    final /* synthetic */ WidgetControllersManager.C20940b $node;
    final /* synthetic */ InterfaceC15382a $preRender;
    final /* synthetic */ long $start;
    final /* synthetic */ C15111b $widget;
    Object L$0;
    int label;
    final /* synthetic */ WidgetControllersManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WidgetControllersManager$buildNodeTree$1$1(WidgetControllersManager.C20940b c20940b, InterfaceC15382a interfaceC15382a, C15111b c15111b, WidgetControllersManager widgetControllersManager, Function3<? super C15111b, ? super Duration, ? super Exception, Unit> function3, long j11, Continuation<? super WidgetControllersManager$buildNodeTree$1$1> continuation) {
        super(2, continuation);
        this.$node = c20940b;
        this.$preRender = interfaceC15382a;
        this.$widget = c15111b;
        this.this$0 = widgetControllersManager;
        this.$measurer = function3;
        this.$start = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new WidgetControllersManager$buildNodeTree$1$1(this.$node, this.$preRender, this.$widget, this.this$0, this.$measurer, this.$start, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        InterfaceC20933k.b bVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC20933k.b bVar2 = new InterfaceC20933k.b(this.$node.m67159c());
            InterfaceC15382a interfaceC15382a = this.$preRender;
            C15111b c15111b = this.$widget;
            NewMixerViewModel newMixerViewModel = this.this$0.f62126b;
            this.L$0 = bVar2;
            this.label = 1;
            Object objMo53425a = interfaceC15382a.mo53425a(c15111b, newMixerViewModel, this);
            if (objMo53425a == coroutine_suspended) {
                return coroutine_suspended;
            }
            bVar = bVar2;
            obj = objMo53425a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (InterfaceC20933k.b) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC20931i interfaceC20931i = (InterfaceC20931i) obj;
        InterfaceC20930h interfaceC20930hMo57795c = interfaceC20931i.mo57795c(this.this$0.f62132h, this.this$0);
        this.$node.m67161e(interfaceC20931i, interfaceC20930hMo57795c);
        if (interfaceC20930hMo57795c != null) {
            this.this$0.f62135k.put(bVar, interfaceC20930hMo57795c);
        }
        this.$measurer.invoke(this.$widget, Duration.m75654boximpl(TimeSource.Monotonic.ValueTimeMark.m75773elapsedNowUwyO8pc(this.$start)), null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((WidgetControllersManager$buildNodeTree$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
