package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager", m58029f = "WidgetControllersManager.kt", m58030i = {0, 0, 0, 0, 1}, m58031l = {480, 198}, m58032m = "updateTemplate", m58033n = {"this", "rootWidget", "measureResultConsumer", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
/* loaded from: classes3.dex */
public final class WidgetControllersManager$updateTemplate$3 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetControllersManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetControllersManager$updateTemplate$3(WidgetControllersManager widgetControllersManager, Continuation<? super WidgetControllersManager$updateTemplate$3> continuation) {
        super(continuation);
        this.this$0 = widgetControllersManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m67138A(null, null, this);
    }
}
