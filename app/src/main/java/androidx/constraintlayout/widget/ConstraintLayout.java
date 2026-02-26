package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.widgets.AbstractC1484g;
import androidx.constraintlayout.solver.widgets.AbstractC1485h;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.C1466b;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.ArrayList;
import java.util.HashMap;
import p352k2.AbstractC17647b;
import p352k2.AbstractC17649d;
import p352k2.C17646a;
import p764y.C23082f;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    public SparseArray f5669a;

    /* renamed from: b */
    public ArrayList f5670b;

    /* renamed from: c */
    public C1481d f5671c;

    /* renamed from: d */
    public int f5672d;

    /* renamed from: e */
    public int f5673e;

    /* renamed from: f */
    public int f5674f;

    /* renamed from: g */
    public int f5675g;

    /* renamed from: h */
    public boolean f5676h;

    /* renamed from: i */
    public int f5677i;

    /* renamed from: j */
    public C1496a f5678j;

    /* renamed from: k */
    public C17646a f5679k;

    /* renamed from: l */
    public int f5680l;

    /* renamed from: m */
    public HashMap f5681m;

    /* renamed from: n */
    public int f5682n;

    /* renamed from: o */
    public int f5683o;

    /* renamed from: p */
    public int f5684p;

    /* renamed from: q */
    public int f5685q;

    /* renamed from: r */
    public int f5686r;

    /* renamed from: s */
    public int f5687s;

    /* renamed from: t */
    public SparseArray f5688t;

    /* renamed from: u */
    public C1494c f5689u;

    /* renamed from: v */
    public int f5690v;

    /* renamed from: w */
    public int f5691w;

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    public static /* synthetic */ class C1492a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5692a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f5692a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5692a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5692a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5692a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    public class C1494c implements C1466b.b {

        /* renamed from: a */
        public ConstraintLayout f5761a;

        /* renamed from: b */
        public int f5762b;

        /* renamed from: c */
        public int f5763c;

        /* renamed from: d */
        public int f5764d;

        /* renamed from: e */
        public int f5765e;

        /* renamed from: f */
        public int f5766f;

        /* renamed from: g */
        public int f5767g;

        public C1494c(ConstraintLayout constraintLayout) {
            this.f5761a = constraintLayout;
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.C1466b.b
        /* renamed from: a */
        public final void mo6179a() {
            int childCount = this.f5761a.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f5761a.getChildAt(i11);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m6422b(this.f5761a);
                }
            }
            int size = this.f5761a.f5670b.size();
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    ((ConstraintHelper) this.f5761a.f5670b.get(i12)).m6391s(this.f5761a);
                }
            }
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.C1466b.b
        /* renamed from: b */
        public final void mo6180b(ConstraintWidget constraintWidget, C1466b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i11;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.m6079T() == 8 && !constraintWidget.m6100d0()) {
                aVar.f5438e = 0;
                aVar.f5439f = 0;
                aVar.f5440g = 0;
                return;
            }
            if (constraintWidget.m6063L() == null) {
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f5434a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f5435b;
            int i12 = aVar.f5436c;
            int i13 = aVar.f5437d;
            int i14 = this.f5762b + this.f5763c;
            int i15 = this.f5764d;
            View view = (View) constraintWidget.m6132t();
            int[] iArr = C1492a.f5692a;
            int i16 = iArr[dimensionBehaviour.ordinal()];
            if (i16 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, UCCore.VERIFY_POLICY_QUICK);
            } else if (i16 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5766f, i15, -2);
            } else if (i16 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5766f, i15 + constraintWidget.m6045C(), -1);
            } else if (i16 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5766f, i15, -2);
                boolean z11 = constraintWidget.f5377p == 1;
                int i17 = aVar.f5443j;
                if (i17 == C1466b.a.f5432l || i17 == C1466b.a.f5433m) {
                    boolean z12 = view.getMeasuredHeight() == constraintWidget.m6142y();
                    if (aVar.f5443j == C1466b.a.f5433m || !z11 || ((z11 && z12) || (view instanceof Placeholder) || constraintWidget.mo6109h0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.m6081U(), UCCore.VERIFY_POLICY_QUICK);
                    }
                }
            }
            int i18 = iArr[dimensionBehaviour2.ordinal()];
            if (i18 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, UCCore.VERIFY_POLICY_QUICK);
            } else if (i18 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5767g, i14, -2);
            } else if (i18 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5767g, i14 + constraintWidget.m6077S(), -1);
            } else if (i18 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f5767g, i14, -2);
                boolean z13 = constraintWidget.f5379q == 1;
                int i19 = aVar.f5443j;
                if (i19 == C1466b.a.f5432l || i19 == C1466b.a.f5433m) {
                    boolean z14 = view.getMeasuredWidth() == constraintWidget.m6081U();
                    if (aVar.f5443j == C1466b.a.f5433m || !z13 || ((z13 && z14) || (view instanceof Placeholder) || constraintWidget.mo6111i0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m6142y(), UCCore.VERIFY_POLICY_QUICK);
                    }
                }
            }
            C1481d c1481d = (C1481d) constraintWidget.m6063L();
            if (c1481d != null && AbstractC1484g.m6334b(ConstraintLayout.this.f5677i, 256) && view.getMeasuredWidth() == constraintWidget.m6081U() && view.getMeasuredWidth() < c1481d.m6081U() && view.getMeasuredHeight() == constraintWidget.m6142y() && view.getMeasuredHeight() < c1481d.m6142y() && view.getBaseline() == constraintWidget.m6126q() && !constraintWidget.m6107g0() && m6417d(constraintWidget.m6047D(), iMakeMeasureSpec, constraintWidget.m6081U()) && m6417d(constraintWidget.m6049E(), iMakeMeasureSpec2, constraintWidget.m6142y())) {
                aVar.f5438e = constraintWidget.m6081U();
                aVar.f5439f = constraintWidget.m6142y();
                aVar.f5440g = constraintWidget.m6126q();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z15 = dimensionBehaviour == dimensionBehaviour3;
            boolean z16 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z17 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z18 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z19 = z15 && constraintWidget.f5345Y > 0.0f;
            boolean z21 = z16 && constraintWidget.f5345Y > 0.0f;
            if (view == null) {
                return;
            }
            C1493b c1493b = (C1493b) view.getLayoutParams();
            int i21 = aVar.f5443j;
            if (i21 != C1466b.a.f5432l && i21 != C1466b.a.f5433m && z15 && constraintWidget.f5377p == 0 && z16 && constraintWidget.f5379q == 0) {
                i11 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof AbstractC1485h)) {
                    ((VirtualLayout) view).mo5644x((AbstractC1485h) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.m6060J0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i22 = constraintWidget.f5383s;
                iMax = i22 > 0 ? Math.max(i22, measuredWidth) : measuredWidth;
                int i23 = constraintWidget.f5385t;
                if (i23 > 0) {
                    iMax = Math.min(i23, iMax);
                }
                int i24 = constraintWidget.f5389v;
                iMax2 = i24 > 0 ? Math.max(i24, measuredHeight) : measuredHeight;
                boolean z22 = z18;
                int i25 = constraintWidget.f5391w;
                if (i25 > 0) {
                    iMax2 = Math.min(i25, iMax2);
                }
                if (!AbstractC1484g.m6334b(ConstraintLayout.this.f5677i, 1)) {
                    if (z19 && z17) {
                        iMax = (int) ((iMax2 * constraintWidget.f5345Y) + 0.5f);
                    } else if (z21 && z22) {
                        iMax2 = (int) ((iMax / constraintWidget.f5345Y) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, UCCore.VERIFY_POLICY_QUICK);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, UCCore.VERIFY_POLICY_QUICK);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    constraintWidget.m6060J0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i11 = -1;
            }
            boolean z23 = baseline != i11;
            aVar.f5442i = (iMax == aVar.f5436c && iMax2 == aVar.f5437d) ? false : true;
            if (c1493b.f5717Y) {
                z23 = true;
            }
            if (z23 && baseline != -1 && constraintWidget.m6126q() != baseline) {
                aVar.f5442i = true;
            }
            aVar.f5438e = iMax;
            aVar.f5439f = iMax2;
            aVar.f5441h = z23;
            aVar.f5440g = baseline;
        }

        /* renamed from: c */
        public void m6416c(int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f5762b = i13;
            this.f5763c = i14;
            this.f5764d = i15;
            this.f5765e = i16;
            this.f5766f = i11;
            this.f5767g = i12;
        }

        /* renamed from: d */
        public final boolean m6417d(int i11, int i12, int i13) {
            if (i11 == i12) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i11);
            View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i13 == size;
            }
            return false;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f5669a = new SparseArray();
        this.f5670b = new ArrayList(4);
        this.f5671c = new C1481d();
        this.f5672d = 0;
        this.f5673e = 0;
        this.f5674f = Integer.MAX_VALUE;
        this.f5675g = Integer.MAX_VALUE;
        this.f5676h = true;
        this.f5677i = 257;
        this.f5678j = null;
        this.f5679k = null;
        this.f5680l = -1;
        this.f5681m = new HashMap();
        this.f5682n = -1;
        this.f5683o = -1;
        this.f5684p = -1;
        this.f5685q = -1;
        this.f5686r = 0;
        this.f5687s = 0;
        this.f5688t = new SparseArray();
        this.f5689u = new C1494c(this);
        this.f5690v = 0;
        this.f5691w = 0;
        m6404q(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1493b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f5670b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                ((ConstraintHelper) this.f5670b.get(i11)).mo5646t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i13 = Integer.parseInt(strArrSplit[0]);
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        int i15 = Integer.parseInt(strArrSplit[2]);
                        int i16 = (int) ((i13 / 1080.0f) * width);
                        int i17 = (int) ((i14 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f11 = i16;
                        float f12 = i17;
                        float f13 = i16 + ((int) ((i15 / 1080.0f) * width));
                        canvas.drawLine(f11, f12, f13, f12, paint);
                        float f14 = i17 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f13, f12, f13, f14, paint);
                        canvas.drawLine(f13, f14, f11, f14, paint);
                        canvas.drawLine(f11, f14, f11, f12, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f11, f12, f13, f14, paint);
                        canvas.drawLine(f11, f14, f13, f12, paint);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a1  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6397e(boolean r17, android.view.View r18, androidx.constraintlayout.solver.widgets.ConstraintWidget r19, androidx.constraintlayout.widget.ConstraintLayout.C1493b r20, android.util.SparseArray r21) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m6397e(boolean, android.view.View, androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C1493b generateDefaultLayoutParams() {
        return new C1493b(-2, -2);
    }

    @Override // android.view.View
    public void forceLayout() {
        m6406s();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1493b generateLayoutParams(AttributeSet attributeSet) {
        return new C1493b(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f5675g;
    }

    public int getMaxWidth() {
        return this.f5674f;
    }

    public int getMinHeight() {
        return this.f5673e;
    }

    public int getMinWidth() {
        return this.f5672d;
    }

    public int getOptimizationLevel() {
        return this.f5671c.m6263w1();
    }

    /* renamed from: h */
    public Object m6400h(int i11, Object obj) {
        if (i11 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f5681m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f5681m.get(str);
    }

    /* renamed from: i */
    public final ConstraintWidget m6401i(int i11) {
        if (i11 == 0) {
            return this.f5671c;
        }
        View viewFindViewById = (View) this.f5669a.get(i11);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i11)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f5671c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C1493b) viewFindViewById.getLayoutParams()).f5746n0;
    }

    /* renamed from: l */
    public View m6402l(int i11) {
        return (View) this.f5669a.get(i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            C1493b c1493b = (C1493b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = c1493b.f5746n0;
            if ((childAt.getVisibility() != 8 || c1493b.f5718Z || c1493b.f5720a0 || c1493b.f5724c0 || zIsInEditMode) && !c1493b.f5722b0) {
                int iM6083V = constraintWidget.m6083V();
                int iM6085W = constraintWidget.m6085W();
                int iM6081U = constraintWidget.m6081U() + iM6083V;
                int iM6142y = constraintWidget.m6142y() + iM6085W;
                childAt.layout(iM6083V, iM6085W, iM6081U, iM6142y);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM6083V, iM6085W, iM6081U, iM6142y);
                }
            }
        }
        int size = this.f5670b.size();
        if (size > 0) {
            for (int i16 = 0; i16 < size; i16++) {
                ((ConstraintHelper) this.f5670b.get(i16)).mo5645r(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (!this.f5676h) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                if (getChildAt(i13).isLayoutRequested()) {
                    this.f5676h = true;
                    break;
                }
                i13++;
            }
        }
        if (!this.f5676h) {
            int i14 = this.f5690v;
            if (i14 == i11 && this.f5691w == i12) {
                m6407u(i11, i12, this.f5671c.m6081U(), this.f5671c.m6142y(), this.f5671c.m6239D1(), this.f5671c.m6237B1());
                return;
            }
            if (i14 == i11 && View.MeasureSpec.getMode(i11) == 1073741824 && View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.f5691w) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i12) >= this.f5671c.m6142y()) {
                this.f5690v = i11;
                this.f5691w = i12;
                m6407u(i11, i12, this.f5671c.m6081U(), this.f5671c.m6142y(), this.f5671c.m6239D1(), this.f5671c.m6237B1());
                return;
            }
        }
        this.f5690v = i11;
        this.f5691w = i12;
        this.f5671c.m6245K1(m6405r());
        if (this.f5676h) {
            this.f5676h = false;
            if (m6412z()) {
                this.f5671c.m6247M1();
            }
        }
        m6408v(this.f5671c, this.f5677i, i11, i12);
        m6407u(i11, i12, this.f5671c.m6081U(), this.f5671c.m6142y(), this.f5671c.m6239D1(), this.f5671c.m6237B1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget constraintWidgetM6403p = m6403p(view);
        if ((view instanceof Guideline) && !(constraintWidgetM6403p instanceof C1483f)) {
            C1493b c1493b = (C1493b) view.getLayoutParams();
            C1483f c1483f = new C1483f();
            c1493b.f5746n0 = c1483f;
            c1493b.f5718Z = true;
            c1483f.m6332n1(c1493b.f5711S);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m6394w();
            ((C1493b) view.getLayoutParams()).f5720a0 = true;
            if (!this.f5670b.contains(constraintHelper)) {
                this.f5670b.add(constraintHelper);
            }
        }
        this.f5669a.put(view.getId(), view);
        this.f5676h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f5669a.remove(view.getId());
        this.f5671c.m56585g1(m6403p(view));
        this.f5670b.remove(view);
        this.f5676h = true;
    }

    /* renamed from: p */
    public final ConstraintWidget m6403p(View view) {
        if (view == this) {
            return this.f5671c;
        }
        if (view == null) {
            return null;
        }
        return ((C1493b) view.getLayoutParams()).f5746n0;
    }

    /* renamed from: q */
    public final void m6404q(AttributeSet attributeSet, int i11, int i12) {
        this.f5671c.m6125p0(this);
        this.f5671c.m6243I1(this.f5689u);
        this.f5669a.put(getId(), this);
        this.f5678j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1, i11, i12);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i13 = 0; i13 < indexCount; i13++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                if (index == AbstractC17649d.f52265k1) {
                    this.f5672d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5672d);
                } else if (index == AbstractC17649d.f52273l1) {
                    this.f5673e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5673e);
                } else if (index == AbstractC17649d.f52249i1) {
                    this.f5674f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5674f);
                } else if (index == AbstractC17649d.f52257j1) {
                    this.f5675g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5675g);
                } else if (index == AbstractC17649d.f52088M2) {
                    this.f5677i = typedArrayObtainStyledAttributes.getInt(index, this.f5677i);
                } else if (index == AbstractC17649d.f52094N1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo5702t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f5679k = null;
                        }
                    }
                } else if (index == AbstractC17649d.f52329s1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C1496a c1496a = new C1496a();
                        this.f5678j = c1496a;
                        c1496a.m6429C(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f5678j = null;
                    }
                    this.f5680l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5671c.m6244J1(this.f5677i);
    }

    /* renamed from: r */
    public boolean m6405r() {
        return (getContext().getApplicationInfo().flags & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m6406s();
        super.requestLayout();
    }

    /* renamed from: s */
    public final void m6406s() {
        this.f5676h = true;
        this.f5682n = -1;
        this.f5683o = -1;
        this.f5684p = -1;
        this.f5685q = -1;
        this.f5686r = 0;
        this.f5687s = 0;
    }

    public void setConstraintSet(C1496a c1496a) {
        this.f5678j = c1496a;
    }

    @Override // android.view.View
    public void setId(int i11) {
        this.f5669a.remove(getId());
        super.setId(i11);
        this.f5669a.put(getId(), this);
    }

    public void setMaxHeight(int i11) {
        if (i11 == this.f5675g) {
            return;
        }
        this.f5675g = i11;
        requestLayout();
    }

    public void setMaxWidth(int i11) {
        if (i11 == this.f5674f) {
            return;
        }
        this.f5674f = i11;
        requestLayout();
    }

    public void setMinHeight(int i11) {
        if (i11 == this.f5673e) {
            return;
        }
        this.f5673e = i11;
        requestLayout();
    }

    public void setMinWidth(int i11) {
        if (i11 == this.f5672d) {
            return;
        }
        this.f5672d = i11;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC17647b abstractC17647b) {
        C17646a c17646a = this.f5679k;
        if (c17646a != null) {
            c17646a.m57515c(abstractC17647b);
        }
    }

    public void setOptimizationLevel(int i11) {
        this.f5677i = i11;
        this.f5671c.m6244J1(i11);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public void mo5702t(int i11) {
        this.f5679k = new C17646a(getContext(), this, i11);
    }

    /* renamed from: u */
    public void m6407u(int i11, int i12, int i13, int i14, boolean z11, boolean z12) {
        C1494c c1494c = this.f5689u;
        int i15 = c1494c.f5765e;
        int iResolveSizeAndState = View.resolveSizeAndState(i13 + c1494c.f5764d, i11, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i14 + i15, i12, 0) & 16777215;
        int iMin = Math.min(this.f5674f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f5675g, iResolveSizeAndState2);
        if (z11) {
            iMin |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
        }
        if (z12) {
            iMin2 |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f5682n = iMin;
        this.f5683o = iMin2;
    }

    /* renamed from: v */
    public void m6408v(C1481d c1481d, int i11, int i12, int i13) {
        int i14;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i15 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f5689u.m6416c(i12, i13, iMax, iMax2, paddingWidth, i15);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (m6405r()) {
                i14 = iMax4;
            }
            int i16 = size - paddingWidth;
            int i17 = size2 - i15;
            m6411y(c1481d, mode, i16, mode2, i17);
            c1481d.m6240E1(i11, mode, i16, mode2, i17, this.f5682n, this.f5683o, i14, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i14 = iMax3;
        int i162 = size - paddingWidth;
        int i172 = size2 - i15;
        m6411y(c1481d, mode, i162, mode2, i172);
        c1481d.m6240E1(i11, mode, i162, mode2, i172, this.f5682n, this.f5683o, i14, iMax);
    }

    /* renamed from: w */
    public final void m6409w() throws Resources.NotFoundException {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ConstraintWidget constraintWidgetM6403p = m6403p(getChildAt(i11));
            if (constraintWidgetM6403p != null) {
                constraintWidgetM6403p.mo6115k0();
            }
        }
        if (zIsInEditMode) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m6410x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m6401i(childAt.getId()).m6127q0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f5680l != -1) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2.getId() == this.f5680l && (childAt2 instanceof Constraints)) {
                    this.f5678j = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        C1496a c1496a = this.f5678j;
        if (c1496a != null) {
            c1496a.m6441f(this, true);
        }
        this.f5671c.m56586h1();
        int size = this.f5670b.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                ((ConstraintHelper) this.f5670b.get(i14)).m6393v(this);
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt3 = getChildAt(i15);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m6423c(this);
            }
        }
        this.f5688t.clear();
        this.f5688t.put(0, this.f5671c);
        this.f5688t.put(getId(), this.f5671c);
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt4 = getChildAt(i16);
            this.f5688t.put(childAt4.getId(), m6403p(childAt4));
        }
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt5 = getChildAt(i17);
            ConstraintWidget constraintWidgetM6403p2 = m6403p(childAt5);
            if (constraintWidgetM6403p2 != null) {
                C1493b c1493b = (C1493b) childAt5.getLayoutParams();
                this.f5671c.m56583a(constraintWidgetM6403p2);
                m6397e(zIsInEditMode, childAt5, constraintWidgetM6403p2, c1493b, this.f5688t);
            }
        }
    }

    /* renamed from: x */
    public void m6410x(int i11, Object obj, Object obj2) {
        if (i11 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f5681m == null) {
                this.f5681m = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f5681m.put(strSubstring, (Integer) obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r2v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
  (r2v0 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6411y(androidx.constraintlayout.solver.widgets.C1481d r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r7.f5689u
            int r1 = r0.f5765e
            int r0 = r0.f5764d
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r6) goto L2e
            if (r9 == 0) goto L23
            if (r9 == r4) goto L1a
            r9 = r2
        L18:
            r10 = 0
            goto L38
        L1a:
            int r9 = r7.f5674f
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L38
        L23:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L18
            int r10 = r7.f5672d
            int r10 = java.lang.Math.max(r5, r10)
            goto L38
        L2e:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L38
            int r10 = r7.f5672d
            int r10 = java.lang.Math.max(r5, r10)
        L38:
            if (r11 == r6) goto L53
            if (r11 == 0) goto L48
            if (r11 == r4) goto L40
        L3e:
            r12 = 0
            goto L5d
        L40:
            int r11 = r7.f5675g
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L5d
        L48:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L3e
            int r11 = r7.f5673e
            int r12 = java.lang.Math.max(r5, r11)
            goto L5d
        L53:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L5d
            int r11 = r7.f5673e
            int r12 = java.lang.Math.max(r5, r11)
        L5d:
            int r11 = r8.m6081U()
            if (r10 != r11) goto L69
            int r11 = r8.m6142y()
            if (r12 == r11) goto L6c
        L69:
            r8.m6236A1()
        L6c:
            r8.m6092Z0(r5)
            r8.m6094a1(r5)
            int r11 = r7.f5674f
            int r11 = r11 - r0
            r8.m6064L0(r11)
            int r11 = r7.f5675g
            int r11 = r11 - r1
            r8.m6062K0(r11)
            r8.m6070O0(r5)
            r8.m6068N0(r5)
            r8.m6048D0(r9)
            r8.m6090Y0(r10)
            r8.m6082U0(r2)
            r8.m6145z0(r12)
            int r9 = r7.f5672d
            int r9 = r9 - r0
            r8.m6070O0(r9)
            int r9 = r7.f5673e
            int r9 = r9 - r1
            r8.m6068N0(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m6411y(androidx.constraintlayout.solver.widgets.d, int, int, int, int):void");
    }

    /* renamed from: z */
    public final boolean m6412z() throws Resources.NotFoundException {
        int childCount = getChildCount();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            if (getChildAt(i11).isLayoutRequested()) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (z11) {
            m6409w();
        }
        return z11;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1493b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5669a = new SparseArray();
        this.f5670b = new ArrayList(4);
        this.f5671c = new C1481d();
        this.f5672d = 0;
        this.f5673e = 0;
        this.f5674f = Integer.MAX_VALUE;
        this.f5675g = Integer.MAX_VALUE;
        this.f5676h = true;
        this.f5677i = 257;
        this.f5678j = null;
        this.f5679k = null;
        this.f5680l = -1;
        this.f5681m = new HashMap();
        this.f5682n = -1;
        this.f5683o = -1;
        this.f5684p = -1;
        this.f5685q = -1;
        this.f5686r = 0;
        this.f5687s = 0;
        this.f5688t = new SparseArray();
        this.f5689u = new C1494c(this);
        this.f5690v = 0;
        this.f5691w = 0;
        m6404q(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5669a = new SparseArray();
        this.f5670b = new ArrayList(4);
        this.f5671c = new C1481d();
        this.f5672d = 0;
        this.f5673e = 0;
        this.f5674f = Integer.MAX_VALUE;
        this.f5675g = Integer.MAX_VALUE;
        this.f5676h = true;
        this.f5677i = 257;
        this.f5678j = null;
        this.f5679k = null;
        this.f5680l = -1;
        this.f5681m = new HashMap();
        this.f5682n = -1;
        this.f5683o = -1;
        this.f5684p = -1;
        this.f5685q = -1;
        this.f5686r = 0;
        this.f5687s = 0;
        this.f5688t = new SparseArray();
        this.f5689u = new C1494c(this);
        this.f5690v = 0;
        this.f5691w = 0;
        m6404q(attributeSet, i11, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f5669a = new SparseArray();
        this.f5670b = new ArrayList(4);
        this.f5671c = new C1481d();
        this.f5672d = 0;
        this.f5673e = 0;
        this.f5674f = Integer.MAX_VALUE;
        this.f5675g = Integer.MAX_VALUE;
        this.f5676h = true;
        this.f5677i = 257;
        this.f5678j = null;
        this.f5679k = null;
        this.f5680l = -1;
        this.f5681m = new HashMap();
        this.f5682n = -1;
        this.f5683o = -1;
        this.f5684p = -1;
        this.f5685q = -1;
        this.f5686r = 0;
        this.f5687s = 0;
        this.f5688t = new SparseArray();
        this.f5689u = new C1494c(this);
        this.f5690v = 0;
        this.f5691w = 0;
        m6404q(attributeSet, i11, i12);
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    public static class C1493b extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public float f5693A;

        /* renamed from: B */
        public String f5694B;

        /* renamed from: C */
        public float f5695C;

        /* renamed from: D */
        public int f5696D;

        /* renamed from: E */
        public float f5697E;

        /* renamed from: F */
        public float f5698F;

        /* renamed from: G */
        public int f5699G;

        /* renamed from: H */
        public int f5700H;

        /* renamed from: I */
        public int f5701I;

        /* renamed from: J */
        public int f5702J;

        /* renamed from: K */
        public int f5703K;

        /* renamed from: L */
        public int f5704L;

        /* renamed from: M */
        public int f5705M;

        /* renamed from: N */
        public int f5706N;

        /* renamed from: O */
        public float f5707O;

        /* renamed from: P */
        public float f5708P;

        /* renamed from: Q */
        public int f5709Q;

        /* renamed from: R */
        public int f5710R;

        /* renamed from: S */
        public int f5711S;

        /* renamed from: T */
        public boolean f5712T;

        /* renamed from: U */
        public boolean f5713U;

        /* renamed from: V */
        public String f5714V;

        /* renamed from: W */
        public boolean f5715W;

        /* renamed from: X */
        public boolean f5716X;

        /* renamed from: Y */
        public boolean f5717Y;

        /* renamed from: Z */
        public boolean f5718Z;

        /* renamed from: a */
        public int f5719a;

        /* renamed from: a0 */
        public boolean f5720a0;

        /* renamed from: b */
        public int f5721b;

        /* renamed from: b0 */
        public boolean f5722b0;

        /* renamed from: c */
        public float f5723c;

        /* renamed from: c0 */
        public boolean f5724c0;

        /* renamed from: d */
        public int f5725d;

        /* renamed from: d0 */
        public int f5726d0;

        /* renamed from: e */
        public int f5727e;

        /* renamed from: e0 */
        public int f5728e0;

        /* renamed from: f */
        public int f5729f;

        /* renamed from: f0 */
        public int f5730f0;

        /* renamed from: g */
        public int f5731g;

        /* renamed from: g0 */
        public int f5732g0;

        /* renamed from: h */
        public int f5733h;

        /* renamed from: h0 */
        public int f5734h0;

        /* renamed from: i */
        public int f5735i;

        /* renamed from: i0 */
        public int f5736i0;

        /* renamed from: j */
        public int f5737j;

        /* renamed from: j0 */
        public float f5738j0;

        /* renamed from: k */
        public int f5739k;

        /* renamed from: k0 */
        public int f5740k0;

        /* renamed from: l */
        public int f5741l;

        /* renamed from: l0 */
        public int f5742l0;

        /* renamed from: m */
        public int f5743m;

        /* renamed from: m0 */
        public float f5744m0;

        /* renamed from: n */
        public int f5745n;

        /* renamed from: n0 */
        public ConstraintWidget f5746n0;

        /* renamed from: o */
        public float f5747o;

        /* renamed from: o0 */
        public boolean f5748o0;

        /* renamed from: p */
        public int f5749p;

        /* renamed from: q */
        public int f5750q;

        /* renamed from: r */
        public int f5751r;

        /* renamed from: s */
        public int f5752s;

        /* renamed from: t */
        public int f5753t;

        /* renamed from: u */
        public int f5754u;

        /* renamed from: v */
        public int f5755v;

        /* renamed from: w */
        public int f5756w;

        /* renamed from: x */
        public int f5757x;

        /* renamed from: y */
        public int f5758y;

        /* renamed from: z */
        public float f5759z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        public static class a {

            /* renamed from: a */
            public static final SparseIntArray f5760a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f5760a = sparseIntArray;
                sparseIntArray.append(AbstractC17649d.f52282m2, 8);
                sparseIntArray.append(AbstractC17649d.f52290n2, 9);
                sparseIntArray.append(AbstractC17649d.f52306p2, 10);
                sparseIntArray.append(AbstractC17649d.f52314q2, 11);
                sparseIntArray.append(AbstractC17649d.f52362w2, 12);
                sparseIntArray.append(AbstractC17649d.f52354v2, 13);
                sparseIntArray.append(AbstractC17649d.f52143U1, 14);
                sparseIntArray.append(AbstractC17649d.f52136T1, 15);
                sparseIntArray.append(AbstractC17649d.f52122R1, 16);
                sparseIntArray.append(AbstractC17649d.f52150V1, 2);
                sparseIntArray.append(AbstractC17649d.f52164X1, 3);
                sparseIntArray.append(AbstractC17649d.f52157W1, 4);
                sparseIntArray.append(AbstractC17649d.f52024E2, 49);
                sparseIntArray.append(AbstractC17649d.f52032F2, 50);
                sparseIntArray.append(AbstractC17649d.f52194b2, 5);
                sparseIntArray.append(AbstractC17649d.f52202c2, 6);
                sparseIntArray.append(AbstractC17649d.f52210d2, 7);
                sparseIntArray.append(AbstractC17649d.f52193b1, 1);
                sparseIntArray.append(AbstractC17649d.f52322r2, 17);
                sparseIntArray.append(AbstractC17649d.f52330s2, 18);
                sparseIntArray.append(AbstractC17649d.f52186a2, 19);
                sparseIntArray.append(AbstractC17649d.f52178Z1, 20);
                sparseIntArray.append(AbstractC17649d.f52056I2, 21);
                sparseIntArray.append(AbstractC17649d.f52080L2, 22);
                sparseIntArray.append(AbstractC17649d.f52064J2, 23);
                sparseIntArray.append(AbstractC17649d.f52040G2, 24);
                sparseIntArray.append(AbstractC17649d.f52072K2, 25);
                sparseIntArray.append(AbstractC17649d.f52048H2, 26);
                sparseIntArray.append(AbstractC17649d.f52250i2, 29);
                sparseIntArray.append(AbstractC17649d.f52370x2, 30);
                sparseIntArray.append(AbstractC17649d.f52171Y1, 44);
                sparseIntArray.append(AbstractC17649d.f52266k2, 45);
                sparseIntArray.append(AbstractC17649d.f52386z2, 46);
                sparseIntArray.append(AbstractC17649d.f52258j2, 47);
                sparseIntArray.append(AbstractC17649d.f52378y2, 48);
                sparseIntArray.append(AbstractC17649d.f52108P1, 27);
                sparseIntArray.append(AbstractC17649d.f52101O1, 28);
                sparseIntArray.append(AbstractC17649d.f51992A2, 31);
                sparseIntArray.append(AbstractC17649d.f52218e2, 32);
                sparseIntArray.append(AbstractC17649d.f52008C2, 33);
                sparseIntArray.append(AbstractC17649d.f52000B2, 34);
                sparseIntArray.append(AbstractC17649d.f52016D2, 35);
                sparseIntArray.append(AbstractC17649d.f52234g2, 36);
                sparseIntArray.append(AbstractC17649d.f52226f2, 37);
                sparseIntArray.append(AbstractC17649d.f52242h2, 38);
                sparseIntArray.append(AbstractC17649d.f52274l2, 39);
                sparseIntArray.append(AbstractC17649d.f52346u2, 40);
                sparseIntArray.append(AbstractC17649d.f52298o2, 41);
                sparseIntArray.append(AbstractC17649d.f52129S1, 42);
                sparseIntArray.append(AbstractC17649d.f52115Q1, 43);
                sparseIntArray.append(AbstractC17649d.f52338t2, 51);
            }
        }

        public C1493b(Context context, AttributeSet attributeSet) throws NumberFormatException {
            int i11;
            super(context, attributeSet);
            this.f5719a = -1;
            this.f5721b = -1;
            this.f5723c = -1.0f;
            this.f5725d = -1;
            this.f5727e = -1;
            this.f5729f = -1;
            this.f5731g = -1;
            this.f5733h = -1;
            this.f5735i = -1;
            this.f5737j = -1;
            this.f5739k = -1;
            this.f5741l = -1;
            this.f5743m = -1;
            this.f5745n = 0;
            this.f5747o = 0.0f;
            this.f5749p = -1;
            this.f5750q = -1;
            this.f5751r = -1;
            this.f5752s = -1;
            this.f5753t = -1;
            this.f5754u = -1;
            this.f5755v = -1;
            this.f5756w = -1;
            this.f5757x = -1;
            this.f5758y = -1;
            this.f5759z = 0.5f;
            this.f5693A = 0.5f;
            this.f5694B = null;
            this.f5695C = 0.0f;
            this.f5696D = 1;
            this.f5697E = -1.0f;
            this.f5698F = -1.0f;
            this.f5699G = 0;
            this.f5700H = 0;
            this.f5701I = 0;
            this.f5702J = 0;
            this.f5703K = 0;
            this.f5704L = 0;
            this.f5705M = 0;
            this.f5706N = 0;
            this.f5707O = 1.0f;
            this.f5708P = 1.0f;
            this.f5709Q = -1;
            this.f5710R = -1;
            this.f5711S = -1;
            this.f5712T = false;
            this.f5713U = false;
            this.f5714V = null;
            this.f5715W = true;
            this.f5716X = true;
            this.f5717Y = false;
            this.f5718Z = false;
            this.f5720a0 = false;
            this.f5722b0 = false;
            this.f5724c0 = false;
            this.f5726d0 = -1;
            this.f5728e0 = -1;
            this.f5730f0 = -1;
            this.f5732g0 = -1;
            this.f5734h0 = -1;
            this.f5736i0 = -1;
            this.f5738j0 = 0.5f;
            this.f5746n0 = new ConstraintWidget();
            this.f5748o0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                int i13 = a.f5760a.get(index);
                switch (i13) {
                    case 1:
                        this.f5711S = typedArrayObtainStyledAttributes.getInt(index, this.f5711S);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f5743m);
                        this.f5743m = resourceId;
                        if (resourceId == -1) {
                            this.f5743m = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f5745n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5745n);
                        break;
                    case 4:
                        float f11 = typedArrayObtainStyledAttributes.getFloat(index, this.f5747o) % 360.0f;
                        this.f5747o = f11;
                        if (f11 < 0.0f) {
                            this.f5747o = (360.0f - f11) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f5719a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5719a);
                        break;
                    case 6:
                        this.f5721b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5721b);
                        break;
                    case 7:
                        this.f5723c = typedArrayObtainStyledAttributes.getFloat(index, this.f5723c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5725d);
                        this.f5725d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f5725d = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5727e);
                        this.f5727e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f5727e = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5729f);
                        this.f5729f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f5729f = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5731g);
                        this.f5731g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f5731g = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5733h);
                        this.f5733h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f5733h = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5735i);
                        this.f5735i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f5735i = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5737j);
                        this.f5737j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f5737j = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5739k);
                        this.f5739k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f5739k = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5741l);
                        this.f5741l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f5741l = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5749p);
                        this.f5749p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f5749p = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5750q);
                        this.f5750q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f5750q = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5751r);
                        this.f5751r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f5751r = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f5752s);
                        this.f5752s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f5752s = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f5753t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5753t);
                        break;
                    case 22:
                        this.f5754u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5754u);
                        break;
                    case 23:
                        this.f5755v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5755v);
                        break;
                    case 24:
                        this.f5756w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5756w);
                        break;
                    case 25:
                        this.f5757x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5757x);
                        break;
                    case 26:
                        this.f5758y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5758y);
                        break;
                    case C16177c9.f47433J /* 27 */:
                        this.f5712T = typedArrayObtainStyledAttributes.getBoolean(index, this.f5712T);
                        break;
                    case 28:
                        this.f5713U = typedArrayObtainStyledAttributes.getBoolean(index, this.f5713U);
                        break;
                    case C16177c9.f47434K /* 29 */:
                        this.f5759z = typedArrayObtainStyledAttributes.getFloat(index, this.f5759z);
                        break;
                    case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                        this.f5693A = typedArrayObtainStyledAttributes.getFloat(index, this.f5693A);
                        break;
                    case 31:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f5701I = i14;
                        if (i14 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i15 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f5702J = i15;
                        if (i15 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f5703K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5703K);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f5703K) == -2) {
                                this.f5703K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f5705M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5705M);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f5705M) == -2) {
                                this.f5705M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case C16177c9.f47435L /* 35 */:
                        this.f5707O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f5707O));
                        this.f5701I = 2;
                        break;
                    case 36:
                        try {
                            this.f5704L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5704L);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f5704L) == -2) {
                                this.f5704L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f5706N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f5706N);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f5706N) == -2) {
                                this.f5706N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case C16177c9.f47436M /* 38 */:
                        this.f5708P = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f5708P));
                        this.f5702J = 2;
                        break;
                    default:
                        switch (i13) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f5694B = string;
                                this.f5695C = Float.NaN;
                                this.f5696D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f5694B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i11 = 0;
                                    } else {
                                        String strSubstring = this.f5694B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f5696D = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f5696D = 1;
                                        }
                                        i11 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f5694B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f5694B.substring(i11);
                                        if (strSubstring2.length() > 0) {
                                            this.f5695C = Float.parseFloat(strSubstring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        String strSubstring3 = this.f5694B.substring(i11, iIndexOf2);
                                        String strSubstring4 = this.f5694B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                            break;
                                        } else {
                                            try {
                                                float f12 = Float.parseFloat(strSubstring3);
                                                float f13 = Float.parseFloat(strSubstring4);
                                                if (f12 <= 0.0f || f13 <= 0.0f) {
                                                    break;
                                                } else if (this.f5696D == 1) {
                                                    this.f5695C = Math.abs(f13 / f12);
                                                    break;
                                                } else {
                                                    this.f5695C = Math.abs(f12 / f13);
                                                    break;
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case 45:
                                this.f5697E = typedArrayObtainStyledAttributes.getFloat(index, this.f5697E);
                                break;
                            case 46:
                                this.f5698F = typedArrayObtainStyledAttributes.getFloat(index, this.f5698F);
                                break;
                            case 47:
                                this.f5699G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f5700H = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f5709Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5709Q);
                                break;
                            case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                                this.f5710R = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f5710R);
                                break;
                            case 51:
                                this.f5714V = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m6415c();
        }

        /* renamed from: a */
        public String m6413a() {
            return this.f5714V;
        }

        /* renamed from: b */
        public ConstraintWidget m6414b() {
            return this.f5746n0;
        }

        /* renamed from: c */
        public void m6415c() {
            this.f5718Z = false;
            this.f5715W = true;
            this.f5716X = true;
            int i11 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i11 == -2 && this.f5712T) {
                this.f5715W = false;
                if (this.f5701I == 0) {
                    this.f5701I = 1;
                }
            }
            int i12 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i12 == -2 && this.f5713U) {
                this.f5716X = false;
                if (this.f5702J == 0) {
                    this.f5702J = 1;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f5715W = false;
                if (i11 == 0 && this.f5701I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f5712T = true;
                }
            }
            if (i12 == 0 || i12 == -1) {
                this.f5716X = false;
                if (i12 == 0 && this.f5702J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f5713U = true;
                }
            }
            if (this.f5723c == -1.0f && this.f5719a == -1 && this.f5721b == -1) {
                return;
            }
            this.f5718Z = true;
            this.f5715W = true;
            this.f5716X = true;
            if (!(this.f5746n0 instanceof C1483f)) {
                this.f5746n0 = new C1483f();
            }
            ((C1483f) this.f5746n0).m6332n1(this.f5711S);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instructions count: 253
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C1493b.resolveLayoutDirection(int):void");
        }

        public C1493b(int i11, int i12) {
            super(i11, i12);
            this.f5719a = -1;
            this.f5721b = -1;
            this.f5723c = -1.0f;
            this.f5725d = -1;
            this.f5727e = -1;
            this.f5729f = -1;
            this.f5731g = -1;
            this.f5733h = -1;
            this.f5735i = -1;
            this.f5737j = -1;
            this.f5739k = -1;
            this.f5741l = -1;
            this.f5743m = -1;
            this.f5745n = 0;
            this.f5747o = 0.0f;
            this.f5749p = -1;
            this.f5750q = -1;
            this.f5751r = -1;
            this.f5752s = -1;
            this.f5753t = -1;
            this.f5754u = -1;
            this.f5755v = -1;
            this.f5756w = -1;
            this.f5757x = -1;
            this.f5758y = -1;
            this.f5759z = 0.5f;
            this.f5693A = 0.5f;
            this.f5694B = null;
            this.f5695C = 0.0f;
            this.f5696D = 1;
            this.f5697E = -1.0f;
            this.f5698F = -1.0f;
            this.f5699G = 0;
            this.f5700H = 0;
            this.f5701I = 0;
            this.f5702J = 0;
            this.f5703K = 0;
            this.f5704L = 0;
            this.f5705M = 0;
            this.f5706N = 0;
            this.f5707O = 1.0f;
            this.f5708P = 1.0f;
            this.f5709Q = -1;
            this.f5710R = -1;
            this.f5711S = -1;
            this.f5712T = false;
            this.f5713U = false;
            this.f5714V = null;
            this.f5715W = true;
            this.f5716X = true;
            this.f5717Y = false;
            this.f5718Z = false;
            this.f5720a0 = false;
            this.f5722b0 = false;
            this.f5724c0 = false;
            this.f5726d0 = -1;
            this.f5728e0 = -1;
            this.f5730f0 = -1;
            this.f5732g0 = -1;
            this.f5734h0 = -1;
            this.f5736i0 = -1;
            this.f5738j0 = 0.5f;
            this.f5746n0 = new ConstraintWidget();
            this.f5748o0 = false;
        }

        public C1493b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5719a = -1;
            this.f5721b = -1;
            this.f5723c = -1.0f;
            this.f5725d = -1;
            this.f5727e = -1;
            this.f5729f = -1;
            this.f5731g = -1;
            this.f5733h = -1;
            this.f5735i = -1;
            this.f5737j = -1;
            this.f5739k = -1;
            this.f5741l = -1;
            this.f5743m = -1;
            this.f5745n = 0;
            this.f5747o = 0.0f;
            this.f5749p = -1;
            this.f5750q = -1;
            this.f5751r = -1;
            this.f5752s = -1;
            this.f5753t = -1;
            this.f5754u = -1;
            this.f5755v = -1;
            this.f5756w = -1;
            this.f5757x = -1;
            this.f5758y = -1;
            this.f5759z = 0.5f;
            this.f5693A = 0.5f;
            this.f5694B = null;
            this.f5695C = 0.0f;
            this.f5696D = 1;
            this.f5697E = -1.0f;
            this.f5698F = -1.0f;
            this.f5699G = 0;
            this.f5700H = 0;
            this.f5701I = 0;
            this.f5702J = 0;
            this.f5703K = 0;
            this.f5704L = 0;
            this.f5705M = 0;
            this.f5706N = 0;
            this.f5707O = 1.0f;
            this.f5708P = 1.0f;
            this.f5709Q = -1;
            this.f5710R = -1;
            this.f5711S = -1;
            this.f5712T = false;
            this.f5713U = false;
            this.f5714V = null;
            this.f5715W = true;
            this.f5716X = true;
            this.f5717Y = false;
            this.f5718Z = false;
            this.f5720a0 = false;
            this.f5722b0 = false;
            this.f5724c0 = false;
            this.f5726d0 = -1;
            this.f5728e0 = -1;
            this.f5730f0 = -1;
            this.f5732g0 = -1;
            this.f5734h0 = -1;
            this.f5736i0 = -1;
            this.f5738j0 = 0.5f;
            this.f5746n0 = new ConstraintWidget();
            this.f5748o0 = false;
        }
    }
}
