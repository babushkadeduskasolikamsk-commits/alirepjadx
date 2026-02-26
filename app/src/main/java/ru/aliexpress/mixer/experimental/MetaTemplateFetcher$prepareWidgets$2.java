package ru.aliexpress.mixer.experimental;

import ie0.InterfaceC15382a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18468s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import ru.aliexpress.mixer.experimental.data.models.WidgetType;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidgets$2", m58029f = "MetaTemplateFetcher.kt", m58030i = {}, m58031l = {150}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMetaTemplateFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaTemplateFetcher.kt\nru/aliexpress/mixer/experimental/MetaTemplateFetcher$prepareWidgets$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1603#2,9:181\n1855#2:190\n1856#2:192\n1612#2:193\n1#3:191\n*S KotlinDebug\n*F\n+ 1 MetaTemplateFetcher.kt\nru/aliexpress/mixer/experimental/MetaTemplateFetcher$prepareWidgets$2\n*L\n143#1:181,9\n143#1:190\n143#1:192\n143#1:193\n143#1:191\n*E\n"})
/* loaded from: classes3.dex */
public final class MetaTemplateFetcher$prepareWidgets$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super List<? extends Object>>, Object> {
    final /* synthetic */ List<WidgetResponse> $widgets;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MetaTemplateFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaTemplateFetcher$prepareWidgets$2(List<WidgetResponse> list, MetaTemplateFetcher metaTemplateFetcher, Continuation<? super MetaTemplateFetcher$prepareWidgets$2> continuation) {
        super(2, continuation);
        this.$widgets = list;
        this.this$0 = metaTemplateFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MetaTemplateFetcher$prepareWidgets$2 metaTemplateFetcher$prepareWidgets$2 = new MetaTemplateFetcher$prepareWidgets$2(this.$widgets, this.this$0, continuation);
        metaTemplateFetcher$prepareWidgets$2.L$0 = obj;
        return metaTemplateFetcher$prepareWidgets$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MetaTemplateFetcher metaTemplateFetcher;
        String moleculeUrl;
        InterfaceC15382a interfaceC15382aM53427a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            List<WidgetResponse> list = this.$widgets;
            MetaTemplateFetcher metaTemplateFetcher2 = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (WidgetResponse widgetResponse : list) {
                WidgetResponse.StaticProps staticProps = widgetResponse.getStaticProps();
                InterfaceC18468s0 interfaceC18468s0M59114b = null;
                if (staticProps == null || (moleculeUrl = staticProps.getMoleculeUrl()) == null || (interfaceC15382aM53427a = metaTemplateFetcher2.f61982c.m53427a(WidgetType.FUSION)) == null) {
                    metaTemplateFetcher = metaTemplateFetcher2;
                } else {
                    metaTemplateFetcher = metaTemplateFetcher2;
                    interfaceC18468s0M59114b = AbstractC18431j.m59114b(interfaceC18448n0, null, null, new MetaTemplateFetcher$prepareWidgets$2$jobs$1$1(metaTemplateFetcher2, interfaceC15382aM53427a, moleculeUrl, widgetResponse, null), 3, null);
                }
                if (interfaceC18468s0M59114b != null) {
                    arrayList.add(interfaceC18468s0M59114b);
                }
                metaTemplateFetcher2 = metaTemplateFetcher;
            }
            this.label = 1;
            obj = AwaitKt.m58186a(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return CollectionsKt.filterNotNull((Iterable) obj);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super List<? extends Object>> continuation) {
        return ((MetaTemplateFetcher$prepareWidgets$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
