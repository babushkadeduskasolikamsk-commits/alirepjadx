package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import androidx.paging.multicast.InterfaceC2387a;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.paging.multicast.b */
/* loaded from: classes3.dex */
public final class C2388b implements InterfaceC2387a {

    /* renamed from: a */
    public final ArrayDeque f8575a;

    /* renamed from: b */
    public final int f8576b;

    public C2388b(int i11) {
        this.f8576b = i11;
        this.f8575a = new ArrayDeque(RangesKt.coerceAtMost(i11, 10));
    }

    @Override // androidx.paging.multicast.InterfaceC2387a
    /* renamed from: a */
    public void mo11281a(ChannelManager.AbstractC2380b.b.c item) {
        Intrinsics.checkNotNullParameter(item, "item");
        while (mo11282b().size() >= this.f8576b) {
            mo11282b().pollFirst();
        }
        mo11282b().offerLast(item);
    }

    @Override // androidx.paging.multicast.InterfaceC2387a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ArrayDeque mo11282b() {
        return this.f8575a;
    }

    @Override // androidx.paging.multicast.InterfaceC2387a
    public boolean isEmpty() {
        return InterfaceC2387a.a.m11283a(this);
    }
}
