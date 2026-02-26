package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.core.os.AbstractC1597o;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.AbstractC1675e0;
import androidx.core.view.AbstractC1694o;
import androidx.core.view.C1665a;
import androidx.core.view.C1698q;
import androidx.core.view.InterfaceC1696p;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.C2593a;
import androidx.recyclerview.widget.C2599f;
import androidx.recyclerview.widget.C2614u;
import androidx.recyclerview.widget.C2619z;
import androidx.recyclerview.widget.RunnableC2604k;
import androidx.recyclerview.widget.ViewBoundsCheck;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import p007a3.C0105y;
import p768y3.AbstractC23123a;
import p768y3.AbstractC23124b;
import p768y3.AbstractC23125c;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC1696p {

    /* renamed from: P0 */
    public static final int[] f9058P0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: Q0 */
    public static final boolean f9059Q0;

    /* renamed from: R0 */
    public static final boolean f9060R0;

    /* renamed from: S0 */
    public static final boolean f9061S0;

    /* renamed from: T0 */
    public static final boolean f9062T0;

    /* renamed from: U0 */
    public static final boolean f9063U0;

    /* renamed from: V0 */
    public static final boolean f9064V0;

    /* renamed from: W0 */
    public static final Class[] f9065W0;

    /* renamed from: X0 */
    public static final Interpolator f9066X0;

    /* renamed from: A */
    public boolean f9067A;

    /* renamed from: A0 */
    public boolean f9068A0;

    /* renamed from: B */
    public final AccessibilityManager f9069B;

    /* renamed from: B0 */
    public ItemAnimator.InterfaceC2553a f9070B0;

    /* renamed from: C */
    public List f9071C;

    /* renamed from: C0 */
    public boolean f9072C0;

    /* renamed from: D */
    public boolean f9073D;

    /* renamed from: D0 */
    public C2614u f9074D0;

    /* renamed from: E */
    public boolean f9075E;

    /* renamed from: E0 */
    public final int[] f9076E0;

    /* renamed from: F */
    public int f9077F;

    /* renamed from: F0 */
    public C1698q f9078F0;

    /* renamed from: G */
    public int f9079G;

    /* renamed from: G0 */
    public final int[] f9080G0;

    /* renamed from: H */
    public EdgeEffectFactory f9081H;

    /* renamed from: H0 */
    public final int[] f9082H0;

    /* renamed from: I */
    public EdgeEffect f9083I;

    /* renamed from: I0 */
    public final int[] f9084I0;

    /* renamed from: J */
    public EdgeEffect f9085J;

    /* renamed from: J0 */
    public final List f9086J0;

    /* renamed from: K */
    public EdgeEffect f9087K;

    /* renamed from: K0 */
    public Runnable f9088K0;

    /* renamed from: L */
    public EdgeEffect f9089L;

    /* renamed from: L0 */
    public boolean f9090L0;

    /* renamed from: M */
    public ItemAnimator f9091M;

    /* renamed from: M0 */
    public int f9092M0;

    /* renamed from: N */
    public int f9093N;

    /* renamed from: N0 */
    public int f9094N0;

    /* renamed from: O */
    public int f9095O;

    /* renamed from: O0 */
    public final C2619z.b f9096O0;

    /* renamed from: P */
    public VelocityTracker f9097P;

    /* renamed from: Q */
    public int f9098Q;

    /* renamed from: R */
    public int f9099R;

    /* renamed from: S */
    public int f9100S;

    /* renamed from: V */
    public int f9101V;

    /* renamed from: W */
    public int f9102W;

    /* renamed from: a */
    public final C2579u f9103a;

    /* renamed from: b */
    public final C2577s f9104b;

    /* renamed from: c */
    public SavedState f9105c;

    /* renamed from: c0 */
    public AbstractC2573o f9106c0;

    /* renamed from: d */
    public C2593a f9107d;

    /* renamed from: e */
    public C2599f f9108e;

    /* renamed from: f */
    public final C2619z f9109f;

    /* renamed from: g */
    public boolean f9110g;

    /* renamed from: h */
    public final Runnable f9111h;

    /* renamed from: i */
    public final Rect f9112i;

    /* renamed from: j */
    public final Rect f9113j;

    /* renamed from: k */
    public final RectF f9114k;

    /* renamed from: k0 */
    public final int f9115k0;

    /* renamed from: l */
    public Adapter f9116l;

    /* renamed from: m */
    public LayoutManager f9117m;

    /* renamed from: n */
    public final List f9118n;

    /* renamed from: o */
    public final ArrayList f9119o;

    /* renamed from: p */
    public final ArrayList f9120p;

    /* renamed from: p0 */
    public final int f9121p0;

    /* renamed from: q */
    public InterfaceC2574p f9122q;

    /* renamed from: q0 */
    public float f9123q0;

    /* renamed from: r */
    public boolean f9124r;

    /* renamed from: r0 */
    public float f9125r0;

    /* renamed from: s */
    public boolean f9126s;

    /* renamed from: s0 */
    public boolean f9127s0;

    /* renamed from: t */
    public boolean f9128t;

    /* renamed from: t0 */
    public final RunnableC2583y f9129t0;

    /* renamed from: u */
    public boolean f9130u;

    /* renamed from: u0 */
    public RunnableC2604k f9131u0;

    /* renamed from: v */
    public int f9132v;

    /* renamed from: v0 */
    public RunnableC2604k.b f9133v0;

    /* renamed from: w */
    public boolean f9134w;

    /* renamed from: w0 */
    public final C2581w f9135w0;

    /* renamed from: x */
    public boolean f9136x;

    /* renamed from: x0 */
    public AbstractC2575q f9137x0;

    /* renamed from: y */
    public boolean f9138y;

    /* renamed from: y0 */
    public List f9139y0;

    /* renamed from: z */
    public int f9140z;

    /* renamed from: z0 */
    public boolean f9141z0;

    public static abstract class Adapter {

        /* renamed from: a */
        public final C2566h f9142a = new C2566h();

        /* renamed from: b */
        public boolean f9143b = false;

        /* renamed from: c */
        public StateRestorationPolicy f9144c = StateRestorationPolicy.ALLOW;

        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* renamed from: A */
        public void mo11667A(RecyclerView recyclerView) {
        }

        /* renamed from: B */
        public boolean mo11668B(AbstractC2584z abstractC2584z) {
            return false;
        }

        /* renamed from: C */
        public void mo11669C(AbstractC2584z abstractC2584z) {
        }

        /* renamed from: D */
        public void mo11670D(AbstractC2584z abstractC2584z) {
        }

        /* renamed from: E */
        public void mo11671E(AbstractC2584z abstractC2584z) {
        }

        /* renamed from: F */
        public void mo11878F(AbstractC2567i abstractC2567i) {
            this.f9142a.registerObserver(abstractC2567i);
        }

        /* renamed from: G */
        public void m11879G(boolean z11) {
            if (m11885k()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f9143b = z11;
        }

        /* renamed from: H */
        public void mo11115H(StateRestorationPolicy stateRestorationPolicy) {
            this.f9144c = stateRestorationPolicy;
            this.f9142a.m11971h();
        }

        /* renamed from: I */
        public void mo11880I(AbstractC2567i abstractC2567i) {
            this.f9142a.unregisterObserver(abstractC2567i);
        }

        /* renamed from: c */
        public final void m11881c(AbstractC2584z abstractC2584z, int i11) {
            boolean z11 = abstractC2584z.f9246s == null;
            if (z11) {
                abstractC2584z.f9230c = i11;
                if (m11886l()) {
                    abstractC2584z.f9232e = mo11123h(i11);
                }
                abstractC2584z.m12093H(1, 519);
                AbstractC1597o.m7098a("RV OnBindView");
            }
            abstractC2584z.f9246s = this;
            mo11897y(abstractC2584z, i11, abstractC2584z.m12117q());
            if (z11) {
                abstractC2584z.m12104d();
                ViewGroup.LayoutParams layoutParams = abstractC2584z.f9228a.getLayoutParams();
                if (layoutParams instanceof C2571m) {
                    ((C2571m) layoutParams).f9171c = true;
                }
                AbstractC1597o.m7099b();
            }
        }

        /* renamed from: d */
        public boolean m11882d() {
            int i11 = C2565g.f9167a[this.f9144c.ordinal()];
            return i11 != 1 && (i11 != 2 || mo11122g() > 0);
        }

        /* renamed from: e */
        public final AbstractC2584z m11883e(ViewGroup viewGroup, int i11) {
            try {
                AbstractC1597o.m7098a("RV CreateView");
                AbstractC2584z abstractC2584zMo11319z = mo11319z(viewGroup, i11);
                if (abstractC2584zMo11319z.f9228a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                abstractC2584zMo11319z.f9233f = i11;
                return abstractC2584zMo11319z;
            } finally {
                AbstractC1597o.m7099b();
            }
        }

        /* renamed from: f */
        public int mo11674f(Adapter adapter, AbstractC2584z abstractC2584z, int i11) {
            if (adapter == this) {
                return i11;
            }
            return -1;
        }

        /* renamed from: g */
        public abstract int mo11122g();

        /* renamed from: h */
        public long mo11123h(int i11) {
            return -1L;
        }

        /* renamed from: i */
        public int mo11317i(int i11) {
            return 0;
        }

        /* renamed from: j */
        public final StateRestorationPolicy m11884j() {
            return this.f9144c;
        }

        /* renamed from: k */
        public final boolean m11885k() {
            return this.f9142a.m11964a();
        }

        /* renamed from: l */
        public final boolean m11886l() {
            return this.f9143b;
        }

        /* renamed from: m */
        public final void m11887m() {
            this.f9142a.m11965b();
        }

        /* renamed from: n */
        public final void m11888n(int i11) {
            this.f9142a.m11967d(i11, 1);
        }

        /* renamed from: o */
        public final void m11889o(int i11, Object obj) {
            this.f9142a.m11968e(i11, 1, obj);
        }

        /* renamed from: p */
        public final void m11890p(int i11) {
            this.f9142a.m11969f(i11, 1);
        }

        /* renamed from: q */
        public final void m11891q(int i11, int i12) {
            this.f9142a.m11966c(i11, i12);
        }

        /* renamed from: r */
        public final void m11892r(int i11, int i12) {
            this.f9142a.m11967d(i11, i12);
        }

        /* renamed from: s */
        public final void m11893s(int i11, int i12, Object obj) {
            this.f9142a.m11968e(i11, i12, obj);
        }

        /* renamed from: t */
        public final void m11894t(int i11, int i12) {
            this.f9142a.m11969f(i11, i12);
        }

        /* renamed from: u */
        public final void m11895u(int i11, int i12) {
            this.f9142a.m11970g(i11, i12);
        }

        /* renamed from: v */
        public final void m11896v(int i11) {
            this.f9142a.m11970g(i11, 1);
        }

        /* renamed from: w */
        public void mo11675w(RecyclerView recyclerView) {
        }

        /* renamed from: x */
        public abstract void mo11318x(AbstractC2584z abstractC2584z, int i11);

        /* renamed from: y */
        public void mo11897y(AbstractC2584z abstractC2584z, int i11, List list) {
            mo11318x(abstractC2584z, i11);
        }

        /* renamed from: z */
        public abstract AbstractC2584z mo11319z(ViewGroup viewGroup, int i11);
    }

    public static class EdgeEffectFactory {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes3.dex */
        public @interface EdgeDirection {
        }

        /* renamed from: a */
        public EdgeEffect m11898a(RecyclerView recyclerView, int i11) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class ItemAnimator {

        /* renamed from: a */
        public InterfaceC2553a f9145a = null;

        /* renamed from: b */
        public ArrayList f9146b = new ArrayList();

        /* renamed from: c */
        public long f9147c = 120;

        /* renamed from: d */
        public long f9148d = 120;

        /* renamed from: e */
        public long f9149e = 250;

        /* renamed from: f */
        public long f9150f = 250;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes3.dex */
        public @interface AdapterChanges {
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$a */
        public interface InterfaceC2553a {
            /* renamed from: a */
            void mo11921a(AbstractC2584z abstractC2584z);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$b */
        public static class C2554b {

            /* renamed from: a */
            public int f9151a;

            /* renamed from: b */
            public int f9152b;

            /* renamed from: c */
            public int f9153c;

            /* renamed from: d */
            public int f9154d;

            /* renamed from: a */
            public C2554b m11922a(AbstractC2584z abstractC2584z) {
                return m11923b(abstractC2584z, 0);
            }

            /* renamed from: b */
            public C2554b m11923b(AbstractC2584z abstractC2584z, int i11) {
                View view = abstractC2584z.f9228a;
                this.f9151a = view.getLeft();
                this.f9152b = view.getTop();
                this.f9153c = view.getRight();
                this.f9154d = view.getBottom();
                return this;
            }
        }

        /* renamed from: e */
        public static int m11899e(AbstractC2584z abstractC2584z) {
            int i11 = abstractC2584z.f9237j;
            int i12 = i11 & 14;
            if (abstractC2584z.m12122v()) {
                return 4;
            }
            if ((i11 & 4) == 0) {
                int iM12115o = abstractC2584z.m12115o();
                int iM12110j = abstractC2584z.m12110j();
                if (iM12115o != -1 && iM12110j != -1 && iM12115o != iM12110j) {
                    return i12 | 2048;
                }
            }
            return i12;
        }

        /* renamed from: a */
        public abstract boolean mo11900a(AbstractC2584z abstractC2584z, C2554b c2554b, C2554b c2554b2);

        /* renamed from: b */
        public abstract boolean mo11901b(AbstractC2584z abstractC2584z, AbstractC2584z abstractC2584z2, C2554b c2554b, C2554b c2554b2);

        /* renamed from: c */
        public abstract boolean mo11902c(AbstractC2584z abstractC2584z, C2554b c2554b, C2554b c2554b2);

        /* renamed from: d */
        public abstract boolean mo11903d(AbstractC2584z abstractC2584z, C2554b c2554b, C2554b c2554b2);

        /* renamed from: f */
        public abstract boolean mo11904f(AbstractC2584z abstractC2584z);

        /* renamed from: g */
        public boolean mo11905g(AbstractC2584z abstractC2584z, List list) {
            return mo11904f(abstractC2584z);
        }

        /* renamed from: h */
        public final void m11906h(AbstractC2584z abstractC2584z) {
            m11916r(abstractC2584z);
            InterfaceC2553a interfaceC2553a = this.f9145a;
            if (interfaceC2553a != null) {
                interfaceC2553a.mo11921a(abstractC2584z);
            }
        }

        /* renamed from: i */
        public final void m11907i() {
            if (this.f9146b.size() <= 0) {
                this.f9146b.clear();
            } else {
                AbstractC0272a.m854a(this.f9146b.get(0));
                throw null;
            }
        }

        /* renamed from: j */
        public abstract void mo11908j(AbstractC2584z abstractC2584z);

        /* renamed from: k */
        public abstract void mo11909k();

        /* renamed from: l */
        public long m11910l() {
            return this.f9147c;
        }

        /* renamed from: m */
        public long m11911m() {
            return this.f9150f;
        }

        /* renamed from: n */
        public long m11912n() {
            return this.f9149e;
        }

        /* renamed from: o */
        public long m11913o() {
            return this.f9148d;
        }

        /* renamed from: p */
        public abstract boolean mo11914p();

        /* renamed from: q */
        public C2554b m11915q() {
            return new C2554b();
        }

        /* renamed from: r */
        public void m11916r(AbstractC2584z abstractC2584z) {
        }

        /* renamed from: s */
        public C2554b m11917s(C2581w c2581w, AbstractC2584z abstractC2584z) {
            return m11915q().m11922a(abstractC2584z);
        }

        /* renamed from: t */
        public C2554b m11918t(C2581w c2581w, AbstractC2584z abstractC2584z, int i11, List list) {
            return m11915q().m11922a(abstractC2584z);
        }

        /* renamed from: u */
        public abstract void mo11919u();

        /* renamed from: v */
        public void m11920v(InterfaceC2553a interfaceC2553a) {
            this.f9145a = interfaceC2553a;
        }
    }

    public static abstract class LayoutManager {
        boolean mAutoMeasure;
        C2599f mChildHelper;
        private int mHeight;
        private int mHeightMode;
        ViewBoundsCheck mHorizontalBoundCheck;
        private final ViewBoundsCheck.InterfaceC2592b mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;

        @Nullable
        AbstractC2580v mSmoothScroller;
        ViewBoundsCheck mVerticalBoundCheck;
        private final ViewBoundsCheck.InterfaceC2592b mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        /* loaded from: classes3.dex */
        public static class Properties {

            /* renamed from: a */
            public int f9155a;

            /* renamed from: b */
            public int f9156b;

            /* renamed from: c */
            public boolean f9157c;

            /* renamed from: d */
            public boolean f9158d;
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$a */
        public class C2555a implements ViewBoundsCheck.InterfaceC2592b {
            public C2555a() {
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: a */
            public View mo11930a(int i11) {
                return LayoutManager.this.getChildAt(i11);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: b */
            public int mo11931b(View view) {
                return LayoutManager.this.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((C2571m) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: c */
            public int mo11932c() {
                return LayoutManager.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: d */
            public int mo11933d() {
                return LayoutManager.this.getWidth() - LayoutManager.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: e */
            public int mo11934e(View view) {
                return LayoutManager.this.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((C2571m) view.getLayoutParams())).rightMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$b */
        public class C2556b implements ViewBoundsCheck.InterfaceC2592b {
            public C2556b() {
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: a */
            public View mo11930a(int i11) {
                return LayoutManager.this.getChildAt(i11);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: b */
            public int mo11931b(View view) {
                return LayoutManager.this.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((C2571m) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: c */
            public int mo11932c() {
                return LayoutManager.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: d */
            public int mo11933d() {
                return LayoutManager.this.getHeight() - LayoutManager.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.InterfaceC2592b
            /* renamed from: e */
            public int mo11934e(View view) {
                return LayoutManager.this.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((C2571m) view.getLayoutParams())).bottomMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$c */
        public interface InterfaceC2557c {
            /* renamed from: a */
            void mo11935a(int i11, int i12);
        }

        public LayoutManager() {
            C2555a c2555a = new C2555a();
            this.mHorizontalBoundCheckCallback = c2555a;
            C2556b c2556b = new C2556b();
            this.mVerticalBoundCheckCallback = c2556b;
            this.mHorizontalBoundCheck = new ViewBoundsCheck(c2555a);
            this.mVerticalBoundCheck = new ViewBoundsCheck(c2556b);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        public static int chooseSize(int i11, int i12, int i13) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i12, i13) : size : Math.min(size, Math.max(i12, i13));
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
        @java.lang.Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
            /*
                int r1 = r1 - r2
                r2 = 0
                int r1 = java.lang.Math.max(r2, r1)
                r0 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto L11
                if (r3 < 0) goto Lf
            Lc:
                r2 = 1073741824(0x40000000, float:2.0)
                goto L21
            Lf:
                r3 = 0
                goto L21
            L11:
                if (r3 < 0) goto L14
                goto Lc
            L14:
                r4 = -1
                if (r3 != r4) goto L1b
                r2 = 1073741824(0x40000000, float:2.0)
            L19:
                r3 = r1
                goto L21
            L1b:
                r4 = -2
                if (r3 != r4) goto Lf
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L19
            L21:
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.LayoutManager.getChildMeasureSpec(int, int, int, boolean):int");
        }

        public static Properties getProperties(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
            Properties properties = new Properties();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC23125c.f68574f, i11, i12);
            properties.f9155a = typedArrayObtainStyledAttributes.getInt(AbstractC23125c.f68575g, 1);
            properties.f9156b = typedArrayObtainStyledAttributes.getInt(AbstractC23125c.f68585q, 1);
            properties.f9157c = typedArrayObtainStyledAttributes.getBoolean(AbstractC23125c.f68584p, false);
            properties.f9158d = typedArrayObtainStyledAttributes.getBoolean(AbstractC23125c.f68586r, false);
            typedArrayObtainStyledAttributes.recycle();
            return properties;
        }

        /* renamed from: s */
        private static boolean m11924s(int i11, int i12, int i13) {
            int mode = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i12);
            if (i13 > 0 && i11 != i13) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i11;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i11;
            }
            return true;
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.m11861u(str);
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.m11864v(str);
            }
        }

        public void attachView(@NonNull View view, int i11, C2571m c2571m) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0.m12124x()) {
                this.mRecyclerView.f9109f.m12514b(abstractC2584zM11750o0);
            } else {
                this.mRecyclerView.f9109f.m12528p(abstractC2584zM11750o0);
            }
            this.mChildHelper.m12283c(view, i11, c2571m, abstractC2584zM11750o0.m12124x());
        }

        public void calculateItemDecorationsForChild(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m11856s0(view));
            }
        }

        public abstract boolean canScrollHorizontally();

        public abstract boolean canScrollVertically();

        public boolean checkLayoutParams(C2571m c2571m) {
            return c2571m != null;
        }

        public void collectAdjacentPrefetchPositions(int i11, int i12, C2581w c2581w, InterfaceC2557c interfaceC2557c) {
        }

        public void collectInitialPrefetchPositions(int i11, InterfaceC2557c interfaceC2557c) {
        }

        public abstract int computeHorizontalScrollExtent(C2581w c2581w);

        public abstract int computeHorizontalScrollOffset(C2581w c2581w);

        public abstract int computeHorizontalScrollRange(C2581w c2581w);

        public abstract int computeVerticalScrollExtent(C2581w c2581w);

        public abstract int computeVerticalScrollOffset(C2581w c2581w);

        public abstract int computeVerticalScrollRange(C2581w c2581w);

        public void detachAndScrapAttachedViews(@NonNull C2577s c2577s) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                m11929t(c2577s, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(@NonNull View view, @NonNull C2577s c2577s) {
            m11929t(c2577s, this.mChildHelper.m12293m(view), view);
        }

        public void detachAndScrapViewAt(int i11, @NonNull C2577s c2577s) {
            m11929t(c2577s, i11, getChildAt(i11));
        }

        public void detachView(@NonNull View view) {
            int iM12293m = this.mChildHelper.m12293m(view);
            if (iM12293m >= 0) {
                m11926p(iM12293m, view);
            }
        }

        public void detachViewAt(int i11) {
            m11926p(i11, getChildAt(i11));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, C2577s c2577s) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, c2577s);
        }

        public void endAnimation(View view) {
            ItemAnimator itemAnimator = this.mRecyclerView.f9091M;
            if (itemAnimator != null) {
                itemAnimator.mo11908j(RecyclerView.m11750o0(view));
            }
        }

        @Nullable
        public View findContainingItemView(@NonNull View view) {
            View viewM11810Y;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewM11810Y = recyclerView.m11810Y(view)) == null || this.mChildHelper.m12294n(viewM11810Y)) {
                return null;
            }
            return viewM11810Y;
        }

        public View findViewByPosition(int i11) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(childAt);
                if (abstractC2584zM11750o0 != null && abstractC2584zM11750o0.m12114n() == i11 && !abstractC2584zM11750o0.m12097L() && (this.mRecyclerView.f9135w0.m12077f() || !abstractC2584zM11750o0.m12124x())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract C2571m generateDefaultLayoutParams();

        public C2571m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof C2571m ? new C2571m((C2571m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2571m((ViewGroup.MarginLayoutParams) layoutParams) : new C2571m(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(@NonNull View view) {
            return ((C2571m) view.getLayoutParams()).f9170b.bottom;
        }

        @Nullable
        public View getChildAt(int i11) {
            C2599f c2599f = this.mChildHelper;
            if (c2599f != null) {
                return c2599f.m12286f(i11);
            }
            return null;
        }

        public int getChildCount() {
            C2599f c2599f = this.mChildHelper;
            if (c2599f != null) {
                return c2599f.m12287g();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.f9110g;
        }

        public int getColumnCountForAccessibility(@NonNull C2577s c2577s, @NonNull C2581w c2581w) {
            return -1;
        }

        public int getDecoratedBottom(@NonNull View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.m11751p0(view, rect);
        }

        public int getDecoratedLeft(@NonNull View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(@NonNull View view) {
            Rect rect = ((C2571m) view.getLayoutParams()).f9170b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(@NonNull View view) {
            Rect rect = ((C2571m) view.getLayoutParams()).f9170b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(@NonNull View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(@NonNull View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        @Nullable
        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m12294n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        @Px
        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo11122g();
            }
            return 0;
        }

        public int getItemViewType(@NonNull View view) {
            return RecyclerView.m11750o0(view).m12113m();
        }

        public int getLayoutDirection() {
            return ViewCompat.m7209H(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(@NonNull View view) {
            return ((C2571m) view.getLayoutParams()).f9170b.left;
        }

        @Px
        public int getMinimumHeight() {
            return ViewCompat.m7213J(this.mRecyclerView);
        }

        @Px
        public int getMinimumWidth() {
            return ViewCompat.m7215K(this.mRecyclerView);
        }

        @Px
        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        @Px
        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m7219M(recyclerView);
            }
            return 0;
        }

        @Px
        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @Px
        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @Px
        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m7221N(recyclerView);
            }
            return 0;
        }

        @Px
        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(@NonNull View view) {
            return ((C2571m) view.getLayoutParams()).m11984a();
        }

        public int getRightDecorationWidth(@NonNull View view) {
            return ((C2571m) view.getLayoutParams()).f9170b.right;
        }

        public int getRowCountForAccessibility(@NonNull C2577s c2577s, @NonNull C2581w c2581w) {
            return -1;
        }

        public int getSelectionModeForAccessibility(@NonNull C2577s c2577s, @NonNull C2581w c2581w) {
            return 0;
        }

        public int getTopDecorationHeight(@NonNull View view) {
            return ((C2571m) view.getLayoutParams()).f9170b.top;
        }

        public void getTransformedBoundingBox(@NonNull View view, boolean z11, @NonNull Rect rect) {
            Matrix matrix;
            if (z11) {
                Rect rect2 = ((C2571m) view.getLayoutParams()).f9170b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.f9114k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        @Px
        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i11).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(@NonNull View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.m11806W());
            }
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            abstractC2584zM11750o0.m12102b(128);
            this.mRecyclerView.f9109f.m12529q(abstractC2584zM11750o0);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        /* renamed from: isAutoMeasureEnabled */
        public boolean getIsAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(@NonNull C2577s c2577s, @NonNull C2581w c2581w) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            AbstractC2580v abstractC2580v = this.mSmoothScroller;
            return abstractC2580v != null && abstractC2580v.m12056h();
        }

        public boolean isViewPartiallyVisible(@NonNull View view, boolean z11, boolean z12) {
            boolean z13 = this.mHorizontalBoundCheck.m12231b(view, 24579) && this.mVerticalBoundCheck.m12231b(view, 24579);
            return z11 ? z13 : !z13;
        }

        public void layoutDecorated(@NonNull View view, int i11, int i12, int i13, int i14) {
            Rect rect = ((C2571m) view.getLayoutParams()).f9170b;
            view.layout(i11 + rect.left, i12 + rect.top, i13 - rect.right, i14 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(@NonNull View view, int i11, int i12, int i13, int i14) {
            C2571m c2571m = (C2571m) view.getLayoutParams();
            Rect rect = c2571m.f9170b;
            view.layout(i11 + rect.left + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin, i12 + rect.top + ((ViewGroup.MarginLayoutParams) c2571m).topMargin, (i13 - rect.right) - ((ViewGroup.MarginLayoutParams) c2571m).rightMargin, (i14 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin);
        }

        public void measureChild(@NonNull View view, int i11, int i12) {
            C2571m c2571m = (C2571m) view.getLayoutParams();
            Rect rectM11856s0 = this.mRecyclerView.m11856s0(view);
            int i13 = i11 + rectM11856s0.left + rectM11856s0.right;
            int i14 = i12 + rectM11856s0.top + rectM11856s0.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i13, ((ViewGroup.MarginLayoutParams) c2571m).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i14, ((ViewGroup.MarginLayoutParams) c2571m).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c2571m)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(@NonNull View view, int i11, int i12) {
            C2571m c2571m = (C2571m) view.getLayoutParams();
            Rect rectM11856s0 = this.mRecyclerView.m11856s0(view);
            int i13 = i11 + rectM11856s0.left + rectM11856s0.right;
            int i14 = i12 + rectM11856s0.top + rectM11856s0.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin + i13, ((ViewGroup.MarginLayoutParams) c2571m).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin + i14, ((ViewGroup.MarginLayoutParams) c2571m).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c2571m)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void moveView(int i11, int i12) {
            View childAt = getChildAt(i11);
            if (childAt != null) {
                detachViewAt(i11);
                attachView(childAt, i12);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i11 + this.mRecyclerView.toString());
            }
        }

        /* renamed from: o */
        public final void m11925o(View view, int i11, boolean z11) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (z11 || abstractC2584zM11750o0.m12124x()) {
                this.mRecyclerView.f9109f.m12514b(abstractC2584zM11750o0);
            } else {
                this.mRecyclerView.f9109f.m12528p(abstractC2584zM11750o0);
            }
            C2571m c2571m = (C2571m) view.getLayoutParams();
            if (abstractC2584zM11750o0.m12100O() || abstractC2584zM11750o0.m12125y()) {
                if (abstractC2584zM11750o0.m12125y()) {
                    abstractC2584zM11750o0.m12099N();
                } else {
                    abstractC2584zM11750o0.m12105e();
                }
                this.mChildHelper.m12283c(view, i11, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int iM12293m = this.mChildHelper.m12293m(view);
                if (i11 == -1) {
                    i11 = this.mChildHelper.m12287g();
                }
                if (iM12293m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.m11806W());
                }
                if (iM12293m != i11) {
                    this.mRecyclerView.f9117m.moveView(iM12293m, i11);
                }
            } else {
                this.mChildHelper.m12281a(view, i11, false);
                c2571m.f9171c = true;
                AbstractC2580v abstractC2580v = this.mSmoothScroller;
                if (abstractC2580v != null && abstractC2580v.m12056h()) {
                    this.mSmoothScroller.m12059k(view);
                }
            }
            if (c2571m.f9172d) {
                abstractC2584zM11750o0.f9228a.invalidate();
                c2571m.f9172d = false;
            }
        }

        public void offsetChildrenHorizontal(@Px int i11) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.m11783K0(i11);
            }
        }

        public void offsetChildrenVertical(@Px int i11) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.m11785L0(i11);
            }
        }

        public void onAdapterChanged(@Nullable Adapter adapter, @Nullable Adapter adapter2) {
        }

        public boolean onAddFocusables(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i11, int i12) {
            return false;
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public View onFocusSearchFailed(View view, int i11, C2577s c2577s, C2581w c2581w) {
            return null;
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.f9104b, recyclerView.f9135w0, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(C0105y c0105y) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.f9104b, recyclerView.f9135w0, c0105y);
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, C0105y c0105y) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0 == null || abstractC2584zM11750o0.m12124x() || this.mChildHelper.m12294n(abstractC2584zM11750o0.f9228a)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.f9104b, recyclerView.f9135w0, view, c0105y);
        }

        @Nullable
        public View onInterceptFocusSearch(@NonNull View view, int i11) {
            return null;
        }

        public void onItemsAdded(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public void onItemsChanged(@NonNull RecyclerView recyclerView) {
        }

        public void onItemsMoved(@NonNull RecyclerView recyclerView, int i11, int i12, int i13) {
        }

        public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i11, int i12) {
        }

        public abstract void onLayoutChildren(C2577s c2577s, C2581w c2581w);

        public void onLayoutCompleted(C2581w c2581w) {
        }

        public void onMeasure(@NonNull C2577s c2577s, @NonNull C2581w c2581w, int i11, int i12) {
            this.mRecyclerView.m11762D(i11, i12);
        }

        @Deprecated
        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull View view, @Nullable View view2) {
            return isSmoothScrolling() || recyclerView.m11766E0();
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i11) {
        }

        public void onSmoothScrollerStopped(AbstractC2580v abstractC2580v) {
            if (this.mSmoothScroller == abstractC2580v) {
                this.mSmoothScroller = null;
            }
        }

        /* renamed from: p */
        public final void m11926p(int i11, View view) {
            this.mChildHelper.m12284d(i11);
        }

        public boolean performAccessibilityAction(int i11, @Nullable Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.f9104b, recyclerView.f9135w0, i11, bundle);
        }

        public boolean performAccessibilityActionForItem(@NonNull C2577s c2577s, @NonNull C2581w c2581w, @NonNull View view, int i11, @Nullable Bundle bundle) {
            return false;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                ViewCompat.m7286q0(recyclerView, runnable);
            }
        }

        /* renamed from: q */
        public final int[] m11927q(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i11 = left - paddingLeft;
            int iMin = Math.min(0, i11);
            int i12 = top - paddingTop;
            int iMin2 = Math.min(0, i12);
            int i13 = iWidth - width;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i11, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i13);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i12, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* renamed from: r */
        public final boolean m11928r(RecyclerView recyclerView, int i11, int i12) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.f9112i;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i11 < width && rect.right - i11 > paddingLeft && rect.top - i12 < height && rect.bottom - i12 > paddingTop;
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m12297q(childCount);
            }
        }

        public void removeAndRecycleAllViews(@NonNull C2577s c2577s) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.m11750o0(getChildAt(childCount)).m12097L()) {
                    removeAndRecycleViewAt(childCount, c2577s);
                }
            }
        }

        public void removeAndRecycleScrapInt(C2577s c2577s) {
            int iM12031j = c2577s.m12031j();
            for (int i11 = iM12031j - 1; i11 >= 0; i11--) {
                View viewM12035n = c2577s.m12035n(i11);
                AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(viewM12035n);
                if (!abstractC2584zM11750o0.m12097L()) {
                    abstractC2584zM11750o0.m12094I(false);
                    if (abstractC2584zM11750o0.m12126z()) {
                        this.mRecyclerView.removeDetachedView(viewM12035n, false);
                    }
                    ItemAnimator itemAnimator = this.mRecyclerView.f9091M;
                    if (itemAnimator != null) {
                        itemAnimator.mo11908j(abstractC2584zM11750o0);
                    }
                    abstractC2584zM11750o0.m12094I(true);
                    c2577s.m12046y(viewM12035n);
                }
            }
            c2577s.m12026e();
            if (iM12031j > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(@NonNull View view, @NonNull C2577s c2577s) {
            removeView(view);
            c2577s.m12010B(view);
        }

        public void removeAndRecycleViewAt(int i11, @NonNull C2577s c2577s) {
            View childAt = getChildAt(i11);
            removeViewAt(i11);
            c2577s.m12010B(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(@NonNull View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            this.mChildHelper.m12296p(view);
        }

        public void removeViewAt(int i11) {
            if (getChildAt(i11) != null) {
                this.mChildHelper.m12297q(i11);
            }
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z11) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z11, false);
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public abstract int scrollHorizontallyBy(int i11, C2577s c2577s, C2581w c2581w);

        public abstract void scrollToPosition(int i11);

        public abstract int scrollVerticallyBy(int i11, C2577s c2577s, C2581w c2581w);

        @Deprecated
        public void setAutoMeasureEnabled(boolean z11) {
            this.mAutoMeasure = z11;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), UCCore.VERIFY_POLICY_QUICK));
        }

        public final void setItemPrefetchEnabled(boolean z11) {
            if (z11 != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z11;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.f9104b.m12019K();
                }
            }
        }

        public void setMeasureSpecs(int i11, int i12) {
            this.mWidth = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            this.mWidthMode = mode;
            if (mode == 0 && !RecyclerView.f9060R0) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i12);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.mHeightMode = mode2;
            if (mode2 != 0 || RecyclerView.f9060R0) {
                return;
            }
            this.mHeight = 0;
        }

        public void setMeasuredDimension(Rect rect, int i11, int i12) {
            setMeasuredDimension(chooseSize(i11, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i12, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i11, int i12) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.m11762D(i11, i12);
                return;
            }
            int i13 = Integer.MIN_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                Rect rect = this.mRecyclerView.f9112i;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i18 = rect.left;
                if (i18 < i15) {
                    i15 = i18;
                }
                int i19 = rect.right;
                if (i19 > i13) {
                    i13 = i19;
                }
                int i21 = rect.top;
                if (i21 < i16) {
                    i16 = i21;
                }
                int i22 = rect.bottom;
                if (i22 > i14) {
                    i14 = i22;
                }
            }
            this.mRecyclerView.f9112i.set(i15, i16, i13, i14);
            setMeasuredDimension(this.mRecyclerView.f9112i, i11, i12);
        }

        public void setMeasurementCacheEnabled(boolean z11) {
            this.mMeasurementCacheEnabled = z11;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.f9108e;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = UCCore.VERIFY_POLICY_QUICK;
            this.mHeightMode = UCCore.VERIFY_POLICY_QUICK;
        }

        public boolean shouldMeasureChild(View view, int i11, int i12, C2571m c2571m) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && m11924s(view.getWidth(), i11, ((ViewGroup.MarginLayoutParams) c2571m).width) && m11924s(view.getHeight(), i12, ((ViewGroup.MarginLayoutParams) c2571m).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i11, int i12, C2571m c2571m) {
            return (this.mMeasurementCacheEnabled && m11924s(view.getMeasuredWidth(), i11, ((ViewGroup.MarginLayoutParams) c2571m).width) && m11924s(view.getMeasuredHeight(), i12, ((ViewGroup.MarginLayoutParams) c2571m).height)) ? false : true;
        }

        public abstract void smoothScrollToPosition(RecyclerView recyclerView, C2581w c2581w, int i11);

        public void startSmoothScroll(AbstractC2580v abstractC2580v) {
            AbstractC2580v abstractC2580v2 = this.mSmoothScroller;
            if (abstractC2580v2 != null && abstractC2580v != abstractC2580v2 && abstractC2580v2.m12056h()) {
                this.mSmoothScroller.m12066r();
            }
            this.mSmoothScroller = abstractC2580v;
            abstractC2580v.m12065q(this.mRecyclerView, this);
        }

        public void stopIgnoringView(@NonNull View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            abstractC2584zM11750o0.m12098M();
            abstractC2584zM11750o0.m12091F();
            abstractC2584zM11750o0.m12102b(4);
        }

        public void stopSmoothScroller() {
            AbstractC2580v abstractC2580v = this.mSmoothScroller;
            if (abstractC2580v != null) {
                abstractC2580v.m12066r();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        /* renamed from: t */
        public final void m11929t(C2577s c2577s, int i11, View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0.m12097L()) {
                return;
            }
            if (abstractC2584zM11750o0.m12122v() && !abstractC2584zM11750o0.m12124x() && !this.mRecyclerView.f9116l.m11886l()) {
                removeViewAt(i11);
                c2577s.m12011C(abstractC2584zM11750o0);
            } else {
                detachViewAt(i11);
                c2577s.m12012D(view);
                this.mRecyclerView.f9109f.m12523k(abstractC2584zM11750o0);
            }
        }

        public void addDisappearingView(View view, int i11) {
            m11925o(view, i11, true);
        }

        public void addView(View view, int i11) {
            m11925o(view, i11, false);
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, C2577s c2577s) {
            onDetachedFromWindow(recyclerView);
        }

        public void onInitializeAccessibilityEvent(@NonNull C2577s c2577s, @NonNull C2581w c2581w, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z11 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z11 = false;
            }
            accessibilityEvent.setScrollable(z11);
            Adapter adapter = this.mRecyclerView.f9116l;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.mo11122g());
            }
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull C2577s c2577s, @NonNull C2581w c2581w, @NonNull C0105y c0105y) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                c0105y.m306a(8192);
                c0105y.m281L0(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                c0105y.m306a(4096);
                c0105y.m281L0(true);
            }
            c0105y.m335q0(C0105y.f.m366b(getRowCountForAccessibility(c2577s, c2581w), getColumnCountForAccessibility(c2577s, c2581w), isLayoutHierarchical(c2577s, c2581w), getSelectionModeForAccessibility(c2577s, c2581w)));
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i11, int i12, @Nullable Object obj) {
            onItemsUpdated(recyclerView, i11, i12);
        }

        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull C2581w c2581w, @NonNull View view, @Nullable View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public boolean performAccessibilityAction(@NonNull C2577s c2577s, @NonNull C2581w c2581w, int i11, @Nullable Bundle bundle) {
            int height;
            int width;
            int i12;
            int i13;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return false;
            }
            if (i11 == 4096) {
                height = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    i12 = height;
                    i13 = width;
                }
                i12 = height;
                i13 = 0;
            } else if (i11 != 8192) {
                i13 = 0;
                i12 = 0;
            } else {
                height = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    width = -((getWidth() - getPaddingLeft()) - getPaddingRight());
                    i12 = height;
                    i13 = width;
                }
                i12 = height;
                i13 = 0;
            }
            if (i12 == 0 && i13 == 0) {
                return false;
            }
            this.mRecyclerView.m11755A1(i13, i12, null, Integer.MIN_VALUE, true);
            return true;
        }

        public boolean performAccessibilityActionForItem(@NonNull View view, int i11, @Nullable Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.f9104b, recyclerView.f9135w0, view, i11, bundle);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z11, boolean z12) {
            int[] iArrM11927q = m11927q(view, rect);
            int i11 = iArrM11927q[0];
            int i12 = iArrM11927q[1];
            if ((z12 && !m11928r(recyclerView, i11, i12)) || (i11 == 0 && i12 == 0)) {
                return false;
            }
            if (z11) {
                recyclerView.scrollBy(i11, i12);
            } else {
                recyclerView.m11872x1(i11, i12);
            }
            return true;
        }

        public static int getChildMeasureSpec(int i11, int i12, int i13, int i14, boolean z11) {
            int iMax = Math.max(0, i11 - i13);
            if (z11) {
                if (i14 < 0) {
                    if (i14 != -1 || (i12 != Integer.MIN_VALUE && (i12 == 0 || i12 != 1073741824))) {
                        i12 = 0;
                        i14 = 0;
                    } else {
                        i14 = iMax;
                    }
                }
                i12 = UCCore.VERIFY_POLICY_QUICK;
            } else {
                if (i14 < 0) {
                    if (i14 != -1) {
                        if (i14 == -2) {
                            i12 = (i12 == Integer.MIN_VALUE || i12 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i12 = 0;
                        i14 = 0;
                    }
                    i14 = iMax;
                }
                i12 = UCCore.VERIFY_POLICY_QUICK;
            }
            return View.MeasureSpec.makeMeasureSpec(i14, i12);
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull C2577s c2577s, @NonNull C2581w c2581w, @NonNull View view, @NonNull C0105y c0105y) {
        }

        public void attachView(@NonNull View view, int i11) {
            attachView(view, i11, (C2571m) view.getLayoutParams());
        }

        public C2571m generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new C2571m(context, attributeSet);
        }

        public void setMeasuredDimension(int i11, int i12) {
            this.mRecyclerView.setMeasuredDimension(i11, i12);
        }

        public void attachView(@NonNull View view) {
            attachView(view, -1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface Orientation {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    public class RunnableC2559a implements Runnable {
        public RunnableC2559a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f9130u || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f9124r) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f9136x) {
                recyclerView2.f9134w = true;
            } else {
                recyclerView2.m11756B();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    public class RunnableC2560b implements Runnable {
        public RunnableC2560b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ItemAnimator itemAnimator = RecyclerView.this.f9091M;
            if (itemAnimator != null) {
                itemAnimator.mo11919u();
            }
            RecyclerView.this.f9072C0 = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    public class InterpolatorC2561c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    public class C2562d implements C2619z.b {
        public C2562d() {
        }

        @Override // androidx.recyclerview.widget.C2619z.b
        /* renamed from: a */
        public void mo11940a(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2) {
            RecyclerView.this.m11852r(abstractC2584z, c2554b, c2554b2);
        }

        @Override // androidx.recyclerview.widget.C2619z.b
        /* renamed from: b */
        public void mo11941b(AbstractC2584z abstractC2584z) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f9117m.removeAndRecycleView(abstractC2584z.f9228a, recyclerView.f9104b);
        }

        @Override // androidx.recyclerview.widget.C2619z.b
        /* renamed from: c */
        public void mo11942c(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2) {
            RecyclerView.this.f9104b.m12018J(abstractC2584z);
            RecyclerView.this.m11858t(abstractC2584z, c2554b, c2554b2);
        }

        @Override // androidx.recyclerview.widget.C2619z.b
        /* renamed from: d */
        public void mo11943d(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2) {
            abstractC2584z.m12094I(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f9073D) {
                if (recyclerView.f9091M.mo11901b(abstractC2584z, abstractC2584z, c2554b, c2554b2)) {
                    RecyclerView.this.m11809X0();
                }
            } else if (recyclerView.f9091M.mo11903d(abstractC2584z, c2554b, c2554b2)) {
                RecyclerView.this.m11809X0();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    public class C2563e implements C2599f.b {
        public C2563e() {
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: a */
        public View mo11944a(int i11) {
            return RecyclerView.this.getChildAt(i11);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: b */
        public void mo11945b(View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0 != null) {
                abstractC2584zM11750o0.m12089D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: c */
        public int mo11946c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: d */
        public AbstractC2584z mo11947d(View view) {
            return RecyclerView.m11750o0(view);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: e */
        public void mo11948e(int i11) {
            AbstractC2584z abstractC2584zM11750o0;
            View viewMo11944a = mo11944a(i11);
            if (viewMo11944a != null && (abstractC2584zM11750o0 = RecyclerView.m11750o0(viewMo11944a)) != null) {
                if (abstractC2584zM11750o0.m12126z() && !abstractC2584zM11750o0.m12097L()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + abstractC2584zM11750o0 + RecyclerView.this.m11806W());
                }
                abstractC2584zM11750o0.m12102b(256);
            }
            RecyclerView.this.detachViewFromParent(i11);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: f */
        public void mo11949f(View view, int i11) {
            RecyclerView.this.addView(view, i11);
            RecyclerView.this.m11768F(view);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: g */
        public void mo11950g() {
            int iMo11946c = mo11946c();
            for (int i11 = 0; i11 < iMo11946c; i11++) {
                View viewMo11944a = mo11944a(i11);
                RecyclerView.this.m11771G(viewMo11944a);
                viewMo11944a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: h */
        public int mo11951h(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: i */
        public void mo11952i(View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0 != null) {
                abstractC2584zM11750o0.m12090E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: j */
        public void mo11953j(int i11) {
            View childAt = RecyclerView.this.getChildAt(i11);
            if (childAt != null) {
                RecyclerView.this.m11771G(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i11);
        }

        @Override // androidx.recyclerview.widget.C2599f.b
        /* renamed from: k */
        public void mo11954k(View view, int i11, ViewGroup.LayoutParams layoutParams) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0 != null) {
                if (!abstractC2584zM11750o0.m12126z() && !abstractC2584zM11750o0.m12097L()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC2584zM11750o0 + RecyclerView.this.m11806W());
                }
                abstractC2584zM11750o0.m12106f();
            }
            RecyclerView.this.attachViewToParent(view, i11, layoutParams);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    public class C2564f implements C2593a.a {
        public C2564f() {
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: a */
        public void mo11955a(int i11, int i12) {
            RecyclerView.this.m11789N0(i11, i12);
            RecyclerView.this.f9141z0 = true;
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: b */
        public void mo11956b(C2593a.b bVar) {
            m11963i(bVar);
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: c */
        public void mo11957c(C2593a.b bVar) {
            m11963i(bVar);
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: d */
        public void mo11958d(int i11, int i12) {
            RecyclerView.this.m11791O0(i11, i12, false);
            RecyclerView.this.f9141z0 = true;
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: e */
        public void mo11959e(int i11, int i12, Object obj) {
            RecyclerView.this.m11779I1(i11, i12, obj);
            RecyclerView.this.f9068A0 = true;
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: f */
        public AbstractC2584z mo11960f(int i11) {
            AbstractC2584z abstractC2584zM11830h0 = RecyclerView.this.m11830h0(i11, true);
            if (abstractC2584zM11830h0 == null || RecyclerView.this.f9108e.m12294n(abstractC2584zM11830h0.f9228a)) {
                return null;
            }
            return abstractC2584zM11830h0;
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: g */
        public void mo11961g(int i11, int i12) {
            RecyclerView.this.m11787M0(i11, i12);
            RecyclerView.this.f9141z0 = true;
        }

        @Override // androidx.recyclerview.widget.C2593a.a
        /* renamed from: h */
        public void mo11962h(int i11, int i12) {
            RecyclerView.this.m11791O0(i11, i12, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f9141z0 = true;
            recyclerView.f9135w0.f9206d += i12;
        }

        /* renamed from: i */
        public void m11963i(C2593a.b bVar) {
            int i11 = bVar.f9318a;
            if (i11 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f9117m.onItemsAdded(recyclerView, bVar.f9319b, bVar.f9321d);
                return;
            }
            if (i11 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f9117m.onItemsRemoved(recyclerView2, bVar.f9319b, bVar.f9321d);
            } else if (i11 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f9117m.onItemsUpdated(recyclerView3, bVar.f9319b, bVar.f9321d, bVar.f9320c);
            } else {
                if (i11 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f9117m.onItemsMoved(recyclerView4, bVar.f9319b, bVar.f9321d, 1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C2565g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9167a;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            f9167a = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9167a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    public static class C2566h extends Observable {
        /* renamed from: a */
        public boolean m11964a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m11965b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11972a();
            }
        }

        /* renamed from: c */
        public void m11966c(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11975e(i11, i12, 1);
            }
        }

        /* renamed from: d */
        public void m11967d(int i11, int i12) {
            m11968e(i11, i12, null);
        }

        /* renamed from: e */
        public void m11968e(int i11, int i12, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11974c(i11, i12, obj);
            }
        }

        /* renamed from: f */
        public void m11969f(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11124d(i11, i12);
            }
        }

        /* renamed from: g */
        public void m11970g(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11976f(i11, i12);
            }
        }

        /* renamed from: h */
        public void m11971h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC2567i) ((Observable) this).mObservers.get(size)).mo11977g();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    public static abstract class AbstractC2567i {
        /* renamed from: a */
        public void mo11972a() {
        }

        /* renamed from: b */
        public void mo11973b(int i11, int i12) {
        }

        /* renamed from: c */
        public void mo11974c(int i11, int i12, Object obj) {
            mo11973b(i11, i12);
        }

        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
        }

        /* renamed from: e */
        public void mo11975e(int i11, int i12, int i13) {
        }

        /* renamed from: f */
        public void mo11976f(int i11, int i12) {
        }

        /* renamed from: g */
        public void mo11977g() {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* loaded from: classes3.dex */
    public interface InterfaceC2568j {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    public class C2569k implements ItemAnimator.InterfaceC2553a {
        public C2569k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.InterfaceC2553a
        /* renamed from: a */
        public void mo11921a(AbstractC2584z abstractC2584z) {
            abstractC2584z.m12094I(true);
            if (abstractC2584z.f9235h != null && abstractC2584z.f9236i == null) {
                abstractC2584z.f9235h = null;
            }
            abstractC2584z.f9236i = null;
            if (abstractC2584z.m12096K() || RecyclerView.this.m11828g1(abstractC2584z.f9228a) || !abstractC2584z.m12126z()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC2584z.f9228a, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    public static abstract class AbstractC2570l {
        /* renamed from: d */
        public void m11978d(Rect rect, int i11, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: e */
        public void mo11979e(Rect rect, View view, RecyclerView recyclerView, C2581w c2581w) {
            m11978d(rect, ((C2571m) view.getLayoutParams()).m11984a(), recyclerView);
        }

        /* renamed from: f */
        public void m11980f(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: g */
        public void mo11981g(Canvas canvas, RecyclerView recyclerView, C2581w c2581w) {
            m11980f(canvas, recyclerView);
        }

        /* renamed from: h */
        public void m11982h(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        public void mo11983i(Canvas canvas, RecyclerView recyclerView, C2581w c2581w) {
            m11982h(canvas, recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    public interface InterfaceC2572n {
        /* renamed from: a */
        void mo11989a(View view);

        /* renamed from: b */
        void mo11990b(View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    public static abstract class AbstractC2573o {
        /* renamed from: a */
        public abstract boolean mo11991a(int i11, int i12);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* loaded from: classes3.dex */
    public interface InterfaceC2574p {
        /* renamed from: a */
        void mo11992a(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: b */
        boolean mo11993b(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: c */
        void mo11994c(boolean z11);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    public static abstract class AbstractC2575q {
        /* renamed from: a */
        public void mo11995a(RecyclerView recyclerView, int i11) {
        }

        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    public static class C2576r {

        /* renamed from: a */
        public SparseArray f9173a = new SparseArray();

        /* renamed from: b */
        public int f9174b = 0;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$r$a */
        public static class a {

            /* renamed from: a */
            public final ArrayList f9175a = new ArrayList();

            /* renamed from: b */
            public int f9176b = 5;

            /* renamed from: c */
            public long f9177c = 0;

            /* renamed from: d */
            public long f9178d = 0;
        }

        /* renamed from: a */
        public void m11997a() {
            this.f9174b++;
        }

        /* renamed from: b */
        public void m11998b() {
            for (int i11 = 0; i11 < this.f9173a.size(); i11++) {
                ((a) this.f9173a.valueAt(i11)).f9175a.clear();
            }
        }

        /* renamed from: c */
        public void m11999c() {
            this.f9174b--;
        }

        /* renamed from: d */
        public void m12000d(int i11, long j11) {
            a aVarM12003g = m12003g(i11);
            aVarM12003g.f9178d = m12006j(aVarM12003g.f9178d, j11);
        }

        /* renamed from: e */
        public void m12001e(int i11, long j11) {
            a aVarM12003g = m12003g(i11);
            aVarM12003g.f9177c = m12006j(aVarM12003g.f9177c, j11);
        }

        /* renamed from: f */
        public AbstractC2584z m12002f(int i11) {
            a aVar = (a) this.f9173a.get(i11);
            if (aVar == null || aVar.f9175a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f9175a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((AbstractC2584z) arrayList.get(size)).m12120t()) {
                    return (AbstractC2584z) arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: g */
        public final a m12003g(int i11) {
            a aVar = (a) this.f9173a.get(i11);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f9173a.put(i11, aVar2);
            return aVar2;
        }

        /* renamed from: h */
        public void m12004h(Adapter adapter, Adapter adapter2, boolean z11) {
            if (adapter != null) {
                m11999c();
            }
            if (!z11 && this.f9174b == 0) {
                m11998b();
            }
            if (adapter2 != null) {
                m11997a();
            }
        }

        /* renamed from: i */
        public void m12005i(AbstractC2584z abstractC2584z) {
            int iM12113m = abstractC2584z.m12113m();
            ArrayList arrayList = m12003g(iM12113m).f9175a;
            if (((a) this.f9173a.get(iM12113m)).f9176b <= arrayList.size()) {
                return;
            }
            abstractC2584z.m12091F();
            arrayList.add(abstractC2584z);
        }

        /* renamed from: j */
        public long m12006j(long j11, long j12) {
            return j11 == 0 ? j12 : ((j11 / 4) * 3) + (j12 / 4);
        }

        /* renamed from: k */
        public boolean m12007k(int i11, long j11, long j12) {
            long j13 = m12003g(i11).f9178d;
            return j13 == 0 || j11 + j13 < j12;
        }

        /* renamed from: l */
        public boolean m12008l(int i11, long j11, long j12) {
            long j13 = m12003g(i11).f9177c;
            return j13 == 0 || j11 + j13 < j12;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    public final class C2577s {

        /* renamed from: a */
        public final ArrayList f9179a;

        /* renamed from: b */
        public ArrayList f9180b;

        /* renamed from: c */
        public final ArrayList f9181c;

        /* renamed from: d */
        public final List f9182d;

        /* renamed from: e */
        public int f9183e;

        /* renamed from: f */
        public int f9184f;

        /* renamed from: g */
        public C2576r f9185g;

        public C2577s() {
            ArrayList arrayList = new ArrayList();
            this.f9179a = arrayList;
            this.f9180b = null;
            this.f9181c = new ArrayList();
            this.f9182d = Collections.unmodifiableList(arrayList);
            this.f9183e = 2;
            this.f9184f = 2;
        }

        /* renamed from: A */
        public void m12009A(int i11) {
            m12022a((AbstractC2584z) this.f9181c.get(i11), true);
            this.f9181c.remove(i11);
        }

        /* renamed from: B */
        public void m12010B(View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (abstractC2584zM11750o0.m12126z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC2584zM11750o0.m12125y()) {
                abstractC2584zM11750o0.m12099N();
            } else if (abstractC2584zM11750o0.m12100O()) {
                abstractC2584zM11750o0.m12105e();
            }
            m12011C(abstractC2584zM11750o0);
            if (RecyclerView.this.f9091M == null || abstractC2584zM11750o0.m12123w()) {
                return;
            }
            RecyclerView.this.f9091M.mo11908j(abstractC2584zM11750o0);
        }

        /* renamed from: C */
        public void m12011C(AbstractC2584z abstractC2584z) {
            boolean z11;
            boolean z12 = true;
            if (abstractC2584z.m12125y() || abstractC2584z.f9228a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(abstractC2584z.m12125y());
                sb2.append(" isAttached:");
                sb2.append(abstractC2584z.f9228a.getParent() != null);
                sb2.append(RecyclerView.this.m11806W());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (abstractC2584z.m12126z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC2584z + RecyclerView.this.m11806W());
            }
            if (abstractC2584z.m12097L()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m11806W());
            }
            boolean zM12108h = abstractC2584z.m12108h();
            Adapter adapter = RecyclerView.this.f9116l;
            if ((adapter != null && zM12108h && adapter.mo11668B(abstractC2584z)) || abstractC2584z.m12123w()) {
                if (this.f9184f <= 0 || abstractC2584z.m12118r(526)) {
                    z11 = false;
                } else {
                    int size = this.f9181c.size();
                    if (size >= this.f9184f && size > 0) {
                        m12009A(0);
                        size--;
                    }
                    if (RecyclerView.f9062T0 && size > 0 && !RecyclerView.this.f9133v0.m12413d(abstractC2584z.f9230c)) {
                        int i11 = size - 1;
                        while (i11 >= 0) {
                            if (!RecyclerView.this.f9133v0.m12413d(((AbstractC2584z) this.f9181c.get(i11)).f9230c)) {
                                break;
                            } else {
                                i11--;
                            }
                        }
                        size = i11 + 1;
                    }
                    this.f9181c.add(size, abstractC2584z);
                    z11 = true;
                }
                if (z11) {
                    z = z11;
                    z12 = false;
                } else {
                    m12022a(abstractC2584z, true);
                    z = z11;
                }
            } else {
                z12 = false;
            }
            RecyclerView.this.f9109f.m12529q(abstractC2584z);
            if (z || z12 || !zM12108h) {
                return;
            }
            abstractC2584z.f9246s = null;
            abstractC2584z.f9245r = null;
        }

        /* renamed from: D */
        public void m12012D(View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            if (!abstractC2584zM11750o0.m12118r(12) && abstractC2584zM11750o0.m12086A() && !RecyclerView.this.m11867w(abstractC2584zM11750o0)) {
                if (this.f9180b == null) {
                    this.f9180b = new ArrayList();
                }
                abstractC2584zM11750o0.m12095J(this, true);
                this.f9180b.add(abstractC2584zM11750o0);
                return;
            }
            if (!abstractC2584zM11750o0.m12122v() || abstractC2584zM11750o0.m12124x() || RecyclerView.this.f9116l.m11886l()) {
                abstractC2584zM11750o0.m12095J(this, false);
                this.f9179a.add(abstractC2584zM11750o0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m11806W());
            }
        }

        /* renamed from: E */
        public void m12013E(C2576r c2576r) {
            C2576r c2576r2 = this.f9185g;
            if (c2576r2 != null) {
                c2576r2.m11999c();
            }
            this.f9185g = c2576r;
            if (c2576r == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f9185g.m11997a();
        }

        /* renamed from: F */
        public void m12014F(AbstractC2582x abstractC2582x) {
        }

        /* renamed from: G */
        public void m12015G(int i11) {
            this.f9183e = i11;
            m12019K();
        }

        /* renamed from: H */
        public final boolean m12016H(AbstractC2584z abstractC2584z, int i11, int i12, long j11) {
            abstractC2584z.f9246s = null;
            abstractC2584z.f9245r = RecyclerView.this;
            int iM12113m = abstractC2584z.m12113m();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j11 != LongCompanionObject.MAX_VALUE && !this.f9185g.m12007k(iM12113m, nanoTime, j11)) {
                return false;
            }
            RecyclerView.this.f9116l.m11881c(abstractC2584z, i11);
            this.f9185g.m12000d(abstractC2584z.m12113m(), RecyclerView.this.getNanoTime() - nanoTime);
            m12023b(abstractC2584z);
            if (!RecyclerView.this.f9135w0.m12077f()) {
                return true;
            }
            abstractC2584z.f9234g = i12;
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0176  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01ce  */
        /* renamed from: I */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.AbstractC2584z m12017I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 522
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C2577s.m12017I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$z");
        }

        /* renamed from: J */
        public void m12018J(AbstractC2584z abstractC2584z) {
            if (abstractC2584z.f9242o) {
                this.f9180b.remove(abstractC2584z);
            } else {
                this.f9179a.remove(abstractC2584z);
            }
            abstractC2584z.f9241n = null;
            abstractC2584z.f9242o = false;
            abstractC2584z.m12105e();
        }

        /* renamed from: K */
        public void m12019K() {
            LayoutManager layoutManager = RecyclerView.this.f9117m;
            this.f9184f = this.f9183e + (layoutManager != null ? layoutManager.mPrefetchMaxCountObserved : 0);
            for (int size = this.f9181c.size() - 1; size >= 0 && this.f9181c.size() > this.f9184f; size--) {
                m12009A(size);
            }
        }

        /* renamed from: L */
        public boolean m12020L(AbstractC2584z abstractC2584z) {
            if (abstractC2584z.m12124x()) {
                return RecyclerView.this.f9135w0.m12077f();
            }
            int i11 = abstractC2584z.f9230c;
            if (i11 >= 0 && i11 < RecyclerView.this.f9116l.mo11122g()) {
                if (RecyclerView.this.f9135w0.m12077f() || RecyclerView.this.f9116l.mo11317i(abstractC2584z.f9230c) == abstractC2584z.m12113m()) {
                    return !RecyclerView.this.f9116l.m11886l() || abstractC2584z.m12112l() == RecyclerView.this.f9116l.mo11123h(abstractC2584z.f9230c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC2584z + RecyclerView.this.m11806W());
        }

        /* renamed from: M */
        public void m12021M(int i11, int i12) {
            int i13;
            int i14 = i12 + i11;
            for (int size = this.f9181c.size() - 1; size >= 0; size--) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9181c.get(size);
                if (abstractC2584z != null && (i13 = abstractC2584z.f9230c) >= i11 && i13 < i14) {
                    abstractC2584z.m12102b(2);
                    m12009A(size);
                }
            }
        }

        /* renamed from: a */
        public void m12022a(AbstractC2584z abstractC2584z, boolean z11) {
            RecyclerView.m11752y(abstractC2584z);
            View view = abstractC2584z.f9228a;
            C2614u c2614u = RecyclerView.this.f9074D0;
            if (c2614u != null) {
                C1665a c1665aM12479n = c2614u.m12479n();
                ViewCompat.m7196A0(view, c1665aM12479n instanceof C2614u.a ? ((C2614u.a) c1665aM12479n).m12481n(view) : null);
            }
            if (z11) {
                m12028g(abstractC2584z);
            }
            abstractC2584z.f9246s = null;
            abstractC2584z.f9245r = null;
            m12030i().m12005i(abstractC2584z);
        }

        /* renamed from: b */
        public final void m12023b(AbstractC2584z abstractC2584z) {
            if (RecyclerView.this.m11763D0()) {
                View view = abstractC2584z.f9228a;
                if (ViewCompat.m7205F(view) == 0) {
                    ViewCompat.m7220M0(view, 1);
                }
                C2614u c2614u = RecyclerView.this.f9074D0;
                if (c2614u == null) {
                    return;
                }
                C1665a c1665aM12479n = c2614u.m12479n();
                if (c1665aM12479n instanceof C2614u.a) {
                    ((C2614u.a) c1665aM12479n).m12482o(view);
                }
                ViewCompat.m7196A0(view, c1665aM12479n);
            }
        }

        /* renamed from: c */
        public void m12024c() {
            this.f9179a.clear();
            m12047z();
        }

        /* renamed from: d */
        public void m12025d() {
            int size = this.f9181c.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC2584z) this.f9181c.get(i11)).m12103c();
            }
            int size2 = this.f9179a.size();
            for (int i12 = 0; i12 < size2; i12++) {
                ((AbstractC2584z) this.f9179a.get(i12)).m12103c();
            }
            ArrayList arrayList = this.f9180b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((AbstractC2584z) this.f9180b.get(i13)).m12103c();
                }
            }
        }

        /* renamed from: e */
        public void m12026e() {
            this.f9179a.clear();
            ArrayList arrayList = this.f9180b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        public int m12027f(int i11) {
            if (i11 >= 0 && i11 < RecyclerView.this.f9135w0.m12074c()) {
                return !RecyclerView.this.f9135w0.m12077f() ? i11 : RecyclerView.this.f9107d.m12249m(i11);
            }
            throw new IndexOutOfBoundsException("invalid position " + i11 + ". State item count is " + RecyclerView.this.f9135w0.m12074c() + RecyclerView.this.m11806W());
        }

        /* renamed from: g */
        public void m12028g(AbstractC2584z abstractC2584z) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.f9118n.size() > 0) {
                AbstractC0272a.m854a(RecyclerView.this.f9118n.get(0));
                throw null;
            }
            Adapter adapter = RecyclerView.this.f9116l;
            if (adapter != null) {
                adapter.mo11671E(abstractC2584z);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f9135w0 != null) {
                recyclerView.f9109f.m12529q(abstractC2584z);
            }
        }

        /* renamed from: h */
        public AbstractC2584z m12029h(int i11) {
            int size;
            int iM12249m;
            ArrayList arrayList = this.f9180b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9180b.get(i12);
                    if (!abstractC2584z.m12100O() && abstractC2584z.m12114n() == i11) {
                        abstractC2584z.m12102b(32);
                        return abstractC2584z;
                    }
                }
                if (RecyclerView.this.f9116l.m11886l() && (iM12249m = RecyclerView.this.f9107d.m12249m(i11)) > 0 && iM12249m < RecyclerView.this.f9116l.mo11122g()) {
                    long jMo11123h = RecyclerView.this.f9116l.mo11123h(iM12249m);
                    for (int i13 = 0; i13 < size; i13++) {
                        AbstractC2584z abstractC2584z2 = (AbstractC2584z) this.f9180b.get(i13);
                        if (!abstractC2584z2.m12100O() && abstractC2584z2.m12112l() == jMo11123h) {
                            abstractC2584z2.m12102b(32);
                            return abstractC2584z2;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: i */
        public C2576r m12030i() {
            if (this.f9185g == null) {
                this.f9185g = new C2576r();
            }
            return this.f9185g;
        }

        /* renamed from: j */
        public int m12031j() {
            return this.f9179a.size();
        }

        /* renamed from: k */
        public List m12032k() {
            return this.f9182d;
        }

        /* renamed from: l */
        public AbstractC2584z m12033l(long j11, int i11, boolean z11) {
            for (int size = this.f9179a.size() - 1; size >= 0; size--) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9179a.get(size);
                if (abstractC2584z.m12112l() == j11 && !abstractC2584z.m12100O()) {
                    if (i11 == abstractC2584z.m12113m()) {
                        abstractC2584z.m12102b(32);
                        if (abstractC2584z.m12124x() && !RecyclerView.this.f9135w0.m12077f()) {
                            abstractC2584z.m12093H(2, 14);
                        }
                        return abstractC2584z;
                    }
                    if (!z11) {
                        this.f9179a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC2584z.f9228a, false);
                        m12046y(abstractC2584z.f9228a);
                    }
                }
            }
            int size2 = this.f9181c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC2584z abstractC2584z2 = (AbstractC2584z) this.f9181c.get(size2);
                if (abstractC2584z2.m12112l() == j11 && !abstractC2584z2.m12120t()) {
                    if (i11 == abstractC2584z2.m12113m()) {
                        if (!z11) {
                            this.f9181c.remove(size2);
                        }
                        return abstractC2584z2;
                    }
                    if (!z11) {
                        m12009A(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: m */
        public AbstractC2584z m12034m(int i11, boolean z11) {
            View viewM12285e;
            int size = this.f9179a.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9179a.get(i12);
                if (!abstractC2584z.m12100O() && abstractC2584z.m12114n() == i11 && !abstractC2584z.m12122v() && (RecyclerView.this.f9135w0.f9210h || !abstractC2584z.m12124x())) {
                    abstractC2584z.m12102b(32);
                    return abstractC2584z;
                }
            }
            if (z11 || (viewM12285e = RecyclerView.this.f9108e.m12285e(i11)) == null) {
                int size2 = this.f9181c.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    AbstractC2584z abstractC2584z2 = (AbstractC2584z) this.f9181c.get(i13);
                    if (!abstractC2584z2.m12122v() && abstractC2584z2.m12114n() == i11 && !abstractC2584z2.m12120t()) {
                        if (!z11) {
                            this.f9181c.remove(i13);
                        }
                        return abstractC2584z2;
                    }
                }
                return null;
            }
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(viewM12285e);
            RecyclerView.this.f9108e.m12299s(viewM12285e);
            int iM12293m = RecyclerView.this.f9108e.m12293m(viewM12285e);
            if (iM12293m != -1) {
                RecyclerView.this.f9108e.m12284d(iM12293m);
                m12012D(viewM12285e);
                abstractC2584zM11750o0.m12102b(8224);
                return abstractC2584zM11750o0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC2584zM11750o0 + RecyclerView.this.m11806W());
        }

        /* renamed from: n */
        public View m12035n(int i11) {
            return ((AbstractC2584z) this.f9179a.get(i11)).f9228a;
        }

        /* renamed from: o */
        public View m12036o(int i11) {
            return m12037p(i11, false);
        }

        /* renamed from: p */
        public View m12037p(int i11, boolean z11) {
            return m12017I(i11, z11, LongCompanionObject.MAX_VALUE).f9228a;
        }

        /* renamed from: q */
        public final void m12038q(ViewGroup viewGroup, boolean z11) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m12038q((ViewGroup) childAt, true);
                }
            }
            if (z11) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* renamed from: r */
        public final void m12039r(AbstractC2584z abstractC2584z) {
            View view = abstractC2584z.f9228a;
            if (view instanceof ViewGroup) {
                m12038q((ViewGroup) view, false);
            }
        }

        /* renamed from: s */
        public void m12040s() {
            int size = this.f9181c.size();
            for (int i11 = 0; i11 < size; i11++) {
                C2571m c2571m = (C2571m) ((AbstractC2584z) this.f9181c.get(i11)).f9228a.getLayoutParams();
                if (c2571m != null) {
                    c2571m.f9171c = true;
                }
            }
        }

        /* renamed from: t */
        public void m12041t() {
            int size = this.f9181c.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9181c.get(i11);
                if (abstractC2584z != null) {
                    abstractC2584z.m12102b(6);
                    abstractC2584z.m12101a(null);
                }
            }
            Adapter adapter = RecyclerView.this.f9116l;
            if (adapter == null || !adapter.m11886l()) {
                m12047z();
            }
        }

        /* renamed from: u */
        public void m12042u(int i11, int i12) {
            int size = this.f9181c.size();
            for (int i13 = 0; i13 < size; i13++) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9181c.get(i13);
                if (abstractC2584z != null && abstractC2584z.f9230c >= i11) {
                    abstractC2584z.m12088C(i12, false);
                }
            }
        }

        /* renamed from: v */
        public void m12043v(int i11, int i12) {
            int i13;
            int i14;
            int i15;
            int i16;
            if (i11 < i12) {
                i13 = -1;
                i15 = i11;
                i14 = i12;
            } else {
                i13 = 1;
                i14 = i11;
                i15 = i12;
            }
            int size = this.f9181c.size();
            for (int i17 = 0; i17 < size; i17++) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9181c.get(i17);
                if (abstractC2584z != null && (i16 = abstractC2584z.f9230c) >= i15 && i16 <= i14) {
                    if (i16 == i11) {
                        abstractC2584z.m12088C(i12 - i11, false);
                    } else {
                        abstractC2584z.m12088C(i13, false);
                    }
                }
            }
        }

        /* renamed from: w */
        public void m12044w(int i11, int i12, boolean z11) {
            int i13 = i11 + i12;
            for (int size = this.f9181c.size() - 1; size >= 0; size--) {
                AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9181c.get(size);
                if (abstractC2584z != null) {
                    int i14 = abstractC2584z.f9230c;
                    if (i14 >= i13) {
                        abstractC2584z.m12088C(-i12, z11);
                    } else if (i14 >= i11) {
                        abstractC2584z.m12102b(8);
                        m12009A(size);
                    }
                }
            }
        }

        /* renamed from: x */
        public void m12045x(Adapter adapter, Adapter adapter2, boolean z11) {
            m12024c();
            m12030i().m12004h(adapter, adapter2, z11);
        }

        /* renamed from: y */
        public void m12046y(View view) {
            AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(view);
            abstractC2584zM11750o0.f9241n = null;
            abstractC2584zM11750o0.f9242o = false;
            abstractC2584zM11750o0.m12105e();
            m12011C(abstractC2584zM11750o0);
        }

        /* renamed from: z */
        public void m12047z() {
            for (int size = this.f9181c.size() - 1; size >= 0; size--) {
                m12009A(size);
            }
            this.f9181c.clear();
            if (RecyclerView.f9062T0) {
                RecyclerView.this.f9133v0.m12411b();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* loaded from: classes3.dex */
    public interface InterfaceC2578t {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    public class C2579u extends AbstractC2567i {
        public C2579u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public void mo11972a() {
            RecyclerView.this.m11864v(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f9135w0.f9209g = true;
            recyclerView.m11815a1(true);
            if (RecyclerView.this.f9107d.m12252p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: c */
        public void mo11974c(int i11, int i12, Object obj) {
            RecyclerView.this.m11864v(null);
            if (RecyclerView.this.f9107d.m12254r(i11, i12, obj)) {
                m12048h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            RecyclerView.this.m11864v(null);
            if (RecyclerView.this.f9107d.m12255s(i11, i12)) {
                m12048h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: e */
        public void mo11975e(int i11, int i12, int i13) {
            RecyclerView.this.m11864v(null);
            if (RecyclerView.this.f9107d.m12256t(i11, i12, i13)) {
                m12048h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: f */
        public void mo11976f(int i11, int i12) {
            RecyclerView.this.m11864v(null);
            if (RecyclerView.this.f9107d.m12257u(i11, i12)) {
                m12048h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: g */
        public void mo11977g() {
            Adapter adapter;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f9105c == null || (adapter = recyclerView.f9116l) == null || !adapter.m11882d()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        /* renamed from: h */
        public void m12048h() {
            if (RecyclerView.f9061S0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f9126s && recyclerView.f9124r) {
                    ViewCompat.m7286q0(recyclerView, recyclerView.f9111h);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f9067A = true;
            recyclerView2.requestLayout();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$v */
    public static abstract class AbstractC2580v {

        /* renamed from: b */
        public RecyclerView f9189b;

        /* renamed from: c */
        public LayoutManager f9190c;

        /* renamed from: d */
        public boolean f9191d;

        /* renamed from: e */
        public boolean f9192e;

        /* renamed from: f */
        public View f9193f;

        /* renamed from: h */
        public boolean f9195h;

        /* renamed from: a */
        public int f9188a = -1;

        /* renamed from: g */
        public final a f9194g = new a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$v$a */
        public static class a {

            /* renamed from: a */
            public int f9196a;

            /* renamed from: b */
            public int f9197b;

            /* renamed from: c */
            public int f9198c;

            /* renamed from: d */
            public int f9199d;

            /* renamed from: e */
            public Interpolator f9200e;

            /* renamed from: f */
            public boolean f9201f;

            /* renamed from: g */
            public int f9202g;

            public a(int i11, int i12) {
                this(i11, i12, Integer.MIN_VALUE, null);
            }

            /* renamed from: a */
            public boolean m12067a() {
                return this.f9199d >= 0;
            }

            /* renamed from: b */
            public void m12068b(int i11) {
                this.f9199d = i11;
            }

            /* renamed from: c */
            public void m12069c(RecyclerView recyclerView) {
                int i11 = this.f9199d;
                if (i11 >= 0) {
                    this.f9199d = -1;
                    recyclerView.m11772G0(i11);
                    this.f9201f = false;
                } else {
                    if (!this.f9201f) {
                        this.f9202g = 0;
                        return;
                    }
                    m12071e();
                    recyclerView.f9129t0.m12084e(this.f9196a, this.f9197b, this.f9198c, this.f9200e);
                    int i12 = this.f9202g + 1;
                    this.f9202g = i12;
                    if (i12 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f9201f = false;
                }
            }

            /* renamed from: d */
            public void m12070d(int i11, int i12, int i13, Interpolator interpolator) {
                this.f9196a = i11;
                this.f9197b = i12;
                this.f9198c = i13;
                this.f9200e = interpolator;
                this.f9201f = true;
            }

            /* renamed from: e */
            public final void m12071e() {
                if (this.f9200e != null && this.f9198c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f9198c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public a(int i11, int i12, int i13, Interpolator interpolator) {
                this.f9199d = -1;
                this.f9201f = false;
                this.f9202g = 0;
                this.f9196a = i11;
                this.f9197b = i12;
                this.f9198c = i13;
                this.f9200e = interpolator;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$v$b */
        public interface b {
            PointF computeScrollVectorForPosition(int i11);
        }

        /* renamed from: a */
        public PointF mo12049a(int i11) {
            Object objM12053e = m12053e();
            if (objM12053e instanceof b) {
                return ((b) objM12053e).computeScrollVectorForPosition(i11);
            }
            return null;
        }

        /* renamed from: b */
        public View m12050b(int i11) {
            return this.f9189b.f9117m.findViewByPosition(i11);
        }

        /* renamed from: c */
        public int m12051c() {
            return this.f9189b.f9117m.getChildCount();
        }

        /* renamed from: d */
        public int m12052d(View view) {
            return this.f9189b.m11842m0(view);
        }

        /* renamed from: e */
        public LayoutManager m12053e() {
            return this.f9190c;
        }

        /* renamed from: f */
        public int m12054f() {
            return this.f9188a;
        }

        /* renamed from: g */
        public boolean m12055g() {
            return this.f9191d;
        }

        /* renamed from: h */
        public boolean m12056h() {
            return this.f9192e;
        }

        /* renamed from: i */
        public void m12057i(PointF pointF) {
            float f11 = pointF.x;
            float f12 = pointF.y;
            float fSqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* renamed from: j */
        public void m12058j(int i11, int i12) {
            PointF pointFMo12049a;
            RecyclerView recyclerView = this.f9189b;
            if (this.f9188a == -1 || recyclerView == null) {
                m12066r();
            }
            if (this.f9191d && this.f9193f == null && this.f9190c != null && (pointFMo12049a = mo12049a(this.f9188a)) != null) {
                float f11 = pointFMo12049a.x;
                if (f11 != 0.0f || pointFMo12049a.y != 0.0f) {
                    recyclerView.m11857s1((int) Math.signum(f11), (int) Math.signum(pointFMo12049a.y), null);
                }
            }
            this.f9191d = false;
            View view = this.f9193f;
            if (view != null) {
                if (m12052d(view) == this.f9188a) {
                    mo12063o(this.f9193f, recyclerView.f9135w0, this.f9194g);
                    this.f9194g.m12069c(recyclerView);
                    m12066r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f9193f = null;
                }
            }
            if (this.f9192e) {
                mo12060l(i11, i12, recyclerView.f9135w0, this.f9194g);
                boolean zM12067a = this.f9194g.m12067a();
                this.f9194g.m12069c(recyclerView);
                if (zM12067a && this.f9192e) {
                    this.f9191d = true;
                    recyclerView.f9129t0.m12083d();
                }
            }
        }

        /* renamed from: k */
        public void m12059k(View view) {
            if (m12052d(view) == m12054f()) {
                this.f9193f = view;
            }
        }

        /* renamed from: l */
        public abstract void mo12060l(int i11, int i12, C2581w c2581w, a aVar);

        /* renamed from: m */
        public abstract void mo12061m();

        /* renamed from: n */
        public abstract void mo12062n();

        /* renamed from: o */
        public abstract void mo12063o(View view, C2581w c2581w, a aVar);

        /* renamed from: p */
        public void m12064p(int i11) {
            this.f9188a = i11;
        }

        /* renamed from: q */
        public void m12065q(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f9129t0.m12085f();
            this.f9189b = recyclerView;
            this.f9190c = layoutManager;
            int i11 = this.f9188a;
            if (i11 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f9135w0.f9203a = i11;
            this.f9192e = true;
            this.f9191d = true;
            this.f9193f = m12050b(m12054f());
            mo12061m();
            this.f9189b.f9129t0.m12083d();
            this.f9195h = true;
        }

        /* renamed from: r */
        public final void m12066r() {
            if (this.f9192e) {
                this.f9192e = false;
                mo12062n();
                this.f9189b.f9135w0.f9203a = -1;
                this.f9193f = null;
                this.f9188a = -1;
                this.f9191d = false;
                this.f9190c.onSmoothScrollerStopped(this);
                this.f9190c = null;
                this.f9189b = null;
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$w */
    public static class C2581w {

        /* renamed from: b */
        public SparseArray f9204b;

        /* renamed from: m */
        public int f9215m;

        /* renamed from: n */
        public long f9216n;

        /* renamed from: o */
        public int f9217o;

        /* renamed from: p */
        public int f9218p;

        /* renamed from: q */
        public int f9219q;

        /* renamed from: a */
        public int f9203a = -1;

        /* renamed from: c */
        public int f9205c = 0;

        /* renamed from: d */
        public int f9206d = 0;

        /* renamed from: e */
        public int f9207e = 1;

        /* renamed from: f */
        public int f9208f = 0;

        /* renamed from: g */
        public boolean f9209g = false;

        /* renamed from: h */
        public boolean f9210h = false;

        /* renamed from: i */
        public boolean f9211i = false;

        /* renamed from: j */
        public boolean f9212j = false;

        /* renamed from: k */
        public boolean f9213k = false;

        /* renamed from: l */
        public boolean f9214l = false;

        /* renamed from: a */
        public void m12072a(int i11) {
            if ((this.f9207e & i11) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i11) + " but it is " + Integer.toBinaryString(this.f9207e));
        }

        /* renamed from: b */
        public boolean m12073b() {
            return this.f9209g;
        }

        /* renamed from: c */
        public int m12074c() {
            return this.f9210h ? this.f9205c - this.f9206d : this.f9208f;
        }

        /* renamed from: d */
        public int m12075d() {
            return this.f9203a;
        }

        /* renamed from: e */
        public boolean m12076e() {
            return this.f9203a != -1;
        }

        /* renamed from: f */
        public boolean m12077f() {
            return this.f9210h;
        }

        /* renamed from: g */
        public void m12078g(Adapter adapter) {
            this.f9207e = 1;
            this.f9208f = adapter.mo11122g();
            this.f9210h = false;
            this.f9211i = false;
            this.f9212j = false;
        }

        /* renamed from: h */
        public boolean m12079h() {
            return this.f9214l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f9203a + ", mData=" + this.f9204b + ", mItemCount=" + this.f9208f + ", mIsMeasuring=" + this.f9212j + ", mPreviousLayoutItemCount=" + this.f9205c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f9206d + ", mStructureChanged=" + this.f9209g + ", mInPreLayout=" + this.f9210h + ", mRunSimpleAnimations=" + this.f9213k + ", mRunPredictiveAnimations=" + this.f9214l + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$x */
    public static abstract class AbstractC2582x {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$y */
    public class RunnableC2583y implements Runnable {

        /* renamed from: a */
        public int f9220a;

        /* renamed from: b */
        public int f9221b;

        /* renamed from: c */
        public OverScroller f9222c;

        /* renamed from: d */
        public Interpolator f9223d;

        /* renamed from: e */
        public boolean f9224e;

        /* renamed from: f */
        public boolean f9225f;

        public RunnableC2583y() {
            Interpolator interpolator = RecyclerView.f9066X0;
            this.f9223d = interpolator;
            this.f9224e = false;
            this.f9225f = false;
            this.f9222c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* renamed from: a */
        public final int m12080a(int i11, int i12) {
            int iAbs = Math.abs(i11);
            int iAbs2 = Math.abs(i12);
            boolean z11 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z11 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z11) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* renamed from: b */
        public void m12081b(int i11, int i12) {
            RecyclerView.this.setScrollState(2);
            this.f9221b = 0;
            this.f9220a = 0;
            Interpolator interpolator = this.f9223d;
            Interpolator interpolator2 = RecyclerView.f9066X0;
            if (interpolator != interpolator2) {
                this.f9223d = interpolator2;
                this.f9222c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f9222c.fling(0, 0, i11, i12, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m12083d();
        }

        /* renamed from: c */
        public final void m12082c() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m7286q0(RecyclerView.this, this);
        }

        /* renamed from: d */
        public void m12083d() {
            if (this.f9224e) {
                this.f9225f = true;
            } else {
                m12082c();
            }
        }

        /* renamed from: e */
        public void m12084e(int i11, int i12, int i13, Interpolator interpolator) {
            if (i13 == Integer.MIN_VALUE) {
                i13 = m12080a(i11, i12);
            }
            int i14 = i13;
            if (interpolator == null) {
                interpolator = RecyclerView.f9066X0;
            }
            if (this.f9223d != interpolator) {
                this.f9223d = interpolator;
                this.f9222c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f9221b = 0;
            this.f9220a = 0;
            RecyclerView.this.setScrollState(2);
            this.f9222c.startScroll(0, 0, i11, i12, i14);
            if (Build.VERSION.SDK_INT < 23) {
                this.f9222c.computeScrollOffset();
            }
            m12083d();
        }

        /* renamed from: f */
        public void m12085f() {
            RecyclerView.this.removeCallbacks(this);
            this.f9222c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f9117m == null) {
                m12085f();
                return;
            }
            this.f9225f = false;
            this.f9224e = true;
            recyclerView.m11756B();
            OverScroller overScroller = this.f9222c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f9220a;
                int i14 = currY - this.f9221b;
                this.f9220a = currX;
                this.f9221b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f9084I0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m11786M(i13, i14, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f9084I0;
                    i13 -= iArr2[0];
                    i14 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m11753A(i13, i14);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f9116l != null) {
                    int[] iArr3 = recyclerView3.f9084I0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m11857s1(i13, i14, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f9084I0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    i13 -= i15;
                    i14 -= i16;
                    AbstractC2580v abstractC2580v = recyclerView4.f9117m.mSmoothScroller;
                    if (abstractC2580v != null && !abstractC2580v.m12055g() && abstractC2580v.m12056h()) {
                        int iM12074c = RecyclerView.this.f9135w0.m12074c();
                        if (iM12074c == 0) {
                            abstractC2580v.m12066r();
                        } else if (abstractC2580v.m12054f() >= iM12074c) {
                            abstractC2580v.m12064p(iM12074c - 1);
                            abstractC2580v.m12058j(i15, i16);
                        } else {
                            abstractC2580v.m12058j(i15, i16);
                        }
                    }
                    i12 = i16;
                    i11 = i15;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                int i17 = i13;
                int i18 = i14;
                if (!RecyclerView.this.f9119o.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f9084I0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m11788N(i11, i12, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f9084I0;
                int i19 = i17 - iArr6[0];
                int i21 = i18 - iArr6[1];
                if (i11 != 0 || i12 != 0) {
                    recyclerView6.m11792P(i11, i12);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z11 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i21 != 0));
                AbstractC2580v abstractC2580v2 = RecyclerView.this.f9117m.mSmoothScroller;
                if ((abstractC2580v2 == null || !abstractC2580v2.m12055g()) && z11) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i22 = i19 < 0 ? -currVelocity : i19 > 0 ? currVelocity : 0;
                        if (i21 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i21 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m11816b(i22, currVelocity);
                    }
                    if (RecyclerView.f9062T0) {
                        RecyclerView.this.f9133v0.m12411b();
                    }
                } else {
                    m12083d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC2604k runnableC2604k = recyclerView7.f9131u0;
                    if (runnableC2604k != null) {
                        runnableC2604k.m12405f(recyclerView7, i11, i12);
                    }
                }
            }
            AbstractC2580v abstractC2580v3 = RecyclerView.this.f9117m.mSmoothScroller;
            if (abstractC2580v3 != null && abstractC2580v3.m12055g()) {
                abstractC2580v3.m12058j(0, 0);
            }
            this.f9224e = false;
            if (this.f9225f) {
                m12082c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m11770F1(1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$z */
    public static abstract class AbstractC2584z {

        /* renamed from: t */
        public static final List f9227t = Collections.EMPTY_LIST;

        /* renamed from: a */
        public final View f9228a;

        /* renamed from: b */
        public WeakReference f9229b;

        /* renamed from: j */
        public int f9237j;

        /* renamed from: r */
        public RecyclerView f9245r;

        /* renamed from: s */
        public Adapter f9246s;

        /* renamed from: c */
        public int f9230c = -1;

        /* renamed from: d */
        public int f9231d = -1;

        /* renamed from: e */
        public long f9232e = -1;

        /* renamed from: f */
        public int f9233f = -1;

        /* renamed from: g */
        public int f9234g = -1;

        /* renamed from: h */
        public AbstractC2584z f9235h = null;

        /* renamed from: i */
        public AbstractC2584z f9236i = null;

        /* renamed from: k */
        public List f9238k = null;

        /* renamed from: l */
        public List f9239l = null;

        /* renamed from: m */
        public int f9240m = 0;

        /* renamed from: n */
        public C2577s f9241n = null;

        /* renamed from: o */
        public boolean f9242o = false;

        /* renamed from: p */
        public int f9243p = 0;

        /* renamed from: q */
        public int f9244q = -1;

        public AbstractC2584z(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f9228a = view;
        }

        /* renamed from: A */
        public boolean m12086A() {
            return (this.f9237j & 2) != 0;
        }

        /* renamed from: B */
        public boolean m12087B() {
            return (this.f9237j & 2) != 0;
        }

        /* renamed from: C */
        public void m12088C(int i11, boolean z11) {
            if (this.f9231d == -1) {
                this.f9231d = this.f9230c;
            }
            if (this.f9234g == -1) {
                this.f9234g = this.f9230c;
            }
            if (z11) {
                this.f9234g += i11;
            }
            this.f9230c += i11;
            if (this.f9228a.getLayoutParams() != null) {
                ((C2571m) this.f9228a.getLayoutParams()).f9171c = true;
            }
        }

        /* renamed from: D */
        public void m12089D(RecyclerView recyclerView) {
            int i11 = this.f9244q;
            if (i11 != -1) {
                this.f9243p = i11;
            } else {
                this.f9243p = ViewCompat.m7205F(this.f9228a);
            }
            recyclerView.m11866v1(this, 4);
        }

        /* renamed from: E */
        public void m12090E(RecyclerView recyclerView) {
            recyclerView.m11866v1(this, this.f9243p);
            this.f9243p = 0;
        }

        /* renamed from: F */
        public void m12091F() {
            this.f9237j = 0;
            this.f9230c = -1;
            this.f9231d = -1;
            this.f9232e = -1L;
            this.f9234g = -1;
            this.f9240m = 0;
            this.f9235h = null;
            this.f9236i = null;
            m12104d();
            this.f9243p = 0;
            this.f9244q = -1;
            RecyclerView.m11752y(this);
        }

        /* renamed from: G */
        public void m12092G() {
            if (this.f9231d == -1) {
                this.f9231d = this.f9230c;
            }
        }

        /* renamed from: H */
        public void m12093H(int i11, int i12) {
            this.f9237j = (i11 & i12) | (this.f9237j & (~i12));
        }

        /* renamed from: I */
        public final void m12094I(boolean z11) {
            int i11 = this.f9240m;
            int i12 = z11 ? i11 - 1 : i11 + 1;
            this.f9240m = i12;
            if (i12 < 0) {
                this.f9240m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z11 && i12 == 1) {
                this.f9237j |= 16;
            } else if (z11 && i12 == 0) {
                this.f9237j &= -17;
            }
        }

        /* renamed from: J */
        public void m12095J(C2577s c2577s, boolean z11) {
            this.f9241n = c2577s;
            this.f9242o = z11;
        }

        /* renamed from: K */
        public boolean m12096K() {
            return (this.f9237j & 16) != 0;
        }

        /* renamed from: L */
        public boolean m12097L() {
            return (this.f9237j & 128) != 0;
        }

        /* renamed from: M */
        public void m12098M() {
            this.f9237j &= -129;
        }

        /* renamed from: N */
        public void m12099N() {
            this.f9241n.m12018J(this);
        }

        /* renamed from: O */
        public boolean m12100O() {
            return (this.f9237j & 32) != 0;
        }

        /* renamed from: a */
        public void m12101a(Object obj) {
            if (obj == null) {
                m12102b(1024);
            } else if ((1024 & this.f9237j) == 0) {
                m12107g();
                this.f9238k.add(obj);
            }
        }

        /* renamed from: b */
        public void m12102b(int i11) {
            this.f9237j = i11 | this.f9237j;
        }

        /* renamed from: c */
        public void m12103c() {
            this.f9231d = -1;
            this.f9234g = -1;
        }

        /* renamed from: d */
        public void m12104d() {
            List list = this.f9238k;
            if (list != null) {
                list.clear();
            }
            this.f9237j &= -1025;
        }

        /* renamed from: e */
        public void m12105e() {
            this.f9237j &= -33;
        }

        /* renamed from: f */
        public void m12106f() {
            this.f9237j &= -257;
        }

        /* renamed from: g */
        public final void m12107g() {
            if (this.f9238k == null) {
                ArrayList arrayList = new ArrayList();
                this.f9238k = arrayList;
                this.f9239l = Collections.unmodifiableList(arrayList);
            }
        }

        /* renamed from: h */
        public boolean m12108h() {
            return (this.f9237j & 16) == 0 && ViewCompat.m7248a0(this.f9228a);
        }

        /* renamed from: i */
        public void m12109i(int i11, int i12, boolean z11) {
            m12102b(8);
            m12088C(i12, z11);
            this.f9230c = i11;
        }

        /* renamed from: j */
        public final int m12110j() {
            RecyclerView recyclerView = this.f9245r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m11835j0(this);
        }

        /* renamed from: k */
        public final int m12111k() {
            RecyclerView recyclerView;
            Adapter adapter;
            int iM11835j0;
            if (this.f9246s == null || (recyclerView = this.f9245r) == null || (adapter = recyclerView.getAdapter()) == null || (iM11835j0 = this.f9245r.m11835j0(this)) == -1) {
                return -1;
            }
            return adapter.mo11674f(this.f9246s, this, iM11835j0);
        }

        /* renamed from: l */
        public final long m12112l() {
            return this.f9232e;
        }

        /* renamed from: m */
        public final int m12113m() {
            return this.f9233f;
        }

        /* renamed from: n */
        public final int m12114n() {
            int i11 = this.f9234g;
            return i11 == -1 ? this.f9230c : i11;
        }

        /* renamed from: o */
        public final int m12115o() {
            return this.f9231d;
        }

        /* renamed from: p */
        public final int m12116p() {
            int i11 = this.f9234g;
            return i11 == -1 ? this.f9230c : i11;
        }

        /* renamed from: q */
        public List m12117q() {
            if ((this.f9237j & 1024) != 0) {
                return f9227t;
            }
            List list = this.f9238k;
            return (list == null || list.size() == 0) ? f9227t : this.f9239l;
        }

        /* renamed from: r */
        public boolean m12118r(int i11) {
            return (i11 & this.f9237j) != 0;
        }

        /* renamed from: s */
        public boolean m12119s() {
            return (this.f9237j & 512) != 0 || m12122v();
        }

        /* renamed from: t */
        public boolean m12120t() {
            return (this.f9228a.getParent() == null || this.f9228a.getParent() == this.f9245r) ? false : true;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f9230c + " id=" + this.f9232e + ", oldPos=" + this.f9231d + ", pLpos:" + this.f9234g);
            if (m12125y()) {
                sb2.append(" scrap ");
                sb2.append(this.f9242o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m12122v()) {
                sb2.append(" invalid");
            }
            if (!m12121u()) {
                sb2.append(" unbound");
            }
            if (m12087B()) {
                sb2.append(" update");
            }
            if (m12124x()) {
                sb2.append(" removed");
            }
            if (m12097L()) {
                sb2.append(" ignored");
            }
            if (m12126z()) {
                sb2.append(" tmpDetached");
            }
            if (!m12123w()) {
                sb2.append(" not recyclable(" + this.f9240m + ")");
            }
            if (m12119s()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f9228a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        /* renamed from: u */
        public boolean m12121u() {
            return (this.f9237j & 1) != 0;
        }

        /* renamed from: v */
        public boolean m12122v() {
            return (this.f9237j & 4) != 0;
        }

        /* renamed from: w */
        public final boolean m12123w() {
            return (this.f9237j & 16) == 0 && !ViewCompat.m7248a0(this.f9228a);
        }

        /* renamed from: x */
        public boolean m12124x() {
            return (this.f9237j & 8) != 0;
        }

        /* renamed from: y */
        public boolean m12125y() {
            return this.f9241n != null;
        }

        /* renamed from: z */
        public boolean m12126z() {
            return (this.f9237j & 256) != 0;
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f9059Q0 = false;
        f9060R0 = i11 >= 23;
        f9061S0 = true;
        f9062T0 = true;
        f9063U0 = false;
        f9064V0 = false;
        Class cls = Integer.TYPE;
        f9065W0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f9066X0 = new InterpolatorC2561c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: c0 */
    public static RecyclerView m11746c0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            RecyclerView recyclerViewM11746c0 = m11746c0(viewGroup.getChildAt(i11));
            if (recyclerViewM11746c0 != null) {
                return recyclerViewM11746c0;
            }
        }
        return null;
    }

    private C1698q getScrollingChildHelper() {
        if (this.f9078F0 == null) {
            this.f9078F0 = new C1698q(this);
        }
        return this.f9078F0;
    }

    /* renamed from: o0 */
    public static AbstractC2584z m11750o0(View view) {
        if (view == null) {
            return null;
        }
        return ((C2571m) view.getLayoutParams()).f9169a;
    }

    /* renamed from: p0 */
    public static void m11751p0(View view, Rect rect) {
        C2571m c2571m = (C2571m) view.getLayoutParams();
        Rect rect2 = c2571m.f9170b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c2571m).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c2571m).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin);
    }

    /* renamed from: y */
    public static void m11752y(AbstractC2584z abstractC2584z) {
        WeakReference weakReference = abstractC2584z.f9229b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == abstractC2584z.f9228a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            abstractC2584z.f9229b = null;
        }
    }

    /* renamed from: A */
    public void m11753A(int i11, int i12) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f9083I;
        if (edgeEffect == null || edgeEffect.isFinished() || i11 <= 0) {
            zIsFinished = false;
        } else {
            this.f9083I.onRelease();
            zIsFinished = this.f9083I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f9087K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i11 < 0) {
            this.f9087K.onRelease();
            zIsFinished |= this.f9087K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f9085J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i12 > 0) {
            this.f9085J.onRelease();
            zIsFinished |= this.f9085J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f9089L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i12 < 0) {
            this.f9089L.onRelease();
            zIsFinished |= this.f9089L.isFinished();
        }
        if (zIsFinished) {
            ViewCompat.m7284p0(this);
        }
    }

    /* renamed from: A0 */
    public void m11754A0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C2603j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(AbstractC23124b.f68566a), resources.getDimensionPixelSize(AbstractC23124b.f68568c), resources.getDimensionPixelOffset(AbstractC23124b.f68567b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m11806W());
        }
    }

    /* renamed from: A1 */
    public void m11755A1(int i11, int i12, Interpolator interpolator, int i13, boolean z11) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f9136x) {
            return;
        }
        if (!layoutManager.canScrollHorizontally()) {
            i11 = 0;
        }
        if (!this.f9117m.canScrollVertically()) {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return;
        }
        if (i13 != Integer.MIN_VALUE && i13 <= 0) {
            scrollBy(i11, i12);
            return;
        }
        if (z11) {
            int i14 = i11 != 0 ? 1 : 0;
            if (i12 != 0) {
                i14 |= 2;
            }
            m11764D1(i14, 1);
        }
        this.f9129t0.m12084e(i11, i12, i13, interpolator);
    }

    /* renamed from: B */
    public void m11756B() {
        if (!this.f9130u || this.f9073D) {
            AbstractC1597o.m7098a("RV FullInvalidate");
            m11777I();
            AbstractC1597o.m7099b();
            return;
        }
        if (this.f9107d.m12252p()) {
            if (!this.f9107d.m12251o(4) || this.f9107d.m12251o(11)) {
                if (this.f9107d.m12252p()) {
                    AbstractC1597o.m7098a("RV FullInvalidate");
                    m11777I();
                    AbstractC1597o.m7099b();
                    return;
                }
                return;
            }
            AbstractC1597o.m7098a("RV PartialInvalidate");
            m11761C1();
            m11797R0();
            this.f9107d.m12259w();
            if (!this.f9134w) {
                if (m11868w0()) {
                    m11777I();
                } else {
                    this.f9107d.m12245i();
                }
            }
            m11767E1(true);
            m11799S0();
            AbstractC1597o.m7099b();
        }
    }

    /* renamed from: B0 */
    public void m11757B0() {
        this.f9089L = null;
        this.f9085J = null;
        this.f9087K = null;
        this.f9083I = null;
    }

    /* renamed from: B1 */
    public void m11758B1(int i11) {
        if (this.f9136x) {
            return;
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.smoothScrollToPosition(this, this.f9135w0, i11);
        }
    }

    /* renamed from: C */
    public final void m11759C(Context context, String str, AttributeSet attributeSet, int i11, int i12) throws NoSuchMethodException, SecurityException {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM11853r0 = m11853r0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM11853r0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f9065W0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i11), Integer.valueOf(i12)};
                } catch (NoSuchMethodException e11) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e12) {
                        e12.initCause(e11);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM11853r0, e12);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((LayoutManager) constructor.newInstance(objArr));
            } catch (ClassCastException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM11853r0, e13);
            } catch (ClassNotFoundException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM11853r0, e14);
            } catch (IllegalAccessException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM11853r0, e15);
            } catch (InstantiationException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM11853r0, e16);
            } catch (InvocationTargetException e17) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM11853r0, e17);
            }
        }
    }

    /* renamed from: C0 */
    public void m11760C0() {
        if (this.f9119o.size() == 0) {
            return;
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        m11775H0();
        requestLayout();
    }

    /* renamed from: C1 */
    public void m11761C1() {
        int i11 = this.f9132v + 1;
        this.f9132v = i11;
        if (i11 != 1 || this.f9136x) {
            return;
        }
        this.f9134w = false;
    }

    /* renamed from: D */
    public void m11762D(int i11, int i12) {
        setMeasuredDimension(LayoutManager.chooseSize(i11, getPaddingLeft() + getPaddingRight(), ViewCompat.m7215K(this)), LayoutManager.chooseSize(i12, getPaddingTop() + getPaddingBottom(), ViewCompat.m7213J(this)));
    }

    /* renamed from: D0 */
    public boolean m11763D0() {
        AccessibilityManager accessibilityManager = this.f9069B;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: D1 */
    public boolean m11764D1(int i11, int i12) {
        return getScrollingChildHelper().m7693p(i11, i12);
    }

    /* renamed from: E */
    public final boolean m11765E(int i11, int i12) {
        m11817b0(this.f9076E0);
        int[] iArr = this.f9076E0;
        return (iArr[0] == i11 && iArr[1] == i12) ? false : true;
    }

    /* renamed from: E0 */
    public boolean m11766E0() {
        return this.f9077F > 0;
    }

    /* renamed from: E1 */
    public void m11767E1(boolean z11) {
        if (this.f9132v < 1) {
            this.f9132v = 1;
        }
        if (!z11 && !this.f9136x) {
            this.f9134w = false;
        }
        if (this.f9132v == 1) {
            if (z11 && this.f9134w && !this.f9136x && this.f9117m != null && this.f9116l != null) {
                m11777I();
            }
            if (!this.f9136x) {
                this.f9134w = false;
            }
        }
        this.f9132v--;
    }

    /* renamed from: F */
    public void m11768F(View view) {
        AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
        m11793P0(view);
        Adapter adapter = this.f9116l;
        if (adapter != null && abstractC2584zM11750o0 != null) {
            adapter.mo11669C(abstractC2584zM11750o0);
        }
        List list = this.f9071C;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((InterfaceC2572n) this.f9071C.get(size)).mo11990b(view);
            }
        }
    }

    /* renamed from: F0 */
    public final boolean m11769F0(View view, View view2, int i11) {
        int i12;
        if (view2 == null || view2 == this || view2 == view || m11810Y(view2) == null) {
            return false;
        }
        if (view == null || m11810Y(view) == null) {
            return true;
        }
        this.f9112i.set(0, 0, view.getWidth(), view.getHeight());
        this.f9113j.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f9112i);
        offsetDescendantRectToMyCoords(view2, this.f9113j);
        char c11 = 65535;
        int i13 = this.f9117m.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.f9112i;
        int i14 = rect.left;
        Rect rect2 = this.f9113j;
        int i15 = rect2.left;
        if ((i14 < i15 || rect.right <= i15) && rect.right < rect2.right) {
            i12 = 1;
        } else {
            int i16 = rect.right;
            int i17 = rect2.right;
            i12 = ((i16 > i17 || i14 >= i17) && i14 > i15) ? -1 : 0;
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        if ((i18 < i19 || rect.bottom <= i19) && rect.bottom < rect2.bottom) {
            c11 = 1;
        } else {
            int i21 = rect.bottom;
            int i22 = rect2.bottom;
            if ((i21 <= i22 && i18 < i22) || i18 <= i19) {
                c11 = 0;
            }
        }
        if (i11 == 1) {
            return c11 < 0 || (c11 == 0 && i12 * i13 < 0);
        }
        if (i11 == 2) {
            return c11 > 0 || (c11 == 0 && i12 * i13 > 0);
        }
        if (i11 == 17) {
            return i12 < 0;
        }
        if (i11 == 33) {
            return c11 < 0;
        }
        if (i11 == 66) {
            return i12 > 0;
        }
        if (i11 == 130) {
            return c11 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i11 + m11806W());
    }

    /* renamed from: F1 */
    public void m11770F1(int i11) {
        getScrollingChildHelper().m7695r(i11);
    }

    /* renamed from: G */
    public void m11771G(View view) {
        AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
        m11795Q0(view);
        Adapter adapter = this.f9116l;
        if (adapter != null && abstractC2584zM11750o0 != null) {
            adapter.mo11670D(abstractC2584zM11750o0);
        }
        List list = this.f9071C;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((InterfaceC2572n) this.f9071C.get(size)).mo11989a(view);
            }
        }
    }

    /* renamed from: G0 */
    public void m11772G0(int i11) {
        if (this.f9117m == null) {
            return;
        }
        setScrollState(2);
        this.f9117m.scrollToPosition(i11);
        awakenScrollBars();
    }

    /* renamed from: G1 */
    public void m11773G1() {
        setScrollState(0);
        m11776H1();
    }

    /* renamed from: H */
    public final void m11774H() {
        int i11 = this.f9140z;
        this.f9140z = 0;
        if (i11 == 0 || !m11763D0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        AccessibilityEventCompat.m7547b(accessibilityEventObtain, i11);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* renamed from: H0 */
    public void m11775H0() {
        int iM12290j = this.f9108e.m12290j();
        for (int i11 = 0; i11 < iM12290j; i11++) {
            ((C2571m) this.f9108e.m12289i(i11).getLayoutParams()).f9171c = true;
        }
        this.f9104b.m12040s();
    }

    /* renamed from: H1 */
    public final void m11776H1() {
        this.f9129t0.m12085f();
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.stopSmoothScroller();
        }
    }

    /* renamed from: I */
    public void m11777I() {
        if (this.f9116l == null) {
            return;
        }
        if (this.f9117m == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f9135w0.f9212j = false;
        boolean z11 = this.f9090L0 && !(this.f9092M0 == getWidth() && this.f9094N0 == getHeight());
        this.f9092M0 = 0;
        this.f9094N0 = 0;
        this.f9090L0 = false;
        if (this.f9135w0.f9207e == 1) {
            m11780J();
            this.f9117m.setExactMeasureSpecsFrom(this);
            m11782K();
        } else if (this.f9107d.m12253q() || z11 || this.f9117m.getWidth() != getWidth() || this.f9117m.getHeight() != getHeight()) {
            this.f9117m.setExactMeasureSpecsFrom(this);
            m11782K();
        } else {
            this.f9117m.setExactMeasureSpecsFrom(this);
        }
        m11784L();
    }

    /* renamed from: I0 */
    public void m11778I0() {
        int iM12290j = this.f9108e.m12290j();
        for (int i11 = 0; i11 < iM12290j; i11++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i11));
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12097L()) {
                abstractC2584zM11750o0.m12102b(6);
            }
        }
        m11775H0();
        this.f9104b.m12041t();
    }

    /* renamed from: I1 */
    public void m11779I1(int i11, int i12, Object obj) {
        int i13;
        int iM12290j = this.f9108e.m12290j();
        int i14 = i11 + i12;
        for (int i15 = 0; i15 < iM12290j; i15++) {
            View viewM12289i = this.f9108e.m12289i(i15);
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(viewM12289i);
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12097L() && (i13 = abstractC2584zM11750o0.f9230c) >= i11 && i13 < i14) {
                abstractC2584zM11750o0.m12102b(2);
                abstractC2584zM11750o0.m12101a(obj);
                ((C2571m) viewM12289i.getLayoutParams()).f9171c = true;
            }
        }
        this.f9104b.m12021M(i11, i12);
    }

    /* renamed from: J */
    public final void m11780J() {
        this.f9135w0.m12072a(1);
        m11808X(this.f9135w0);
        this.f9135w0.f9212j = false;
        m11761C1();
        this.f9109f.m12518f();
        m11797R0();
        m11813Z0();
        m11848p1();
        C2581w c2581w = this.f9135w0;
        c2581w.f9211i = c2581w.f9213k && this.f9068A0;
        this.f9068A0 = false;
        this.f9141z0 = false;
        c2581w.f9210h = c2581w.f9214l;
        c2581w.f9208f = this.f9116l.mo11122g();
        m11817b0(this.f9076E0);
        if (this.f9135w0.f9213k) {
            int iM12287g = this.f9108e.m12287g();
            for (int i11 = 0; i11 < iM12287g; i11++) {
                AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12286f(i11));
                if (!abstractC2584zM11750o0.m12097L() && (!abstractC2584zM11750o0.m12122v() || this.f9116l.m11886l())) {
                    this.f9109f.m12517e(abstractC2584zM11750o0, this.f9091M.m11918t(this.f9135w0, abstractC2584zM11750o0, ItemAnimator.m11899e(abstractC2584zM11750o0), abstractC2584zM11750o0.m12117q()));
                    if (this.f9135w0.f9211i && abstractC2584zM11750o0.m12086A() && !abstractC2584zM11750o0.m12124x() && !abstractC2584zM11750o0.m12097L() && !abstractC2584zM11750o0.m12122v()) {
                        this.f9109f.m12515c(m11837k0(abstractC2584zM11750o0), abstractC2584zM11750o0);
                    }
                }
            }
        }
        if (this.f9135w0.f9214l) {
            m11851q1();
            C2581w c2581w2 = this.f9135w0;
            boolean z11 = c2581w2.f9209g;
            c2581w2.f9209g = false;
            this.f9117m.onLayoutChildren(this.f9104b, c2581w2);
            this.f9135w0.f9209g = z11;
            for (int i12 = 0; i12 < this.f9108e.m12287g(); i12++) {
                AbstractC2584z abstractC2584zM11750o02 = m11750o0(this.f9108e.m12286f(i12));
                if (!abstractC2584zM11750o02.m12097L() && !this.f9109f.m12521i(abstractC2584zM11750o02)) {
                    int iM11899e = ItemAnimator.m11899e(abstractC2584zM11750o02);
                    boolean zM12118r = abstractC2584zM11750o02.m12118r(8192);
                    if (!zM12118r) {
                        iM11899e |= 4096;
                    }
                    ItemAnimator.C2554b c2554bM11918t = this.f9091M.m11918t(this.f9135w0, abstractC2584zM11750o02, iM11899e, abstractC2584zM11750o02.m12117q());
                    if (zM12118r) {
                        m11819c1(abstractC2584zM11750o02, c2554bM11918t);
                    } else {
                        this.f9109f.m12513a(abstractC2584zM11750o02, c2554bM11918t);
                    }
                }
            }
            m11875z();
        } else {
            m11875z();
        }
        m11799S0();
        m11767E1(false);
        this.f9135w0.f9207e = 2;
    }

    /* renamed from: J0 */
    public final void m11781J0(int i11, int i12, MotionEvent motionEvent, int i13) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f9136x) {
            return;
        }
        int[] iArr = this.f9084I0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.f9117m.canScrollVertically();
        m11764D1(zCanScrollVertically ? (zCanScrollHorizontally ? 1 : 0) | 2 : zCanScrollHorizontally ? 1 : 0, i13);
        if (m11786M(zCanScrollHorizontally ? i11 : 0, zCanScrollVertically ? i12 : 0, this.f9084I0, this.f9080G0, i13)) {
            int[] iArr2 = this.f9084I0;
            i11 -= iArr2[0];
            i12 -= iArr2[1];
        }
        m11854r1(zCanScrollHorizontally ? i11 : 0, zCanScrollVertically ? i12 : 0, motionEvent, i13);
        RunnableC2604k runnableC2604k = this.f9131u0;
        if (runnableC2604k != null && (i11 != 0 || i12 != 0)) {
            runnableC2604k.m12405f(this, i11, i12);
        }
        m11770F1(i13);
    }

    /* renamed from: K */
    public final void m11782K() {
        m11761C1();
        m11797R0();
        this.f9135w0.m12072a(6);
        this.f9107d.m12246j();
        this.f9135w0.f9208f = this.f9116l.mo11122g();
        this.f9135w0.f9206d = 0;
        if (this.f9105c != null && this.f9116l.m11882d()) {
            Parcelable parcelable = this.f9105c.f9161c;
            if (parcelable != null) {
                this.f9117m.onRestoreInstanceState(parcelable);
            }
            this.f9105c = null;
        }
        C2581w c2581w = this.f9135w0;
        c2581w.f9210h = false;
        this.f9117m.onLayoutChildren(this.f9104b, c2581w);
        C2581w c2581w2 = this.f9135w0;
        c2581w2.f9209g = false;
        c2581w2.f9213k = c2581w2.f9213k && this.f9091M != null;
        c2581w2.f9207e = 4;
        m11799S0();
        m11767E1(false);
    }

    /* renamed from: K0 */
    public void m11783K0(int i11) {
        int iM12287g = this.f9108e.m12287g();
        for (int i12 = 0; i12 < iM12287g; i12++) {
            this.f9108e.m12286f(i12).offsetLeftAndRight(i11);
        }
    }

    /* renamed from: L */
    public final void m11784L() {
        RecyclerView recyclerView;
        this.f9135w0.m12072a(4);
        m11761C1();
        m11797R0();
        C2581w c2581w = this.f9135w0;
        c2581w.f9207e = 1;
        if (c2581w.f9213k) {
            for (int iM12287g = this.f9108e.m12287g() - 1; iM12287g >= 0; iM12287g--) {
                AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12286f(iM12287g));
                if (!abstractC2584zM11750o0.m12097L()) {
                    long jM11837k0 = m11837k0(abstractC2584zM11750o0);
                    ItemAnimator.C2554b c2554bM11917s = this.f9091M.m11917s(this.f9135w0, abstractC2584zM11750o0);
                    AbstractC2584z abstractC2584zM12519g = this.f9109f.m12519g(jM11837k0);
                    if (abstractC2584zM12519g == null || abstractC2584zM12519g.m12097L()) {
                        this.f9109f.m12516d(abstractC2584zM11750o0, c2554bM11917s);
                    } else {
                        boolean zM12520h = this.f9109f.m12520h(abstractC2584zM12519g);
                        boolean zM12520h2 = this.f9109f.m12520h(abstractC2584zM11750o0);
                        if (zM12520h && abstractC2584zM12519g == abstractC2584zM11750o0) {
                            this.f9109f.m12516d(abstractC2584zM11750o0, c2554bM11917s);
                        } else {
                            ItemAnimator.C2554b c2554bM12526n = this.f9109f.m12526n(abstractC2584zM12519g);
                            this.f9109f.m12516d(abstractC2584zM11750o0, c2554bM11917s);
                            ItemAnimator.C2554b c2554bM12525m = this.f9109f.m12525m(abstractC2584zM11750o0);
                            if (c2554bM12526n == null) {
                                m11862u0(jM11837k0, abstractC2584zM11750o0, abstractC2584zM12519g);
                            } else {
                                m11855s(abstractC2584zM12519g, abstractC2584zM11750o0, c2554bM12526n, c2554bM12525m, zM12520h, zM12520h2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f9109f.m12527o(recyclerView.f9096O0);
        } else {
            recyclerView = this;
        }
        recyclerView.f9117m.removeAndRecycleScrapInt(recyclerView.f9104b);
        C2581w c2581w2 = recyclerView.f9135w0;
        c2581w2.f9205c = c2581w2.f9208f;
        recyclerView.f9073D = false;
        recyclerView.f9075E = false;
        c2581w2.f9213k = false;
        c2581w2.f9214l = false;
        recyclerView.f9117m.mRequestedSimpleAnimations = false;
        ArrayList arrayList = recyclerView.f9104b.f9180b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = recyclerView.f9117m;
        if (layoutManager.mPrefetchMaxObservedInInitialPrefetch) {
            layoutManager.mPrefetchMaxCountObserved = 0;
            layoutManager.mPrefetchMaxObservedInInitialPrefetch = false;
            recyclerView.f9104b.m12019K();
        }
        recyclerView.f9117m.onLayoutCompleted(recyclerView.f9135w0);
        m11799S0();
        m11767E1(false);
        recyclerView.f9109f.m12518f();
        int[] iArr = recyclerView.f9076E0;
        if (m11765E(iArr[0], iArr[1])) {
            m11792P(0, 0);
        }
        m11821d1();
        m11845n1();
    }

    /* renamed from: L0 */
    public void m11785L0(int i11) {
        int iM12287g = this.f9108e.m12287g();
        for (int i12 = 0; i12 < iM12287g; i12++) {
            this.f9108e.m12286f(i12).offsetTopAndBottom(i11);
        }
    }

    /* renamed from: M */
    public boolean m11786M(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return getScrollingChildHelper().m7681d(i11, i12, iArr, iArr2, i13);
    }

    /* renamed from: M0 */
    public void m11787M0(int i11, int i12) {
        int iM12290j = this.f9108e.m12290j();
        for (int i13 = 0; i13 < iM12290j; i13++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i13));
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12097L() && abstractC2584zM11750o0.f9230c >= i11) {
                abstractC2584zM11750o0.m12088C(i12, false);
                this.f9135w0.f9209g = true;
            }
        }
        this.f9104b.m12042u(i11, i12);
        requestLayout();
    }

    /* renamed from: N */
    public final void m11788N(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        getScrollingChildHelper().m7682e(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    /* renamed from: N0 */
    public void m11789N0(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int iM12290j = this.f9108e.m12290j();
        if (i11 < i12) {
            i15 = -1;
            i14 = i11;
            i13 = i12;
        } else {
            i13 = i11;
            i14 = i12;
            i15 = 1;
        }
        for (int i17 = 0; i17 < iM12290j; i17++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i17));
            if (abstractC2584zM11750o0 != null && (i16 = abstractC2584zM11750o0.f9230c) >= i14 && i16 <= i13) {
                if (i16 == i11) {
                    abstractC2584zM11750o0.m12088C(i12 - i11, false);
                } else {
                    abstractC2584zM11750o0.m12088C(i15, false);
                }
                this.f9135w0.f9209g = true;
            }
        }
        this.f9104b.m12043v(i11, i12);
        requestLayout();
    }

    /* renamed from: O */
    public void m11790O(int i11) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.onScrollStateChanged(i11);
        }
        m11805V0(i11);
        AbstractC2575q abstractC2575q = this.f9137x0;
        if (abstractC2575q != null) {
            abstractC2575q.mo11995a(this, i11);
        }
        List list = this.f9139y0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC2575q) this.f9139y0.get(size)).mo11995a(this, i11);
            }
        }
    }

    /* renamed from: O0 */
    public void m11791O0(int i11, int i12, boolean z11) {
        int i13 = i11 + i12;
        int iM12290j = this.f9108e.m12290j();
        for (int i14 = 0; i14 < iM12290j; i14++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i14));
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12097L()) {
                int i15 = abstractC2584zM11750o0.f9230c;
                if (i15 >= i13) {
                    abstractC2584zM11750o0.m12088C(-i12, z11);
                    this.f9135w0.f9209g = true;
                } else if (i15 >= i11) {
                    abstractC2584zM11750o0.m12109i(i11 - 1, -i12, z11);
                    this.f9135w0.f9209g = true;
                }
            }
        }
        this.f9104b.m12044w(i11, i12, z11);
        requestLayout();
    }

    /* renamed from: P */
    public void m11792P(int i11, int i12) {
        this.f9079G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i11, scrollY - i12);
        m11807W0(i11, i12);
        AbstractC2575q abstractC2575q = this.f9137x0;
        if (abstractC2575q != null) {
            abstractC2575q.mo11996b(this, i11, i12);
        }
        List list = this.f9139y0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC2575q) this.f9139y0.get(size)).mo11996b(this, i11, i12);
            }
        }
        this.f9079G--;
    }

    /* renamed from: P0 */
    public void m11793P0(View view) {
    }

    /* renamed from: Q */
    public void m11794Q() {
        int i11;
        for (int size = this.f9086J0.size() - 1; size >= 0; size--) {
            AbstractC2584z abstractC2584z = (AbstractC2584z) this.f9086J0.get(size);
            if (abstractC2584z.f9228a.getParent() == this && !abstractC2584z.m12097L() && (i11 = abstractC2584z.f9244q) != -1) {
                ViewCompat.m7220M0(abstractC2584z.f9228a, i11);
                abstractC2584z.f9244q = -1;
            }
        }
        this.f9086J0.clear();
    }

    /* renamed from: Q0 */
    public void m11795Q0(View view) {
    }

    /* renamed from: R */
    public final boolean m11796R(MotionEvent motionEvent) {
        InterfaceC2574p interfaceC2574p = this.f9122q;
        if (interfaceC2574p == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m11814a0(motionEvent);
        }
        interfaceC2574p.mo11992a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f9122q = null;
        }
        return true;
    }

    /* renamed from: R0 */
    public void m11797R0() {
        this.f9077F++;
    }

    /* renamed from: S */
    public void m11798S() {
        if (this.f9089L != null) {
            return;
        }
        EdgeEffect edgeEffectM11898a = this.f9081H.m11898a(this, 3);
        this.f9089L = edgeEffectM11898a;
        if (this.f9110g) {
            edgeEffectM11898a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM11898a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: S0 */
    public void m11799S0() {
        m11801T0(true);
    }

    /* renamed from: T */
    public void m11800T() {
        if (this.f9083I != null) {
            return;
        }
        EdgeEffect edgeEffectM11898a = this.f9081H.m11898a(this, 0);
        this.f9083I = edgeEffectM11898a;
        if (this.f9110g) {
            edgeEffectM11898a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM11898a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: T0 */
    public void m11801T0(boolean z11) {
        int i11 = this.f9077F - 1;
        this.f9077F = i11;
        if (i11 < 1) {
            this.f9077F = 0;
            if (z11) {
                m11774H();
                m11794Q();
            }
        }
    }

    /* renamed from: U */
    public void m11802U() {
        if (this.f9087K != null) {
            return;
        }
        EdgeEffect edgeEffectM11898a = this.f9081H.m11898a(this, 2);
        this.f9087K = edgeEffectM11898a;
        if (this.f9110g) {
            edgeEffectM11898a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM11898a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: U0 */
    public final void m11803U0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f9095O) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f9095O = motionEvent.getPointerId(i11);
            int x11 = (int) (motionEvent.getX(i11) + 0.5f);
            this.f9100S = x11;
            this.f9098Q = x11;
            int y11 = (int) (motionEvent.getY(i11) + 0.5f);
            this.f9101V = y11;
            this.f9099R = y11;
        }
    }

    /* renamed from: V */
    public void m11804V() {
        if (this.f9085J != null) {
            return;
        }
        EdgeEffect edgeEffectM11898a = this.f9081H.m11898a(this, 1);
        this.f9085J = edgeEffectM11898a;
        if (this.f9110g) {
            edgeEffectM11898a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM11898a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: V0 */
    public void m11805V0(int i11) {
    }

    /* renamed from: W */
    public String m11806W() {
        return " " + super.toString() + ", adapter:" + this.f9116l + ", layout:" + this.f9117m + ", context:" + getContext();
    }

    /* renamed from: W0 */
    public void m11807W0(int i11, int i12) {
    }

    /* renamed from: X */
    public final void m11808X(C2581w c2581w) {
        if (getScrollState() != 2) {
            c2581w.f9218p = 0;
            c2581w.f9219q = 0;
        } else {
            OverScroller overScroller = this.f9129t0.f9222c;
            c2581w.f9218p = overScroller.getFinalX() - overScroller.getCurrX();
            c2581w.f9219q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* renamed from: X0 */
    public void m11809X0() {
        if (this.f9072C0 || !this.f9124r) {
            return;
        }
        ViewCompat.m7286q0(this, this.f9088K0);
        this.f9072C0 = true;
    }

    /* renamed from: Y */
    public View m11810Y(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* renamed from: Y0 */
    public final boolean m11811Y0() {
        return this.f9091M != null && this.f9117m.supportsPredictiveItemAnimations();
    }

    /* renamed from: Z */
    public AbstractC2584z m11812Z(View view) {
        View viewM11810Y = m11810Y(view);
        if (viewM11810Y == null) {
            return null;
        }
        return m11844n0(viewM11810Y);
    }

    /* renamed from: Z0 */
    public final void m11813Z0() {
        boolean z11;
        if (this.f9073D) {
            this.f9107d.m12261y();
            if (this.f9075E) {
                this.f9117m.onItemsChanged(this);
            }
        }
        if (m11811Y0()) {
            this.f9107d.m12259w();
        } else {
            this.f9107d.m12246j();
        }
        boolean z12 = this.f9141z0 || this.f9068A0;
        this.f9135w0.f9213k = this.f9130u && this.f9091M != null && ((z11 = this.f9073D) || z12 || this.f9117m.mRequestedSimpleAnimations) && (!z11 || this.f9116l.m11886l());
        C2581w c2581w = this.f9135w0;
        c2581w.f9214l = c2581w.f9213k && z12 && !this.f9073D && m11811Y0();
    }

    /* renamed from: a0 */
    public final boolean m11814a0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f9120p.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2574p interfaceC2574p = (InterfaceC2574p) this.f9120p.get(i11);
            if (interfaceC2574p.mo11993b(this, motionEvent) && action != 3) {
                this.f9122q = interfaceC2574p;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a1 */
    public void m11815a1(boolean z11) {
        this.f9075E = z11 | this.f9075E;
        this.f9073D = true;
        m11778I0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i11, int i12) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null || !layoutManager.onAddFocusables(this, arrayList, i11, i12)) {
            super.addFocusables(arrayList, i11, i12);
        }
    }

    /* renamed from: b */
    public void m11816b(int i11, int i12) {
        if (i11 < 0) {
            m11800T();
            if (this.f9083I.isFinished()) {
                this.f9083I.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            m11802U();
            if (this.f9087K.isFinished()) {
                this.f9087K.onAbsorb(i11);
            }
        }
        if (i12 < 0) {
            m11804V();
            if (this.f9085J.isFinished()) {
                this.f9085J.onAbsorb(-i12);
            }
        } else if (i12 > 0) {
            m11798S();
            if (this.f9089L.isFinished()) {
                this.f9089L.onAbsorb(i12);
            }
        }
        if (i11 == 0 && i12 == 0) {
            return;
        }
        ViewCompat.m7284p0(this);
    }

    /* renamed from: b0 */
    public final void m11817b0(int[] iArr) {
        int iM12287g = this.f9108e.m12287g();
        if (iM12287g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < iM12287g; i13++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12286f(i13));
            if (!abstractC2584zM11750o0.m12097L()) {
                int iM12114n = abstractC2584zM11750o0.m12114n();
                if (iM12114n < i11) {
                    i11 = iM12114n;
                }
                if (iM12114n > i12) {
                    i12 = iM12114n;
                }
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* renamed from: b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11818b1(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.m11800T()
            android.widget.EdgeEffect r3 = r6.f9083I
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.AbstractC1727d.m7883c(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.m11802U()
            android.widget.EdgeEffect r3 = r6.f9087K
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.AbstractC1727d.m7883c(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.m11804V()
            android.widget.EdgeEffect r9 = r6.f9085J
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.AbstractC1727d.m7883c(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.m11798S()
            android.widget.EdgeEffect r9 = r6.f9089L
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.AbstractC1727d.m7883c(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7e
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            androidx.core.view.ViewCompat.m7284p0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m11818b1(float, float, float, float):void");
    }

    /* renamed from: c1 */
    public void m11819c1(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b) {
        abstractC2584z.m12093H(0, 8192);
        if (this.f9135w0.f9211i && abstractC2584z.m12086A() && !abstractC2584z.m12124x() && !abstractC2584z.m12097L()) {
            this.f9109f.m12515c(m11837k0(abstractC2584z), abstractC2584z);
        }
        this.f9109f.m12517e(abstractC2584z, c2554b);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C2571m) && this.f9117m.checkLayoutParams((C2571m) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.f9117m.computeHorizontalScrollExtent(this.f9135w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.f9117m.computeHorizontalScrollOffset(this.f9135w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.f9117m.computeHorizontalScrollRange(this.f9135w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.f9117m.computeVerticalScrollExtent(this.f9135w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.f9117m.computeVerticalScrollOffset(this.f9135w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.f9117m.computeVerticalScrollRange(this.f9135w0);
        }
        return 0;
    }

    /* renamed from: d0 */
    public final View m11820d0() {
        AbstractC2584z abstractC2584zM11822e0;
        C2581w c2581w = this.f9135w0;
        int i11 = c2581w.f9215m;
        if (i11 == -1) {
            i11 = 0;
        }
        int iM12074c = c2581w.m12074c();
        for (int i12 = i11; i12 < iM12074c; i12++) {
            AbstractC2584z abstractC2584zM11822e02 = m11822e0(i12);
            if (abstractC2584zM11822e02 == null) {
                break;
            }
            if (abstractC2584zM11822e02.f9228a.hasFocusable()) {
                return abstractC2584zM11822e02.f9228a;
            }
        }
        int iMin = Math.min(iM12074c, i11);
        do {
            iMin--;
            if (iMin < 0 || (abstractC2584zM11822e0 = m11822e0(iMin)) == null) {
                return null;
            }
        } while (!abstractC2584zM11822e0.f9228a.hasFocusable());
        return abstractC2584zM11822e0.f9228a;
    }

    /* renamed from: d1 */
    public final void m11821d1() {
        View viewFindViewById;
        if (!this.f9127s0 || this.f9116l == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f9064V0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f9108e.m12294n(focusedChild)) {
                    return;
                }
            } else if (this.f9108e.m12287g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewM11820d0 = null;
        AbstractC2584z abstractC2584zM11824f0 = (this.f9135w0.f9216n == -1 || !this.f9116l.m11886l()) ? null : m11824f0(this.f9135w0.f9216n);
        if (abstractC2584zM11824f0 != null && !this.f9108e.m12294n(abstractC2584zM11824f0.f9228a) && abstractC2584zM11824f0.f9228a.hasFocusable()) {
            viewM11820d0 = abstractC2584zM11824f0.f9228a;
        } else if (this.f9108e.m12287g() > 0) {
            viewM11820d0 = m11820d0();
        }
        if (viewM11820d0 != null) {
            int i11 = this.f9135w0.f9217o;
            if (i11 != -1 && (viewFindViewById = viewM11820d0.findViewById(i11)) != null && viewFindViewById.isFocusable()) {
                viewM11820d0 = viewFindViewById;
            }
            viewM11820d0.requestFocus();
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return getScrollingChildHelper().m7678a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return getScrollingChildHelper().m7679b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m7680c(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return getScrollingChildHelper().m7683f(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z11;
        super.draw(canvas);
        int size = this.f9119o.size();
        boolean z12 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC2570l) this.f9119o.get(i11)).mo11983i(canvas, this, this.f9135w0);
        }
        EdgeEffect edgeEffect = this.f9083I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z11 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f9110g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f9083I;
            z11 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f9085J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f9110g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f9085J;
            z11 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f9087K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f9110g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f9087K;
            z11 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f9089L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f9110g) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f9089L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z12 = true;
            }
            z11 |= z12;
            canvas.restoreToCount(iSave4);
        }
        if ((z11 || this.f9091M == null || this.f9119o.size() <= 0 || !this.f9091M.mo11914p()) ? z11 : true) {
            ViewCompat.m7284p0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        return super.drawChild(canvas, view, j11);
    }

    /* renamed from: e0 */
    public AbstractC2584z m11822e0(int i11) {
        AbstractC2584z abstractC2584z = null;
        if (this.f9073D) {
            return null;
        }
        int iM12290j = this.f9108e.m12290j();
        for (int i12 = 0; i12 < iM12290j; i12++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i12));
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12124x() && m11835j0(abstractC2584zM11750o0) == i11) {
                if (!this.f9108e.m12294n(abstractC2584zM11750o0.f9228a)) {
                    return abstractC2584zM11750o0;
                }
                abstractC2584z = abstractC2584zM11750o0;
            }
        }
        return abstractC2584z;
    }

    /* renamed from: e1 */
    public final void m11823e1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f9083I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f9083I.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f9085J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f9085J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f9087K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f9087K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f9089L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f9089L.isFinished();
        }
        if (zIsFinished) {
            ViewCompat.m7284p0(this);
        }
    }

    /* renamed from: f0 */
    public AbstractC2584z m11824f0(long j11) {
        Adapter adapter = this.f9116l;
        AbstractC2584z abstractC2584z = null;
        if (adapter != null && adapter.m11886l()) {
            int iM12290j = this.f9108e.m12290j();
            for (int i11 = 0; i11 < iM12290j; i11++) {
                AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i11));
                if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12124x() && abstractC2584zM11750o0.m12112l() == j11) {
                    if (!this.f9108e.m12294n(abstractC2584zM11750o0.f9228a)) {
                        return abstractC2584zM11750o0;
                    }
                    abstractC2584z = abstractC2584zM11750o0;
                }
            }
        }
        return abstractC2584z;
    }

    /* renamed from: f1 */
    public void m11825f1() {
        ItemAnimator itemAnimator = this.f9091M;
        if (itemAnimator != null) {
            itemAnimator.mo11909k();
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.removeAndRecycleAllViews(this.f9104b);
            this.f9117m.removeAndRecycleScrapInt(this.f9104b);
        }
        this.f9104b.m12024c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i11) {
        View viewOnFocusSearchFailed;
        boolean z11;
        View viewOnInterceptFocusSearch = this.f9117m.onInterceptFocusSearch(view, i11);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z12 = (this.f9116l == null || this.f9117m == null || m11766E0() || this.f9136x) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z12 && (i11 == 2 || i11 == 1)) {
            if (this.f9117m.canScrollVertically()) {
                int i12 = i11 == 2 ? 130 : 33;
                z11 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f9063U0) {
                    i11 = i12;
                }
            } else {
                z11 = false;
            }
            if (!z11 && this.f9117m.canScrollHorizontally()) {
                int i13 = (this.f9117m.getLayoutDirection() == 1) ^ (i11 == 2) ? 66 : 17;
                boolean z13 = focusFinder.findNextFocus(this, view, i13) == null;
                if (f9063U0) {
                    i11 = i13;
                }
                z11 = z13;
            }
            if (z11) {
                m11756B();
                if (m11810Y(view) == null) {
                    return null;
                }
                m11761C1();
                this.f9117m.onFocusSearchFailed(view, i11, this.f9104b, this.f9135w0);
                m11767E1(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i11);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i11);
            if (viewFindNextFocus == null && z12) {
                m11756B();
                if (m11810Y(view) == null) {
                    return null;
                }
                m11761C1();
                viewOnFocusSearchFailed = this.f9117m.onFocusSearchFailed(view, i11, this.f9104b, this.f9135w0);
                m11767E1(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return m11769F0(view, viewOnFocusSearchFailed, i11) ? viewOnFocusSearchFailed : super.focusSearch(view, i11);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i11);
        }
        m11843m1(viewOnFocusSearchFailed, null);
        return view;
    }

    /* renamed from: g */
    public final void m11826g(AbstractC2584z abstractC2584z) {
        View view = abstractC2584z.f9228a;
        boolean z11 = view.getParent() == this;
        this.f9104b.m12018J(m11844n0(view));
        if (abstractC2584z.m12126z()) {
            this.f9108e.m12283c(view, -1, view.getLayoutParams(), true);
        } else if (z11) {
            this.f9108e.m12291k(view);
        } else {
            this.f9108e.m12282b(view, true);
        }
    }

    /* renamed from: g0 */
    public AbstractC2584z m11827g0(int i11) {
        return m11830h0(i11, false);
    }

    /* renamed from: g1 */
    public boolean m11828g1(View view) {
        m11761C1();
        boolean zM12298r = this.f9108e.m12298r(view);
        if (zM12298r) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
            this.f9104b.m12018J(abstractC2584zM11750o0);
            this.f9104b.m12011C(abstractC2584zM11750o0);
        }
        m11767E1(!zM12298r);
        return zM12298r;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            return layoutManager.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m11806W());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m11806W());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public Adapter getAdapter() {
        return this.f9116l;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f9117m;
        return layoutManager != null ? layoutManager.getBaseline() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        return super.getChildDrawingOrder(i11, i12);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f9110g;
    }

    @Nullable
    public C2614u getCompatAccessibilityDelegate() {
        return this.f9074D0;
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.f9081H;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.f9091M;
    }

    public int getItemDecorationCount() {
        return this.f9119o.size();
    }

    @Nullable
    public LayoutManager getLayoutManager() {
        return this.f9117m;
    }

    public int getMaxFlingVelocity() {
        return this.f9121p0;
    }

    public int getMinFlingVelocity() {
        return this.f9115k0;
    }

    public long getNanoTime() {
        if (f9062T0) {
            return System.nanoTime();
        }
        return 0L;
    }

    @Nullable
    public AbstractC2573o getOnFlingListener() {
        return this.f9106c0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f9127s0;
    }

    @NonNull
    public C2576r getRecycledViewPool() {
        return this.f9104b.m12030i();
    }

    public int getScrollState() {
        return this.f9093N;
    }

    /* renamed from: h */
    public void m11829h(AbstractC2570l abstractC2570l) {
        m11832i(abstractC2570l, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.RecyclerView.AbstractC2584z m11830h0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.f r0 = r5.f9108e
            int r0 = r0.m12290j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.f r3 = r5.f9108e
            android.view.View r3 = r3.m12289i(r2)
            androidx.recyclerview.widget.RecyclerView$z r3 = m11750o0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.m12124x()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f9230c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.m12114n()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.f r1 = r5.f9108e
            android.view.View r4 = r3.f9228a
            boolean r1 = r1.m12294n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m11830h0(int, boolean):androidx.recyclerview.widget.RecyclerView$z");
    }

    /* renamed from: h1 */
    public void m11831h1(AbstractC2570l abstractC2570l) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.f9119o.remove(abstractC2570l);
        if (this.f9119o.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m11775H0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m7687j();
    }

    /* renamed from: i */
    public void m11832i(AbstractC2570l abstractC2570l, int i11) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f9119o.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i11 < 0) {
            this.f9119o.add(abstractC2570l);
        } else {
            this.f9119o.add(i11, abstractC2570l);
        }
        m11775H0();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: i0 */
    public boolean m11833i0(int i11, int i12) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f9136x) {
            return false;
        }
        int iCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.f9117m.canScrollVertically();
        if (iCanScrollHorizontally == 0 || Math.abs(i11) < this.f9115k0) {
            i11 = 0;
        }
        if (!zCanScrollVertically || Math.abs(i12) < this.f9115k0) {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return false;
        }
        float f11 = i11;
        float f12 = i12;
        if (!dispatchNestedPreFling(f11, f12)) {
            boolean z11 = iCanScrollHorizontally != 0 || zCanScrollVertically;
            dispatchNestedFling(f11, f12, z11);
            AbstractC2573o abstractC2573o = this.f9106c0;
            if (abstractC2573o != null && abstractC2573o.mo11991a(i11, i12)) {
                return true;
            }
            if (z11) {
                if (zCanScrollVertically) {
                    iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                }
                m11764D1(iCanScrollHorizontally, 1);
                int i13 = this.f9121p0;
                int iMax = Math.max(-i13, Math.min(i11, i13));
                int i14 = this.f9121p0;
                this.f9129t0.m12081b(iMax, Math.max(-i14, Math.min(i12, i14)));
                return true;
            }
        }
        return false;
    }

    /* renamed from: i1 */
    public void m11834i1(int i11) {
        int itemDecorationCount = getItemDecorationCount();
        if (i11 >= 0 && i11 < itemDecorationCount) {
            m11831h1(m11859t0(i11));
            return;
        }
        throw new IndexOutOfBoundsException(i11 + " is an invalid index for size " + itemDecorationCount);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f9124r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f9136x;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m7689l();
    }

    /* renamed from: j0 */
    public int m11835j0(AbstractC2584z abstractC2584z) {
        if (abstractC2584z.m12118r(524) || !abstractC2584z.m12121u()) {
            return -1;
        }
        return this.f9107d.m12241e(abstractC2584z.f9230c);
    }

    /* renamed from: j1 */
    public void m11836j1(InterfaceC2574p interfaceC2574p) {
        this.f9120p.remove(interfaceC2574p);
        if (this.f9122q == interfaceC2574p) {
            this.f9122q = null;
        }
    }

    /* renamed from: k0 */
    public long m11837k0(AbstractC2584z abstractC2584z) {
        return this.f9116l.m11886l() ? abstractC2584z.m12112l() : abstractC2584z.f9230c;
    }

    /* renamed from: k1 */
    public void m11838k1(AbstractC2575q abstractC2575q) {
        List list = this.f9139y0;
        if (list != null) {
            list.remove(abstractC2575q);
        }
    }

    /* renamed from: l */
    public void m11839l(InterfaceC2572n interfaceC2572n) {
        if (this.f9071C == null) {
            this.f9071C = new ArrayList();
        }
        this.f9071C.add(interfaceC2572n);
    }

    /* renamed from: l0 */
    public int m11840l0(View view) {
        AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
        if (abstractC2584zM11750o0 != null) {
            return abstractC2584zM11750o0.m12110j();
        }
        return -1;
    }

    /* renamed from: l1 */
    public void m11841l1() {
        AbstractC2584z abstractC2584z;
        int iM12287g = this.f9108e.m12287g();
        for (int i11 = 0; i11 < iM12287g; i11++) {
            View viewM12286f = this.f9108e.m12286f(i11);
            AbstractC2584z abstractC2584zM11844n0 = m11844n0(viewM12286f);
            if (abstractC2584zM11844n0 != null && (abstractC2584z = abstractC2584zM11844n0.f9236i) != null) {
                View view = abstractC2584z.f9228a;
                int left = viewM12286f.getLeft();
                int top = viewM12286f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* renamed from: m0 */
    public int m11842m0(View view) {
        AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
        if (abstractC2584zM11750o0 != null) {
            return abstractC2584zM11750o0.m12114n();
        }
        return -1;
    }

    /* renamed from: m1 */
    public final void m11843m1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f9112i.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C2571m) {
            C2571m c2571m = (C2571m) layoutParams;
            if (!c2571m.f9171c) {
                Rect rect = c2571m.f9170b;
                Rect rect2 = this.f9112i;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f9112i);
            offsetRectIntoDescendantCoords(view, this.f9112i);
        }
        this.f9117m.requestChildRectangleOnScreen(this, view, this.f9112i, !this.f9130u, view2 == null);
    }

    /* renamed from: n0 */
    public AbstractC2584z m11844n0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m11750o0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: n1 */
    public final void m11845n1() {
        C2581w c2581w = this.f9135w0;
        c2581w.f9216n = -1L;
        c2581w.f9215m = -1;
        c2581w.f9217o = -1;
    }

    /* renamed from: o1 */
    public final void m11846o1() {
        VelocityTracker velocityTracker = this.f9097P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m11770F1(0);
        m11823e1();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f9077F = r0
            r1 = 1
            r5.f9124r = r1
            boolean r2 = r5.f9130u
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.f9130u = r1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r5.f9117m
            if (r1 == 0) goto L1e
            r1.dispatchAttachedToWindow(r5)
        L1e:
            r5.f9072C0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f9062T0
            if (r0 == 0) goto L61
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.RunnableC2604k.f9490e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.k r1 = (androidx.recyclerview.widget.RunnableC2604k) r1
            r5.f9131u0 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.k r1 = new androidx.recyclerview.widget.k
            r1.<init>()
            r5.f9131u0 = r1
            android.view.Display r1 = androidx.core.view.ViewCompat.m7195A(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.k r2 = r5.f9131u0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f9494c = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.k r0 = r5.f9131u0
            r0.m12401a(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC2604k runnableC2604k;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.f9091M;
        if (itemAnimator != null) {
            itemAnimator.mo11909k();
        }
        m11773G1();
        this.f9124r = false;
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.dispatchDetachedFromWindow(this, this.f9104b);
        }
        this.f9086J0.clear();
        removeCallbacks(this.f9088K0);
        this.f9109f.m12522j();
        if (!f9062T0 || (runnableC2604k = this.f9131u0) == null) {
            return;
        }
        runnableC2604k.m12409j(this);
        this.f9131u0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f9119o.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC2570l) this.f9119o.get(i11)).mo11981g(canvas, this, this.f9135w0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f9117m
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f9136x
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L7a
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f9117m
            boolean r0 = r0.canScrollVertically()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f9117m
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = 0
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f9117m
            boolean r3 = r3.canScrollVertically()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f9117m
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = 0
            goto L64
        L62:
            r0 = 0
            goto L3c
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L7a
        L6c:
            float r2 = r5.f9123q0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f9125r0
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.m11781J0(r2, r0, r6, r3)
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        if (this.f9136x) {
            return false;
        }
        this.f9122q = null;
        if (m11814a0(motionEvent)) {
            m11870x();
            return true;
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            return false;
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.f9117m.canScrollVertically();
        if (this.f9097P == null) {
            this.f9097P = VelocityTracker.obtain();
        }
        this.f9097P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f9138y) {
                this.f9138y = false;
            }
            this.f9095O = motionEvent.getPointerId(0);
            int x11 = (int) (motionEvent.getX() + 0.5f);
            this.f9100S = x11;
            this.f9098Q = x11;
            int y11 = (int) (motionEvent.getY() + 0.5f);
            this.f9101V = y11;
            this.f9099R = y11;
            if (this.f9093N == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m11770F1(1);
            }
            int[] iArr = this.f9082H0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i11 = zCanScrollHorizontally;
            if (zCanScrollVertically) {
                i11 = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            m11764D1(i11, 0);
        } else if (actionMasked == 1) {
            this.f9097P.clear();
            m11770F1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f9095O);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f9095O + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x12 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y12 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f9093N != 1) {
                int i12 = x12 - this.f9098Q;
                int i13 = y12 - this.f9099R;
                if (zCanScrollHorizontally == 0 || Math.abs(i12) <= this.f9102W) {
                    z11 = false;
                } else {
                    this.f9100S = x12;
                    z11 = true;
                }
                if (zCanScrollVertically && Math.abs(i13) > this.f9102W) {
                    this.f9101V = y12;
                    z11 = true;
                }
                if (z11) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m11870x();
        } else if (actionMasked == 5) {
            this.f9095O = motionEvent.getPointerId(actionIndex);
            int x13 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f9100S = x13;
            this.f9098Q = x13;
            int y13 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f9101V = y13;
            this.f9099R = y13;
        } else if (actionMasked == 6) {
            m11803U0(motionEvent);
        }
        return this.f9093N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        AbstractC1597o.m7098a("RV OnLayout");
        m11777I();
        AbstractC1597o.m7099b();
        this.f9130u = true;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            m11762D(i11, i12);
            return;
        }
        boolean z11 = false;
        if (layoutManager.getIsAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.f9117m.onMeasure(this.f9104b, this.f9135w0, i11, i12);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z11 = true;
            }
            this.f9090L0 = z11;
            if (z11 || this.f9116l == null) {
                return;
            }
            if (this.f9135w0.f9207e == 1) {
                m11780J();
            }
            this.f9117m.setMeasureSpecs(i11, i12);
            this.f9135w0.f9212j = true;
            m11782K();
            this.f9117m.setMeasuredDimensionFromChildren(i11, i12);
            if (this.f9117m.shouldMeasureTwice()) {
                this.f9117m.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK));
                this.f9135w0.f9212j = true;
                m11782K();
                this.f9117m.setMeasuredDimensionFromChildren(i11, i12);
            }
            this.f9092M0 = getMeasuredWidth();
            this.f9094N0 = getMeasuredHeight();
            return;
        }
        if (this.f9126s) {
            this.f9117m.onMeasure(this.f9104b, this.f9135w0, i11, i12);
            return;
        }
        if (this.f9067A) {
            m11761C1();
            m11797R0();
            m11813Z0();
            m11799S0();
            C2581w c2581w = this.f9135w0;
            if (c2581w.f9214l) {
                c2581w.f9210h = true;
            } else {
                this.f9107d.m12246j();
                this.f9135w0.f9210h = false;
            }
            this.f9067A = false;
            m11767E1(false);
        } else if (this.f9135w0.f9214l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.f9116l;
        if (adapter != null) {
            this.f9135w0.f9208f = adapter.mo11122g();
        } else {
            this.f9135w0.f9208f = 0;
        }
        m11761C1();
        this.f9117m.onMeasure(this.f9104b, this.f9135w0, i11, i12);
        m11767E1(false);
        this.f9135w0.f9210h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (m11766E0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i11, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f9105c = savedState;
        super.onRestoreInstanceState(savedState.m7910a());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f9105c;
        if (savedState2 != null) {
            savedState.m11936b(savedState2);
            return savedState;
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            savedState.f9161c = layoutManager.onSaveInstanceState();
            return savedState;
        }
        savedState.f9161c = null;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        m11757B0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v26 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public void m11847p(InterfaceC2574p interfaceC2574p) {
        this.f9120p.add(interfaceC2574p);
    }

    /* renamed from: p1 */
    public final void m11848p1() {
        View focusedChild = (this.f9127s0 && hasFocus() && this.f9116l != null) ? getFocusedChild() : null;
        AbstractC2584z abstractC2584zM11812Z = focusedChild != null ? m11812Z(focusedChild) : null;
        if (abstractC2584zM11812Z == null) {
            m11845n1();
            return;
        }
        this.f9135w0.f9216n = this.f9116l.m11886l() ? abstractC2584zM11812Z.m12112l() : -1L;
        this.f9135w0.f9215m = this.f9073D ? -1 : abstractC2584zM11812Z.m12124x() ? abstractC2584zM11812Z.f9231d : abstractC2584zM11812Z.m12110j();
        this.f9135w0.f9217o = m11850q0(abstractC2584zM11812Z.f9228a);
    }

    /* renamed from: q */
    public void m11849q(AbstractC2575q abstractC2575q) {
        if (this.f9139y0 == null) {
            this.f9139y0 = new ArrayList();
        }
        this.f9139y0.add(abstractC2575q);
    }

    /* renamed from: q0 */
    public final int m11850q0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    /* renamed from: q1 */
    public void m11851q1() {
        int iM12290j = this.f9108e.m12290j();
        for (int i11 = 0; i11 < iM12290j; i11++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i11));
            if (!abstractC2584zM11750o0.m12097L()) {
                abstractC2584zM11750o0.m12092G();
            }
        }
    }

    /* renamed from: r */
    public void m11852r(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2) {
        abstractC2584z.m12094I(false);
        if (this.f9091M.mo11900a(abstractC2584z, c2554b, c2554b2)) {
            m11809X0();
        }
    }

    /* renamed from: r0 */
    public final String m11853r0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* renamed from: r1 */
    public boolean m11854r1(int i11, int i12, MotionEvent motionEvent, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        m11756B();
        if (this.f9116l != null) {
            int[] iArr = this.f9084I0;
            iArr[0] = 0;
            iArr[1] = 0;
            m11857s1(i11, i12, iArr);
            int[] iArr2 = this.f9084I0;
            int i18 = iArr2[0];
            int i19 = iArr2[1];
            i16 = i11 - i18;
            i17 = i12 - i19;
            i15 = i19;
            i14 = i18;
        } else {
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
        }
        if (!this.f9119o.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f9084I0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m11788N(i14, i15, i16, i17, this.f9080G0, i13, iArr3);
        int[] iArr4 = this.f9084I0;
        int i21 = iArr4[0];
        int i22 = i16 - i21;
        int i23 = iArr4[1];
        int i24 = i17 - i23;
        boolean z11 = (i21 == 0 && i23 == 0) ? false : true;
        int i25 = this.f9100S;
        int[] iArr5 = this.f9080G0;
        int i26 = iArr5[0];
        this.f9100S = i25 - i26;
        int i27 = this.f9101V;
        int i28 = iArr5[1];
        this.f9101V = i27 - i28;
        int[] iArr6 = this.f9082H0;
        iArr6[0] = iArr6[0] + i26;
        iArr6[1] = iArr6[1] + i28;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !AbstractC1694o.m7675g(motionEvent, 8194)) {
                m11818b1(motionEvent.getX(), i22, motionEvent.getY(), i24);
            }
            m11753A(i11, i12);
        }
        if (i14 != 0 || i15 != 0) {
            m11792P(i14, i15);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z11 && i14 == 0 && i15 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z11) {
        AbstractC2584z abstractC2584zM11750o0 = m11750o0(view);
        if (abstractC2584zM11750o0 != null) {
            if (abstractC2584zM11750o0.m12126z()) {
                abstractC2584zM11750o0.m12106f();
            } else if (!abstractC2584zM11750o0.m12097L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC2584zM11750o0 + m11806W());
            }
        }
        view.clearAnimation();
        m11771G(view);
        super.removeDetachedView(view, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f9117m.onRequestChildFocus(this, this.f9135w0, view, view2) && view2 != null) {
            m11843m1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z11) {
        return this.f9117m.requestChildRectangleOnScreen(this, view, rect, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        int size = this.f9120p.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((InterfaceC2574p) this.f9120p.get(i11)).mo11994c(z11);
        }
        super.requestDisallowInterceptTouchEvent(z11);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f9132v != 0 || this.f9136x) {
            this.f9134w = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    public final void m11855s(AbstractC2584z abstractC2584z, AbstractC2584z abstractC2584z2, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2, boolean z11, boolean z12) {
        abstractC2584z.m12094I(false);
        if (z11) {
            m11826g(abstractC2584z);
        }
        if (abstractC2584z != abstractC2584z2) {
            if (z12) {
                m11826g(abstractC2584z2);
            }
            abstractC2584z.f9235h = abstractC2584z2;
            m11826g(abstractC2584z);
            this.f9104b.m12018J(abstractC2584z);
            abstractC2584z2.m12094I(false);
            abstractC2584z2.f9236i = abstractC2584z;
        }
        if (this.f9091M.mo11901b(abstractC2584z, abstractC2584z2, c2554b, c2554b2)) {
            m11809X0();
        }
    }

    /* renamed from: s0 */
    public Rect m11856s0(View view) {
        C2571m c2571m = (C2571m) view.getLayoutParams();
        if (!c2571m.f9171c) {
            return c2571m.f9170b;
        }
        if (this.f9135w0.m12077f() && (c2571m.m11986c() || c2571m.m11988e())) {
            return c2571m.f9170b;
        }
        Rect rect = c2571m.f9170b;
        rect.set(0, 0, 0, 0);
        int size = this.f9119o.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f9112i.set(0, 0, 0, 0);
            ((AbstractC2570l) this.f9119o.get(i11)).mo11979e(this.f9112i, view, this, this.f9135w0);
            int i12 = rect.left;
            Rect rect2 = this.f9112i;
            rect.left = i12 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c2571m.f9171c = false;
        return rect;
    }

    /* renamed from: s1 */
    public void m11857s1(int i11, int i12, int[] iArr) {
        m11761C1();
        m11797R0();
        AbstractC1597o.m7098a("RV Scroll");
        m11808X(this.f9135w0);
        int iScrollHorizontallyBy = i11 != 0 ? this.f9117m.scrollHorizontallyBy(i11, this.f9104b, this.f9135w0) : 0;
        int iScrollVerticallyBy = i12 != 0 ? this.f9117m.scrollVerticallyBy(i12, this.f9104b, this.f9135w0) : 0;
        AbstractC1597o.m7099b();
        m11841l1();
        m11799S0();
        m11767E1(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i11, int i12) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f9136x) {
            return;
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.f9117m.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i11 = 0;
            }
            if (!zCanScrollVertically) {
                i12 = 0;
            }
            m11854r1(i11, i12, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m11869w1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(@Nullable C2614u c2614u) {
        this.f9074D0 = c2614u;
        ViewCompat.m7196A0(this, c2614u);
    }

    public void setAdapter(@Nullable Adapter adapter) {
        setLayoutFrozen(false);
        m11863u1(adapter, false, true);
        m11815a1(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable InterfaceC2568j interfaceC2568j) {
        if (interfaceC2568j == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z11) {
        if (z11 != this.f9110g) {
            m11757B0();
        }
        this.f9110g = z11;
        super.setClipToPadding(z11);
        if (this.f9130u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        AbstractC1614i.m7168g(edgeEffectFactory);
        this.f9081H = edgeEffectFactory;
        m11757B0();
    }

    public void setHasFixedSize(boolean z11) {
        this.f9126s = z11;
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.f9091M;
        if (itemAnimator2 != null) {
            itemAnimator2.mo11909k();
            this.f9091M.m11920v(null);
        }
        this.f9091M = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.m11920v(this.f9070B0);
        }
    }

    public void setItemViewCacheSize(int i11) {
        this.f9104b.m12015G(i11);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z11) {
        suppressLayout(z11);
    }

    public void setLayoutManager(@Nullable LayoutManager layoutManager) {
        if (layoutManager == this.f9117m) {
            return;
        }
        m11773G1();
        if (this.f9117m != null) {
            ItemAnimator itemAnimator = this.f9091M;
            if (itemAnimator != null) {
                itemAnimator.mo11909k();
            }
            this.f9117m.removeAndRecycleAllViews(this.f9104b);
            this.f9117m.removeAndRecycleScrapInt(this.f9104b);
            this.f9104b.m12024c();
            if (this.f9124r) {
                this.f9117m.dispatchDetachedFromWindow(this, this.f9104b);
            }
            this.f9117m.setRecyclerView(null);
            this.f9117m = null;
        } else {
            this.f9104b.m12024c();
        }
        this.f9108e.m12295o();
        this.f9117m = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.mRecyclerView.m11806W());
            }
            layoutManager.setRecyclerView(this);
            if (this.f9124r) {
                this.f9117m.dispatchAttachedToWindow(this);
            }
        }
        this.f9104b.m12019K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        getScrollingChildHelper().m7690m(z11);
    }

    public void setOnFlingListener(@Nullable AbstractC2573o abstractC2573o) {
        this.f9106c0 = abstractC2573o;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable AbstractC2575q abstractC2575q) {
        this.f9137x0 = abstractC2575q;
    }

    public void setPreserveFocusAfterLayout(boolean z11) {
        this.f9127s0 = z11;
    }

    public void setRecycledViewPool(@Nullable C2576r c2576r) {
        this.f9104b.m12013E(c2576r);
    }

    @Deprecated
    public void setRecyclerListener(@Nullable InterfaceC2578t interfaceC2578t) {
    }

    public void setScrollState(int i11) {
        if (i11 == this.f9093N) {
            return;
        }
        this.f9093N = i11;
        if (i11 != 2) {
            m11776H1();
        }
        m11790O(i11);
    }

    public void setScrollingTouchSlop(int i11) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i11 == 0 || i11 != 1) {
            this.f9102W = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f9102W = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(@Nullable AbstractC2582x abstractC2582x) {
        this.f9104b.m12014F(abstractC2582x);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return getScrollingChildHelper().m7692o(i11);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m7694q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z11) {
        if (z11 != this.f9136x) {
            m11864v("Do not suppressLayout in layout or scroll");
            if (z11) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f9136x = true;
                this.f9138y = true;
                m11773G1();
                return;
            }
            this.f9136x = false;
            if (this.f9134w && this.f9117m != null && this.f9116l != null) {
                requestLayout();
            }
            this.f9134w = false;
        }
    }

    /* renamed from: t */
    public void m11858t(AbstractC2584z abstractC2584z, ItemAnimator.C2554b c2554b, ItemAnimator.C2554b c2554b2) {
        m11826g(abstractC2584z);
        abstractC2584z.m12094I(false);
        if (this.f9091M.mo11902c(abstractC2584z, c2554b, c2554b2)) {
            m11809X0();
        }
    }

    /* renamed from: t0 */
    public AbstractC2570l m11859t0(int i11) {
        int itemDecorationCount = getItemDecorationCount();
        if (i11 >= 0 && i11 < itemDecorationCount) {
            return (AbstractC2570l) this.f9119o.get(i11);
        }
        throw new IndexOutOfBoundsException(i11 + " is an invalid index for size " + itemDecorationCount);
    }

    /* renamed from: t1 */
    public void m11860t1(int i11) {
        if (this.f9136x) {
            return;
        }
        m11773G1();
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.scrollToPosition(i11);
            awakenScrollBars();
        }
    }

    /* renamed from: u */
    public void m11861u(String str) {
        if (m11766E0()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + m11806W());
        }
        throw new IllegalStateException(str + m11806W());
    }

    /* renamed from: u0 */
    public final void m11862u0(long j11, AbstractC2584z abstractC2584z, AbstractC2584z abstractC2584z2) {
        int iM12287g = this.f9108e.m12287g();
        for (int i11 = 0; i11 < iM12287g; i11++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12286f(i11));
            if (abstractC2584zM11750o0 != abstractC2584z && m11837k0(abstractC2584zM11750o0) == j11) {
                Adapter adapter = this.f9116l;
                if (adapter == null || !adapter.m11886l()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC2584zM11750o0 + " \n View Holder 2:" + abstractC2584z + m11806W());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC2584zM11750o0 + " \n View Holder 2:" + abstractC2584z + m11806W());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC2584z2 + " cannot be found but it is necessary for " + abstractC2584z + m11806W());
    }

    /* renamed from: u1 */
    public final void m11863u1(Adapter adapter, boolean z11, boolean z12) {
        Adapter adapter2 = this.f9116l;
        if (adapter2 != null) {
            adapter2.mo11880I(this.f9103a);
            this.f9116l.mo11667A(this);
        }
        if (!z11 || z12) {
            m11825f1();
        }
        this.f9107d.m12261y();
        Adapter adapter3 = this.f9116l;
        this.f9116l = adapter;
        if (adapter != null) {
            adapter.mo11878F(this.f9103a);
            adapter.mo11675w(this);
        }
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            layoutManager.onAdapterChanged(adapter3, this.f9116l);
        }
        this.f9104b.m12045x(adapter3, this.f9116l, z11);
        this.f9135w0.f9209g = true;
    }

    /* renamed from: v */
    public void m11864v(String str) {
        if (m11766E0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m11806W());
        }
        if (this.f9079G > 0) {
            new IllegalStateException("" + m11806W());
        }
    }

    /* renamed from: v0 */
    public boolean m11865v0() {
        return !this.f9130u || this.f9073D || this.f9107d.m12252p();
    }

    /* renamed from: v1 */
    public boolean m11866v1(AbstractC2584z abstractC2584z, int i11) {
        if (!m11766E0()) {
            ViewCompat.m7220M0(abstractC2584z.f9228a, i11);
            return true;
        }
        abstractC2584z.f9244q = i11;
        this.f9086J0.add(abstractC2584z);
        return false;
    }

    /* renamed from: w */
    public boolean m11867w(AbstractC2584z abstractC2584z) {
        ItemAnimator itemAnimator = this.f9091M;
        return itemAnimator == null || itemAnimator.mo11905g(abstractC2584z, abstractC2584z.m12117q());
    }

    /* renamed from: w0 */
    public final boolean m11868w0() {
        int iM12287g = this.f9108e.m12287g();
        for (int i11 = 0; i11 < iM12287g; i11++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12286f(i11));
            if (abstractC2584zM11750o0 != null && !abstractC2584zM11750o0.m12097L() && abstractC2584zM11750o0.m12086A()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w1 */
    public boolean m11869w1(AccessibilityEvent accessibilityEvent) {
        if (!m11766E0()) {
            return false;
        }
        int iM7546a = accessibilityEvent != null ? AccessibilityEventCompat.m7546a(accessibilityEvent) : 0;
        this.f9140z |= iM7546a != 0 ? iM7546a : 0;
        return true;
    }

    /* renamed from: x */
    public final void m11870x() {
        m11846o1();
        setScrollState(0);
    }

    /* renamed from: x0 */
    public void m11871x0() {
        this.f9107d = new C2593a(new C2564f());
    }

    /* renamed from: x1 */
    public void m11872x1(int i11, int i12) {
        m11874y1(i11, i12, null);
    }

    /* renamed from: y0 */
    public final void m11873y0() {
        if (ViewCompat.m7207G(this) == 0) {
            ViewCompat.m7224O0(this, 8);
        }
    }

    /* renamed from: y1 */
    public void m11874y1(int i11, int i12, Interpolator interpolator) {
        m11877z1(i11, i12, interpolator, Integer.MIN_VALUE);
    }

    /* renamed from: z */
    public void m11875z() {
        int iM12290j = this.f9108e.m12290j();
        for (int i11 = 0; i11 < iM12290j; i11++) {
            AbstractC2584z abstractC2584zM11750o0 = m11750o0(this.f9108e.m12289i(i11));
            if (!abstractC2584zM11750o0.m12097L()) {
                abstractC2584zM11750o0.m12103c();
            }
        }
        this.f9104b.m12025d();
    }

    /* renamed from: z0 */
    public final void m11876z0() {
        this.f9108e = new C2599f(new C2563e());
    }

    /* renamed from: z1 */
    public void m11877z1(int i11, int i12, Interpolator interpolator, int i13) {
        m11755A1(i11, i12, interpolator, i13, false);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC23123a.f68565a);
    }

    @RestrictTo
    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2558a();

        /* renamed from: c */
        public Parcelable f9161c;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$SavedState$a */
        public class C2558a implements Parcelable.ClassLoaderCreator {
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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9161c = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        /* renamed from: b */
        public void m11936b(SavedState savedState) {
            this.f9161c = savedState.f9161c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeParcelable(this.f9161c, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws NoSuchMethodException, SecurityException {
        super(context, attributeSet, i11);
        this.f9103a = new C2579u();
        this.f9104b = new C2577s();
        this.f9109f = new C2619z();
        this.f9111h = new RunnableC2559a();
        this.f9112i = new Rect();
        this.f9113j = new Rect();
        this.f9114k = new RectF();
        this.f9118n = new ArrayList();
        this.f9119o = new ArrayList();
        this.f9120p = new ArrayList();
        this.f9132v = 0;
        this.f9073D = false;
        this.f9075E = false;
        this.f9077F = 0;
        this.f9079G = 0;
        this.f9081H = new EdgeEffectFactory();
        this.f9091M = new C2601h();
        this.f9093N = 0;
        this.f9095O = -1;
        this.f9123q0 = Float.MIN_VALUE;
        this.f9125r0 = Float.MIN_VALUE;
        this.f9127s0 = true;
        this.f9129t0 = new RunnableC2583y();
        this.f9133v0 = f9062T0 ? new RunnableC2604k.b() : null;
        this.f9135w0 = new C2581w();
        this.f9141z0 = false;
        this.f9068A0 = false;
        this.f9070B0 = new C2569k();
        this.f9072C0 = false;
        this.f9076E0 = new int[2];
        this.f9080G0 = new int[2];
        this.f9082H0 = new int[2];
        this.f9084I0 = new int[2];
        this.f9086J0 = new ArrayList();
        this.f9088K0 = new RunnableC2560b();
        this.f9092M0 = 0;
        this.f9094N0 = 0;
        this.f9096O0 = new C2562d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f9102W = viewConfiguration.getScaledTouchSlop();
        this.f9123q0 = AbstractC1675e0.m7574c(viewConfiguration, context);
        this.f9125r0 = AbstractC1675e0.m7577f(viewConfiguration, context);
        this.f9115k0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f9121p0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f9091M.m11920v(this.f9070B0);
        m11871x0();
        m11876z0();
        m11873y0();
        if (ViewCompat.m7205F(this) == 0) {
            ViewCompat.m7220M0(this, 1);
        }
        this.f9069B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C2614u(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC23125c.f68574f, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC23125c.f68574f, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC23125c.f68583o);
        if (typedArrayObtainStyledAttributes.getInt(AbstractC23125c.f68577i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f9110g = typedArrayObtainStyledAttributes.getBoolean(AbstractC23125c.f68576h, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC23125c.f68578j, false);
        this.f9128t = z11;
        if (z11) {
            m11754A0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC23125c.f68581m), typedArrayObtainStyledAttributes.getDrawable(AbstractC23125c.f68582n), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC23125c.f68579k), typedArrayObtainStyledAttributes.getDrawable(AbstractC23125c.f68580l));
        }
        typedArrayObtainStyledAttributes.recycle();
        m11759C(context, string, attributeSet, i11, 0);
        int[] iArr = f9058P0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        ViewCompat.m7302y0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i11, 0);
        boolean z12 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z12);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    public static class C2571m extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public AbstractC2584z f9169a;

        /* renamed from: b */
        public final Rect f9170b;

        /* renamed from: c */
        public boolean f9171c;

        /* renamed from: d */
        public boolean f9172d;

        public C2571m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9170b = new Rect();
            this.f9171c = true;
            this.f9172d = false;
        }

        /* renamed from: a */
        public int m11984a() {
            return this.f9169a.m12114n();
        }

        /* renamed from: b */
        public int m11985b() {
            return this.f9169a.m12116p();
        }

        /* renamed from: c */
        public boolean m11986c() {
            return this.f9169a.m12086A();
        }

        /* renamed from: d */
        public boolean m11987d() {
            return this.f9169a.m12124x();
        }

        /* renamed from: e */
        public boolean m11988e() {
            return this.f9169a.m12122v();
        }

        public C2571m(int i11, int i12) {
            super(i11, i12);
            this.f9170b = new Rect();
            this.f9171c = true;
            this.f9172d = false;
        }

        public C2571m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9170b = new Rect();
            this.f9171c = true;
            this.f9172d = false;
        }

        public C2571m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9170b = new Rect();
            this.f9171c = true;
            this.f9172d = false;
        }

        public C2571m(C2571m c2571m) {
            super((ViewGroup.LayoutParams) c2571m);
            this.f9170b = new Rect();
            this.f9171c = true;
            this.f9172d = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f9117m;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m11806W());
    }
}
