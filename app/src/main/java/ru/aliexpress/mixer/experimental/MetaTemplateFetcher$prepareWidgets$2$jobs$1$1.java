package ru.aliexpress.mixer.experimental;

import ie0.InterfaceC15382a;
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
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Object;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidgets$2$jobs$1$1", m58029f = "MetaTemplateFetcher.kt", m58030i = {}, m58031l = {147}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class MetaTemplateFetcher$prepareWidgets$2$jobs$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Object>, Object> {
    final /* synthetic */ String $moleculeUrl;
    final /* synthetic */ InterfaceC15382a $render;

    /* renamed from: $w */
    final /* synthetic */ WidgetResponse f61988$w;
    int label;
    final /* synthetic */ MetaTemplateFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaTemplateFetcher$prepareWidgets$2$jobs$1$1(MetaTemplateFetcher metaTemplateFetcher, InterfaceC15382a interfaceC15382a, String str, WidgetResponse widgetResponse, Continuation<? super MetaTemplateFetcher$prepareWidgets$2$jobs$1$1> continuation) {
        super(2, continuation);
        this.this$0 = metaTemplateFetcher;
        this.$render = interfaceC15382a;
        this.$moleculeUrl = str;
        this.f61988$w = widgetResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MetaTemplateFetcher$prepareWidgets$2$jobs$1$1(this.this$0, this.$render, this.$moleculeUrl, this.f61988$w, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Object> continuation) {
        return invoke2(interfaceC18448n0, (Continuation<Object>) continuation);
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
        MetaTemplateFetcher metaTemplateFetcher = this.this$0;
        InterfaceC15382a interfaceC15382a = this.$render;
        String str = this.$moleculeUrl;
        String name = this.f61988$w.getName();
        this.label = 1;
        Object objM66921o = metaTemplateFetcher.m66921o(interfaceC15382a, str, name, this);
        return objM66921o == coroutine_suspended ? coroutine_suspended : objM66921o;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<Object> continuation) {
        return ((MetaTemplateFetcher$prepareWidgets$2$jobs$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
