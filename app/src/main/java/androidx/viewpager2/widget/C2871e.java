package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes.dex */
public final class C2871e extends RecyclerView.AbstractC2575q {

    /* renamed from: a */
    public ViewPager2.AbstractC2861i f10408a;

    /* renamed from: b */
    public final ViewPager2 f10409b;

    /* renamed from: c */
    public final RecyclerView f10410c;

    /* renamed from: d */
    public final LinearLayoutManager f10411d;

    /* renamed from: e */
    public int f10412e;

    /* renamed from: f */
    public int f10413f;

    /* renamed from: g */
    public a f10414g;

    /* renamed from: h */
    public int f10415h;

    /* renamed from: i */
    public int f10416i;

    /* renamed from: j */
    public boolean f10417j;

    /* renamed from: k */
    public boolean f10418k;

    /* renamed from: l */
    public boolean f10419l;

    /* renamed from: m */
    public boolean f10420m;

    /* renamed from: androidx.viewpager2.widget.e$a */
    public static final class a {

        /* renamed from: a */
        public int f10421a;

        /* renamed from: b */
        public float f10422b;

        /* renamed from: c */
        public int f10423c;

        /* renamed from: a */
        public void m13553a() {
            this.f10421a = -1;
            this.f10422b = 0.0f;
            this.f10423c = 0;
        }
    }

