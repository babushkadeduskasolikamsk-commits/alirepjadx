package tw;

import android.view.View;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tw.a */
/* loaded from: classes4.dex */
public final class C21947a {

    /* renamed from: a */
    public final LazyColumnStickyLayoutManager f65333a;

    /* renamed from: b */
    public int f65334b;

    /* renamed from: c */
    public int f65335c;

    public C21947a(LazyColumnStickyLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.f65333a = layoutManager;
        this.f65334b = -1;
    }

    /* renamed from: a */
    public final int m70080a() {
        return this.f65334b;
    }

    /* renamed from: b */
    public final int m70081b() {
        return this.f65335c;
    }

    /* renamed from: c */
    public final void m70082c() {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65333a;
        this.f65335c = 0;
        this.f65334b = -1;
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i11);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            if (!lazyColumnStickyLayoutManager.m32693c0(childAt)) {
                this.f65335c = lazyColumnStickyLayoutManager.m32691a0(childAt);
                this.f65334b = lazyColumnStickyLayoutManager.getPosition(childAt);
                return;
            }
        }
    }
}
