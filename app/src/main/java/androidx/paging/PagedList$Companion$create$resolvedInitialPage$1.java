package androidx.paging;

import androidx.paging.AbstractC2345b1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "K", "T", "Lkotlinx/coroutines/n0;", "Landroidx/paging/b1$b$b;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", m58029f = "PagedList.kt", m58030i = {}, m58031l = {183}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class PagedList$Companion$create$resolvedInitialPage$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC2345b1.b.C23503b>, Object> {
    final /* synthetic */ AbstractC2345b1 $pagingSource;
    final /* synthetic */ Ref.ObjectRef $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedList$Companion$create$resolvedInitialPage$1(AbstractC2345b1 abstractC2345b1, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.$pagingSource = abstractC2345b1;
        this.$params = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new PagedList$Companion$create$resolvedInitialPage$1(this.$pagingSource, this.$params, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super AbstractC2345b1.b.C23503b> continuation) {
        return ((PagedList$Companion$create$resolvedInitialPage$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC2345b1 abstractC2345b1 = this.$pagingSource;
            AbstractC2345b1.a.d dVar = (AbstractC2345b1.a.d) this.$params.element;
            this.label = 1;
            obj = abstractC2345b1.mo10985f(dVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AbstractC2345b1.b bVar = (AbstractC2345b1.b) obj;
        if (bVar instanceof AbstractC2345b1.b.C23503b) {
            return (AbstractC2345b1.b.C23503b) bVar;
        }
        if (bVar instanceof AbstractC2345b1.b.a) {
            throw ((AbstractC2345b1.b.a) bVar).m11173a();
        }
        throw new NoWhenBranchMatchedException();
    }
}
