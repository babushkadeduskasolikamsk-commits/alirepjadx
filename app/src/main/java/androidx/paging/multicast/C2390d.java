package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import androidx.paging.multicast.InterfaceC2387a;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.multicast.d */
/* loaded from: classes3.dex */
public final class C2390d implements InterfaceC2387a {
    @Override // androidx.paging.multicast.InterfaceC2387a
    /* renamed from: a */
    public void mo11281a(ChannelManager.AbstractC2380b.b.c item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // androidx.paging.multicast.InterfaceC2387a
    /* renamed from: b */
    public Collection mo11282b() {
        List list = Collections.EMPTY_LIST;
        Intrinsics.checkNotNullExpressionValue(list, "Collections.emptyList()");
        return list;
    }

    @Override // androidx.paging.multicast.InterfaceC2387a
    public boolean isEmpty() {
        return InterfaceC2387a.a.m11283a(this);
    }
}
