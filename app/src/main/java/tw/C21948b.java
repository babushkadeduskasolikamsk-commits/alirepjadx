package tw;

import android.view.View;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tw.b */
/* loaded from: classes4.dex */
public final class C21948b {

    /* renamed from: a */
    public final LazyColumnStickyLayoutManager f65336a;

    /* renamed from: b */
    public int f65337b;

    /* renamed from: c */
    public int f65338c;

    public C21948b(LazyColumnStickyLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.f65336a = layoutManager;
    }

    /* renamed from: a */
    public final int m70083a() {
        return this.f65337b;
    }

    /* renamed from: b */
    public final int m70084b() {
        return this.f65338c;
    }

    /* renamed from: c */
    public final void m70085c() {
        this.f65337b = 0;
        this.f65338c = 0;
    }

    /* renamed from: d */
    public final void m70086d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65336a;
        if (lazyColumnStickyLayoutManager.m32691a0(view) == this.f65338c) {
            this.f65337b++;
            this.f65338c = lazyColumnStickyLayoutManager.m32685U(view);
        }
    }
}
