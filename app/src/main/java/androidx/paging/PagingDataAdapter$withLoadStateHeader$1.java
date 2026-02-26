package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m57991d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$z;", "VH", "Landroidx/paging/d;", "loadStates", "", "invoke", "(Landroidx/paging/d;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class PagingDataAdapter$withLoadStateHeader$1 extends Lambda implements Function1<C2349d, Unit> {
    final /* synthetic */ AbstractC2400q $header;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagingDataAdapter$withLoadStateHeader$1(AbstractC2400q abstractC2400q) {
        super(1);
        this.$header = abstractC2400q;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2349d c2349d) {
        invoke2(c2349d);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull C2349d loadStates) {
        Intrinsics.checkNotNullParameter(loadStates, "loadStates");
        this.$header.m11316N(loadStates.m11182d());
    }
}
