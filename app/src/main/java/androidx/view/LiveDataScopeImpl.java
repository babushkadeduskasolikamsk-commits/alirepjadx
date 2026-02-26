package androidx.view;

import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class LiveDataScopeImpl implements InterfaceC2184z {

    /* renamed from: a */
    public final CoroutineContext f7756a;

    @Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
    @DebugMetadata(m58028c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", m58029f = "CoroutineLiveData.kt", m58030i = {}, m58031l = {GetShortUrlCallback.OTHER_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: androidx.lifecycle.LiveDataScopeImpl$emit$2 */
    public static final class C21262 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21262(Object obj, Continuation<? super C21262> continuation) {
            super(2, continuation);
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LiveDataScopeImpl.this.new C21262(this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LiveDataScopeImpl.this.m10291a();
                this.label = 1;
                throw null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LiveDataScopeImpl.this.m10291a();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C21262) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LiveDataScopeImpl(AbstractC2146f target, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7756a = context.plus(C18527z0.m59438c().mo57683w0());
    }

    /* renamed from: a */
    public final AbstractC2146f m10291a() {
        return null;
    }

    @Override // androidx.view.InterfaceC2184z
    public Object emit(Object obj, Continuation continuation) {
        Object objM58946g = AbstractC18380h.m58946g(this.f7756a, new C21262(obj, null), continuation);
        return objM58946g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58946g : Unit.INSTANCE;
    }
}
