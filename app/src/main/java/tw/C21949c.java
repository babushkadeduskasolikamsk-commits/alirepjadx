package tw;

import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import com.fusion.engine.utils.InterfaceC8669m;
import com.fusion.nodes.standard.C8844g;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.LazyListData$partOf$1;
import ea0.C14208h;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tw.c */
/* loaded from: classes4.dex */
public final class C21949c extends LazyListAdapter {

    /* renamed from: l */
    public C8846i f65339l;

    /* renamed from: m */
    public int f65340m;

    /* renamed from: n */
    public int f65341n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21949c(RecyclerView recyclerView, FusionView fusionView, C14208h fusionLogger, InterfaceC8669m idsHolder, Boolean bool) {
        super(recyclerView, fusionView, fusionLogger, idsHolder, bool);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(fusionLogger, "fusionLogger");
        Intrinsics.checkNotNullParameter(idsHolder, "idsHolder");
        this.f65339l = m32649P();
        this.f65340m = m70087X();
        this.f65341n = m70089Z();
    }

    /* renamed from: X */
    public final int m70087X() {
        int iM33330l = this.f65339l.m33330l();
        for (int i11 = 0; i11 < iM33330l; i11++) {
            if (!m70091b0(i11)) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Y */
    public final int m70088Y() {
        return this.f65340m;
    }

    /* renamed from: Z */
    public final int m70089Z() {
        int iM33330l = this.f65339l.m33330l();
        do {
            iM33330l--;
            if (-1 >= iM33330l) {
                return -1;
            }
        } while (m70091b0(iM33330l));
        return iM33330l;
    }

    /* renamed from: a0 */
    public final int m70090a0() {
        return this.f65341n;
    }

    /* renamed from: b0 */
    public final boolean m70091b0(int i11) {
        if (this.f65339l.isEmpty()) {
            return false;
        }
        C8846i c8846i = this.f65339l;
        if (i11 < 0) {
            throw new IllegalArgumentException("Index " + i11 + " can't be negative.");
        }
        int iM33311h = i11;
        for (C8844g c8844g : c8846i.m33329k()) {
            if (iM33311h < c8844g.m33311h()) {
                return c8844g.m33313j();
            }
            iM33311h -= c8844g.m33311h();
        }
        throw new IllegalArgumentException("Index " + i11 + " is invalid. Parts: " + CollectionsKt.joinToString$default(c8846i.m33329k(), null, null, null, 0, null, LazyListData$partOf$1.INSTANCE, 31, null));
    }

    /* renamed from: c0 */
    public final void m70092c0() {
        if (this.f65339l == m32649P()) {
            return;
        }
        this.f65339l = m32649P();
        this.f65340m = m70087X();
        this.f65341n = m70089Z();
    }
}
