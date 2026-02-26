package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.C1665a;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.KotlinVersion;
import p007a3.C0105y;
import p354k4.AbstractC17674a;

/* loaded from: classes3.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: w0 */
    public static final int[] f10277w0 = {R.attr.layout_gravity};

    /* renamed from: x0 */
    public static final Comparator f10278x0 = new C2839a();

    /* renamed from: y0 */
    public static final Interpolator f10279y0 = new InterpolatorC2840b();

    /* renamed from: z0 */
    public static final C2850l f10280z0 = new C2850l();

    /* renamed from: A */
    public int f10281A;

    /* renamed from: B */
    public int f10282B;

    /* renamed from: C */
    public int f10283C;

    /* renamed from: D */
    public float f10284D;

    /* renamed from: E */
    public float f10285E;

    /* renamed from: F */
    public float f10286F;

    /* renamed from: G */
    public float f10287G;

    /* renamed from: H */
    public int f10288H;

    /* renamed from: I */
    public VelocityTracker f10289I;

    /* renamed from: J */
    public int f10290J;

    /* renamed from: K */
    public int f10291K;

    /* renamed from: L */
    public int f10292L;

    /* renamed from: M */
    public int f10293M;

    /* renamed from: N */
    public boolean f10294N;

    /* renamed from: O */
    public EdgeEffect f10295O;

    /* renamed from: P */
    public EdgeEffect f10296P;

    /* renamed from: Q */
    public boolean f10297Q;

    /* renamed from: R */
    public boolean f10298R;

    /* renamed from: S */
    public boolean f10299S;

    /* renamed from: V */
    public int f10300V;

    /* renamed from: W */
    public List f10301W;

    /* renamed from: a */
    public int f10302a;

    /* renamed from: b */
    public final ArrayList f10303b;

    /* renamed from: c */
    public final C2843e f10304c;

    /* renamed from: c0 */
    public InterfaceC2847i f10305c0;

    /* renamed from: d */
    public final Rect f10306d;

    /* renamed from: e */
    public AbstractC17674a f10307e;

    /* renamed from: f */
    public int f10308f;

    /* renamed from: g */
    public int f10309g;

    /* renamed from: h */
    public Parcelable f10310h;

    /* renamed from: i */
    public ClassLoader f10311i;

    /* renamed from: j */
    public Scroller f10312j;

    /* renamed from: k */
    public boolean f10313k;

    /* renamed from: k0 */
    public InterfaceC2847i f10314k0;

    /* renamed from: l */
    public C2849k f10315l;

    /* renamed from: m */
    public int f10316m;

    /* renamed from: n */
    public Drawable f10317n;

    /* renamed from: o */
    public int f10318o;

    /* renamed from: p */
    public int f10319p;

    /* renamed from: p0 */
    public List f10320p0;

    /* renamed from: q */
    public float f10321q;

    /* renamed from: q0 */
    public InterfaceC2848j f10322q0;

    /* renamed from: r */
    public float f10323r;

    /* renamed from: r0 */
    public int f10324r0;

    /* renamed from: s */
    public int f10325s;

    /* renamed from: s0 */
    public int f10326s0;

    /* renamed from: t */
    public int f10327t;

    /* renamed from: t0 */
    public ArrayList f10328t0;

    /* renamed from: u */
    public boolean f10329u;

    /* renamed from: u0 */
    public final Runnable f10330u0;

    /* renamed from: v */
    public boolean f10331v;

    /* renamed from: v0 */
    public int f10332v0;

    /* renamed from: w */
    public boolean f10333w;

    /* renamed from: x */
    public int f10334x;

    /* renamed from: y */
    public boolean f10335y;

    /* renamed from: z */
    public boolean f10336z;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2838a();

        /* renamed from: c */
        public int f10337c;

        /* renamed from: d */
        public Parcelable f10338d;

        /* renamed from: e */
        public ClassLoader f10339e;

        /* renamed from: androidx.viewpager.widget.ViewPager$SavedState$a */
        public static class C2838a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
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

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f10337c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f10337c);
            parcel.writeParcelable(this.f10338d, i11);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f10337c = parcel.readInt();
            this.f10338d = parcel.readParcelable(classLoader);
            this.f10339e = classLoader;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    public static class C2839a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C2843e c2843e, C2843e c2843e2) {
            return c2843e.f10344b - c2843e2.f10344b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    public static class InterpolatorC2840b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    public class RunnableC2841c implements Runnable {
        public RunnableC2841c() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m13428E();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    public class C2842d implements InterfaceC1706u {

        /* renamed from: a */
        public final Rect f10341a = new Rect();

        public C2842d() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat windowInsetsCompatM7274k0 = ViewCompat.m7274k0(view, windowInsetsCompat);
            if (windowInsetsCompatM7274k0.m7469p()) {
                return windowInsetsCompatM7274k0;
            }
            Rect rect = this.f10341a;
            rect.left = windowInsetsCompatM7274k0.m7464j();
            rect.top = windowInsetsCompatM7274k0.m7466l();
            rect.right = windowInsetsCompatM7274k0.m7465k();
            rect.bottom = windowInsetsCompatM7274k0.m7463i();
            int childCount = ViewPager.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                WindowInsetsCompat windowInsetsCompatM7275l = ViewCompat.m7275l(ViewPager.this.getChildAt(i11), windowInsetsCompatM7274k0);
                rect.left = Math.min(windowInsetsCompatM7275l.m7464j(), rect.left);
                rect.top = Math.min(windowInsetsCompatM7275l.m7466l(), rect.top);
                rect.right = Math.min(windowInsetsCompatM7275l.m7465k(), rect.right);
                rect.bottom = Math.min(windowInsetsCompatM7275l.m7463i(), rect.bottom);
            }
            return windowInsetsCompatM7274k0.m7471r(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    public static class C2843e {

        /* renamed from: a */
        public Object f10343a;

        /* renamed from: b */
        public int f10344b;

        /* renamed from: c */
        public boolean f10345c;

        /* renamed from: d */
        public float f10346d;

        /* renamed from: e */
        public float f10347e;
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    public class C2845g extends C1665a {
        public C2845g() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC17674a abstractC17674a;
            super.mo7530f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m13473n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC17674a = ViewPager.this.f10307e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC17674a.mo17375f());
            accessibilityEvent.setFromIndex(ViewPager.this.f10308f);
            accessibilityEvent.setToIndex(ViewPager.this.f10308f);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m331o0(ViewPager.class.getName());
            c0105y.m281L0(m13473n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c0105y.m306a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c0105y.m306a(8192);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) throws Resources.NotFoundException {
            if (super.mo7534j(view, i11, bundle)) {
                return true;
            }
            if (i11 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f10308f + 1);
                return true;
            }
            if (i11 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f10308f - 1);
            return true;
        }

        /* renamed from: n */
        public final boolean m13473n() {
            AbstractC17674a abstractC17674a = ViewPager.this.f10307e;
            return abstractC17674a != null && abstractC17674a.mo17375f() > 1;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    public interface InterfaceC2846h {
        /* renamed from: a */
        void mo13474a(ViewPager viewPager, AbstractC17674a abstractC17674a, AbstractC17674a abstractC17674a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    public interface InterfaceC2847i {
        /* renamed from: a */
        void mo13475a(int i11, float f11, int i12);

        /* renamed from: b */
        void mo13476b(int i11);

        /* renamed from: c */
        void mo13477c(int i11);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    public interface InterfaceC2848j {
        /* renamed from: a */
        void mo13478a(View view, float f11);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    public class C2849k extends DataSetObserver {
        public C2849k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            ViewPager.this.m13451h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            ViewPager.this.m13451h();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    public static class C2850l implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C2844f c2844f = (C2844f) view.getLayoutParams();
            C2844f c2844f2 = (C2844f) view2.getLayoutParams();
            boolean z11 = c2844f.f10348a;
            return z11 != c2844f2.f10348a ? z11 ? 1 : -1 : c2844f.f10352e - c2844f2.f10352e;
        }
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10303b = new ArrayList();
        this.f10304c = new C2843e();
        this.f10306d = new Rect();
        this.f10309g = -1;
        this.f10310h = null;
        this.f10311i = null;
        this.f10321q = -3.4028235E38f;
        this.f10323r = Float.MAX_VALUE;
        this.f10334x = 1;
        this.f10288H = -1;
        this.f10297Q = true;
        this.f10298R = false;
        this.f10330u0 = new RunnableC2841c();
        this.f10332v0 = 0;
        m13465v();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z11) {
        if (this.f10331v != z11) {
            this.f10331v = z11;
        }
    }

    /* renamed from: w */
    public static boolean m13423w(View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    /* renamed from: A */
    public boolean m13424A() throws Resources.NotFoundException {
        int i11 = this.f10308f;
        if (i11 <= 0) {
            return false;
        }
        m13437N(i11 - 1, true);
        return true;
    }

    /* renamed from: B */
    public boolean m13425B() throws Resources.NotFoundException {
        AbstractC17674a abstractC17674a = this.f10307e;
        if (abstractC17674a == null || this.f10308f >= abstractC17674a.mo17375f() - 1) {
            return false;
        }
        m13437N(this.f10308f + 1, true);
        return true;
    }

    /* renamed from: C */
    public final boolean m13426C(int i11) {
        if (this.f10303b.size() == 0) {
            if (this.f10297Q) {
                return false;
            }
            this.f10299S = false;
            m13467y(0, 0.0f, 0);
            if (this.f10299S) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2843e c2843eM13463t = m13463t();
        int clientWidth = getClientWidth();
        int i12 = this.f10316m;
        int i13 = clientWidth + i12;
        float f11 = clientWidth;
        int i14 = c2843eM13463t.f10344b;
        float f12 = ((i11 / f11) - c2843eM13463t.f10347e) / (c2843eM13463t.f10346d + (i12 / f11));
        this.f10299S = false;
        m13467y(i14, f12, (int) (i13 * f12));
        if (this.f10299S) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: D */
    public final boolean m13427D(float f11) {
        boolean z11;
        boolean z12;
        float f12 = this.f10284D - f11;
        this.f10284D = f11;
        float scrollX = getScrollX() + f12;
        float clientWidth = getClientWidth();
        float f13 = this.f10321q * clientWidth;
        float f14 = this.f10323r * clientWidth;
        boolean z13 = false;
        C2843e c2843e = (C2843e) this.f10303b.get(0);
        ArrayList arrayList = this.f10303b;
        C2843e c2843e2 = (C2843e) arrayList.get(arrayList.size() - 1);
        if (c2843e.f10344b != 0) {
            f13 = c2843e.f10347e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (c2843e2.f10344b != this.f10307e.mo17375f() - 1) {
            f14 = c2843e2.f10347e * clientWidth;
            z12 = false;
        } else {
            z12 = true;
        }
        if (scrollX < f13) {
            if (z11) {
                this.f10295O.onPull(Math.abs(f13 - scrollX) / clientWidth);
                z13 = true;
            }
            scrollX = f13;
        } else if (scrollX > f14) {
            if (z12) {
                this.f10296P.onPull(Math.abs(scrollX - f14) / clientWidth);
                z13 = true;
            }
            scrollX = f14;
        }
        int i11 = (int) scrollX;
        this.f10284D += scrollX - i11;
        scrollTo(i11, getScrollY());
        m13426C(i11);
        return z13;
    }

    /* renamed from: E */
    public void m13428E() throws Resources.NotFoundException {
        m13429F(this.f10308f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13429F(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m13429F(int):void");
    }

    /* renamed from: G */
    public final void m13430G(int i11, int i12, int i13, int i14) {
        if (i12 > 0 && !this.f10303b.isEmpty()) {
            if (!this.f10312j.isFinished()) {
                this.f10312j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i12 - getPaddingLeft()) - getPaddingRight()) + i14)) * (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)), getScrollY());
                return;
            }
        }
        C2843e c2843eM13464u = m13464u(this.f10308f);
        int iMin = (int) ((c2843eM13464u != null ? Math.min(c2843eM13464u.f10347e, this.f10323r) : 0.0f) * ((i11 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m13450g(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* renamed from: H */
    public final void m13431H() {
        int i11 = 0;
        while (i11 < getChildCount()) {
            if (!((C2844f) getChildAt(i11).getLayoutParams()).f10348a) {
                removeViewAt(i11);
                i11--;
            }
            i11++;
        }
    }

    /* renamed from: I */
    public void m13432I(InterfaceC2846h interfaceC2846h) {
        List list = this.f10320p0;
        if (list != null) {
            list.remove(interfaceC2846h);
        }
    }

    /* renamed from: J */
    public void m13433J(InterfaceC2847i interfaceC2847i) {
        List list = this.f10301W;
        if (list != null) {
            list.remove(interfaceC2847i);
        }
    }

    /* renamed from: K */
    public final void m13434K(boolean z11) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z11);
        }
    }

    /* renamed from: L */
    public final boolean m13435L() {
        this.f10288H = -1;
        m13458o();
        this.f10295O.onRelease();
        this.f10296P.onRelease();
        return this.f10295O.isFinished() || this.f10296P.isFinished();
    }

    /* renamed from: M */
    public final void m13436M(int i11, boolean z11, int i12, boolean z12) throws Resources.NotFoundException {
        C2843e c2843eM13464u = m13464u(i11);
        int clientWidth = c2843eM13464u != null ? (int) (getClientWidth() * Math.max(this.f10321q, Math.min(c2843eM13464u.f10347e, this.f10323r))) : 0;
        if (z11) {
            m13442S(clientWidth, 0, i12);
            if (z12) {
                m13454k(i11);
                return;
            }
            return;
        }
        if (z12) {
            m13454k(i11);
        }
        m13450g(false);
        scrollTo(clientWidth, 0);
        m13426C(clientWidth);
    }

    /* renamed from: N */
    public void m13437N(int i11, boolean z11) throws Resources.NotFoundException {
        this.f10333w = false;
        m13438O(i11, z11, false);
    }

    /* renamed from: O */
    public void m13438O(int i11, boolean z11, boolean z12) throws Resources.NotFoundException {
        m13439P(i11, z11, z12, 0);
    }

    /* renamed from: P */
    public void m13439P(int i11, boolean z11, boolean z12, int i12) throws Resources.NotFoundException {
        AbstractC17674a abstractC17674a = this.f10307e;
        if (abstractC17674a == null || abstractC17674a.mo17375f() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z12 && this.f10308f == i11 && this.f10303b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 >= this.f10307e.mo17375f()) {
            i11 = this.f10307e.mo17375f() - 1;
        }
        int i13 = this.f10334x;
        int i14 = this.f10308f;
        if (i11 > i14 + i13 || i11 < i14 - i13) {
            for (int i15 = 0; i15 < this.f10303b.size(); i15++) {
                ((C2843e) this.f10303b.get(i15)).f10345c = true;
            }
        }
        boolean z13 = this.f10308f != i11;
        if (!this.f10297Q) {
            m13429F(i11);
            m13436M(i11, z11, i12, z13);
        } else {
            this.f10308f = i11;
            if (z13) {
                m13454k(i11);
            }
            requestLayout();
        }
    }

    /* renamed from: Q */
    public void m13440Q(boolean z11, InterfaceC2848j interfaceC2848j) throws Resources.NotFoundException {
        m13441R(z11, interfaceC2848j, 2);
    }

    /* renamed from: R */
    public void m13441R(boolean z11, InterfaceC2848j interfaceC2848j, int i11) throws Resources.NotFoundException {
        boolean z12 = interfaceC2848j != null;
        boolean z13 = z12 != (this.f10322q0 != null);
        this.f10322q0 = interfaceC2848j;
        setChildrenDrawingOrderEnabled(z12);
        if (z12) {
            this.f10326s0 = z11 ? 2 : 1;
            this.f10324r0 = i11;
        } else {
            this.f10326s0 = 0;
        }
        if (z13) {
            m13428E();
        }
    }

    /* renamed from: S */
    public void m13442S(int i11, int i12, int i13) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f10312j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f10313k ? this.f10312j.getCurrX() : this.f10312j.getStartX();
            this.f10312j.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i14 = scrollX;
        int scrollY = getScrollY();
        int i15 = i11 - i14;
        int i16 = i12 - scrollY;
        if (i15 == 0 && i16 == 0) {
            m13450g(false);
            m13428E();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i17 = clientWidth / 2;
        float f11 = clientWidth;
        float f12 = i17;
        float fM13456m = f12 + (m13456m(Math.min(1.0f, (Math.abs(i15) * 1.0f) / f11)) * f12);
        int iAbs = Math.abs(i13);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fM13456m / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i15) / ((f11 * this.f10307e.m57583j(this.f10308f)) + this.f10316m)) + 1.0f) * 100.0f), 600);
        this.f10313k = false;
        this.f10312j.startScroll(i14, scrollY, i15, i16, iMin);
        ViewCompat.m7284p0(this);
    }

    /* renamed from: T */
    public final void m13443T() {
        if (this.f10326s0 != 0) {
            ArrayList arrayList = this.f10328t0;
            if (arrayList == null) {
                this.f10328t0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                this.f10328t0.add(getChildAt(i11));
            }
            Collections.sort(this.f10328t0, f10280z0);
        }
    }

    /* renamed from: a */
    public C2843e m13444a(int i11, int i12) {
        C2843e c2843e = new C2843e();
        c2843e.f10344b = i11;
        c2843e.f10343a = this.f10307e.mo17377k(this, i11);
        c2843e.f10346d = this.f10307e.m57583j(i11);
        if (i12 < 0 || i12 >= this.f10303b.size()) {
            this.f10303b.add(c2843e);
            return c2843e;
        }
        this.f10303b.add(i12, c2843e);
        return c2843e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i11, int i12) {
        C2843e c2843eM13462s;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0 && (c2843eM13462s = m13462s(childAt)) != null && c2843eM13462s.f10344b == this.f10308f) {
                    childAt.addFocusables(arrayList, i11, i12);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i12 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        C2843e c2843eM13462s;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (c2843eM13462s = m13462s(childAt)) != null && c2843eM13462s.f10344b == this.f10308f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C2844f c2844f = (C2844f) layoutParams;
        boolean zM13423w = c2844f.f10348a | m13423w(view);
        c2844f.f10348a = zM13423w;
        if (!this.f10329u) {
            super.addView(view, i11, layoutParams);
        } else {
            if (zM13423w) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c2844f.f10351d = true;
            addViewInLayout(view, i11, layoutParams);
        }
    }

    /* renamed from: b */
    public void m13445b(InterfaceC2846h interfaceC2846h) {
        if (this.f10320p0 == null) {
            this.f10320p0 = new ArrayList();
        }
        this.f10320p0.add(interfaceC2846h);
    }

    /* renamed from: c */
    public void m13446c(InterfaceC2847i interfaceC2847i) {
        if (this.f10301W == null) {
            this.f10301W = new ArrayList();
        }
        this.f10301W.add(interfaceC2847i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        if (this.f10307e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i11 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f10321q)) : i11 > 0 && scrollX < ((int) (((float) clientWidth) * this.f10323r));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C2844f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f10313k = true;
        if (this.f10312j.isFinished() || !this.f10312j.computeScrollOffset()) {
            m13450g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f10312j.getCurrX();
        int currY = this.f10312j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m13426C(currX)) {
                this.f10312j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m7284p0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m13447d(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L63
        L9:
            if (r0 == 0) goto L63
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L63
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L63:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lb3
            if (r1 == r0) goto Lb3
            if (r5 != r3) goto L93
            android.graphics.Rect r2 = r4.f10306d
            android.graphics.Rect r2 = r4.m13460q(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f10306d
            android.graphics.Rect r3 = r4.m13460q(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8e
            if (r2 < r3) goto L8e
            boolean r0 = r4.m13424A()
            goto Lca
        L8e:
            boolean r0 = r1.requestFocus()
            goto Lca
        L93:
            if (r5 != r2) goto Lbf
            android.graphics.Rect r2 = r4.f10306d
            android.graphics.Rect r2 = r4.m13460q(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f10306d
            android.graphics.Rect r3 = r4.m13460q(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto Lae
            if (r2 > r3) goto Lae
            boolean r0 = r4.m13425B()
            goto Lca
        Lae:
            boolean r0 = r1.requestFocus()
            goto Lca
        Lb3:
            if (r5 == r3) goto Lc6
            r0 = 1
            if (r5 != r0) goto Lb9
            goto Lc6
        Lb9:
            if (r5 == r2) goto Lc1
            r0 = 2
            if (r5 != r0) goto Lbf
            goto Lc1
        Lbf:
            r0 = 0
            goto Lca
        Lc1:
            boolean r0 = r4.m13425B()
            goto Lca
        Lc6:
            boolean r0 = r4.m13424A()
        Lca:
            if (r0 == 0) goto Ld3
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Ld3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m13447d(int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m13459p(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2843e c2843eM13462s;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (c2843eM13462s = m13462s(childAt)) != null && c2843eM13462s.f10344b == this.f10308f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC17674a abstractC17674a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC17674a = this.f10307e) != null && abstractC17674a.mo17375f() > 1)) {
            if (!this.f10295O.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f10321q * width);
                this.f10295O.setSize(height, width);
                zDraw = this.f10295O.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f10296P.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f10323r + 1.0f)) * width2);
                this.f10296P.setSize(height2, width2);
                zDraw |= this.f10296P.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f10295O.finish();
            this.f10296P.finish();
        }
        if (zDraw) {
            ViewCompat.m7284p0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f10317n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: e */
    public final void m13448e(C2843e c2843e, int i11, C2843e c2843e2) {
        int i12;
        int i13;
        C2843e c2843e3;
        C2843e c2843e4;
        int iMo17375f = this.f10307e.mo17375f();
        int clientWidth = getClientWidth();
        float f11 = clientWidth > 0 ? this.f10316m / clientWidth : 0.0f;
        if (c2843e2 != null) {
            int i14 = c2843e2.f10344b;
            int i15 = c2843e.f10344b;
            if (i14 < i15) {
                float fM57583j = c2843e2.f10347e + c2843e2.f10346d + f11;
                int i16 = i14 + 1;
                int i17 = 0;
                while (i16 <= c2843e.f10344b && i17 < this.f10303b.size()) {
                    Object obj = this.f10303b.get(i17);
                    while (true) {
                        c2843e4 = (C2843e) obj;
                        if (i16 <= c2843e4.f10344b || i17 >= this.f10303b.size() - 1) {
                            break;
                        }
                        i17++;
                        obj = this.f10303b.get(i17);
                    }
                    while (i16 < c2843e4.f10344b) {
                        fM57583j += this.f10307e.m57583j(i16) + f11;
                        i16++;
                    }
                    c2843e4.f10347e = fM57583j;
                    fM57583j += c2843e4.f10346d + f11;
                    i16++;
                }
            } else if (i14 > i15) {
                int size = this.f10303b.size() - 1;
                float fM57583j2 = c2843e2.f10347e;
                while (true) {
                    i14--;
                    if (i14 < c2843e.f10344b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f10303b.get(size);
                    while (true) {
                        c2843e3 = (C2843e) obj2;
                        if (i14 >= c2843e3.f10344b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f10303b.get(size);
                    }
                    while (i14 > c2843e3.f10344b) {
                        fM57583j2 -= this.f10307e.m57583j(i14) + f11;
                        i14--;
                    }
                    fM57583j2 -= c2843e3.f10346d + f11;
                    c2843e3.f10347e = fM57583j2;
                }
            }
        }
        int size2 = this.f10303b.size();
        float fM57583j3 = c2843e.f10347e;
        int i18 = c2843e.f10344b;
        int i19 = i18 - 1;
        this.f10321q = i18 == 0 ? fM57583j3 : -3.4028235E38f;
        int i21 = iMo17375f - 1;
        this.f10323r = i18 == i21 ? (c2843e.f10346d + fM57583j3) - 1.0f : Float.MAX_VALUE;
        int i22 = i11 - 1;
        while (i22 >= 0) {
            C2843e c2843e5 = (C2843e) this.f10303b.get(i22);
            while (true) {
                i13 = c2843e5.f10344b;
                if (i19 <= i13) {
                    break;
                }
                fM57583j3 -= this.f10307e.m57583j(i19) + f11;
                i19--;
            }
            fM57583j3 -= c2843e5.f10346d + f11;
            c2843e5.f10347e = fM57583j3;
            if (i13 == 0) {
                this.f10321q = fM57583j3;
            }
            i22--;
            i19--;
        }
        float fM57583j4 = c2843e.f10347e + c2843e.f10346d + f11;
        int i23 = c2843e.f10344b + 1;
        int i24 = i11 + 1;
        while (i24 < size2) {
            C2843e c2843e6 = (C2843e) this.f10303b.get(i24);
            while (true) {
                i12 = c2843e6.f10344b;
                if (i23 >= i12) {
                    break;
                }
                fM57583j4 += this.f10307e.m57583j(i23) + f11;
                i23++;
            }
            if (i12 == i21) {
                this.f10323r = (c2843e6.f10346d + fM57583j4) - 1.0f;
            }
            c2843e6.f10347e = fM57583j4;
            fM57583j4 += c2843e6.f10346d + f11;
            i24++;
            i23++;
        }
        this.f10298R = false;
    }

    /* renamed from: f */
    public boolean m13449f(View view, boolean z11, int i11, int i12, int i13) {
        int i14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom() && m13449f(childAt, true, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z11 && view.canScrollHorizontally(-i11);
    }

    /* renamed from: g */
    public final void m13450g(boolean z11) {
        boolean z12 = this.f10332v0 == 2;
        if (z12) {
            setScrollingCacheEnabled(false);
            if (!this.f10312j.isFinished()) {
                this.f10312j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f10312j.getCurrX();
                int currY = this.f10312j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m13426C(currX);
                    }
                }
            }
        }
        this.f10333w = false;
        for (int i11 = 0; i11 < this.f10303b.size(); i11++) {
            C2843e c2843e = (C2843e) this.f10303b.get(i11);
            if (c2843e.f10345c) {
                c2843e.f10345c = false;
                z12 = true;
            }
        }
        if (z12) {
            if (z11) {
                ViewCompat.m7286q0(this, this.f10330u0);
            } else {
                this.f10330u0.run();
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2844f();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public AbstractC17674a getAdapter() {
        return this.f10307e;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        if (this.f10326s0 == 2) {
            i12 = (i11 - 1) - i12;
        }
        return ((C2844f) ((View) this.f10328t0.get(i12)).getLayoutParams()).f10353f;
    }

    public int getCurrentItem() {
        return this.f10308f;
    }

    public int getOffscreenPageLimit() {
        return this.f10334x;
    }

    public int getPageMargin() {
        return this.f10316m;
    }

    /* renamed from: h */
    public void m13451h() throws Resources.NotFoundException {
        int iMo17375f = this.f10307e.mo17375f();
        this.f10302a = iMo17375f;
        boolean z11 = this.f10303b.size() < (this.f10334x * 2) + 1 && this.f10303b.size() < iMo17375f;
        int iMax = this.f10308f;
        int i11 = 0;
        boolean z12 = false;
        while (i11 < this.f10303b.size()) {
            C2843e c2843e = (C2843e) this.f10303b.get(i11);
            int iMo17376h = this.f10307e.mo17376h(c2843e.f10343a);
            if (iMo17376h != -1) {
                if (iMo17376h == -2) {
                    this.f10303b.remove(i11);
                    i11--;
                    if (!z12) {
                        this.f10307e.mo17379u(this);
                        z12 = true;
                    }
                    this.f10307e.mo17373c(this, c2843e.f10344b, c2843e.f10343a);
                    int i12 = this.f10308f;
                    if (i12 == c2843e.f10344b) {
                        iMax = Math.max(0, Math.min(i12, iMo17375f - 1));
                    }
                } else {
                    int i13 = c2843e.f10344b;
                    if (i13 != iMo17376h) {
                        if (i13 == this.f10308f) {
                            iMax = iMo17376h;
                        }
                        c2843e.f10344b = iMo17376h;
                    }
                }
                z11 = true;
            }
            i11++;
        }
        if (z12) {
            this.f10307e.mo17374e(this);
        }
        Collections.sort(this.f10303b, f10278x0);
        if (z11) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                C2844f c2844f = (C2844f) getChildAt(i14).getLayoutParams();
                if (!c2844f.f10348a) {
                    c2844f.f10350c = 0.0f;
                }
            }
            m13438O(iMax, false, true);
            requestLayout();
        }
    }

    /* renamed from: i */
    public final int m13452i(int i11, float f11, int i12, int i13) {
        if (Math.abs(i13) <= this.f10292L || Math.abs(i12) <= this.f10290J) {
            i11 += (int) (f11 + (i11 >= this.f10308f ? 0.4f : 0.6f));
        } else if (i12 <= 0) {
            i11++;
        }
        if (this.f10303b.size() <= 0) {
            return i11;
        }
        return Math.max(((C2843e) this.f10303b.get(0)).f10344b, Math.min(i11, ((C2843e) this.f10303b.get(r4.size() - 1)).f10344b));
    }

    /* renamed from: j */
    public final void m13453j(int i11, float f11, int i12) {
        InterfaceC2847i interfaceC2847i = this.f10305c0;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13475a(i11, f11, i12);
        }
        List list = this.f10301W;
        if (list != null) {
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                InterfaceC2847i interfaceC2847i2 = (InterfaceC2847i) this.f10301W.get(i13);
                if (interfaceC2847i2 != null) {
                    interfaceC2847i2.mo13475a(i11, f11, i12);
                }
            }
        }
        InterfaceC2847i interfaceC2847i3 = this.f10314k0;
        if (interfaceC2847i3 != null) {
            interfaceC2847i3.mo13475a(i11, f11, i12);
        }
    }

    /* renamed from: k */
    public final void m13454k(int i11) {
        InterfaceC2847i interfaceC2847i = this.f10305c0;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13477c(i11);
        }
        List list = this.f10301W;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                InterfaceC2847i interfaceC2847i2 = (InterfaceC2847i) this.f10301W.get(i12);
                if (interfaceC2847i2 != null) {
                    interfaceC2847i2.mo13477c(i11);
                }
            }
        }
        InterfaceC2847i interfaceC2847i3 = this.f10314k0;
        if (interfaceC2847i3 != null) {
            interfaceC2847i3.mo13477c(i11);
        }
    }

    /* renamed from: l */
    public final void m13455l(int i11) {
        InterfaceC2847i interfaceC2847i = this.f10305c0;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13476b(i11);
        }
        List list = this.f10301W;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                InterfaceC2847i interfaceC2847i2 = (InterfaceC2847i) this.f10301W.get(i12);
                if (interfaceC2847i2 != null) {
                    interfaceC2847i2.mo13476b(i11);
                }
            }
        }
        InterfaceC2847i interfaceC2847i3 = this.f10314k0;
        if (interfaceC2847i3 != null) {
            interfaceC2847i3.mo13476b(i11);
        }
    }

    /* renamed from: m */
    public float m13456m(float f11) {
        return (float) Math.sin((f11 - 0.5f) * 0.47123894f);
    }

    /* renamed from: n */
    public final void m13457n(boolean z11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).setLayerType(z11 ? this.f10324r0 : 0, null);
        }
    }

    /* renamed from: o */
    public final void m13458o() {
        this.f10335y = false;
        this.f10336z = false;
        VelocityTracker velocityTracker = this.f10289I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10289I = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10297Q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f10330u0);
        Scroller scroller = this.f10312j;
        if (scroller != null && !scroller.isFinished()) {
            this.f10312j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        float f11;
        int i12;
        super.onDraw(canvas);
        if (this.f10316m <= 0 || this.f10317n == null || this.f10303b.size() <= 0 || this.f10307e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f12 = this.f10316m / width;
        int i13 = 0;
        C2843e c2843e = (C2843e) this.f10303b.get(0);
        float f13 = c2843e.f10347e;
        int size = this.f10303b.size();
        int i14 = c2843e.f10344b;
        int i15 = ((C2843e) this.f10303b.get(size - 1)).f10344b;
        while (i14 < i15) {
            while (true) {
                i11 = c2843e.f10344b;
                if (i14 <= i11 || i13 >= size) {
                    break;
                }
                i13++;
                c2843e = (C2843e) this.f10303b.get(i13);
            }
            if (i14 == i11) {
                float f14 = c2843e.f10347e;
                float f15 = c2843e.f10346d;
                f11 = (f14 + f15) * width;
                f13 = f14 + f15 + f12;
            } else {
                float fM57583j = this.f10307e.m57583j(i14);
                f11 = (f13 + fM57583j) * width;
                f13 += fM57583j + f12;
            }
            if (this.f10316m + f11 > scrollX) {
                i12 = scrollX;
                this.f10317n.setBounds(Math.round(f11), this.f10318o, Math.round(this.f10316m + f11), this.f10319p);
                this.f10317n.draw(canvas);
            } else {
                i12 = scrollX;
            }
            if (f11 > i12 + r2) {
                return;
            }
            i14++;
            scrollX = i12;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & KotlinVersion.MAX_COMPONENT_VALUE;
        if (action == 3 || action == 1) {
            m13435L();
            return false;
        }
        if (action != 0) {
            if (this.f10335y) {
                return true;
            }
            if (this.f10336z) {
                return false;
            }
        }
        if (action == 0) {
            float x11 = motionEvent.getX();
            this.f10286F = x11;
            this.f10284D = x11;
            float y11 = motionEvent.getY();
            this.f10287G = y11;
            this.f10285E = y11;
            this.f10288H = motionEvent.getPointerId(0);
            this.f10336z = false;
            this.f10313k = true;
            this.f10312j.computeScrollOffset();
            if (this.f10332v0 != 2 || Math.abs(this.f10312j.getFinalX() - this.f10312j.getCurrX()) <= this.f10293M) {
                m13450g(false);
                this.f10335y = false;
            } else {
                this.f10312j.abortAnimation();
                this.f10333w = false;
                m13428E();
                this.f10335y = true;
                m13434K(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i11 = this.f10288H;
            if (i11 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                float x12 = motionEvent.getX(iFindPointerIndex);
                float f11 = x12 - this.f10284D;
                float fAbs = Math.abs(f11);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y12 - this.f10287G);
                if (f11 != 0.0f && !m13466x(this.f10284D, f11) && m13449f(this, false, (int) f11, (int) x12, (int) y12)) {
                    this.f10284D = x12;
                    this.f10285E = y12;
                    this.f10336z = true;
                    return false;
                }
                int i12 = this.f10283C;
                if (fAbs > i12 && fAbs * 0.5f > fAbs2) {
                    this.f10335y = true;
                    m13434K(true);
                    setScrollState(1);
                    float f12 = this.f10286F;
                    float f13 = this.f10283C;
                    this.f10284D = f11 > 0.0f ? f12 + f13 : f12 - f13;
                    this.f10285E = y12;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i12) {
                    this.f10336z = true;
                }
                if (this.f10335y && m13427D(x12)) {
                    ViewCompat.m7284p0(this);
                }
            }
        } else if (action == 6) {
            m13468z(motionEvent);
        }
        if (this.f10289I == null) {
            this.f10289I = VelocityTracker.obtain();
        }
        this.f10289I.addMovement(motionEvent);
        return this.f10335y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i11, Rect rect) {
        int i12;
        int i13;
        int i14;
        C2843e c2843eM13462s;
        int childCount = getChildCount();
        if ((i11 & 2) != 0) {
            i13 = childCount;
            i12 = 0;
            i14 = 1;
        } else {
            i12 = childCount - 1;
            i13 = -1;
            i14 = -1;
        }
        while (i12 != i13) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (c2843eM13462s = m13462s(childAt)) != null && c2843eM13462s.f10344b == this.f10308f && childAt.requestFocus(i11, rect)) {
                return true;
            }
            i12 += i14;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        AbstractC17674a abstractC17674a = this.f10307e;
        if (abstractC17674a != null) {
            abstractC17674a.m57586o(savedState.f10338d, savedState.f10339e);
            m13438O(savedState.f10337c, false, true);
        } else {
            this.f10309g = savedState.f10337c;
            this.f10310h = savedState.f10338d;
            this.f10311i = savedState.f10339e;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10337c = this.f10308f;
        AbstractC17674a abstractC17674a = this.f10307e;
        if (abstractC17674a != null) {
            savedState.f10338d = abstractC17674a.m57587p();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            int i15 = this.f10316m;
            m13430G(i11, i13, i15, i15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public boolean m13459p(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? m13424A() : m13447d(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? m13425B() : m13447d(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return m13447d(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return m13447d(1);
        }
        return false;
    }

    /* renamed from: q */
    public final Rect m13460q(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* renamed from: r */
    public C2843e m13461r(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m13462s(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f10329u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: s */
    public C2843e m13462s(View view) {
        for (int i11 = 0; i11 < this.f10303b.size(); i11++) {
            C2843e c2843e = (C2843e) this.f10303b.get(i11);
            if (this.f10307e.mo17378l(view, c2843e.f10343a)) {
                return c2843e;
            }
        }
        return null;
    }

    public void setAdapter(@Nullable AbstractC17674a abstractC17674a) throws Resources.NotFoundException {
        AbstractC17674a abstractC17674a2 = this.f10307e;
        if (abstractC17674a2 != null) {
            abstractC17674a2.m57589s(null);
            this.f10307e.mo17379u(this);
            for (int i11 = 0; i11 < this.f10303b.size(); i11++) {
                C2843e c2843e = (C2843e) this.f10303b.get(i11);
                this.f10307e.mo17373c(this, c2843e.f10344b, c2843e.f10343a);
            }
            this.f10307e.mo17374e(this);
            this.f10303b.clear();
            m13431H();
            this.f10308f = 0;
            scrollTo(0, 0);
        }
        AbstractC17674a abstractC17674a3 = this.f10307e;
        this.f10307e = abstractC17674a;
        this.f10302a = 0;
        if (abstractC17674a != null) {
            if (this.f10315l == null) {
                this.f10315l = new C2849k();
            }
            this.f10307e.m57589s(this.f10315l);
            this.f10333w = false;
            boolean z11 = this.f10297Q;
            this.f10297Q = true;
            this.f10302a = this.f10307e.mo17375f();
            if (this.f10309g >= 0) {
                this.f10307e.m57586o(this.f10310h, this.f10311i);
                m13438O(this.f10309g, false, true);
                this.f10309g = -1;
                this.f10310h = null;
                this.f10311i = null;
            } else if (z11) {
                requestLayout();
            } else {
                m13428E();
            }
        }
        List list = this.f10320p0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f10320p0.size();
        for (int i12 = 0; i12 < size; i12++) {
            ((InterfaceC2846h) this.f10320p0.get(i12)).mo13474a(this, abstractC17674a3, abstractC17674a);
        }
    }

    public void setCurrentItem(int i11) throws Resources.NotFoundException {
        this.f10333w = false;
        m13438O(i11, !this.f10297Q, false);
    }

    public void setOffscreenPageLimit(int i11) throws Resources.NotFoundException {
        if (i11 < 1) {
            i11 = 1;
        }
        if (i11 != this.f10334x) {
            this.f10334x = i11;
            m13428E();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC2847i interfaceC2847i) {
        this.f10305c0 = interfaceC2847i;
    }

    public void setPageMargin(int i11) {
        int i12 = this.f10316m;
        this.f10316m = i11;
        int width = getWidth();
        m13430G(width, width, i11, i12);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f10317n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i11) {
        if (this.f10332v0 == i11) {
            return;
        }
        this.f10332v0 = i11;
        if (this.f10322q0 != null) {
            m13457n(i11 != 0);
        }
        m13455l(i11);
    }

    /* renamed from: t */
    public final C2843e m13463t() {
        int i11;
        int clientWidth = getClientWidth();
        float f11 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f12 = clientWidth > 0 ? this.f10316m / clientWidth : 0.0f;
        C2843e c2843e = null;
        float f13 = 0.0f;
        int i12 = -1;
        int i13 = 0;
        boolean z11 = true;
        while (i13 < this.f10303b.size()) {
            C2843e c2843e2 = (C2843e) this.f10303b.get(i13);
            if (!z11 && c2843e2.f10344b != (i11 = i12 + 1)) {
                c2843e2 = this.f10304c;
                c2843e2.f10347e = f11 + f13 + f12;
                c2843e2.f10344b = i11;
                c2843e2.f10346d = this.f10307e.m57583j(i11);
                i13--;
            }
            C2843e c2843e3 = c2843e2;
            f11 = c2843e3.f10347e;
            float f14 = c2843e3.f10346d + f11 + f12;
            if (!z11 && scrollX < f11) {
                break;
            }
            if (scrollX < f14 || i13 == this.f10303b.size() - 1) {
                return c2843e3;
            }
            int i14 = c2843e3.f10344b;
            float f15 = c2843e3.f10346d;
            i13++;
            i12 = i14;
            f13 = f15;
            c2843e = c2843e3;
            z11 = false;
        }
        return c2843e;
    }

    /* renamed from: u */
    public C2843e m13464u(int i11) {
        for (int i12 = 0; i12 < this.f10303b.size(); i12++) {
            C2843e c2843e = (C2843e) this.f10303b.get(i12);
            if (c2843e.f10344b == i11) {
                return c2843e;
            }
        }
        return null;
    }

    /* renamed from: v */
    public void m13465v() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f10312j = new Scroller(context, f10279y0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f10283C = viewConfiguration.getScaledPagingTouchSlop();
        this.f10290J = (int) (400.0f * f11);
        this.f10291K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f10295O = new EdgeEffect(context);
        this.f10296P = new EdgeEffect(context);
        this.f10292L = (int) (25.0f * f11);
        this.f10293M = (int) (2.0f * f11);
        this.f10281A = (int) (f11 * 16.0f);
        ViewCompat.m7196A0(this, new C2845g());
        if (ViewCompat.m7205F(this) == 0) {
            ViewCompat.m7220M0(this, 1);
        }
        ViewCompat.m7230R0(this, new C2842d());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f10317n;
    }

    /* renamed from: x */
    public final boolean m13466x(float f11, float f12) {
        if (f11 >= this.f10282B || f12 <= 0.0f) {
            return f11 > ((float) (getWidth() - this.f10282B)) && f12 < 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13467y(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f10300V
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L1b:
            if (r7 >= r6) goto L6c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.C2844f) r9
            boolean r10 = r9.f10348a
            if (r10 != 0) goto L2c
            goto L69
        L2c:
            int r9 = r9.f10349b
            r9 = r9 & 7
            if (r9 == r2) goto L50
            r10 = 3
            if (r9 == r10) goto L4a
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5d
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L46:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5d
        L4a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5d
        L50:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L46
        L5d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L68
            r8.offsetLeftAndRight(r3)
        L68:
            r3 = r9
        L69:
            int r7 = r7 + 1
            goto L1b
        L6c:
            r12.m13453j(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$j r13 = r12.f10322q0
            if (r13 == 0) goto La0
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7b:
            if (r1 >= r14) goto La0
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$f r0 = (androidx.viewpager.widget.ViewPager.C2844f) r0
            boolean r0 = r0.f10348a
            if (r0 == 0) goto L8c
            goto L9d
        L8c:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$j r3 = r12.f10322q0
            r3.mo13478a(r15, r0)
        L9d:
            int r1 = r1 + 1
            goto L7b
        La0:
            r12.f10299S = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m13467y(int, float, int):void");
    }

    /* renamed from: z */
    public final void m13468z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f10288H) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f10284D = motionEvent.getX(i11);
            this.f10288H = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.f10289I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    public static class C2844f extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f10348a;

        /* renamed from: b */
        public int f10349b;

        /* renamed from: c */
        public float f10350c;

        /* renamed from: d */
        public boolean f10351d;

        /* renamed from: e */
        public int f10352e;

        /* renamed from: f */
        public int f10353f;

        public C2844f() {
            super(-1, -1);
            this.f10350c = 0.0f;
        }

        public C2844f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10350c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f10277w0);
            this.f10349b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2844f(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(@DrawableRes int i11) {
        setPageMarginDrawable(ContextCompat.m6903g(getContext(), i11));
    }
}
