package androidx.paging;

import androidx.paging.AccessorState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"", "Key", "Value", "Landroidx/paging/AccessorState$a;", "it", "", "invoke", "(Landroidx/paging/AccessorState$a;)Z", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
final class AccessorState$clearPendingRequest$1 extends Lambda implements Function1<AccessorState.C2269a, Boolean> {
    final /* synthetic */ LoadType $loadType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessorState$clearPendingRequest$1(LoadType loadType) {
        super(1);
        this.$loadType = loadType;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(AccessorState.C2269a c2269a) {
        return Boolean.valueOf(invoke2(c2269a));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2(@NotNull AccessorState.C2269a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m10933a() == this.$loadType;
    }
}
