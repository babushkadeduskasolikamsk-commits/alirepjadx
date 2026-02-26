package androidx.paging;

import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.InterfaceC2609p;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.paging.w */
/* loaded from: classes3.dex */
public abstract class AbstractC2412w {

    /* renamed from: androidx.paging.w$a */
    public static final class a extends AbstractC2602i.b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC2410v f8604a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC2410v f8605b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC2602i.f f8606c;

        /* renamed from: d */
        public final /* synthetic */ int f8607d;

        /* renamed from: e */
        public final /* synthetic */ int f8608e;

        public a(InterfaceC2410v interfaceC2410v, InterfaceC2410v interfaceC2410v2, AbstractC2602i.f fVar, int i11, int i12) {
            this.f8604a = interfaceC2410v;
            this.f8605b = interfaceC2410v2;
            this.f8606c = fVar;
            this.f8607d = i11;
            this.f8608e = i12;
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.b
        /* renamed from: a */
        public boolean mo11343a(int i11, int i12) {
            Object objMo11093i = this.f8604a.mo11093i(i11);
            Object objMo11093i2 = this.f8605b.mo11093i(i12);
            if (objMo11093i == objMo11093i2) {
                return true;
            }
            return this.f8606c.mo12371a(objMo11093i, objMo11093i2);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.b
        /* renamed from: b */
        public boolean mo11344b(int i11, int i12) {
            Object objMo11093i = this.f8604a.mo11093i(i11);
            Object objMo11093i2 = this.f8605b.mo11093i(i12);
            if (objMo11093i == objMo11093i2) {
                return true;
            }
            return this.f8606c.mo12372b(objMo11093i, objMo11093i2);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.b
        /* renamed from: c */
        public Object mo11345c(int i11, int i12) {
            Object objMo11093i = this.f8604a.mo11093i(i11);
            Object objMo11093i2 = this.f8605b.mo11093i(i12);
            return objMo11093i == objMo11093i2 ? Boolean.TRUE : this.f8606c.m12373c(objMo11093i, objMo11093i2);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.b
        /* renamed from: d */
        public int mo11346d() {
            return this.f8608e;
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.b
        /* renamed from: e */
        public int mo11347e() {
            return this.f8607d;
        }
    }

    /* renamed from: a */
    public static final C2408u m11340a(InterfaceC2410v computeDiff, InterfaceC2410v newList, AbstractC2602i.f diffCallback) {
        Intrinsics.checkNotNullParameter(computeDiff, "$this$computeDiff");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        a aVar = new a(computeDiff, newList, diffCallback, computeDiff.mo11086b(), newList.mo11086b());
        boolean z11 = true;
        AbstractC2602i.e eVarM12355c = AbstractC2602i.m12355c(aVar, true);
        Intrinsics.checkNotNullExpressionValue(eVarM12355c, "DiffUtil.calculateDiff(\n…    },\n        true\n    )");
        Iterable iterableUntil = RangesKt.until(0, computeDiff.mo11086b());
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            z11 = false;
        } else {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (eVarM12355c.m12366b(((IntIterator) it).nextInt()) != -1) {
                    break;
                }
            }
            z11 = false;
        }
        return new C2408u(eVarM12355c, z11);
    }

    /* renamed from: b */
    public static final void m11341b(InterfaceC2410v dispatchDiff, InterfaceC2609p callback, InterfaceC2410v newList, C2408u diffResult) {
        Intrinsics.checkNotNullParameter(dispatchDiff, "$this$dispatchDiff");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        if (diffResult.m11339b()) {
            C2414x.f8609a.m11348a(dispatchDiff, newList, callback, diffResult);
        } else {
            C2355f.f8503a.m11197b(callback, dispatchDiff, newList);
        }
    }

    /* renamed from: c */
    public static final int m11342c(InterfaceC2410v transformAnchorIndex, C2408u diffResult, InterfaceC2410v newList, int i11) {
        int iM12366b;
        Intrinsics.checkNotNullParameter(transformAnchorIndex, "$this$transformAnchorIndex");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        Intrinsics.checkNotNullParameter(newList, "newList");
        if (!diffResult.m11339b()) {
            return RangesKt.coerceIn(i11, (ClosedRange<Integer>) RangesKt.until(0, newList.getSize()));
        }
        int iMo11088d = i11 - transformAnchorIndex.mo11088d();
        int iMo11086b = transformAnchorIndex.mo11086b();
        if (iMo11088d >= 0 && iMo11086b > iMo11088d) {
            for (int i12 = 0; i12 <= 29; i12++) {
                int i13 = ((i12 / 2) * (i12 % 2 == 1 ? -1 : 1)) + iMo11088d;
                if (i13 >= 0 && i13 < transformAnchorIndex.mo11086b() && (iM12366b = diffResult.m11338a().m12366b(i13)) != -1) {
                    return iM12366b + newList.mo11088d();
                }
            }
        }
        return RangesKt.coerceIn(i11, (ClosedRange<Integer>) RangesKt.until(0, newList.getSize()));
    }
}
