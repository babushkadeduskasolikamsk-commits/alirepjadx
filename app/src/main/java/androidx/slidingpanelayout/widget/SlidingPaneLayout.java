package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.transition.AbstractC2835e;
import androidx.transition.C2831a;
import androidx.window.layout.AbstractC2905o;
import androidx.window.layout.InterfaceC2900j;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p007a3.C0105y;
import p031b3.AbstractC3280a;
import p176e3.C14124c;
import p598s2.C21374c;

/* loaded from: classes3.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: x */
    public static boolean f9973x;

    /* renamed from: a */
    public int f9974a;

    /* renamed from: b */
    public int f9975b;

    /* renamed from: c */
    public Drawable f9976c;

    /* renamed from: d */
    public Drawable f9977d;

    /* renamed from: e */
    public boolean f9978e;

    /* renamed from: f */
    public View f9979f;

    /* renamed from: g */
    public float f9980g;

    /* renamed from: h */
    public float f9981h;

    /* renamed from: i */
    public int f9982i;

    /* renamed from: j */
    public boolean f9983j;

    /* renamed from: k */
    public int f9984k;

    /* renamed from: l */
    public float f9985l;

    /* renamed from: m */
    public float f9986m;

    /* renamed from: n */
    public final List f9987n;

    /* renamed from: o */
    public final C14124c f9988o;

    /* renamed from: p */
    public boolean f9989p;

    /* renamed from: q */
    public boolean f9990q;

    /* renamed from: r */
    public final Rect f9991r;

    /* renamed from: s */
    public final ArrayList f9992s;

    /* renamed from: t */
    public int f9993t;

    /* renamed from: u */
    public InterfaceC2900j f9994u;

    /* renamed from: v */
    public FoldingFeatureObserver.InterfaceC2780a f9995v;

    /* renamed from: w */
    public FoldingFeatureObserver f9996w;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2782a();

        /* renamed from: c */
        public boolean f9997c;

        /* renamed from: d */
        public int f9998d;

        /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState$a */
        public class C2782a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f9997c ? 1 : 0);
            parcel.writeInt(this.f9998d);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9997c = parcel.readInt() != 0;
            this.f9998d = parcel.readInt();
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    public class C2783a implements FoldingFeatureObserver.InterfaceC2780a {
        public C2783a() {
        }

        @Override // androidx.slidingpanelayout.widget.FoldingFeatureObserver.InterfaceC2780a
        /* renamed from: a */
        public void mo13119a(InterfaceC2900j interfaceC2900j) {
            SlidingPaneLayout.this.f9994u = interfaceC2900j;
            C2831a c2831a = new C2831a();
            c2831a.mo13297Y(300L);
            c2831a.mo13300a0(AbstractC3280a.m14921a(0.2f, 0.0f, 0.0f, 1.0f));
            AbstractC2835e.m13362b(SlidingPaneLayout.this, c2831a);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    public class C2784b extends C1665a {

        /* renamed from: d */
        public final Rect f10000d = new Rect();

        public C2784b() {
        }

        /* renamed from: n */
        private void m13146n(C0105y c0105y, C0105y c0105y2) {
            Rect rect = this.f10000d;
            c0105y2.m328n(rect);
            c0105y.m323k0(rect);
            c0105y.m299U0(c0105y2.m305Z());
            c0105y.m267E0(c0105y2.m351z());
            c0105y.m331o0(c0105y2.m334q());
            c0105y.m338s0(c0105y2.m339t());
            c0105y.m342u0(c0105y2.m286O());
            c0105y.m333p0(c0105y2.m282M());
            c0105y.m346w0(c0105y2.m288P());
            c0105y.m348x0(c0105y2.m290Q());
            c0105y.m318h0(c0105y2.m276J());
            c0105y.m283M0(c0105y2.m302W());
            c0105y.m261B0(c0105y2.m296T());
            c0105y.m306a(c0105y2.m322k());
            c0105y.m265D0(c0105y2.m347x());
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7530f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            C0105y c0105yM254b0 = C0105y.m254b0(c0105y);
            super.mo7531g(view, c0105yM254b0);
            m13146n(c0105y, c0105yM254b0);
            c0105yM254b0.m312e0();
            c0105y.m331o0("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            c0105y.m287O0(view);
            Object objM7223O = ViewCompat.m7223O(view);
            if (objM7223O instanceof View) {
                c0105y.m271G0((View) objM7223O);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i11);
                if (!m13147o(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.m7220M0(childAt, 1);
                    c0105y.m308c(childAt);
                }
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: i */
        public boolean mo7533i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (m13147o(view)) {
                return false;
            }
            return super.mo7533i(viewGroup, view, accessibilityEvent);
        }

        /* renamed from: o */
        public boolean m13147o(View view) {
            return SlidingPaneLayout.this.m13131j(view);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    public class C2785c extends C14124c.c {
        public C2785c() {
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            C2786d c2786d = (C2786d) SlidingPaneLayout.this.f9979f.getLayoutParams();
            if (SlidingPaneLayout.this.m13132k()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2786d).rightMargin) + SlidingPaneLayout.this.f9979f.getWidth());
                return Math.max(Math.min(i11, width), width - SlidingPaneLayout.this.f9982i);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2786d).leftMargin;
            return Math.min(Math.max(i11, paddingLeft), SlidingPaneLayout.this.f9982i + paddingLeft);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: d */
        public int mo9157d(View view) {
            return SlidingPaneLayout.this.f9982i;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: f */
        public void mo9158f(int i11, int i12) {
            if (m13148n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f9988o.m49976c(slidingPaneLayout.f9979f, i12);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: h */
        public void mo9160h(int i11, int i12) {
            if (m13148n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f9988o.m49976c(slidingPaneLayout.f9979f, i12);
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: i */
        public void mo9161i(View view, int i11) {
            SlidingPaneLayout.this.m13139s();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            if (SlidingPaneLayout.this.f9988o.m49956B() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.f9980g != 1.0f) {
                    slidingPaneLayout.m13129e(slidingPaneLayout.f9979f);
                    SlidingPaneLayout.this.f9989p = true;
                } else {
                    slidingPaneLayout.m13142v(slidingPaneLayout.f9979f);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.m13128d(slidingPaneLayout2.f9979f);
                    SlidingPaneLayout.this.f9989p = false;
                }
            }
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            SlidingPaneLayout.this.m13135o(i11);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: l */
        public void mo9164l(View view, float f11, float f12) {
            int paddingLeft;
            C2786d c2786d = (C2786d) view.getLayoutParams();
            if (SlidingPaneLayout.this.m13132k()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2786d).rightMargin;
                if (f11 < 0.0f || (f11 == 0.0f && SlidingPaneLayout.this.f9980g > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f9982i;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f9979f.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) c2786d).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f11 > 0.0f || (f11 == 0.0f && SlidingPaneLayout.this.f9980g > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f9982i;
                }
            }
            SlidingPaneLayout.this.f9988o.m49970P(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            if (m13148n()) {
                return ((C2786d) view.getLayoutParams()).f10005b;
            }
            return false;
        }

        /* renamed from: n */
        public final boolean m13148n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f9983j || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.m13133l() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.m13133l() || SlidingPaneLayout.this.getLockMode() != 2;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    public interface InterfaceC2787e {
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f */
    public static class C2788f extends FrameLayout {
        public C2788f(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    static {
        f9973x = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f9974a = 0;
        this.f9980g = 1.0f;
        this.f9987n = new CopyOnWriteArrayList();
        this.f9990q = true;
        this.f9991r = new Rect();
        this.f9992s = new ArrayList();
        this.f9995v = new C2783a();
        float f11 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.m7196A0(this, new C2784b());
        ViewCompat.m7220M0(this, 1);
        C14124c c14124cM49953o = C14124c.m49953o(this, 0.5f, new C2785c());
        this.f9988o = c14124cM49953o;
        c14124cM49953o.m49969O(f11 * 400.0f);
        setFoldingFeatureObserver(new FoldingFeatureObserver(AbstractC2905o.m13685a(context), ContextCompat.m6906j(context)));
    }

    /* renamed from: g */
    public static Activity m13120g(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private C21374c getSystemGestureInsets() {
        WindowInsetsCompat windowInsetsCompatM7225P;
        if (!f9973x || (windowInsetsCompatM7225P = ViewCompat.m7225P(this)) == null) {
            return null;
        }
        return windowInsetsCompatM7225P.m7462h();
    }

    /* renamed from: h */
    public static Rect m13121h(InterfaceC2900j interfaceC2900j, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = iArr[0];
        Rect rect = new Rect(i11, iArr[1], view.getWidth() + i11, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(interfaceC2900j.getBounds());
        boolean zIntersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !zIntersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    /* renamed from: i */
    public static int m13122i(View view) {
        return view instanceof C2788f ? ViewCompat.m7215K(((C2788f) view).getChildAt(0)) : ViewCompat.m7215K(view);
    }

    /* renamed from: n */
    public static int m13123n(View view, int i11, int i12) {
        C2786d c2786d = (C2786d) view.getLayoutParams();
        return (((ViewGroup.MarginLayoutParams) c2786d).width != 0 || c2786d.f10004a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK) : ViewGroup.getChildMeasureSpec(i11, i12, ((ViewGroup.MarginLayoutParams) c2786d).height);
    }

    private void setFoldingFeatureObserver(FoldingFeatureObserver foldingFeatureObserver) {
        this.f9996w = foldingFeatureObserver;
        foldingFeatureObserver.m13117f(this.f9995v);
    }

    /* renamed from: w */
    public static boolean m13124w(View view) {
        return view.isOpaque();
    }

    /* renamed from: a */
    public void m13125a(InterfaceC2787e interfaceC2787e) {
        this.f9987n.add(interfaceC2787e);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new C2788f(view), i11, layoutParams);
        } else {
            super.addView(view, i11, layoutParams);
        }
    }

    /* renamed from: b */
    public boolean m13126b() {
        return m13127c(0);
    }

    /* renamed from: c */
    public final boolean m13127c(int i11) {
        if (!this.f9978e) {
            this.f9989p = false;
        }
        if (!this.f9990q && !m13140t(1.0f, i11)) {
            return false;
        }
        this.f9989p = false;
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C2786d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f9988o.m49987n(true)) {
            if (this.f9978e) {
                ViewCompat.m7284p0(this);
            } else {
                this.f9988o.m49974a();
            }
        }
    }

    /* renamed from: d */
    public void m13128d(View view) {
        Iterator it = this.f9987n.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i11;
        int right;
        super.draw(canvas);
        Drawable drawable = m13132k() ? this.f9977d : this.f9976c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m13132k()) {
            right = childAt.getRight();
            i11 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i12 = left - intrinsicWidth;
            i11 = left;
            right = i12;
        }
        drawable.setBounds(right, top, i11, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        if (m13132k() ^ m13133l()) {
            this.f9988o.m49968N(1);
            C21374c systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                C14124c c14124c = this.f9988o;
                c14124c.m49967M(Math.max(c14124c.m49995x(), systemGestureInsets.f63316a));
            }
        } else {
            this.f9988o.m49968N(2);
            C21374c systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                C14124c c14124c2 = this.f9988o;
                c14124c2.m49967M(Math.max(c14124c2.m49995x(), systemGestureInsets2.f63318c));
            }
        }
        C2786d c2786d = (C2786d) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f9978e && !c2786d.f10005b && this.f9979f != null) {
            canvas.getClipBounds(this.f9991r);
            if (m13132k()) {
                Rect rect = this.f9991r;
                rect.left = Math.max(rect.left, this.f9979f.getRight());
            } else {
                Rect rect2 = this.f9991r;
                rect2.right = Math.min(rect2.right, this.f9979f.getLeft());
            }
            canvas.clipRect(this.f9991r);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j11);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    /* renamed from: e */
    public void m13129e(View view) {
        Iterator it = this.f9987n.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: f */
    public void m13130f(View view) {
        Iterator it = this.f9987n.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2786d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2786d((ViewGroup.MarginLayoutParams) layoutParams) : new C2786d(layoutParams);
    }

    @ColorInt
    @Deprecated
    public int getCoveredFadeColor() {
        return this.f9975b;
    }

    public final int getLockMode() {
        return this.f9993t;
    }

    @Px
    public int getParallaxDistance() {
        return this.f9984k;
    }

    @ColorInt
    @Deprecated
    public int getSliderFadeColor() {
        return this.f9974a;
    }

    /* renamed from: j */
    public boolean m13131j(View view) {
        if (view == null) {
            return false;
        }
        return this.f9978e && ((C2786d) view.getLayoutParams()).f10006c && this.f9980g > 0.0f;
    }

    /* renamed from: k */
    public boolean m13132k() {
        return ViewCompat.m7209H(this) == 1;
    }

    /* renamed from: l */
    public boolean m13133l() {
        return !this.f9978e || this.f9980g == 0.0f;
    }

    /* renamed from: m */
    public boolean m13134m() {
        return this.f9978e;
    }

    /* renamed from: o */
    public void m13135o(int i11) {
        if (this.f9979f == null) {
            this.f9980g = 0.0f;
            return;
        }
        boolean zM13132k = m13132k();
        C2786d c2786d = (C2786d) this.f9979f.getLayoutParams();
        int width = this.f9979f.getWidth();
        if (zM13132k) {
            i11 = (getWidth() - i11) - width;
        }
        float paddingRight = (i11 - ((zM13132k ? getPaddingRight() : getPaddingLeft()) + (zM13132k ? ((ViewGroup.MarginLayoutParams) c2786d).rightMargin : ((ViewGroup.MarginLayoutParams) c2786d).leftMargin))) / this.f9982i;
        this.f9980g = paddingRight;
        if (this.f9984k != 0) {
            m13138r(paddingRight);
        }
        m13130f(this.f9979f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Activity activityM13120g;
        super.onAttachedToWindow();
        this.f9990q = true;
        if (this.f9996w == null || (activityM13120g = m13120g(getContext())) == null) {
            return;
        }
        this.f9996w.m13116e(activityM13120g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9990q = true;
        FoldingFeatureObserver foldingFeatureObserver = this.f9996w;
        if (foldingFeatureObserver != null) {
            foldingFeatureObserver.m13118g();
        }
        if (this.f9992s.size() <= 0) {
            this.f9992s.clear();
        } else {
            AbstractC0272a.m854a(this.f9992s.get(0));
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f9978e && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f9989p = this.f9988o.m49960F(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f9978e || (this.f9983j && actionMasked != 0)) {
            this.f9988o.m49975b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.f9988o.m49975b();
            return false;
        }
        if (actionMasked == 0) {
            this.f9983j = false;
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f9985l = x11;
            this.f9986m = y11;
            if (this.f9988o.m49960F(this.f9979f, (int) x11, (int) y11) && m13131j(this.f9979f)) {
                z11 = true;
            }
            return !this.f9988o.m49971Q(motionEvent) || z11;
        }
        if (actionMasked == 2) {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            float fAbs = Math.abs(x12 - this.f9985l);
            float fAbs2 = Math.abs(y12 - this.f9986m);
            if (fAbs > this.f9988o.m49955A() && fAbs2 > fAbs) {
                this.f9988o.m49975b();
                this.f9983j = true;
                return false;
            }
        }
        z11 = false;
        if (this.f9988o.m49971Q(motionEvent)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00db  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int paddingTop;
        int iMin;
        int i13;
        int iMax;
        int iMakeMeasureSpec;
        int i14;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        } else if (mode2 != 1073741824) {
            iMin = 0;
            paddingTop = 0;
        } else {
            iMin = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        }
        int iMax2 = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f9979f = null;
        int i15 = iMax2;
        int i16 = 0;
        boolean z11 = false;
        float f11 = 0.0f;
        while (true) {
            i13 = 8;
            if (i16 >= childCount) {
                break;
            }
            View childAt = getChildAt(i16);
            C2786d c2786d = (C2786d) childAt.getLayoutParams();
            int i17 = iMax2;
            if (childAt.getVisibility() == 8) {
                c2786d.f10006c = false;
            } else {
                float f12 = c2786d.f10004a;
                if (f12 > 0.0f) {
                    f11 += f12;
                    if (((ViewGroup.MarginLayoutParams) c2786d).width == 0) {
                    }
                    i16 = i14 + 1;
                    iMax2 = i17;
                }
                int iMax3 = Math.max(i17 - (((ViewGroup.MarginLayoutParams) c2786d).leftMargin + ((ViewGroup.MarginLayoutParams) c2786d).rightMargin), 0);
                int i18 = ((ViewGroup.MarginLayoutParams) c2786d).width;
                i14 = i16;
                childAt.measure(i18 == -2 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode == 0 ? mode : Integer.MIN_VALUE) : i18 == -1 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode) : View.MeasureSpec.makeMeasureSpec(i18, UCCore.VERIFY_POLICY_QUICK), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c2786d).height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > iMin) {
                    if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    } else if (mode2 == 0) {
                        iMin = measuredHeight;
                    }
                }
                i15 -= measuredWidth;
                if (i14 != 0) {
                    boolean z12 = i15 < 0;
                    c2786d.f10005b = z12;
                    z11 |= z12;
                    if (z12) {
                        this.f9979f = childAt;
                    }
                }
                i16 = i14 + 1;
                iMax2 = i17;
            }
            i14 = i16;
            i16 = i14 + 1;
            iMax2 = i17;
        }
        int i19 = iMax2;
        if (z11 || f11 > 0.0f) {
            int i21 = 0;
            while (i21 < childCount) {
                View childAt2 = getChildAt(i21);
                if (childAt2.getVisibility() != i13) {
                    C2786d c2786d2 = (C2786d) childAt2.getLayoutParams();
                    int measuredWidth2 = (((ViewGroup.MarginLayoutParams) c2786d2).width != 0 || c2786d2.f10004a <= 0.0f) ? childAt2.getMeasuredWidth() : 0;
                    if (z11) {
                        iMax = i19 - (((ViewGroup.MarginLayoutParams) c2786d2).leftMargin + ((ViewGroup.MarginLayoutParams) c2786d2).rightMargin);
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, UCCore.VERIFY_POLICY_QUICK);
                    } else if (c2786d2.f10004a > 0.0f) {
                        iMax = ((int) ((c2786d2.f10004a * Math.max(0, i15)) / f11)) + measuredWidth2;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, UCCore.VERIFY_POLICY_QUICK);
                    } else {
                        iMax = measuredWidth2;
                        iMakeMeasureSpec = 0;
                    }
                    int iM13123n = m13123n(childAt2, i12, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth2 != iMax) {
                        childAt2.measure(iMakeMeasureSpec, iM13123n);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                iMin = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 == 0) {
                                iMin = measuredHeight2;
                            }
                        }
                    }
                }
                i21++;
                i13 = 8;
            }
        }
        ArrayList arrayListM13141u = m13141u();
        if (arrayListM13141u != null && !z11) {
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = (Rect) arrayListM13141u.get(i22);
                    C2786d c2786d3 = (C2786d) childAt3.getLayoutParams();
                    int i23 = ((ViewGroup.MarginLayoutParams) c2786d3).leftMargin + ((ViewGroup.MarginLayoutParams) c2786d3).rightMargin;
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), iMakeMeasureSpec2);
                    if ((childAt3.getMeasuredWidthAndState() & UCExtension.EXTEND_INPUT_TYPE_DIGIT) == 1 || (m13122i(childAt3) != 0 && rect.width() < m13122i(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(i19 - i23, UCCore.VERIFY_POLICY_QUICK), iMakeMeasureSpec2);
                        if (i22 != 0) {
                            c2786d3.f10005b = true;
                            this.f9979f = childAt3;
                            z11 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), UCCore.VERIFY_POLICY_QUICK), iMakeMeasureSpec2);
                    }
                }
            }
        }
        setMeasuredDimension(size, iMin + getPaddingTop() + getPaddingBottom());
        this.f9978e = z11;
        if (this.f9988o.m49956B() == 0 || z11) {
            return;
        }
        this.f9988o.m49974a();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        if (savedState.f9997c) {
            m13136p();
        } else {
            m13126b();
        }
        this.f9989p = savedState.f9997c;
        setLockMode(savedState.f9998d);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9997c = m13134m() ? m13133l() : this.f9989p;
        savedState.f9998d = this.f9993t;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            this.f9990q = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f9978e) {
            return super.onTouchEvent(motionEvent);
        }
        this.f9988o.m49961G(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f9985l = x11;
            this.f9986m = y11;
            return true;
        }
        if (actionMasked == 1 && m13131j(this.f9979f)) {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            float f11 = x12 - this.f9985l;
            float f12 = y12 - this.f9986m;
            int iM49955A = this.f9988o.m49955A();
            if ((f11 * f11) + (f12 * f12) < iM49955A * iM49955A && this.f9988o.m49960F(this.f9979f, (int) x12, (int) y12)) {
                m13127c(0);
            }
        }
        return true;
    }

    /* renamed from: p */
    public boolean m13136p() {
        return m13137q(0);
    }

    /* renamed from: q */
    public final boolean m13137q(int i11) {
        if (!this.f9978e) {
            this.f9989p = true;
        }
        if (!this.f9990q && !m13140t(0.0f, i11)) {
            return false;
        }
        this.f9989p = true;
        return true;
    }

    /* renamed from: r */
    public final void m13138r(float f11) {
        boolean zM13132k = m13132k();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != this.f9979f) {
                float f12 = 1.0f - this.f9981h;
                int i12 = this.f9984k;
                this.f9981h = f11;
                int i13 = ((int) (f12 * i12)) - ((int) ((1.0f - f11) * i12));
                if (zM13132k) {
                    i13 = -i13;
                }
                childAt.offsetLeftAndRight(i13);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof C2788f) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f9978e) {
            return;
        }
        this.f9989p = view == this.f9979f;
    }

    /* renamed from: s */
    public void m13139s() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Deprecated
    public void setCoveredFadeColor(@ColorInt int i11) {
        this.f9975b = i11;
    }

    public final void setLockMode(int i11) {
        this.f9993t = i11;
    }

    @Deprecated
    public void setPanelSlideListener(@Nullable InterfaceC2787e interfaceC2787e) {
        if (interfaceC2787e != null) {
            m13125a(interfaceC2787e);
        }
    }

    public void setParallaxDistance(@Px int i11) {
        this.f9984k = i11;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f9976c = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f9977d = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i11) {
        setShadowDrawableLeft(getResources().getDrawable(i11));
    }

    public void setShadowResourceLeft(int i11) {
        setShadowDrawableLeft(ContextCompat.m6903g(getContext(), i11));
    }

    public void setShadowResourceRight(int i11) {
        setShadowDrawableRight(ContextCompat.m6903g(getContext(), i11));
    }

    @Deprecated
    public void setSliderFadeColor(@ColorInt int i11) {
        this.f9974a = i11;
    }

    /* renamed from: t */
    public boolean m13140t(float f11, int i11) {
        int paddingLeft;
        if (!this.f9978e) {
            return false;
        }
        boolean zM13132k = m13132k();
        C2786d c2786d = (C2786d) this.f9979f.getLayoutParams();
        if (zM13132k) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2786d).rightMargin) + (f11 * this.f9982i)) + this.f9979f.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2786d).leftMargin + (f11 * this.f9982i));
        }
        C14124c c14124c = this.f9988o;
        View view = this.f9979f;
        if (!c14124c.m49972R(view, paddingLeft, view.getTop())) {
            return false;
        }
        m13139s();
        ViewCompat.m7284p0(this);
        return true;
    }

    /* renamed from: u */
    public final ArrayList m13141u() {
        Rect rectM13121h;
        InterfaceC2900j interfaceC2900j = this.f9994u;
        if (interfaceC2900j == null || !interfaceC2900j.mo13661a() || this.f9994u.getBounds().left == 0 || this.f9994u.getBounds().top != 0 || (rectM13121h = m13121h(this.f9994u, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), rectM13121h.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList(Arrays.asList(rect, new Rect(Math.min(width, rectM13121h.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    /* renamed from: v */
    public void m13142v(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        boolean z11;
        View view2 = view;
        boolean zM13132k = m13132k();
        int width = zM13132k ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zM13132k ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m13124w(view2)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (i11 < childCount && (childAt = getChildAt(i11)) != view2) {
            if (childAt.getVisibility() == 8) {
                z11 = zM13132k;
            } else {
                z11 = zM13132k;
                childAt.setVisibility((Math.max(zM13132k ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zM13132k ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i11++;
            view2 = view;
            zM13132k = z11;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    public static class C2786d extends ViewGroup.MarginLayoutParams {

        /* renamed from: d */
        public static final int[] f10003d = {R.attr.layout_weight};

        /* renamed from: a */
        public float f10004a;

        /* renamed from: b */
        public boolean f10005b;

        /* renamed from: c */
        public boolean f10006c;

        public C2786d() {
            super(-1, -1);
            this.f10004a = 0.0f;
        }

        public C2786d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f10004a = 0.0f;
        }

        public C2786d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f10004a = 0.0f;
        }

        public C2786d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10004a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f10003d);
            this.f10004a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2786d(getContext(), attributeSet);
    }
}
