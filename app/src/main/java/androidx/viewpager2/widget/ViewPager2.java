package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.C2613t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.InterfaceC2851a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p382l4.AbstractC18851a;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: u */
    public static boolean f10358u = true;

    /* renamed from: a */
    public final Rect f10359a;

    /* renamed from: b */
    public final Rect f10360b;

    /* renamed from: c */
    public C2868b f10361c;

    /* renamed from: d */
    public int f10362d;

    /* renamed from: e */
    public boolean f10363e;

    /* renamed from: f */
    public RecyclerView.AbstractC2567i f10364f;

    /* renamed from: g */
    public LinearLayoutManager f10365g;

    /* renamed from: h */
    public int f10366h;

    /* renamed from: i */
    public Parcelable f10367i;

    /* renamed from: j */
    public RecyclerView f10368j;

    /* renamed from: k */
    public C2613t f10369k;

    /* renamed from: l */
    public C2871e f10370l;

    /* renamed from: m */
    public C2868b f10371m;

    /* renamed from: n */
    public C2869c f10372n;

    /* renamed from: o */
    public C2870d f10373o;

    /* renamed from: p */
    public RecyclerView.ItemAnimator f10374p;

    /* renamed from: q */
    public boolean f10375q;

    /* renamed from: r */
    public boolean f10376r;

    /* renamed from: s */
    public int f10377s;

    /* renamed from: t */
    public AbstractC2857e f10378t;

    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface OffscreenPageLimit {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ScrollState {
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    public class C2853a extends AbstractC2859g {
        public C2853a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2859g, androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public void mo11972a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f10363e = true;
            viewPager2.f10370l.m13547l();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    public class C2854b extends AbstractC2861i {
        public C2854b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: a */
        public void mo13501a(int i11) {
            if (i11 == 0) {
                ViewPager2.this.m13496o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: c */
        public void mo13502c(int i11) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f10362d != i11) {
                viewPager2.f10362d = i11;
                viewPager2.f10378t.mo13519q();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    public class C2855c extends AbstractC2861i {
        public C2855c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: c */
        public void mo13502c(int i11) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f10368j.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    public class C2856d implements RecyclerView.InterfaceC2572n {
        public C2856d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2572n
        /* renamed from: a */
        public void mo11989a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2572n
        /* renamed from: b */
        public void mo11990b(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c2571m).width != -1 || ((ViewGroup.MarginLayoutParams) c2571m).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    public abstract class AbstractC2857e {
        public AbstractC2857e() {
        }

        /* renamed from: a */
        public boolean mo13503a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo13504b(int i11) {
            return false;
        }

        /* renamed from: c */
        public boolean mo13505c(int i11, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        public boolean mo13506d() {
            return false;
        }

        /* renamed from: e */
        public void mo13507e(RecyclerView.Adapter adapter) {
        }

        /* renamed from: f */
        public void mo13508f(RecyclerView.Adapter adapter) {
        }

        /* renamed from: g */
        public String mo13509g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: h */
        public void mo13510h(C2868b c2868b, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        public void mo13511i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: k */
        public boolean mo13513k(int i11) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        public boolean mo13514l(int i11, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        public void mo13515m() {
        }

        /* renamed from: n */
        public CharSequence mo13516n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        public void mo13517o(AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: p */
        public void mo13518p() {
        }

        /* renamed from: q */
        public void mo13519q() {
        }

        /* renamed from: r */
        public void mo13520r() {
        }

        /* renamed from: s */
        public void mo13521s() {
        }

        public /* synthetic */ AbstractC2857e(ViewPager2 viewPager2, C2853a c2853a) {
            this();
        }

        /* renamed from: j */
        public void mo13512j(C0105y c0105y) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    /* loaded from: classes3.dex */
    public class C2858f extends AbstractC2857e {
        public C2858f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: b */
        public boolean mo13504b(int i11) {
            return (i11 == 8192 || i11 == 4096) && !ViewPager2.this.m13486e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: d */
        public boolean mo13506d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: j */
        public void mo13512j(C0105y c0105y) {
            if (ViewPager2.this.m13486e()) {
                return;
            }
            c0105y.m314f0(C0105y.a.f188r);
            c0105y.m314f0(C0105y.a.f187q);
            c0105y.m281L0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: k */
        public boolean mo13513k(int i11) {
            if (mo13504b(i11)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: n */
        public CharSequence mo13516n() {
            if (mo13506d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    public static abstract class AbstractC2859g extends RecyclerView.AbstractC2567i {
        public AbstractC2859g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public abstract void mo11972a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: b */
        public final void mo11973b(int i11, int i12) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: c */
        public final void mo11974c(int i11, int i12, Object obj) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public final void mo11124d(int i11, int i12) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: e */
        public final void mo11975e(int i11, int i12, int i13) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: f */
        public final void mo11976f(int i11, int i12) {
            mo11972a();
        }

        public /* synthetic */ AbstractC2859g(C2853a c2853a) {
            this();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    public class C2860h extends LinearLayoutManager {
        public C2860h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.C2581w c2581w, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(c2581w, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfo(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C0105y c0105y) {
            super.onInitializeAccessibilityNodeInfo(c2577s, c2581w, c0105y);
            ViewPager2.this.f10378t.mo13512j(c0105y);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean performAccessibilityAction(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11, Bundle bundle) {
            return ViewPager2.this.f10378t.mo13504b(i11) ? ViewPager2.this.f10378t.mo13513k(i11) : super.performAccessibilityAction(c2577s, c2581w, i11, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z11, boolean z12) {
            return false;
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    public static abstract class AbstractC2861i {
        /* renamed from: a */
        public void mo13501a(int i11) {
        }

        /* renamed from: b */
        public void mo13522b(int i11, float f11, int i12) {
        }

        /* renamed from: c */
        public void mo13502c(int i11) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    public class C2862j extends AbstractC2857e {

        /* renamed from: b */
        public final InterfaceC0082b0 f10389b;

        /* renamed from: c */
        public final InterfaceC0082b0 f10390c;

        /* renamed from: d */
        public RecyclerView.AbstractC2567i f10391d;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        public class a implements InterfaceC0082b0 {
            public a() {
            }

            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                C2862j.this.m13525v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        public class b implements InterfaceC0082b0 {
            public b() {
            }

            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                C2862j.this.m13525v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        public class c extends AbstractC2859g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2859g, androidx.recyclerview.widget.RecyclerView.AbstractC2567i
            /* renamed from: a */
            public void mo11972a() {
                C2862j.this.m13526w();
            }
        }

        public C2862j() {
            super(ViewPager2.this, null);
            this.f10389b = new a();
            this.f10390c = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: a */
        public boolean mo13503a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: c */
        public boolean mo13505c(int i11, Bundle bundle) {
            return i11 == 8192 || i11 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: e */
        public void mo13507e(RecyclerView.Adapter adapter) {
            m13526w();
            if (adapter != null) {
                adapter.mo11878F(this.f10391d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: f */
        public void mo13508f(RecyclerView.Adapter adapter) {
            if (adapter != null) {
                adapter.mo11880I(this.f10391d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: g */
        public String mo13509g() {
            if (mo13503a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: h */
        public void mo13510h(C2868b c2868b, RecyclerView recyclerView) {
            ViewCompat.m7220M0(recyclerView, 2);
            this.f10391d = new c();
            if (ViewCompat.m7205F(ViewPager2.this) == 0) {
                ViewCompat.m7220M0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: i */
        public void mo13511i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m13523t(accessibilityNodeInfo);
            m13524u(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: l */
        public boolean mo13514l(int i11, Bundle bundle) {
            if (!mo13505c(i11, bundle)) {
                throw new IllegalStateException();
            }
            m13525v(i11 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: m */
        public void mo13515m() {
            m13526w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: o */
        public void mo13517o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo13509g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: p */
        public void mo13518p() {
            m13526w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: q */
        public void mo13519q() {
            m13526w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: r */
        public void mo13520r() {
            m13526w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2857e
        /* renamed from: s */
        public void mo13521s() {
            m13526w();
        }

        /* renamed from: t */
        public final void m13523t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int iMo11122g;
            int iMo11122g2;
            if (ViewPager2.this.getAdapter() == null) {
                iMo11122g = 0;
            } else {
                if (ViewPager2.this.getOrientation() != 1) {
                    iMo11122g2 = ViewPager2.this.getAdapter().mo11122g();
                    iMo11122g = 0;
                    C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(iMo11122g, iMo11122g2, false, 0));
                }
                iMo11122g = ViewPager2.this.getAdapter().mo11122g();
            }
            iMo11122g2 = 0;
            C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(iMo11122g, iMo11122g2, false, 0));
        }

        /* renamed from: u */
        public final void m13524u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int iMo11122g;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (iMo11122g = adapter.mo11122g()) == 0 || !ViewPager2.this.m13486e()) {
                return;
            }
            if (ViewPager2.this.f10362d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f10362d < iMo11122g - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        /* renamed from: v */
        public void m13525v(int i11) {
            if (ViewPager2.this.m13486e()) {
                ViewPager2.this.m13492k(i11, true);
            }
        }

        /* renamed from: w */
        public void m13526w() {
            int iMo11122g;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i11 = R.id.accessibilityActionPageLeft;
            ViewCompat.m7290s0(viewPager2, R.id.accessibilityActionPageLeft);
            ViewCompat.m7290s0(viewPager2, R.id.accessibilityActionPageRight);
            ViewCompat.m7290s0(viewPager2, R.id.accessibilityActionPageUp);
            ViewCompat.m7290s0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (iMo11122g = ViewPager2.this.getAdapter().mo11122g()) == 0 || !ViewPager2.this.m13486e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f10362d < iMo11122g - 1) {
                    ViewCompat.m7294u0(viewPager2, new C0105y.a(R.id.accessibilityActionPageDown, null), null, this.f10389b);
                }
                if (ViewPager2.this.f10362d > 0) {
                    ViewCompat.m7294u0(viewPager2, new C0105y.a(R.id.accessibilityActionPageUp, null), null, this.f10390c);
                    return;
                }
                return;
            }
            boolean zM13485d = ViewPager2.this.m13485d();
            int i12 = zM13485d ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (zM13485d) {
                i11 = R.id.accessibilityActionPageRight;
            }
            if (ViewPager2.this.f10362d < iMo11122g - 1) {
                ViewCompat.m7294u0(viewPager2, new C0105y.a(i12, null), null, this.f10389b);
            }
            if (ViewPager2.this.f10362d > 0) {
                ViewCompat.m7294u0(viewPager2, new C0105y.a(i11, null), null, this.f10390c);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    /* loaded from: classes3.dex */
    public interface InterfaceC2863k {
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    public class C2864l extends C2613t {
        public C2864l() {
        }

        @Override // androidx.recyclerview.widget.C2613t, androidx.recyclerview.widget.AbstractC2617x
        /* renamed from: h */
        public View mo12429h(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.m13484c()) {
                return null;
            }
            return super.mo12429h(layoutManager);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    public class C2865m extends RecyclerView {
        public C2865m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f10378t.mo13506d() ? ViewPager2.this.f10378t.mo13516n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f10362d);
            accessibilityEvent.setToIndex(ViewPager2.this.f10362d);
            ViewPager2.this.f10378t.mo13517o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m13486e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m13486e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$n */
    /* loaded from: classes3.dex */
    public static class RunnableC2866n implements Runnable {

        /* renamed from: a */
        public final int f10398a;

        /* renamed from: b */
        public final RecyclerView f10399b;

        public RunnableC2866n(int i11, RecyclerView recyclerView) {
            this.f10398a = i11;
            this.f10399b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10399b.m11758B1(this.f10398a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f10359a = new Rect();
        this.f10360b = new Rect();
        this.f10361c = new C2868b(3);
        this.f10363e = false;
        this.f10364f = new C2853a();
        this.f10366h = -1;
        this.f10374p = null;
        this.f10375q = false;
        this.f10376r = true;
        this.f10377s = -1;
        m13483b(context, null);
    }

    /* renamed from: a */
    public final RecyclerView.InterfaceC2572n m13482a() {
        return new C2856d();
    }

    /* renamed from: b */
    public final void m13483b(Context context, AttributeSet attributeSet) {
        this.f10378t = f10358u ? new C2862j() : new C2858f();
        C2865m c2865m = new C2865m(context);
        this.f10368j = c2865m;
        c2865m.setId(ViewCompat.m7283p());
        this.f10368j.setDescendantFocusability(131072);
        C2860h c2860h = new C2860h(context);
        this.f10365g = c2860h;
        this.f10368j.setLayoutManager(c2860h);
        this.f10368j.setScrollingTouchSlop(1);
        m13493l(context, attributeSet);
        this.f10368j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f10368j.m11839l(m13482a());
        C2871e c2871e = new C2871e(this);
        this.f10370l = c2871e;
        this.f10372n = new C2869c(this, c2871e, this.f10368j);
        C2864l c2864l = new C2864l();
        this.f10369k = c2864l;
        c2864l.mo12503b(this.f10368j);
        this.f10368j.m11849q(this.f10370l);
        C2868b c2868b = new C2868b(3);
        this.f10371m = c2868b;
        this.f10370l.m13550o(c2868b);
        C2854b c2854b = new C2854b();
        C2855c c2855c = new C2855c();
        this.f10371m.m13532d(c2854b);
        this.f10371m.m13532d(c2855c);
        this.f10378t.mo13510h(this.f10371m, this.f10368j);
        this.f10371m.m13532d(this.f10361c);
        C2870d c2870d = new C2870d(this.f10365g);
        this.f10373o = c2870d;
        this.f10371m.m13532d(c2870d);
        RecyclerView recyclerView = this.f10368j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: c */
    public boolean m13484c() {
        return this.f10372n.m13535a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        return this.f10368j.canScrollHorizontally(i11);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i11) {
        return this.f10368j.canScrollVertically(i11);
    }

    /* renamed from: d */
    public boolean m13485d() {
        return this.f10365g.getLayoutDirection() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i11 = ((SavedState) parcelable).f10379a;
            sparseArray.put(this.f10368j.getId(), sparseArray.get(i11));
            sparseArray.remove(i11);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m13490i();
    }

    /* renamed from: e */
    public boolean m13486e() {
        return this.f10376r;
    }

    /* renamed from: f */
    public final void m13487f(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.mo11878F(this.f10364f);
        }
    }

    /* renamed from: g */
    public void m13488g(AbstractC2861i abstractC2861i) {
        this.f10361c.m13532d(abstractC2861i);
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi
    public CharSequence getAccessibilityClassName() {
        return this.f10378t.mo13503a() ? this.f10378t.mo13509g() : super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.f10368j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f10362d;
    }

    public int getItemDecorationCount() {
        return this.f10368j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f10377s;
    }

    public int getOrientation() {
        return this.f10365g.getOrientation();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f10368j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f10370l.m13543h();
    }

    /* renamed from: h */
    public void m13489h() {
        this.f10373o.m13536d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m13490i() {
        RecyclerView.Adapter adapter;
        if (this.f10366h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f10367i;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC2851a) {
                ((InterfaceC2851a) adapter).mo13481b(parcelable);
            }
            this.f10367i = null;
        }
        int iMax = Math.max(0, Math.min(this.f10366h, adapter.mo11122g() - 1));
        this.f10362d = iMax;
        this.f10366h = -1;
        this.f10368j.m11860t1(iMax);
        this.f10378t.mo13515m();
    }

    /* renamed from: j */
    public void m13491j(int i11, boolean z11) {
        if (m13484c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m13492k(i11, z11);
    }

    /* renamed from: k */
    public void m13492k(int i11, boolean z11) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f10366h != -1) {
                this.f10366h = Math.max(i11, 0);
                return;
            }
            return;
        }
        if (adapter.mo11122g() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i11, 0), adapter.mo11122g() - 1);
        if (iMin == this.f10362d && this.f10370l.m13545j()) {
            return;
        }
        int i12 = this.f10362d;
        if (iMin == i12 && z11) {
            return;
        }
        double dM13542g = i12;
        this.f10362d = iMin;
        this.f10378t.mo13519q();
        if (!this.f10370l.m13545j()) {
            dM13542g = this.f10370l.m13542g();
        }
        this.f10370l.m13548m(iMin, z11);
        if (!z11) {
            this.f10368j.m11860t1(iMin);
            return;
        }
        double d11 = iMin;
        if (Math.abs(d11 - dM13542g) <= 3.0d) {
            this.f10368j.m11758B1(iMin);
            return;
        }
        this.f10368j.m11860t1(d11 > dM13542g ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f10368j;
        recyclerView.post(new RunnableC2866n(iMin, recyclerView));
    }

    /* renamed from: l */
    public final void m13493l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18851a.f54982g);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, AbstractC18851a.f54982g, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(AbstractC18851a.f54983h, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: m */
    public final void m13494m(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.mo11880I(this.f10364f);
        }
    }

    /* renamed from: n */
    public void m13495n(AbstractC2861i abstractC2861i) {
        this.f10361c.m13533e(abstractC2861i);
    }

    /* renamed from: o */
    public void m13496o() {
        C2613t c2613t = this.f10369k;
        if (c2613t == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo12429h = c2613t.mo12429h(this.f10365g);
        if (viewMo12429h == null) {
            return;
        }
        int position = this.f10365g.getPosition(viewMo12429h);
        if (position != this.f10362d && getScrollState() == 0) {
            this.f10371m.mo13502c(position);
        }
        this.f10363e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f10378t.mo13511i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int measuredWidth = this.f10368j.getMeasuredWidth();
        int measuredHeight = this.f10368j.getMeasuredHeight();
        this.f10359a.left = getPaddingLeft();
        this.f10359a.right = (i13 - i11) - getPaddingRight();
        this.f10359a.top = getPaddingTop();
        this.f10359a.bottom = (i14 - i12) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f10359a, this.f10360b);
        RecyclerView recyclerView = this.f10368j;
        Rect rect = this.f10360b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f10363e) {
            m13496o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        measureChild(this.f10368j, i11, i12);
        int measuredWidth = this.f10368j.getMeasuredWidth();
        int measuredHeight = this.f10368j.getMeasuredHeight();
        int measuredState = this.f10368j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i11, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i12, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f10366h = savedState.f10380b;
        this.f10367i = savedState.f10381c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10379a = this.f10368j.getId();
        int i11 = this.f10366h;
        if (i11 == -1) {
            i11 = this.f10362d;
        }
        savedState.f10380b = i11;
        Parcelable parcelable = this.f10367i;
        if (parcelable != null) {
            savedState.f10381c = parcelable;
            return savedState;
        }
        Object adapter = this.f10368j.getAdapter();
        if (adapter instanceof InterfaceC2851a) {
            savedState.f10381c = ((InterfaceC2851a) adapter).mo13480a();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i11, Bundle bundle) {
        return this.f10378t.mo13505c(i11, bundle) ? this.f10378t.mo13514l(i11, bundle) : super.performAccessibilityAction(i11, bundle);
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f10368j.getAdapter();
        this.f10378t.mo13508f(adapter2);
        m13494m(adapter2);
        this.f10368j.setAdapter(adapter);
        this.f10362d = 0;
        m13490i();
        this.f10378t.mo13507e(adapter);
        m13487f(adapter);
    }

    public void setCurrentItem(int i11) {
        m13491j(i11, true);
    }

    @Override // android.view.View
    @RequiresApi
    public void setLayoutDirection(int i11) {
        super.setLayoutDirection(i11);
        this.f10378t.mo13518p();
    }

    public void setOffscreenPageLimit(int i11) {
        if (i11 < 1 && i11 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f10377s = i11;
        this.f10368j.requestLayout();
    }

    public void setOrientation(int i11) {
        this.f10365g.setOrientation(i11);
        this.f10378t.mo13520r();
    }

    public void setPageTransformer(@Nullable InterfaceC2863k interfaceC2863k) {
        if (interfaceC2863k != null) {
            if (!this.f10375q) {
                this.f10374p = this.f10368j.getItemAnimator();
                this.f10375q = true;
            }
            this.f10368j.setItemAnimator(null);
        } else if (this.f10375q) {
            this.f10368j.setItemAnimator(this.f10374p);
            this.f10374p = null;
            this.f10375q = false;
        }
        this.f10373o.m13536d();
        if (interfaceC2863k == null) {
            return;
        }
        this.f10373o.m13537e(interfaceC2863k);
        m13489h();
    }

    public void setUserInputEnabled(boolean z11) {
        this.f10376r = z11;
        this.f10378t.mo13521s();
    }

    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2852a();

        /* renamed from: a */
        public int f10379a;

        /* renamed from: b */
        public int f10380b;

        /* renamed from: c */
        public Parcelable f10381c;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$SavedState$a */
        public static class C2852a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m13497a(parcel, classLoader);
        }

        /* renamed from: a */
        public final void m13497a(Parcel parcel, ClassLoader classLoader) {
            this.f10379a = parcel.readInt();
            this.f10380b = parcel.readInt();
            this.f10381c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f10379a);
            parcel.writeInt(this.f10380b);
            parcel.writeParcelable(this.f10381c, i11);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            m13497a(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10359a = new Rect();
        this.f10360b = new Rect();
        this.f10361c = new C2868b(3);
        this.f10363e = false;
        this.f10364f = new C2853a();
        this.f10366h = -1;
        this.f10374p = null;
        this.f10375q = false;
        this.f10376r = true;
        this.f10377s = -1;
        m13483b(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f10359a = new Rect();
        this.f10360b = new Rect();
        this.f10361c = new C2868b(3);
        this.f10363e = false;
        this.f10364f = new C2853a();
        this.f10366h = -1;
        this.f10374p = null;
        this.f10375q = false;
        this.f10376r = true;
        this.f10377s = -1;
        m13483b(context, attributeSet);
    }
}
