package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m57991d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$z;", "VH", "Landroidx/paging/LoadType;", "loadType", "Landroidx/paging/p;", "loadState", "", "invoke", "(Landroidx/paging/LoadType;Landroidx/paging/p;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class PagedListAdapter$withLoadStateHeaderAndFooter$1 extends Lambda implements Function2<LoadType, AbstractC2397p, Unit> {
    final /* synthetic */ AbstractC2400q $footer;
    final /* synthetic */ AbstractC2400q $header;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedListAdapter$withLoadStateHeaderAndFooter$1(AbstractC2400q abstractC2400q, AbstractC2400q abstractC2400q2) {
        super(2);
        this.$header = abstractC2400q;
        this.$footer = abstractC2400q2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(LoadType loadType, AbstractC2397p abstractC2397p) {
        invoke2(loadType, abstractC2397p);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull LoadType loadType, @NotNull AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        if (loadType == LoadType.PREPEND) {
            this.$header.m11316N(loadState);
        } else if (loadType == LoadType.APPEND) {
            this.$footer.m11316N(loadState);
        }
    }
}
