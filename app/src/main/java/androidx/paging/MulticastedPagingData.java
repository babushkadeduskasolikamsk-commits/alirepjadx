package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;

/* loaded from: classes3.dex */
public final class MulticastedPagingData {

    /* renamed from: a */
    public final CachedPageEventFlow f8335a;

    /* renamed from: b */
    public final InterfaceC18448n0 f8336b;

    /* renamed from: c */
    public final C2359g0 f8337c;

    public MulticastedPagingData(InterfaceC18448n0 scope, C2359g0 parent, ActiveFlowTracker activeFlowTracker) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f8336b = scope;
        this.f8337c = parent;
        this.f8335a = new CachedPageEventFlow(AbstractC18300f.m58797U(AbstractC18300f.m58800X(parent.m11204a(), new MulticastedPagingData$accumulated$1(this, null)), new MulticastedPagingData$accumulated$2(this, null)), scope);
    }

    /* renamed from: a */
    public final C2359g0 m10989a() {
        return new C2359g0(this.f8335a.m10957e(), this.f8337c.m11205b());
    }

    /* renamed from: b */
    public final Object m10990b(Continuation continuation) {
        Object objM10956d = this.f8335a.m10956d(continuation);
        return objM10956d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM10956d : Unit.INSTANCE;
    }

    /* renamed from: c */
    public final ActiveFlowTracker m10991c() {
        return null;
    }

    public /* synthetic */ MulticastedPagingData(InterfaceC18448n0 interfaceC18448n0, C2359g0 c2359g0, ActiveFlowTracker activeFlowTracker, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18448n0, c2359g0, (i11 & 4) != 0 ? null : activeFlowTracker);
    }
}
