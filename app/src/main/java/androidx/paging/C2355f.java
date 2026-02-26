package androidx.paging;

import androidx.recyclerview.widget.InterfaceC2609p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.paging.f */
/* loaded from: classes3.dex */
public final class C2355f {

    /* renamed from: a */
    public static final C2355f f8503a = new C2355f();

    /* renamed from: a */
    public final void m11196a(InterfaceC2609p interfaceC2609p, int i11, int i12, int i13, int i14, Object obj) {
        int i15 = i11 - i13;
        if (i15 > 0) {
            interfaceC2609p.mo11352c(i13, i15, obj);
        }
        int i16 = i14 - i12;
        if (i16 > 0) {
            interfaceC2609p.mo11352c(i12, i16, obj);
        }
    }

    /* renamed from: b */
    public final void m11197b(InterfaceC2609p callback, InterfaceC2410v oldList, InterfaceC2410v newList) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        int iMax = Math.max(oldList.mo11088d(), newList.mo11088d());
        int iMin = Math.min(oldList.mo11088d() + oldList.mo11086b(), newList.mo11088d() + newList.mo11086b());
        int i11 = iMin - iMax;
        if (i11 > 0) {
            callback.mo11351b(iMax, i11);
            callback.mo11350a(iMax, i11);
        }
        int iMin2 = Math.min(iMax, iMin);
        int iMax2 = Math.max(iMax, iMin);
        m11196a(callback, iMin2, iMax2, RangesKt.coerceAtMost(oldList.mo11088d(), newList.getSize()), RangesKt.coerceAtMost(oldList.mo11088d() + oldList.mo11086b(), newList.getSize()), DiffingChangePayload.ITEM_TO_PLACEHOLDER);
        m11196a(callback, iMin2, iMax2, RangesKt.coerceAtMost(newList.mo11088d(), oldList.getSize()), RangesKt.coerceAtMost(newList.mo11088d() + newList.mo11086b(), oldList.getSize()), DiffingChangePayload.PLACEHOLDER_TO_ITEM);
        int size = newList.getSize() - oldList.getSize();
        if (size > 0) {
            callback.mo11350a(oldList.getSize(), size);
        } else if (size < 0) {
            callback.mo11351b(oldList.getSize() + size, -size);
        }
    }
}
