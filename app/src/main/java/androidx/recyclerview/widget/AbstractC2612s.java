package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC2612s {

    /* renamed from: a */
    public final RecyclerView.LayoutManager f9535a;

    /* renamed from: b */
    public int f9536b;

    /* renamed from: c */
    public final Rect f9537c;

    /* renamed from: androidx.recyclerview.widget.s$a */
    public class a extends AbstractC2612s {
        public a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: d */
        public int mo12454d(View view) {
            return this.f9535a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: e */
        public int mo12455e(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f9535a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: f */
        public int mo12456f(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f9535a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: g */
        public int mo12457g(View view) {
            return this.f9535a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: h */
        public int mo12458h() {
            return this.f9535a.getWidth();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: i */
        public int mo12459i() {
            return this.f9535a.getWidth() - this.f9535a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: j */
        public int mo12460j() {
            return this.f9535a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: k */
        public int mo12461k() {
            return this.f9535a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: l */
        public int mo12462l() {
            return this.f9535a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: m */
        public int mo12463m() {
            return this.f9535a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: n */
        public int mo12464n() {
            return (this.f9535a.getWidth() - this.f9535a.getPaddingLeft()) - this.f9535a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: p */
        public int mo12466p(View view) {
            this.f9535a.getTransformedBoundingBox(view, true, this.f9537c);
            return this.f9537c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: q */
        public int mo12467q(View view) {
            this.f9535a.getTransformedBoundingBox(view, true, this.f9537c);
            return this.f9537c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: r */
        public void mo12468r(int i11) {
            this.f9535a.offsetChildrenHorizontal(i11);
        }
    }

    /* renamed from: androidx.recyclerview.widget.s$b */
    public class b extends AbstractC2612s {
        public b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: d */
        public int mo12454d(View view) {
            return this.f9535a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: e */
        public int mo12455e(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f9535a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: f */
        public int mo12456f(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f9535a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: g */
        public int mo12457g(View view) {
            return this.f9535a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: h */
        public int mo12458h() {
            return this.f9535a.getHeight();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: i */
        public int mo12459i() {
            return this.f9535a.getHeight() - this.f9535a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: j */
        public int mo12460j() {
            return this.f9535a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: k */
        public int mo12461k() {
            return this.f9535a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: l */
        public int mo12462l() {
            return this.f9535a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: m */
        public int mo12463m() {
            return this.f9535a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: n */
        public int mo12464n() {
            return (this.f9535a.getHeight() - this.f9535a.getPaddingTop()) - this.f9535a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: p */
        public int mo12466p(View view) {
            this.f9535a.getTransformedBoundingBox(view, true, this.f9537c);
            return this.f9537c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: q */
        public int mo12467q(View view) {
            this.f9535a.getTransformedBoundingBox(view, true, this.f9537c);
            return this.f9537c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC2612s
        /* renamed from: r */
        public void mo12468r(int i11) {
            this.f9535a.offsetChildrenVertical(i11);
        }
    }

    public /* synthetic */ AbstractC2612s(RecyclerView.LayoutManager layoutManager, a aVar) {
        this(layoutManager);
    }

    /* renamed from: a */
    public static AbstractC2612s m12451a(RecyclerView.LayoutManager layoutManager) {
        return new a(layoutManager);
    }

    /* renamed from: b */
    public static AbstractC2612s m12452b(RecyclerView.LayoutManager layoutManager, int i11) {
        if (i11 == 0) {
            return m12451a(layoutManager);
        }
        if (i11 == 1) {
            return m12453c(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: c */
    public static AbstractC2612s m12453c(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager);
    }

    /* renamed from: d */
    public abstract int mo12454d(View view);

    /* renamed from: e */
    public abstract int mo12455e(View view);

    /* renamed from: f */
    public abstract int mo12456f(View view);

    /* renamed from: g */
    public abstract int mo12457g(View view);

    /* renamed from: h */
    public abstract int mo12458h();

    /* renamed from: i */
    public abstract int mo12459i();

    /* renamed from: j */
    public abstract int mo12460j();

    /* renamed from: k */
    public abstract int mo12461k();

    /* renamed from: l */
    public abstract int mo12462l();

    /* renamed from: m */
    public abstract int mo12463m();

    /* renamed from: n */
    public abstract int mo12464n();

    /* renamed from: o */
    public int m12465o() {
        if (Integer.MIN_VALUE == this.f9536b) {
            return 0;
        }
        return mo12464n() - this.f9536b;
    }

    /* renamed from: p */
    public abstract int mo12466p(View view);

    /* renamed from: q */
    public abstract int mo12467q(View view);

    /* renamed from: r */
    public abstract void mo12468r(int i11);

    /* renamed from: s */
    public void m12469s() {
        this.f9536b = mo12464n();
    }

    public AbstractC2612s(RecyclerView.LayoutManager layoutManager) {
        this.f9536b = Integer.MIN_VALUE;
        this.f9537c = new Rect();
        this.f9535a = layoutManager;
    }
}
