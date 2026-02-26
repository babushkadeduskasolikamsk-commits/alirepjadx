package androidx.paging;

import androidx.paging.multicast.Multicaster;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class CachedPageEventFlow {

    /* renamed from: a */
    public final FlattenedPageController f8289a;

    /* renamed from: b */
    public final AtomicBoolean f8290b;

    /* renamed from: c */
    public final Multicaster f8291c;

    /* renamed from: d */
    public final InterfaceC18294d f8292d;

    public CachedPageEventFlow(InterfaceC18294d src, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(scope, "scope");
        FlattenedPageController flattenedPageController = new FlattenedPageController();
        this.f8289a = flattenedPageController;
        this.f8290b = new AtomicBoolean(false);
        this.f8291c = new Multicaster(scope, 0, AbstractC18300f.m58786J(new CachedPageEventFlow$multicastedSrc$1(this, src, null)), false, new CachedPageEventFlow$multicastedSrc$2(flattenedPageController), true, 8, null);
        this.f8292d = SimpleChannelFlowKt.m11150a(new CachedPageEventFlow$downstreamFlow$1(this, null));
    }

    /* renamed from: d */
    public final Object m10956d(Continuation continuation) {
        Object objM11266g = this.f8291c.m11266g(continuation);
        return objM11266g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11266g : Unit.INSTANCE;
    }

    /* renamed from: e */
    public final InterfaceC18294d m10957e() {
        return this.f8292d;
    }
}
