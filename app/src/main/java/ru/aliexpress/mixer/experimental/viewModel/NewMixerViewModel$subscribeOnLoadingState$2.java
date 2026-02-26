package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$subscribeOnLoadingState$2", m58029f = "NewMixerViewModel.kt", m58030i = {}, m58031l = {453}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$subscribeOnLoadingState$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $action;
    int label;
    final /* synthetic */ NewMixerViewModel this$0;

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$subscribeOnLoadingState$2$a */
    public static final class C20937a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ Function1 f62122a;

        public C20937a(Function1 function1) {
            this.f62122a = function1;
        }

        /* renamed from: a */
        public final Object m67127a(boolean z11, Continuation continuation) {
            this.f62122a.invoke(Boxing.boxBoolean(z11));
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m67127a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewMixerViewModel$subscribeOnLoadingState$2(NewMixerViewModel newMixerViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super NewMixerViewModel$subscribeOnLoadingState$2> continuation) {
        super(2, continuation);
        this.this$0 = newMixerViewModel;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NewMixerViewModel$subscribeOnLoadingState$2(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f62115y;
            C20937a c20937a = new C20937a(this.$action);
            this.label = 1;
            if (interfaceC18369w0.mo7947a(c20937a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((NewMixerViewModel$subscribeOnLoadingState$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
