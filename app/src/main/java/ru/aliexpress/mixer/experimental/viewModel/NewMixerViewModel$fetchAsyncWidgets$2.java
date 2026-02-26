package ru.aliexpress.mixer.experimental.viewModel;

import fe0.AbstractC14477d;
import he0.C15111b;
import java.util.ArrayList;
import java.util.Iterator;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.data.models.AsyncType;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$fetchAsyncWidgets$2", m58029f = "NewMixerViewModel.kt", m58030i = {}, m58031l = {741}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nNewMixerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$fetchAsyncWidgets$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n766#2:848\n857#2,2:849\n1549#2:851\n1620#2,3:852\n*S KotlinDebug\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$fetchAsyncWidgets$2\n*L\n740#1:848\n740#1:849,2\n741#1:851\n741#1:852,3\n*E\n"})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$fetchAsyncWidgets$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super List<? extends Unit>>, Object> {
    final /* synthetic */ C15111b $currentRoot;
    final /* synthetic */ MixerRequestMeta $requestMeta;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NewMixerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMixerViewModel$fetchAsyncWidgets$2(C15111b c15111b, NewMixerViewModel newMixerViewModel, MixerRequestMeta mixerRequestMeta, Continuation<? super NewMixerViewModel$fetchAsyncWidgets$2> continuation) {
        super(2, continuation);
        this.$currentRoot = c15111b;
        this.this$0 = newMixerViewModel;
        this.$requestMeta = mixerRequestMeta;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NewMixerViewModel$fetchAsyncWidgets$2 newMixerViewModel$fetchAsyncWidgets$2 = new NewMixerViewModel$fetchAsyncWidgets$2(this.$currentRoot, this.this$0, this.$requestMeta, continuation);
        newMixerViewModel$fetchAsyncWidgets$2.L$0 = obj;
        return newMixerViewModel$fetchAsyncWidgets$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super List<? extends Unit>> continuation) {
        return invoke2(interfaceC18448n0, (Continuation<? super List<Unit>>) continuation);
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
        InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
        List listM50961a = AbstractC14477d.m50961a(this.$currentRoot);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listM50961a) {
            if (((C15111b) obj2).m52811f() != AsyncType.Disabled) {
                arrayList.add(obj2);
            }
        }
        NewMixerViewModel newMixerViewModel = this.this$0;
        MixerRequestMeta mixerRequestMeta = this.$requestMeta;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC18431j.m59114b(interfaceC18448n0, null, null, new NewMixerViewModel$fetchAsyncWidgets$2$1$1(newMixerViewModel, mixerRequestMeta, (C15111b) it.next(), null), 3, null));
        }
        this.label = 1;
        Object objM58186a = AwaitKt.m58186a(arrayList2, this);
        return objM58186a == coroutine_suspended ? coroutine_suspended : objM58186a;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super List<Unit>> continuation) {
        return ((NewMixerViewModel$fetchAsyncWidgets$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
