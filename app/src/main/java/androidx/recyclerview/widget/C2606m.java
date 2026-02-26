package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: classes.dex */
public class C2606m extends RecyclerView.AbstractC2580v {

    /* renamed from: k */
    public PointF f9516k;

    /* renamed from: l */
    public final DisplayMetrics f9517l;

    /* renamed from: n */
    public float f9519n;

    /* renamed from: i */
    public final LinearInterpolator f9514i = new LinearInterpolator();

    /* renamed from: j */
    public final DecelerateInterpolator f9515j = new DecelerateInterpolator();

    /* renamed from: m */
    public boolean f9518m = false;

    /* renamed from: o */
    public int f9520o = 0;

    /* renamed from: p */
    public int f9521p = 0;

    public C2606m(Context context) {
        this.f9517l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: A */
    public final float m12418A() {
        if (!this.f9518m) {
            this.f9519n = mo12424v(this.f9517l);
            this.f9518m = true;
        }
        return this.f9519n;
    }

    /* renamed from: B */
    public int mo12419B() {
        PointF pointF = this.f9516k;
        if (pointF == null) {
            return 0;
        }
        float f11 = pointF.y;
        if (f11 == 0.0f) {
            return 0;
        }
        return f11 > 0.0f ? 1 : -1;
    }

    /* renamed from: C */
    public void m12420C(RecyclerView.AbstractC2580v.a aVar) {
        PointF pointFMo12049a = mo12049a(m12054f());
        if (pointFMo12049a == null || (pointFMo12049a.x == 0.0f && pointFMo12049a.y == 0.0f)) {
            aVar.m12068b(m12054f());
            m12066r();
            return;
        }
        m12057i(pointFMo12049a);
        this.f9516k = pointFMo12049a;
        this.f9520o = (int) (pointFMo12049a.x * 10000.0f);
        this.f9521p = (int) (pointFMo12049a.y * 10000.0f);
        aVar.m12070d((int) (this.f9520o * 1.2f), (int) (this.f9521p * 1.2f), (int) (mo12426x(10000) * 1.2f), this.f9514i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
    /* renamed from: l */
    public void mo12060l(int i11, int i12, RecyclerView.C2581w c2581w, RecyclerView.AbstractC2580v.a aVar) {
        if (m12051c() == 0) {
            m12066r();
            return;
        }
        this.f9520o = m12427y(this.f9520o, i11);
        int iM12427y = m12427y(this.f9521p, i12);
        this.f9521p = iM12427y;
        if (this.f9520o == 0 && iM12427y == 0) {
            m12420C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
    /* renamed from: m */
    public void mo12061m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
    /* renamed from: n */
    public void mo12062n() {
        this.f9521p = 0;
        this.f9520o = 0;
        this.f9516k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
    /* renamed from: o */
    public void mo12063o(View view, RecyclerView.C2581w c2581w, RecyclerView.AbstractC2580v.a aVar) {
        int iMo12422t = mo12422t(view, mo12428z());
        int iMo12423u = mo12423u(view, mo12419B());
        int iM12425w = m12425w((int) Math.sqrt((iMo12422t * iMo12422t) + (iMo12423u * iMo12423u)));
        if (iM12425w > 0) {
            aVar.m12070d(-iMo12422t, -iMo12423u, iM12425w, this.f9515j);
        }
    }

    /* renamed from: s */
    public int mo12421s(int i11, int i12, int i13, int i14, int i15) {
        if (i15 == -1) {
            return i13 - i11;
        }
        if (i15 != 0) {
            if (i15 == 1) {
                return i14 - i12;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i16 = i13 - i11;
        if (i16 > 0) {
            return i16;
        }
        int i17 = i14 - i12;
        if (i17 < 0) {
            return i17;
        }
        return 0;
    }

    /* renamed from: t */
    public int mo12422t(View view, int i11) {
        RecyclerView.LayoutManager layoutManagerM12053e = m12053e();
        if (layoutManagerM12053e == null || !layoutManagerM12053e.canScrollHorizontally()) {
            return 0;
        }
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        return mo12421s(layoutManagerM12053e.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) c2571m).leftMargin, layoutManagerM12053e.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin, layoutManagerM12053e.getPaddingLeft(), layoutManagerM12053e.getWidth() - layoutManagerM12053e.getPaddingRight(), i11);
    }

    /* renamed from: u */
    public int mo12423u(View view, int i11) {
        RecyclerView.LayoutManager layoutManagerM12053e = m12053e();
        if (layoutManagerM12053e == null || !layoutManagerM12053e.canScrollVertically()) {
            return 0;
        }
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        return mo12421s(layoutManagerM12053e.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) c2571m).topMargin, layoutManagerM12053e.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin, layoutManagerM12053e.getPaddingTop(), layoutManagerM12053e.getHeight() - layoutManagerM12053e.getPaddingBottom(), i11);
    }

    /* renamed from: v */
    public float mo12424v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: w */
    public int m12425w(int i11) {
        return (int) Math.ceil(mo12426x(i11) / 0.3356d);
    }

    /* renamed from: x */
    public int mo12426x(int i11) {
        return (int) Math.ceil(Math.abs(i11) * m12418A());
    }

    /* renamed from: y */
    public final int m12427y(int i11, int i12) {
        int i13 = i11 - i12;
        if (i11 * i13 <= 0) {
            return 0;
        }
        return i13;
    }

    /* renamed from: z */
    public int mo12428z() {
        PointF pointF = this.f9516k;
        if (pointF == null) {
            return 0;
        }
        float f11 = pointF.x;
        if (f11 == 0.0f) {
            return 0;
        }
        return f11 > 0.0f ? 1 : -1;
    }
}