    public C2871e(ViewPager2 viewPager2) {
        this.f10409b = viewPager2;
        RecyclerView recyclerView = viewPager2.f10368j;
        this.f10410c = recyclerView;
        this.f10411d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f10414g = new a();
        m13549n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: a */
    public void mo11995a(RecyclerView recyclerView, int i11) {
        if (!(this.f10412e == 1 && this.f10413f == 1) && i11 == 1) {
            m13551p(false);
            return;
        }
        if (m13546k() && i11 == 2) {
            if (this.f10418k) {
                m13540e(2);
                this.f10417j = true;
                return;
            }
            return;
        }
        if (m13546k() && i11 == 0) {
            m13552q();
            if (this.f10418k) {
                a aVar = this.f10414g;
                if (aVar.f10423c == 0) {
                    int i12 = this.f10415h;
                    int i13 = aVar.f10421a;
                    if (i12 != i13) {
                        m13539d(i13);
                    }
                }
            } else {
                int i14 = this.f10414g.f10421a;
                if (i14 != -1) {
                    m13538c(i14, 0.0f, 0);
                }
            }
            m13540e(0);
            m13549n();
        }
        if (this.f10412e == 2 && i11 == 0 && this.f10419l) {
            m13552q();
            a aVar2 = this.f10414g;
            if (aVar2.f10423c == 0) {
                int i15 = this.f10416i;
                int i16 = aVar2.f10421a;
                if (i15 != i16) {
                    if (i16 == -1) {
                        i16 = 0;
                    }
                    m13539d(i16);
                }
                m13540e(0);
                m13549n();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo11996b(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f10418k = r4
            r3.m13552q()
            boolean r0 = r3.f10417j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L37
            r3.f10417j = r2
            if (r6 > 0) goto L1f
            if (r6 != 0) goto L29
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f10409b
            boolean r6 = r6.m13485d()
            if (r5 != r6) goto L29
        L1f:
            androidx.viewpager2.widget.e$a r5 = r3.f10414g
            int r6 = r5.f10423c
            if (r6 == 0) goto L29
            int r5 = r5.f10421a
            int r5 = r5 + r4
            goto L2d
        L29:
            androidx.viewpager2.widget.e$a r5 = r3.f10414g
            int r5 = r5.f10421a
        L2d:
            r3.f10416i = r5
            int r6 = r3.f10415h
            if (r6 == r5) goto L45
            r3.m13539d(r5)
            goto L45
        L37:
            int r5 = r3.f10412e
            if (r5 != 0) goto L45
            androidx.viewpager2.widget.e$a r5 = r3.f10414g
            int r5 = r5.f10421a
            if (r5 != r1) goto L42
            r5 = 0
        L42:
            r3.m13539d(r5)
        L45:
            androidx.viewpager2.widget.e$a r5 = r3.f10414g
            int r6 = r5.f10421a
            if (r6 != r1) goto L4c
            r6 = 0
        L4c:
            float r0 = r5.f10422b
            int r5 = r5.f10423c
            r3.m13538c(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f10414g
            int r6 = r5.f10421a
            int r0 = r3.f10416i
            if (r6 == r0) goto L5d
            if (r0 != r1) goto L6b
        L5d:
            int r5 = r5.f10423c
            if (r5 != 0) goto L6b
            int r5 = r3.f10413f
            if (r5 == r4) goto L6b
            r3.m13540e(r2)
            r3.m13549n()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.C2871e.mo11996b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* renamed from: c */
    public final void m13538c(int i11, float f11, int i12) {
        ViewPager2.AbstractC2861i abstractC2861i = this.f10408a;
        if (abstractC2861i != null) {
            abstractC2861i.mo13522b(i11, f11, i12);
        }
    }

    /* renamed from: d */
    public final void m13539d(int i11) {
        ViewPager2.AbstractC2861i abstractC2861i = this.f10408a;
        if (abstractC2861i != null) {
            abstractC2861i.mo13502c(i11);
        }
    }

    /* renamed from: e */
    public final void m13540e(int i11) {
        if ((this.f10412e == 3 && this.f10413f == 0) || this.f10413f == i11) {
            return;
        }
        this.f10413f = i11;
        ViewPager2.AbstractC2861i abstractC2861i = this.f10408a;
        if (abstractC2861i != null) {
            abstractC2861i.mo13501a(i11);
        }
    }

    /* renamed from: f */
    public final int m13541f() {
        return this.f10411d.findFirstVisibleItemPosition();
    }

    /* renamed from: g */
    public double m13542g() {
        m13552q();
        a aVar = this.f10414g;
        return aVar.f10421a + aVar.f10422b;
    }

    /* renamed from: h */
    public int m13543h() {
        return this.f10413f;
    }

    /* renamed from: i */
    public boolean m13544i() {
        return this.f10420m;
    }

    /* renamed from: j */
    public boolean m13545j() {
        return this.f10413f == 0;
    }

    /* renamed from: k */
    public final boolean m13546k() {
        int i11 = this.f10412e;
        return i11 == 1 || i11 == 4;
    }

    /* renamed from: l */
    public void m13547l() {
        this.f10419l = true;
    }

    /* renamed from: m */
    public void m13548m(int i11, boolean z11) {
        this.f10412e = z11 ? 2 : 3;
        this.f10420m = false;
        boolean z12 = this.f10416i != i11;
        this.f10416i = i11;
        m13540e(2);
        if (z12) {
            m13539d(i11);
        }
    }

    /* renamed from: n */
    public final void m13549n() {
        this.f10412e = 0;
        this.f10413f = 0;
        this.f10414g.m13553a();
        this.f10415h = -1;
        this.f10416i = -1;
        this.f10417j = false;
        this.f10418k = false;
        this.f10420m = false;
        this.f10419l = false;
    }

    /* renamed from: o */
    public void m13550o(ViewPager2.AbstractC2861i abstractC2861i) {
        this.f10408a = abstractC2861i;
    }

    /* renamed from: p */
    public final void m13551p(boolean z11) {
        this.f10420m = z11;
        this.f10412e = z11 ? 4 : 1;
        int i11 = this.f10416i;
        if (i11 != -1) {
            this.f10415h = i11;
            this.f10416i = -1;
        } else if (this.f10415h == -1) {
            this.f10415h = m13541f();
        }
        m13540e(1);
    }

    /* renamed from: q */
    public final void m13552q() {
        int top;
        a aVar = this.f10414g;
        int iFindFirstVisibleItemPosition = this.f10411d.findFirstVisibleItemPosition();
        aVar.f10421a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.m13553a();
            return;
        }
        View viewFindViewByPosition = this.f10411d.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.m13553a();
            return;
        }
        int leftDecorationWidth = this.f10411d.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f10411d.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f10411d.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f10411d.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f10411d.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f10410c.getPaddingLeft();
            if (this.f10409b.m13485d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f10410c.getPaddingTop();
        }
        int i11 = -top;
        aVar.f10423c = i11;
        if (i11 >= 0) {
            aVar.f10422b = height == 0 ? 0.0f : i11 / height;
        } else {
            if (!new C2867a(this.f10411d).m13530d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f10423c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }
}
