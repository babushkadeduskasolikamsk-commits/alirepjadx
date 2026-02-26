package androidx.paging;

import androidx.paging.AbstractC2397p;
import androidx.paging.AccessorState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006H\n¢\u0006\u0002\b\u0007"}, m57991d2 = {"<anonymous>", "", "Key", "", "Value", "accessorState", "Landroidx/paging/AccessorState;", "invoke"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class RemoteMediatorAccessImpl$retryFailed$1 extends Lambda implements Function1<AccessorState, Unit> {
    final /* synthetic */ List $toBeStarted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteMediatorAccessImpl$retryFailed$1(List list) {
        super(1);
        this.$toBeStarted = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AccessorState accessorState) {
        invoke2(accessorState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull AccessorState accessorState) {
        Intrinsics.checkNotNullParameter(accessorState, "accessorState");
        C2402r c2402rM10929d = accessorState.m10929d();
        boolean z11 = c2402rM10929d.m11326g() instanceof AbstractC2397p.a;
        accessorState.m10927b();
        if (z11) {
            List list = this.$toBeStarted;
            LoadType loadType = LoadType.REFRESH;
            list.add(loadType);
            accessorState.m10932g(loadType, AccessorState.BlockState.UNBLOCKED);
        }
        if (c2402rM10929d.m11324e() instanceof AbstractC2397p.a) {
            if (!z11) {
                this.$toBeStarted.add(LoadType.APPEND);
            }
            accessorState.m10928c(LoadType.APPEND);
        }
        if (c2402rM10929d.m11325f() instanceof AbstractC2397p.a) {
            if (!z11) {
                this.$toBeStarted.add(LoadType.PREPEND);
            }
            accessorState.m10928c(LoadType.PREPEND);
        }
    }
}
