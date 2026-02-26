package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.AbstractC2580v.b {

    /* renamed from: b */
    public C2590d[] f9248b;

    /* renamed from: c */
    public AbstractC2612s f9249c;

    /* renamed from: d */
    public AbstractC2612s f9250d;

    /* renamed from: e */
    public int f9251e;

    /* renamed from: f */
    public int f9252f;

    /* renamed from: g */
    public final C2605l f9253g;

    /* renamed from: j */
    public BitSet f9256j;

    /* renamed from: o */
    public boolean f9261o;

    /* renamed from: p */
    public boolean f9262p;

    /* renamed from: q */
    public SavedState f9263q;

    /* renamed from: r */
    public int f9264r;

    /* renamed from: w */
    public int[] f9269w;

    /* renamed from: a */
    public int f9247a = -1;

    /* renamed from: h */
    public boolean f9254h = false;

    /* renamed from: i */
    public boolean f9255i = false;

    /* renamed from: k */
    public int f9257k = -1;

    /* renamed from: l */
    public int f9258l = Integer.MIN_VALUE;

    /* renamed from: m */
    public LazySpanLookup f9259m = new LazySpanLookup();

    /* renamed from: n */
    public int f9260n = 2;

    /* renamed from: s */
    public final Rect f9265s = new Rect();

    /* renamed from: t */
    public final C2588b f9266t = new C2588b();

    /* renamed from: u */
    public boolean f9267u = false;

    /* renamed from: v */
    public boolean f9268v = true;

    /* renamed from: x */
    public final Runnable f9270x = new RunnableC2587a();

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2586a();

        /* renamed from: a */
        public int f9277a;

        /* renamed from: b */
        public int f9278b;

        /* renamed from: c */
        public int f9279c;

        /* renamed from: d */
        public int[] f9280d;

        /* renamed from: e */
        public int f9281e;

        /* renamed from: f */
        public int[] f9282f;

        /* renamed from: g */
        public List f9283g;

        /* renamed from: h */
        public boolean f9284h;

        /* renamed from: i */
        public boolean f9285i;

        /* renamed from: j */
        public boolean f9286j;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$a */
        public class C2586a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState() {
        }

        /* renamed from: a */
        public void m12198a() {
            this.f9280d = null;
            this.f9279c = 0;
            this.f9277a = -1;
            this.f9278b = -1;
        }

        /* renamed from: b */
        public void m12199b() {
            this.f9280d = null;
            this.f9279c = 0;
            this.f9281e = 0;
            this.f9282f = null;
            this.f9283g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f9277a);
            parcel.writeInt(this.f9278b);
            parcel.writeInt(this.f9279c);
            if (this.f9279c > 0) {
                parcel.writeIntArray(this.f9280d);
            }
            parcel.writeInt(this.f9281e);
            if (this.f9281e > 0) {
                parcel.writeIntArray(this.f9282f);
            }
            parcel.writeInt(this.f9284h ? 1 : 0);
            parcel.writeInt(this.f9285i ? 1 : 0);
            parcel.writeInt(this.f9286j ? 1 : 0);
            parcel.writeList(this.f9283g);
        }

        public SavedState(Parcel parcel) {
            this.f9277a = parcel.readInt();
            this.f9278b = parcel.readInt();
            int i11 = parcel.readInt();
            this.f9279c = i11;
            if (i11 > 0) {
                int[] iArr = new int[i11];
                this.f9280d = iArr;
                parcel.readIntArray(iArr);
            }
            int i12 = parcel.readInt();
            this.f9281e = i12;
            if (i12 > 0) {
                int[] iArr2 = new int[i12];
                this.f9282f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f9284h = parcel.readInt() == 1;
            this.f9285i = parcel.readInt() == 1;
            this.f9286j = parcel.readInt() == 1;
            this.f9283g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f9279c = savedState.f9279c;
            this.f9277a = savedState.f9277a;
            this.f9278b = savedState.f9278b;
            this.f9280d = savedState.f9280d;
            this.f9281e = savedState.f9281e;
            this.f9282f = savedState.f9282f;
            this.f9284h = savedState.f9284h;
            this.f9285i = savedState.f9285i;
            this.f9286j = savedState.f9286j;
            this.f9283g = savedState.f9283g;
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    public class RunnableC2587a implements Runnable {
        public RunnableC2587a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m12133A();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    public class C2588b {

        /* renamed from: a */
        public int f9288a;

        /* renamed from: b */
        public int f9289b;

        /* renamed from: c */
        public boolean f9290c;

        /* renamed from: d */
        public boolean f9291d;

        /* renamed from: e */
        public boolean f9292e;

        /* renamed from: f */
        public int[] f9293f;

        public C2588b() {
            m12204c();
        }

        /* renamed from: a */
        public void m12202a() {
            this.f9289b = this.f9290c ? StaggeredGridLayoutManager.this.f9249c.mo12459i() : StaggeredGridLayoutManager.this.f9249c.mo12463m();
        }

        /* renamed from: b */
        public void m12203b(int i11) {
            if (this.f9290c) {
                this.f9289b = StaggeredGridLayoutManager.this.f9249c.mo12459i() - i11;
            } else {
                this.f9289b = StaggeredGridLayoutManager.this.f9249c.mo12463m() + i11;
            }
        }

        /* renamed from: c */
        public void m12204c() {
            this.f9288a = -1;
            this.f9289b = Integer.MIN_VALUE;
            this.f9290c = false;
            this.f9291d = false;
            this.f9292e = false;
            int[] iArr = this.f9293f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: d */
        public void m12205d(C2590d[] c2590dArr) {
            int length = c2590dArr.length;
            int[] iArr = this.f9293f;
            if (iArr == null || iArr.length < length) {
                this.f9293f = new int[StaggeredGridLayoutManager.this.f9248b.length];
            }
            for (int i11 = 0; i11 < length; i11++) {
                this.f9293f[i11] = c2590dArr[i11].m12223p(Integer.MIN_VALUE);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    public static class C2589c extends RecyclerView.C2571m {

        /* renamed from: e */
        public C2590d f9295e;

        /* renamed from: f */
        public boolean f9296f;

        public C2589c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: f */
        public boolean m12206f() {
            return this.f9296f;
        }

        /* renamed from: g */
        public void m12207g(boolean z11) {
            this.f9296f = z11;
        }

        public C2589c(int i11, int i12) {
            super(i11, i12);
        }

        public C2589c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C2589c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    public class C2590d {

        /* renamed from: a */
        public ArrayList f9297a = new ArrayList();

        /* renamed from: b */
        public int f9298b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f9299c = Integer.MIN_VALUE;

        /* renamed from: d */
        public int f9300d = 0;

        /* renamed from: e */
        public final int f9301e;

        public C2590d(int i11) {
            this.f9301e = i11;
        }

        /* renamed from: a */
        public void m12208a(View view) {
            C2589c c2589cM12221n = m12221n(view);
            c2589cM12221n.f9295e = this;
            this.f9297a.add(view);
            this.f9299c = Integer.MIN_VALUE;
            if (this.f9297a.size() == 1) {
                this.f9298b = Integer.MIN_VALUE;
            }
            if (c2589cM12221n.m11987d() || c2589cM12221n.m11986c()) {
                this.f9300d += StaggeredGridLayoutManager.this.f9249c.mo12455e(view);
            }
        }

        /* renamed from: b */
        public void m12209b(boolean z11, int i11) {
            int iM12219l = z11 ? m12219l(Integer.MIN_VALUE) : m12223p(Integer.MIN_VALUE);
            m12212e();
            if (iM12219l == Integer.MIN_VALUE) {
                return;
            }
            if (!z11 || iM12219l >= StaggeredGridLayoutManager.this.f9249c.mo12459i()) {
                if (z11 || iM12219l <= StaggeredGridLayoutManager.this.f9249c.mo12463m()) {
                    if (i11 != Integer.MIN_VALUE) {
                        iM12219l += i11;
                    }
                    this.f9299c = iM12219l;
                    this.f9298b = iM12219l;
                }
            }
        }

        /* renamed from: c */
        public void m12210c() {
            LazySpanLookup.FullSpanItem fullSpanItemM12185f;
            ArrayList arrayList = this.f9297a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            C2589c c2589cM12221n = m12221n(view);
            this.f9299c = StaggeredGridLayoutManager.this.f9249c.mo12454d(view);
            if (c2589cM12221n.f9296f && (fullSpanItemM12185f = StaggeredGridLayoutManager.this.f9259m.m12185f(c2589cM12221n.m11984a())) != null && fullSpanItemM12185f.f9274b == 1) {
                this.f9299c += fullSpanItemM12185f.m12195a(this.f9301e);
            }
        }

        /* renamed from: d */
        public void m12211d() {
            LazySpanLookup.FullSpanItem fullSpanItemM12185f;
            View view = (View) this.f9297a.get(0);
            C2589c c2589cM12221n = m12221n(view);
            this.f9298b = StaggeredGridLayoutManager.this.f9249c.mo12457g(view);
            if (c2589cM12221n.f9296f && (fullSpanItemM12185f = StaggeredGridLayoutManager.this.f9259m.m12185f(c2589cM12221n.m11984a())) != null && fullSpanItemM12185f.f9274b == -1) {
                this.f9298b -= fullSpanItemM12185f.m12195a(this.f9301e);
            }
        }

        /* renamed from: e */
        public void m12212e() {
            this.f9297a.clear();
            m12224q();
            this.f9300d = 0;
        }

        /* renamed from: f */
        public int m12213f() {
            return StaggeredGridLayoutManager.this.f9254h ? m12216i(this.f9297a.size() - 1, -1, true) : m12216i(0, this.f9297a.size(), true);
        }

        /* renamed from: g */
        public int m12214g() {
            return StaggeredGridLayoutManager.this.f9254h ? m12216i(0, this.f9297a.size(), true) : m12216i(this.f9297a.size() - 1, -1, true);
        }

        /* renamed from: h */
        public int m12215h(int i11, int i12, boolean z11, boolean z12, boolean z13) {
            int iMo12463m = StaggeredGridLayoutManager.this.f9249c.mo12463m();
            int iMo12459i = StaggeredGridLayoutManager.this.f9249c.mo12459i();
            int i13 = i12 > i11 ? 1 : -1;
            while (i11 != i12) {
                View view = (View) this.f9297a.get(i11);
                int iMo12457g = StaggeredGridLayoutManager.this.f9249c.mo12457g(view);
                int iMo12454d = StaggeredGridLayoutManager.this.f9249c.mo12454d(view);
                boolean z14 = false;
                boolean z15 = !z13 ? iMo12457g >= iMo12459i : iMo12457g > iMo12459i;
                if (!z13 ? iMo12454d > iMo12463m : iMo12454d >= iMo12463m) {
                    z14 = true;
                }
                if (z15 && z14) {
                    if (z11 && z12) {
                        if (iMo12457g >= iMo12463m && iMo12454d <= iMo12459i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z12) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iMo12457g < iMo12463m || iMo12454d > iMo12459i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i11 += i13;
            }
            return -1;
        }

        /* renamed from: i */
        public int m12216i(int i11, int i12, boolean z11) {
            return m12215h(i11, i12, false, false, z11);
        }

        /* renamed from: j */
        public int m12217j() {
            return this.f9300d;
        }

        /* renamed from: k */
        public int m12218k() {
            int i11 = this.f9299c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            m12210c();
            return this.f9299c;
        }

        /* renamed from: l */
        public int m12219l(int i11) {
            int i12 = this.f9299c;
            if (i12 != Integer.MIN_VALUE) {
                return i12;
            }
            if (this.f9297a.size() == 0) {
                return i11;
            }
            m12210c();
            return this.f9299c;
        }

        /* renamed from: m */
        public View m12220m(int i11, int i12) {
            View view = null;
            if (i12 != -1) {
                int size = this.f9297a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f9297a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f9254h && staggeredGridLayoutManager.getPosition(view2) >= i11) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f9254h && staggeredGridLayoutManager2.getPosition(view2) <= i11) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f9297a.size();
            int i13 = 0;
            while (i13 < size2) {
                View view3 = (View) this.f9297a.get(i13);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f9254h && staggeredGridLayoutManager3.getPosition(view3) <= i11) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f9254h && staggeredGridLayoutManager4.getPosition(view3) >= i11) || !view3.hasFocusable()) {
                    break;
                }
                i13++;
                view = view3;
            }
            return view;
        }

        /* renamed from: n */
        public C2589c m12221n(View view) {
            return (C2589c) view.getLayoutParams();
        }

        /* renamed from: o */
        public int m12222o() {
            int i11 = this.f9298b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            m12211d();
            return this.f9298b;
        }

        /* renamed from: p */
        public int m12223p(int i11) {
            int i12 = this.f9298b;
            if (i12 != Integer.MIN_VALUE) {
                return i12;
            }
            if (this.f9297a.size() == 0) {
                return i11;
            }
            m12211d();
            return this.f9298b;
        }

        /* renamed from: q */
        public void m12224q() {
            this.f9298b = Integer.MIN_VALUE;
            this.f9299c = Integer.MIN_VALUE;
        }

        /* renamed from: r */
        public void m12225r(int i11) {
            int i12 = this.f9298b;
            if (i12 != Integer.MIN_VALUE) {
                this.f9298b = i12 + i11;
            }
            int i13 = this.f9299c;
            if (i13 != Integer.MIN_VALUE) {
                this.f9299c = i13 + i11;
            }
        }

        /* renamed from: s */
        public void m12226s() {
            int size = this.f9297a.size();
            View view = (View) this.f9297a.remove(size - 1);
            C2589c c2589cM12221n = m12221n(view);
            c2589cM12221n.f9295e = null;
            if (c2589cM12221n.m11987d() || c2589cM12221n.m11986c()) {
                this.f9300d -= StaggeredGridLayoutManager.this.f9249c.mo12455e(view);
            }
            if (size == 1) {
                this.f9298b = Integer.MIN_VALUE;
            }
            this.f9299c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        public void m12227t() {
            View view = (View) this.f9297a.remove(0);
            C2589c c2589cM12221n = m12221n(view);
            c2589cM12221n.f9295e = null;
            if (this.f9297a.size() == 0) {
                this.f9299c = Integer.MIN_VALUE;
            }
            if (c2589cM12221n.m11987d() || c2589cM12221n.m11986c()) {
                this.f9300d -= StaggeredGridLayoutManager.this.f9249c.mo12455e(view);
            }
            this.f9298b = Integer.MIN_VALUE;
        }

        /* renamed from: u */
        public void m12228u(View view) {
            C2589c c2589cM12221n = m12221n(view);
            c2589cM12221n.f9295e = this;
            this.f9297a.add(0, view);
            this.f9298b = Integer.MIN_VALUE;
            if (this.f9297a.size() == 1) {
                this.f9299c = Integer.MIN_VALUE;
            }
            if (c2589cM12221n.m11987d() || c2589cM12221n.m11986c()) {
                this.f9300d += StaggeredGridLayoutManager.this.f9249c.mo12455e(view);
            }
        }

        /* renamed from: v */
        public void m12229v(int i11) {
            this.f9298b = i11;
            this.f9299c = i11;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i11, i12);
        setOrientation(properties.f9155a);
        mo12166m0(properties.f9156b);
        setReverseLayout(properties.f9157c);
        this.f9253g = new C2605l();
        m12137H();
    }

    /* renamed from: C */
    private int m12127C(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        return AbstractC2615v.m12483a(c2581w, this.f9249c, m12141L(!this.f9268v), m12140K(!this.f9268v), this, this.f9268v);
    }

    /* renamed from: D */
    private int m12128D(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        return AbstractC2615v.m12484b(c2581w, this.f9249c, m12141L(!this.f9268v), m12140K(!this.f9268v), this, this.f9268v, this.f9255i);
    }

    /* renamed from: E */
    private int m12129E(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0) {
            return 0;
        }
        return AbstractC2615v.m12485c(c2581w, this.f9249c, m12141L(!this.f9268v), m12140K(!this.f9268v), this, this.f9268v);
    }

    /* renamed from: a0 */
    private void m12130a0(View view, int i11, int i12, boolean z11) {
        calculateItemDecorationsForChild(view, this.f9265s);
        C2589c c2589c = (C2589c) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c2589c).leftMargin;
        Rect rect = this.f9265s;
        int iM12132u0 = m12132u0(i11, i13 + rect.left, ((ViewGroup.MarginLayoutParams) c2589c).rightMargin + rect.right);
        int i14 = ((ViewGroup.MarginLayoutParams) c2589c).topMargin;
        Rect rect2 = this.f9265s;
        int iM12132u02 = m12132u0(i12, i14 + rect2.top, ((ViewGroup.MarginLayoutParams) c2589c).bottomMargin + rect2.bottom);
        if (z11 ? shouldReMeasureChild(view, iM12132u0, iM12132u02, c2589c) : shouldMeasureChild(view, iM12132u0, iM12132u02, c2589c)) {
            view.measure(iM12132u0, iM12132u02);
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 17 ? i11 != 33 ? i11 != 66 ? (i11 == 130 && this.f9251e == 1) ? 1 : Integer.MIN_VALUE : this.f9251e == 0 ? 1 : Integer.MIN_VALUE : this.f9251e == 1 ? -1 : Integer.MIN_VALUE : this.f9251e == 0 ? -1 : Integer.MIN_VALUE : (this.f9251e != 1 && isLayoutRTL()) ? -1 : 1 : (this.f9251e != 1 && isLayoutRTL()) ? 1 : -1;
    }

    /* renamed from: k0 */
    private void m12131k0() {
        if (this.f9251e == 1 || !isLayoutRTL()) {
            this.f9255i = this.f9254h;
        } else {
            this.f9255i = !this.f9254h;
        }
    }

    /* renamed from: u0 */
    private int m12132u0(int i11, int i12, int i13) {
        int mode;
        return (!(i12 == 0 && i13 == 0) && ((mode = View.MeasureSpec.getMode(i11)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - i12) - i13), mode) : i11;
    }

    /* renamed from: A */
    public boolean m12133A() {
        int iM12146Q;
        int iM12147R;
        if (getChildCount() == 0 || this.f9260n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f9255i) {
            iM12146Q = m12147R();
            iM12147R = m12146Q();
        } else {
            iM12146Q = m12146Q();
            iM12147R = m12147R();
        }
        if (iM12146Q == 0 && m12154Y() != null) {
            this.f9259m.m12181b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.f9267u) {
            return false;
        }
        int i11 = this.f9255i ? -1 : 1;
        int i12 = iM12147R + 1;
        LazySpanLookup.FullSpanItem fullSpanItemM12184e = this.f9259m.m12184e(iM12146Q, i12, i11, true);
        if (fullSpanItemM12184e == null) {
            this.f9267u = false;
            this.f9259m.m12183d(i12);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemM12184e2 = this.f9259m.m12184e(iM12146Q, fullSpanItemM12184e.f9273a, i11 * (-1), true);
        if (fullSpanItemM12184e2 == null) {
            this.f9259m.m12183d(fullSpanItemM12184e.f9273a);
        } else {
            this.f9259m.m12183d(fullSpanItemM12184e2.f9273a + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* renamed from: B */
    public final boolean m12134B(C2590d c2590d) {
        boolean z11;
        if (!this.f9255i) {
            if (c2590d.m12222o() > this.f9249c.mo12463m()) {
                z11 = c2590d.m12221n((View) c2590d.f9297a.get(0)).f9296f;
                return !z11;
            }
            return false;
        }
        if (c2590d.m12218k() < this.f9249c.mo12459i()) {
            z11 = c2590d.m12221n((View) c2590d.f9297a.get(r0.size() - 1)).f9296f;
            return !z11;
        }
        return false;
    }

    /* renamed from: F */
    public final LazySpanLookup.FullSpanItem m12135F(int i11) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f9275c = new int[this.f9247a];
        for (int i12 = 0; i12 < this.f9247a; i12++) {
            fullSpanItem.f9275c[i12] = i11 - this.f9248b[i12].m12219l(i11);
        }
        return fullSpanItem;
    }

    /* renamed from: G */
    public final LazySpanLookup.FullSpanItem m12136G(int i11) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f9275c = new int[this.f9247a];
        for (int i12 = 0; i12 < this.f9247a; i12++) {
            fullSpanItem.f9275c[i12] = this.f9248b[i12].m12223p(i11) - i11;
        }
        return fullSpanItem;
    }

    /* renamed from: H */
    public final void m12137H() {
        this.f9249c = AbstractC2612s.m12452b(this, this.f9251e);
        this.f9250d = AbstractC2612s.m12452b(this, 1 - this.f9251e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: I */
    public final int m12138I(RecyclerView.C2577s c2577s, C2605l c2605l, RecyclerView.C2581w c2581w) {
        int i11;
        C2590d c2590dM12152W;
        int iM12151V;
        int iMo12455e;
        int iMo12463m;
        int iMo12455e2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        ?? r82 = 0;
        staggeredGridLayoutManager2.f9256j.set(0, staggeredGridLayoutManager2.f9247a, true);
        if (staggeredGridLayoutManager2.f9253g.f9513i) {
            i11 = c2605l.f9509e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i11 = c2605l.f9509e == 1 ? c2605l.f9511g + c2605l.f9506b : c2605l.f9510f - c2605l.f9506b;
        }
        staggeredGridLayoutManager2.m12167n0(c2605l.f9509e, i11);
        int iMo12459i = staggeredGridLayoutManager2.f9255i ? staggeredGridLayoutManager2.f9249c.mo12459i() : staggeredGridLayoutManager2.f9249c.mo12463m();
        boolean z11 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (c2605l.m12416a(c2581w) && (staggeredGridLayoutManager3.f9253g.f9513i || !staggeredGridLayoutManager3.f9256j.isEmpty())) {
            View viewM12417b = c2605l.m12417b(c2577s);
            C2589c c2589c = (C2589c) viewM12417b.getLayoutParams();
            int iM11984a = c2589c.m11984a();
            int iM12186g = staggeredGridLayoutManager3.f9259m.m12186g(iM11984a);
            boolean z12 = iM12186g == -1;
            if (z12) {
                c2590dM12152W = c2589c.f9296f ? staggeredGridLayoutManager3.f9248b[r82] : staggeredGridLayoutManager3.m12152W(c2605l);
                staggeredGridLayoutManager3.f9259m.m12193n(iM11984a, c2590dM12152W);
            } else {
                c2590dM12152W = staggeredGridLayoutManager3.f9248b[iM12186g];
            }
            C2590d c2590d = c2590dM12152W;
            c2589c.f9295e = c2590d;
            if (c2605l.f9509e == 1) {
                staggeredGridLayoutManager3.addView(viewM12417b);
            } else {
                staggeredGridLayoutManager3.addView(viewM12417b, r82);
            }
            staggeredGridLayoutManager3.m12156b0(viewM12417b, c2589c, r82);
            if (c2605l.f9509e == 1) {
                iMo12455e = c2589c.f9296f ? staggeredGridLayoutManager3.m12148S(iMo12459i) : c2590d.m12219l(iMo12459i);
                iM12151V = staggeredGridLayoutManager3.f9249c.mo12455e(viewM12417b) + iMo12455e;
                if (z12 && c2589c.f9296f) {
                    LazySpanLookup.FullSpanItem fullSpanItemM12135F = staggeredGridLayoutManager3.m12135F(iMo12455e);
                    fullSpanItemM12135F.f9274b = -1;
                    fullSpanItemM12135F.f9273a = iM11984a;
                    staggeredGridLayoutManager3.f9259m.m12180a(fullSpanItemM12135F);
                }
            } else {
                iM12151V = c2589c.f9296f ? staggeredGridLayoutManager3.m12151V(iMo12459i) : c2590d.m12223p(iMo12459i);
                iMo12455e = iM12151V - staggeredGridLayoutManager3.f9249c.mo12455e(viewM12417b);
                if (z12 && c2589c.f9296f) {
                    LazySpanLookup.FullSpanItem fullSpanItemM12136G = staggeredGridLayoutManager3.m12136G(iM12151V);
                    fullSpanItemM12136G.f9274b = 1;
                    fullSpanItemM12136G.f9273a = iM11984a;
                    staggeredGridLayoutManager3.f9259m.m12180a(fullSpanItemM12136G);
                }
            }
            if (c2589c.f9296f && c2605l.f9508d == -1) {
                if (z12) {
                    staggeredGridLayoutManager3.f9267u = true;
                } else {
                    if (!(c2605l.f9509e == 1 ? staggeredGridLayoutManager3.m12176w() : staggeredGridLayoutManager3.m12177x())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM12185f = staggeredGridLayoutManager3.f9259m.m12185f(iM11984a);
                        if (fullSpanItemM12185f != null) {
                            fullSpanItemM12185f.f9276d = true;
                        }
                        staggeredGridLayoutManager3.f9267u = true;
                    }
                }
            }
            staggeredGridLayoutManager3.m12178y(viewM12417b, c2589c, c2605l);
            if (staggeredGridLayoutManager3.isLayoutRTL() && staggeredGridLayoutManager3.f9251e == 1) {
                iMo12455e2 = c2589c.f9296f ? staggeredGridLayoutManager3.f9250d.mo12459i() : staggeredGridLayoutManager3.f9250d.mo12459i() - (((staggeredGridLayoutManager3.f9247a - 1) - c2590d.f9301e) * staggeredGridLayoutManager3.f9252f);
                iMo12463m = iMo12455e2 - staggeredGridLayoutManager3.f9250d.mo12455e(viewM12417b);
            } else {
                iMo12463m = c2589c.f9296f ? staggeredGridLayoutManager3.f9250d.mo12463m() : (c2590d.f9301e * staggeredGridLayoutManager3.f9252f) + staggeredGridLayoutManager3.f9250d.mo12463m();
                iMo12455e2 = staggeredGridLayoutManager3.f9250d.mo12455e(viewM12417b) + iMo12463m;
            }
            int i12 = iMo12455e2;
            int i13 = iMo12463m;
            if (staggeredGridLayoutManager3.f9251e == 1) {
                staggeredGridLayoutManager3.layoutDecoratedWithMargins(viewM12417b, i13, iMo12455e, i12, iM12151V);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.layoutDecoratedWithMargins(viewM12417b, iMo12455e, i13, iM12151V, i12);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            if (c2589c.f9296f) {
                staggeredGridLayoutManager.m12167n0(staggeredGridLayoutManager.f9253g.f9509e, i11);
            } else {
                staggeredGridLayoutManager.m12173t0(c2590d, staggeredGridLayoutManager.f9253g.f9509e, i11);
            }
            staggeredGridLayoutManager.m12161g0(c2577s, staggeredGridLayoutManager.f9253g);
            if (staggeredGridLayoutManager.f9253g.f9512h && viewM12417b.hasFocusable()) {
                if (c2589c.f9296f) {
                    staggeredGridLayoutManager.f9256j.clear();
                } else {
                    staggeredGridLayoutManager.f9256j.set(c2590d.f9301e, false);
                }
            }
            z11 = true;
            r82 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z11) {
            staggeredGridLayoutManager3.m12161g0(c2577s, staggeredGridLayoutManager3.f9253g);
        }
        int iMo12463m2 = staggeredGridLayoutManager3.f9253g.f9509e == -1 ? staggeredGridLayoutManager3.f9249c.mo12463m() - staggeredGridLayoutManager3.m12151V(staggeredGridLayoutManager3.f9249c.mo12463m()) : staggeredGridLayoutManager3.m12148S(staggeredGridLayoutManager3.f9249c.mo12459i()) - staggeredGridLayoutManager3.f9249c.mo12459i();
        if (iMo12463m2 > 0) {
            return Math.min(c2605l.f9506b, iMo12463m2);
        }
        return 0;
    }

    /* renamed from: J */
    public final int m12139J(int i11) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            int position = getPosition(getChildAt(i12));
            if (position >= 0 && position < i11) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: K */
    public View m12140K(boolean z11) {
        int iMo12463m = this.f9249c.mo12463m();
        int iMo12459i = this.f9249c.mo12459i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iMo12457g = this.f9249c.mo12457g(childAt);
            int iMo12454d = this.f9249c.mo12454d(childAt);
            if (iMo12454d > iMo12463m && iMo12457g < iMo12459i) {
                if (iMo12454d <= iMo12459i || !z11) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: L */
    public View m12141L(boolean z11) {
        int iMo12463m = this.f9249c.mo12463m();
        int iMo12459i = this.f9249c.mo12459i();
        int childCount = getChildCount();
        View view = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int iMo12457g = this.f9249c.mo12457g(childAt);
            if (this.f9249c.mo12454d(childAt) > iMo12463m && iMo12457g < iMo12459i) {
                if (iMo12457g >= iMo12463m || !z11) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: M */
    public int m12142M() {
        View viewM12140K = this.f9255i ? m12140K(true) : m12141L(true);
        if (viewM12140K == null) {
            return -1;
        }
        return getPosition(viewM12140K);
    }

    /* renamed from: N */
    public final int m12143N(int i11) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i11) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: O */
    public final void m12144O(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo12459i;
        int iM12148S = m12148S(Integer.MIN_VALUE);
        if (iM12148S != Integer.MIN_VALUE && (iMo12459i = this.f9249c.mo12459i() - iM12148S) > 0) {
            int i11 = iMo12459i - (-scrollBy(-iMo12459i, c2577s, c2581w));
            if (!z11 || i11 <= 0) {
                return;
            }
            this.f9249c.mo12468r(i11);
        }
    }

    /* renamed from: P */
    public final void m12145P(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo12463m;
        int iM12151V = m12151V(Integer.MAX_VALUE);
        if (iM12151V != Integer.MAX_VALUE && (iMo12463m = iM12151V - this.f9249c.mo12463m()) > 0) {
            int iScrollBy = iMo12463m - scrollBy(iMo12463m, c2577s, c2581w);
            if (!z11 || iScrollBy <= 0) {
                return;
            }
            this.f9249c.mo12468r(-iScrollBy);
        }
    }

    /* renamed from: Q */
    public int m12146Q() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: R */
    public int m12147R() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* renamed from: S */
    public final int m12148S(int i11) {
        int iM12219l = this.f9248b[0].m12219l(i11);
        for (int i12 = 1; i12 < this.f9247a; i12++) {
            int iM12219l2 = this.f9248b[i12].m12219l(i11);
            if (iM12219l2 > iM12219l) {
                iM12219l = iM12219l2;
            }
        }
        return iM12219l;
    }

    /* renamed from: T */
    public final int m12149T(int i11) {
        int iM12223p = this.f9248b[0].m12223p(i11);
        for (int i12 = 1; i12 < this.f9247a; i12++) {
            int iM12223p2 = this.f9248b[i12].m12223p(i11);
            if (iM12223p2 > iM12223p) {
                iM12223p = iM12223p2;
            }
        }
        return iM12223p;
    }

    /* renamed from: U */
    public final int m12150U(int i11) {
        int iM12219l = this.f9248b[0].m12219l(i11);
        for (int i12 = 1; i12 < this.f9247a; i12++) {
            int iM12219l2 = this.f9248b[i12].m12219l(i11);
            if (iM12219l2 < iM12219l) {
                iM12219l = iM12219l2;
            }
        }
        return iM12219l;
    }

    /* renamed from: V */
    public final int m12151V(int i11) {
        int iM12223p = this.f9248b[0].m12223p(i11);
        for (int i12 = 1; i12 < this.f9247a; i12++) {
            int iM12223p2 = this.f9248b[i12].m12223p(i11);
            if (iM12223p2 < iM12223p) {
                iM12223p = iM12223p2;
            }
        }
        return iM12223p;
    }

    /* renamed from: W */
    public final C2590d m12152W(C2605l c2605l) {
        int i11;
        int i12;
        int i13;
        if (m12158d0(c2605l.f9509e)) {
            i12 = this.f9247a - 1;
            i11 = -1;
            i13 = -1;
        } else {
            i11 = this.f9247a;
            i12 = 0;
            i13 = 1;
        }
        C2590d c2590d = null;
        if (c2605l.f9509e == 1) {
            int iMo12463m = this.f9249c.mo12463m();
            int i14 = Integer.MAX_VALUE;
            while (i12 != i11) {
                C2590d c2590d2 = this.f9248b[i12];
                int iM12219l = c2590d2.m12219l(iMo12463m);
                if (iM12219l < i14) {
                    c2590d = c2590d2;
                    i14 = iM12219l;
                }
                i12 += i13;
            }
            return c2590d;
        }
        int iMo12459i = this.f9249c.mo12459i();
        int i15 = Integer.MIN_VALUE;
        while (i12 != i11) {
            C2590d c2590d3 = this.f9248b[i12];
            int iM12223p = c2590d3.m12223p(iMo12459i);
            if (iM12223p > i15) {
                c2590d = c2590d3;
                i15 = iM12223p;
            }
            i12 += i13;
        }
        return c2590d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12153X(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f9255i
            if (r0 == 0) goto L9
            int r0 = r6.m12147R()
            goto Ld
        L9:
            int r0 = r6.m12146Q()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f9259m
            r4.m12187h(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f9259m
            r9.m12190k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f9259m
            r7.m12189j(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f9259m
            r9.m12190k(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f9259m
            r9.m12189j(r7, r8)
        L42:
            if (r2 > r0) goto L45
            goto L57
        L45:
            boolean r7 = r6.f9255i
            if (r7 == 0) goto L4e
            int r7 = r6.m12146Q()
            goto L52
        L4e:
            int r7 = r6.m12147R()
        L52:
            if (r3 > r7) goto L57
            r6.requestLayout()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12153X(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m12154Y() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f9247a
            r2.<init>(r3)
            int r3 = r12.f9247a
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f9251e
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = -1
        L22:
            boolean r7 = r12.f9255i
            if (r7 == 0) goto L28
            r0 = -1
            goto L29
        L28:
            r1 = 0
        L29:
            if (r1 >= r0) goto L2c
            r6 = 1
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C2589c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f9295e
            int r9 = r9.f9301e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f9295e
            boolean r9 = r12.m12134B(r9)
            if (r9 == 0) goto L4b
            goto La1
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f9295e
            int r9 = r9.f9301e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f9296f
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f9255i
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.s r10 = r12.f9249c
            int r10 = r10.mo12454d(r7)
            androidx.recyclerview.widget.s r11 = r12.f9249c
            int r11 = r11.mo12454d(r9)
            if (r10 >= r11) goto L72
            goto La1
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.s r10 = r12.f9249c
            int r10 = r10.mo12457g(r7)
            androidx.recyclerview.widget.s r11 = r12.f9249c
            int r11 = r11.mo12457g(r9)
            if (r10 <= r11) goto L84
            goto La1
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C2589c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r8 = r8.f9295e
            int r8 = r8.f9301e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r9.f9295e
            int r9 = r9.f9301e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = 1
            goto L9a
        L99:
            r8 = 0
        L9a:
            if (r3 >= 0) goto L9e
            r9 = 1
            goto L9f
        L9e:
            r9 = 0
        L9f:
            if (r8 == r9) goto La2
        La1:
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12154Y():android.view.View");
    }

    /* renamed from: Z */
    public void m12155Z() {
        this.f9259m.m12181b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f9263q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: b0 */
    public final void m12156b0(View view, C2589c c2589c, boolean z11) {
        if (c2589c.f9296f) {
            if (this.f9251e == 1) {
                m12130a0(view, this.f9264r, RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c2589c).height, true), z11);
                return;
            } else {
                m12130a0(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c2589c).width, true), this.f9264r, z11);
                return;
            }
        }
        if (this.f9251e == 1) {
            m12130a0(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.f9252f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) c2589c).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c2589c).height, true), z11);
        } else {
            m12130a0(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c2589c).width, true), RecyclerView.LayoutManager.getChildMeasureSpec(this.f9252f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) c2589c).height, false), z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12157c0(androidx.recyclerview.widget.RecyclerView.C2577s r9, androidx.recyclerview.widget.RecyclerView.C2581w r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12157c0(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$w, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f9251e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f9251e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.C2571m c2571m) {
        return c2571m instanceof C2589c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i11, int i12, RecyclerView.C2581w c2581w, RecyclerView.LayoutManager.InterfaceC2557c interfaceC2557c) {
        int iM12219l;
        int iM12223p;
        if (this.f9251e != 0) {
            i11 = i12;
        }
        if (getChildCount() == 0 || i11 == 0) {
            return;
        }
        m12159e0(i11, c2581w);
        int[] iArr = this.f9269w;
        if (iArr == null || iArr.length < this.f9247a) {
            this.f9269w = new int[this.f9247a];
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f9247a; i14++) {
            C2605l c2605l = this.f9253g;
            if (c2605l.f9508d == -1) {
                iM12219l = c2605l.f9510f;
                iM12223p = this.f9248b[i14].m12223p(iM12219l);
            } else {
                iM12219l = this.f9248b[i14].m12219l(c2605l.f9511g);
                iM12223p = this.f9253g.f9511g;
            }
            int i15 = iM12219l - iM12223p;
            if (i15 >= 0) {
                this.f9269w[i13] = i15;
                i13++;
            }
        }
        Arrays.sort(this.f9269w, 0, i13);
        for (int i16 = 0; i16 < i13 && this.f9253g.m12416a(c2581w); i16++) {
            interfaceC2557c.mo11935a(this.f9253g.f9507c, this.f9269w[i16]);
            C2605l c2605l2 = this.f9253g;
            c2605l2.f9507c += c2605l2.f9508d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.C2581w c2581w) {
        return m12127C(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.C2581w c2581w) {
        return m12128D(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.C2581w c2581w) {
        return m12129E(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public PointF computeScrollVectorForPosition(int i11) {
        int iM12179z = m12179z(i11);
        PointF pointF = new PointF();
        if (iM12179z == 0) {
            return null;
        }
        if (this.f9251e == 0) {
            pointF.x = iM12179z;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM12179z;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.C2581w c2581w) {
        return m12127C(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.C2581w c2581w) {
        return m12128D(c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.C2581w c2581w) {
        return m12129E(c2581w);
    }

    /* renamed from: d0 */
    public final boolean m12158d0(int i11) {
        if (this.f9251e == 0) {
            return (i11 == -1) != this.f9255i;
        }
        return ((i11 == -1) == this.f9255i) == isLayoutRTL();
    }

    /* renamed from: e0 */
    public void m12159e0(int i11, RecyclerView.C2581w c2581w) {
        int iM12146Q;
        int i12;
        if (i11 > 0) {
            iM12146Q = m12147R();
            i12 = 1;
        } else {
            iM12146Q = m12146Q();
            i12 = -1;
        }
        this.f9253g.f9505a = true;
        m12171r0(iM12146Q, c2581w);
        m12165l0(i12);
        C2605l c2605l = this.f9253g;
        c2605l.f9507c = iM12146Q + c2605l.f9508d;
        c2605l.f9506b = Math.abs(i11);
    }

    /* renamed from: f0 */
    public final void m12160f0(View view) {
        for (int i11 = this.f9247a - 1; i11 >= 0; i11--) {
            this.f9248b[i11].m12228u(view);
        }
    }

    /* renamed from: g0 */
    public final void m12161g0(RecyclerView.C2577s c2577s, C2605l c2605l) {
        if (!c2605l.f9505a || c2605l.f9513i) {
            return;
        }
        if (c2605l.f9506b == 0) {
            if (c2605l.f9509e == -1) {
                m12162h0(c2577s, c2605l.f9511g);
                return;
            } else {
                m12163i0(c2577s, c2605l.f9510f);
                return;
            }
        }
        if (c2605l.f9509e != -1) {
            int iM12150U = m12150U(c2605l.f9511g) - c2605l.f9511g;
            m12163i0(c2577s, iM12150U < 0 ? c2605l.f9510f : Math.min(iM12150U, c2605l.f9506b) + c2605l.f9510f);
        } else {
            int i11 = c2605l.f9510f;
            int iM12149T = i11 - m12149T(i11);
            m12162h0(c2577s, iM12149T < 0 ? c2605l.f9511g : c2605l.f9511g - Math.min(iM12149T, c2605l.f9506b));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return this.f9251e == 0 ? new C2589c(-2, -1) : new C2589c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C2589c(context, attributeSet);
    }

    /* renamed from: h0 */
    public final void m12162h0(RecyclerView.C2577s c2577s, int i11) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f9249c.mo12457g(childAt) < i11 || this.f9249c.mo12467q(childAt) < i11) {
                return;
            }
            C2589c c2589c = (C2589c) childAt.getLayoutParams();
            if (c2589c.f9296f) {
                for (int i12 = 0; i12 < this.f9247a; i12++) {
                    if (this.f9248b[i12].f9297a.size() == 1) {
                        return;
                    }
                }
                for (int i13 = 0; i13 < this.f9247a; i13++) {
                    this.f9248b[i13].m12226s();
                }
            } else if (c2589c.f9295e.f9297a.size() == 1) {
                return;
            } else {
                c2589c.f9295e.m12226s();
            }
            removeAndRecycleView(childAt, c2577s);
        }
    }

    /* renamed from: i0 */
    public final void m12163i0(RecyclerView.C2577s c2577s, int i11) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f9249c.mo12454d(childAt) > i11 || this.f9249c.mo12466p(childAt) > i11) {
                return;
            }
            C2589c c2589c = (C2589c) childAt.getLayoutParams();
            if (c2589c.f9296f) {
                for (int i12 = 0; i12 < this.f9247a; i12++) {
                    if (this.f9248b[i12].f9297a.size() == 1) {
                        return;
                    }
                }
                for (int i13 = 0; i13 < this.f9247a; i13++) {
                    this.f9248b[i13].m12227t();
                }
            } else if (c2589c.f9295e.f9297a.size() == 1) {
                return;
            } else {
                c2589c.f9295e.m12227t();
            }
            removeAndRecycleView(childAt, c2577s);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: isAutoMeasureEnabled */
    public boolean getIsAutoMeasureEnabled() {
        return this.f9260n != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: j0 */
    public final void m12164j0() {
        if (this.f9250d.mo12461k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            float fMo12455e = this.f9250d.mo12455e(childAt);
            if (fMo12455e >= fMax) {
                if (((C2589c) childAt.getLayoutParams()).m12206f()) {
                    fMo12455e = (fMo12455e * 1.0f) / this.f9247a;
                }
                fMax = Math.max(fMax, fMo12455e);
            }
        }
        int i12 = this.f9252f;
        int iRound = Math.round(fMax * this.f9247a);
        if (this.f9250d.mo12461k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f9250d.mo12464n());
        }
        m12172s0(iRound);
        if (this.f9252f == i12) {
            return;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            C2589c c2589c = (C2589c) childAt2.getLayoutParams();
            if (!c2589c.f9296f) {
                if (isLayoutRTL() && this.f9251e == 1) {
                    int i14 = this.f9247a;
                    int i15 = c2589c.f9295e.f9301e;
                    childAt2.offsetLeftAndRight(((-((i14 - 1) - i15)) * this.f9252f) - ((-((i14 - 1) - i15)) * i12));
                } else {
                    int i16 = c2589c.f9295e.f9301e;
                    int i17 = this.f9252f * i16;
                    int i18 = i16 * i12;
                    if (this.f9251e == 1) {
                        childAt2.offsetLeftAndRight(i17 - i18);
                    } else {
                        childAt2.offsetTopAndBottom(i17 - i18);
                    }
                }
            }
        }
    }

    /* renamed from: l0 */
    public final void m12165l0(int i11) {
        C2605l c2605l = this.f9253g;
        c2605l.f9509e = i11;
        c2605l.f9508d = this.f9255i != (i11 == -1) ? -1 : 1;
    }

    /* renamed from: m0 */
    public void mo12166m0(int i11) {
        assertNotInLayoutOrScroll(null);
        if (i11 != this.f9247a) {
            m12155Z();
            this.f9247a = i11;
            this.f9256j = new BitSet(this.f9247a);
            this.f9248b = new C2590d[this.f9247a];
            for (int i12 = 0; i12 < this.f9247a; i12++) {
                this.f9248b[i12] = new C2590d(i12);
            }
            requestLayout();
        }
    }

    /* renamed from: n0 */
    public final void m12167n0(int i11, int i12) {
        for (int i13 = 0; i13 < this.f9247a; i13++) {
            if (!this.f9248b[i13].f9297a.isEmpty()) {
                m12173t0(this.f9248b[i13], i11, i12);
            }
        }
    }

    /* renamed from: o0 */
    public final boolean m12168o0(RecyclerView.C2581w c2581w, C2588b c2588b) {
        c2588b.f9288a = this.f9261o ? m12143N(c2581w.m12074c()) : m12139J(c2581w.m12074c());
        c2588b.f9289b = Integer.MIN_VALUE;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i11) {
        super.offsetChildrenHorizontal(i11);
        for (int i12 = 0; i12 < this.f9247a; i12++) {
            this.f9248b[i12].m12225r(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i11) {
        super.offsetChildrenVertical(i11);
        for (int i12 = 0; i12 < this.f9247a; i12++) {
            this.f9248b[i12].m12225r(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f9259m.m12181b();
        for (int i11 = 0; i11 < this.f9247a; i11++) {
            this.f9248b[i11].m12212e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        removeCallbacks(this.f9270x);
        for (int i11 = 0; i11 < this.f9247a; i11++) {
            this.f9248b[i11].m12212e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        View viewFindContainingItemView;
        View viewM12220m;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        m12131k0();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i11);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        C2589c c2589c = (C2589c) viewFindContainingItemView.getLayoutParams();
        boolean z11 = c2589c.f9296f;
        C2590d c2590d = c2589c.f9295e;
        int iM12147R = iConvertFocusDirectionToLayoutDirection == 1 ? m12147R() : m12146Q();
        m12171r0(iM12147R, c2581w);
        m12165l0(iConvertFocusDirectionToLayoutDirection);
        C2605l c2605l = this.f9253g;
        c2605l.f9507c = c2605l.f9508d + iM12147R;
        c2605l.f9506b = (int) (this.f9249c.mo12464n() * 0.33333334f);
        C2605l c2605l2 = this.f9253g;
        c2605l2.f9512h = true;
        c2605l2.f9505a = false;
        m12138I(c2577s, c2605l2, c2581w);
        this.f9261o = this.f9255i;
        if (!z11 && (viewM12220m = c2590d.m12220m(iM12147R, iConvertFocusDirectionToLayoutDirection)) != null && viewM12220m != viewFindContainingItemView) {
            return viewM12220m;
        }
        if (m12158d0(iConvertFocusDirectionToLayoutDirection)) {
            for (int i12 = this.f9247a - 1; i12 >= 0; i12--) {
                View viewM12220m2 = this.f9248b[i12].m12220m(iM12147R, iConvertFocusDirectionToLayoutDirection);
                if (viewM12220m2 != null && viewM12220m2 != viewFindContainingItemView) {
                    return viewM12220m2;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f9247a; i13++) {
                View viewM12220m3 = this.f9248b[i13].m12220m(iM12147R, iConvertFocusDirectionToLayoutDirection);
                if (viewM12220m3 != null && viewM12220m3 != viewFindContainingItemView) {
                    return viewM12220m3;
                }
            }
        }
        boolean z12 = (this.f9254h ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z11) {
            View viewFindViewByPosition = findViewByPosition(z12 ? c2590d.m12213f() : c2590d.m12214g());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (m12158d0(iConvertFocusDirectionToLayoutDirection)) {
            for (int i14 = this.f9247a - 1; i14 >= 0; i14--) {
                if (i14 != c2590d.f9301e) {
                    View viewFindViewByPosition2 = findViewByPosition(z12 ? this.f9248b[i14].m12213f() : this.f9248b[i14].m12214g());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f9247a; i15++) {
                View viewFindViewByPosition3 = findViewByPosition(z12 ? this.f9248b[i15].m12213f() : this.f9248b[i15].m12214g());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewM12141L = m12141L(false);
            View viewM12140K = m12140K(false);
            if (viewM12141L == null || viewM12140K == null) {
                return;
            }
            int position = getPosition(viewM12141L);
            int position2 = getPosition(viewM12140K);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        m12153X(i11, i12, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f9259m.m12181b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        m12153X(i11, i12, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        m12153X(i11, i12, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12, Object obj) {
        m12153X(i11, i12, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        m12157c0(c2577s, c2581w, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w c2581w) {
        super.onLayoutCompleted(c2581w);
        this.f9257k = -1;
        this.f9258l = Integer.MIN_VALUE;
        this.f9263q = null;
        this.f9266t.m12204c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f9263q = savedState;
            if (this.f9257k != -1) {
                savedState.m12198a();
                this.f9263q.m12199b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        int iM12223p;
        int iMo12463m;
        int[] iArr;
        if (this.f9263q != null) {
            return new SavedState(this.f9263q);
        }
        SavedState savedState = new SavedState();
        savedState.f9284h = this.f9254h;
        savedState.f9285i = this.f9261o;
        savedState.f9286j = this.f9262p;
        LazySpanLookup lazySpanLookup = this.f9259m;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f9271a) == null) {
            savedState.f9281e = 0;
        } else {
            savedState.f9282f = iArr;
            savedState.f9281e = iArr.length;
            savedState.f9283g = lazySpanLookup.f9272b;
        }
        if (getChildCount() <= 0) {
            savedState.f9277a = -1;
            savedState.f9278b = -1;
            savedState.f9279c = 0;
            return savedState;
        }
        savedState.f9277a = this.f9261o ? m12147R() : m12146Q();
        savedState.f9278b = m12142M();
        int i11 = this.f9247a;
        savedState.f9279c = i11;
        savedState.f9280d = new int[i11];
        for (int i12 = 0; i12 < this.f9247a; i12++) {
            if (this.f9261o) {
                iM12223p = this.f9248b[i12].m12219l(Integer.MIN_VALUE);
                if (iM12223p != Integer.MIN_VALUE) {
                    iMo12463m = this.f9249c.mo12459i();
                    iM12223p -= iMo12463m;
                }
            } else {
                iM12223p = this.f9248b[i12].m12223p(Integer.MIN_VALUE);
                if (iM12223p != Integer.MIN_VALUE) {
                    iMo12463m = this.f9249c.mo12463m();
                    iM12223p -= iMo12463m;
                }
            }
            savedState.f9280d[i12] = iM12223p;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i11) {
        if (i11 == 0) {
            m12133A();
        }
    }

    /* renamed from: p0 */
    public boolean m12169p0(RecyclerView.C2581w c2581w, C2588b c2588b) {
        int i11;
        if (!c2581w.m12077f() && (i11 = this.f9257k) != -1) {
            if (i11 >= 0 && i11 < c2581w.m12074c()) {
                SavedState savedState = this.f9263q;
                if (savedState == null || savedState.f9277a == -1 || savedState.f9279c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f9257k);
                    if (viewFindViewByPosition != null) {
                        c2588b.f9288a = this.f9255i ? m12147R() : m12146Q();
                        if (this.f9258l != Integer.MIN_VALUE) {
                            if (c2588b.f9290c) {
                                c2588b.f9289b = (this.f9249c.mo12459i() - this.f9258l) - this.f9249c.mo12454d(viewFindViewByPosition);
                            } else {
                                c2588b.f9289b = (this.f9249c.mo12463m() + this.f9258l) - this.f9249c.mo12457g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f9249c.mo12455e(viewFindViewByPosition) > this.f9249c.mo12464n()) {
                            c2588b.f9289b = c2588b.f9290c ? this.f9249c.mo12459i() : this.f9249c.mo12463m();
                            return true;
                        }
                        int iMo12457g = this.f9249c.mo12457g(viewFindViewByPosition) - this.f9249c.mo12463m();
                        if (iMo12457g < 0) {
                            c2588b.f9289b = -iMo12457g;
                            return true;
                        }
                        int iMo12459i = this.f9249c.mo12459i() - this.f9249c.mo12454d(viewFindViewByPosition);
                        if (iMo12459i < 0) {
                            c2588b.f9289b = iMo12459i;
                            return true;
                        }
                        c2588b.f9289b = Integer.MIN_VALUE;
                    } else {
                        int i12 = this.f9257k;
                        c2588b.f9288a = i12;
                        int i13 = this.f9258l;
                        if (i13 == Integer.MIN_VALUE) {
                            c2588b.f9290c = m12179z(i12) == 1;
                            c2588b.m12202a();
                        } else {
                            c2588b.m12203b(i13);
                        }
                        c2588b.f9291d = true;
                    }
                } else {
                    c2588b.f9289b = Integer.MIN_VALUE;
                    c2588b.f9288a = this.f9257k;
                }
                return true;
            }
            this.f9257k = -1;
            this.f9258l = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: q0 */
    public void m12170q0(RecyclerView.C2581w c2581w, C2588b c2588b) {
        if (m12169p0(c2581w, c2588b) || m12168o0(c2581w, c2588b)) {
            return;
        }
        c2588b.m12202a();
        c2588b.f9288a = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12171r0(int r5, androidx.recyclerview.widget.RecyclerView.C2581w r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.l r0 = r4.f9253g
            r1 = 0
            r0.f9506b = r1
            r0.f9507c = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L2f
            int r6 = r6.m12075d()
            r0 = -1
            if (r6 == r0) goto L2f
            boolean r0 = r4.f9255i
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L26
            androidx.recyclerview.widget.s r5 = r4.f9249c
            int r5 = r5.mo12464n()
        L24:
            r6 = 0
            goto L31
        L26:
            androidx.recyclerview.widget.s r5 = r4.f9249c
            int r5 = r5.mo12464n()
            r6 = r5
            r5 = 0
            goto L31
        L2f:
            r5 = 0
            goto L24
        L31:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L4e
            androidx.recyclerview.widget.l r0 = r4.f9253g
            androidx.recyclerview.widget.s r3 = r4.f9249c
            int r3 = r3.mo12463m()
            int r3 = r3 - r6
            r0.f9510f = r3
            androidx.recyclerview.widget.l r6 = r4.f9253g
            androidx.recyclerview.widget.s r0 = r4.f9249c
            int r0 = r0.mo12459i()
            int r0 = r0 + r5
            r6.f9511g = r0
            goto L5e
        L4e:
            androidx.recyclerview.widget.l r0 = r4.f9253g
            androidx.recyclerview.widget.s r3 = r4.f9249c
            int r3 = r3.mo12458h()
            int r3 = r3 + r5
            r0.f9511g = r3
            androidx.recyclerview.widget.l r5 = r4.f9253g
            int r6 = -r6
            r5.f9510f = r6
        L5e:
            androidx.recyclerview.widget.l r5 = r4.f9253g
            r5.f9512h = r1
            r5.f9505a = r2
            androidx.recyclerview.widget.s r6 = r4.f9249c
            int r6 = r6.mo12461k()
            if (r6 != 0) goto L75
            androidx.recyclerview.widget.s r6 = r4.f9249c
            int r6 = r6.mo12458h()
            if (r6 != 0) goto L75
            r1 = 1
        L75:
            r5.f9513i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m12171r0(int, androidx.recyclerview.widget.RecyclerView$w):void");
    }

    /* renamed from: s0 */
    public void m12172s0(int i11) {
        this.f9252f = i11 / this.f9247a;
        this.f9264r = View.MeasureSpec.makeMeasureSpec(i11, this.f9250d.mo12461k());
    }

    public int scrollBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        m12159e0(i11, c2581w);
        int iM12138I = m12138I(c2577s, this.f9253g, c2581w);
        if (this.f9253g.f9506b >= iM12138I) {
            i11 = i11 < 0 ? -iM12138I : iM12138I;
        }
        this.f9249c.mo12468r(-i11);
        this.f9261o = this.f9255i;
        C2605l c2605l = this.f9253g;
        c2605l.f9506b = 0;
        m12161g0(c2577s, c2605l);
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        return scrollBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        SavedState savedState = this.f9263q;
        if (savedState != null && savedState.f9277a != i11) {
            savedState.m12198a();
        }
        this.f9257k = i11;
        this.f9258l = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        return scrollBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i11, int i12) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f9251e == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i12, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i11, (this.f9252f * this.f9247a) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i11, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i12, (this.f9252f * this.f9247a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i11 == this.f9251e) {
            return;
        }
        this.f9251e = i11;
        AbstractC2612s abstractC2612s = this.f9249c;
        this.f9249c = this.f9250d;
        this.f9250d = abstractC2612s;
        requestLayout();
    }

    public void setReverseLayout(boolean z11) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f9263q;
        if (savedState != null && savedState.f9284h != z11) {
            savedState.f9284h = z11;
        }
        this.f9254h = z11;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        C2606m c2606m = new C2606m(recyclerView.getContext());
        c2606m.m12064p(i11);
        startSmoothScroll(c2606m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.f9263q == null;
    }

    /* renamed from: t0 */
    public final void m12173t0(C2590d c2590d, int i11, int i12) {
        int iM12217j = c2590d.m12217j();
        if (i11 == -1) {
            if (c2590d.m12222o() + iM12217j <= i12) {
                this.f9256j.set(c2590d.f9301e, false);
            }
        } else if (c2590d.m12218k() - iM12217j >= i12) {
            this.f9256j.set(c2590d.f9301e, false);
        }
    }

    /* renamed from: u */
    public final void m12174u(View view) {
        for (int i11 = this.f9247a - 1; i11 >= 0; i11--) {
            this.f9248b[i11].m12208a(view);
        }
    }

    /* renamed from: v */
    public final void m12175v(C2588b c2588b) {
        SavedState savedState = this.f9263q;
        int i11 = savedState.f9279c;
        if (i11 > 0) {
            if (i11 == this.f9247a) {
                for (int i12 = 0; i12 < this.f9247a; i12++) {
                    this.f9248b[i12].m12212e();
                    SavedState savedState2 = this.f9263q;
                    int iMo12459i = savedState2.f9280d[i12];
                    if (iMo12459i != Integer.MIN_VALUE) {
                        iMo12459i += savedState2.f9285i ? this.f9249c.mo12459i() : this.f9249c.mo12463m();
                    }
                    this.f9248b[i12].m12229v(iMo12459i);
                }
            } else {
                savedState.m12199b();
                SavedState savedState3 = this.f9263q;
                savedState3.f9277a = savedState3.f9278b;
            }
        }
        SavedState savedState4 = this.f9263q;
        this.f9262p = savedState4.f9286j;
        setReverseLayout(savedState4.f9284h);
        m12131k0();
        SavedState savedState5 = this.f9263q;
        int i13 = savedState5.f9277a;
        if (i13 != -1) {
            this.f9257k = i13;
            c2588b.f9290c = savedState5.f9285i;
        } else {
            c2588b.f9290c = this.f9255i;
        }
        if (savedState5.f9281e > 1) {
            LazySpanLookup lazySpanLookup = this.f9259m;
            lazySpanLookup.f9271a = savedState5.f9282f;
            lazySpanLookup.f9272b = savedState5.f9283g;
        }
    }

    /* renamed from: w */
    public boolean m12176w() {
        int iM12219l = this.f9248b[0].m12219l(Integer.MIN_VALUE);
        for (int i11 = 1; i11 < this.f9247a; i11++) {
            if (this.f9248b[i11].m12219l(Integer.MIN_VALUE) != iM12219l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: x */
    public boolean m12177x() {
        int iM12223p = this.f9248b[0].m12223p(Integer.MIN_VALUE);
        for (int i11 = 1; i11 < this.f9247a; i11++) {
            if (this.f9248b[i11].m12223p(Integer.MIN_VALUE) != iM12223p) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: y */
    public final void m12178y(View view, C2589c c2589c, C2605l c2605l) {
        if (c2605l.f9509e == 1) {
            if (c2589c.f9296f) {
                m12174u(view);
                return;
            } else {
                c2589c.f9295e.m12208a(view);
                return;
            }
        }
        if (c2589c.f9296f) {
            m12160f0(view);
        } else {
            c2589c.f9295e.m12228u(view);
        }
    }

    /* renamed from: z */
    public final int m12179z(int i11) {
        if (getChildCount() == 0) {
            return this.f9255i ? 1 : -1;
        }
        return (i11 < m12146Q()) != this.f9255i ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C2589c((ViewGroup.MarginLayoutParams) layoutParams) : new C2589c(layoutParams);
    }

    public static class LazySpanLookup {

        /* renamed from: a */
        public int[] f9271a;

        /* renamed from: b */
        public List f9272b;

        /* renamed from: a */
        public void m12180a(FullSpanItem fullSpanItem) {
            if (this.f9272b == null) {
                this.f9272b = new ArrayList();
            }
            int size = this.f9272b.size();
            for (int i11 = 0; i11 < size; i11++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f9272b.get(i11);
                if (fullSpanItem2.f9273a == fullSpanItem.f9273a) {
                    this.f9272b.remove(i11);
                }
                if (fullSpanItem2.f9273a >= fullSpanItem.f9273a) {
                    this.f9272b.add(i11, fullSpanItem);
                    return;
                }
            }
            this.f9272b.add(fullSpanItem);
        }

        /* renamed from: b */
        public void m12181b() {
            int[] iArr = this.f9271a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f9272b = null;
        }

        /* renamed from: c */
        public void m12182c(int i11) {
            int[] iArr = this.f9271a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i11, 10) + 1];
                this.f9271a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i11 >= iArr.length) {
                int[] iArr3 = new int[m12194o(i11)];
                this.f9271a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f9271a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        public int m12183d(int i11) {
            List list = this.f9272b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f9272b.get(size)).f9273a >= i11) {
                        this.f9272b.remove(size);
                    }
                }
            }
            return m12187h(i11);
        }

        /* renamed from: e */
        public FullSpanItem m12184e(int i11, int i12, int i13, boolean z11) {
            List list = this.f9272b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f9272b.get(i14);
                int i15 = fullSpanItem.f9273a;
                if (i15 >= i12) {
                    return null;
                }
                if (i15 >= i11 && (i13 == 0 || fullSpanItem.f9274b == i13 || (z11 && fullSpanItem.f9276d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: f */
        public FullSpanItem m12185f(int i11) {
            List list = this.f9272b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f9272b.get(size);
                if (fullSpanItem.f9273a == i11) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: g */
        public int m12186g(int i11) {
            int[] iArr = this.f9271a;
            if (iArr == null || i11 >= iArr.length) {
                return -1;
            }
            return iArr[i11];
        }

        /* renamed from: h */
        public int m12187h(int i11) {
            int[] iArr = this.f9271a;
            if (iArr == null || i11 >= iArr.length) {
                return -1;
            }
            int iM12188i = m12188i(i11);
            if (iM12188i == -1) {
                int[] iArr2 = this.f9271a;
                Arrays.fill(iArr2, i11, iArr2.length, -1);
                return this.f9271a.length;
            }
            int iMin = Math.min(iM12188i + 1, this.f9271a.length);
            Arrays.fill(this.f9271a, i11, iMin, -1);
            return iMin;
        }

        /* renamed from: i */
        public final int m12188i(int i11) {
            if (this.f9272b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM12185f = m12185f(i11);
            if (fullSpanItemM12185f != null) {
                this.f9272b.remove(fullSpanItemM12185f);
            }
            int size = this.f9272b.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    i12 = -1;
                    break;
                }
                if (((FullSpanItem) this.f9272b.get(i12)).f9273a >= i11) {
                    break;
                }
                i12++;
            }
            if (i12 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f9272b.get(i12);
            this.f9272b.remove(i12);
            return fullSpanItem.f9273a;
        }

        /* renamed from: j */
        public void m12189j(int i11, int i12) {
            int[] iArr = this.f9271a;
            if (iArr == null || i11 >= iArr.length) {
                return;
            }
            int i13 = i11 + i12;
            m12182c(i13);
            int[] iArr2 = this.f9271a;
            System.arraycopy(iArr2, i11, iArr2, i13, (iArr2.length - i11) - i12);
            Arrays.fill(this.f9271a, i11, i13, -1);
            m12191l(i11, i12);
        }

        /* renamed from: k */
        public void m12190k(int i11, int i12) {
            int[] iArr = this.f9271a;
            if (iArr == null || i11 >= iArr.length) {
                return;
            }
            int i13 = i11 + i12;
            m12182c(i13);
            int[] iArr2 = this.f9271a;
            System.arraycopy(iArr2, i13, iArr2, i11, (iArr2.length - i11) - i12);
            int[] iArr3 = this.f9271a;
            Arrays.fill(iArr3, iArr3.length - i12, iArr3.length, -1);
            m12192m(i11, i12);
        }

        /* renamed from: l */
        public final void m12191l(int i11, int i12) {
            List list = this.f9272b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f9272b.get(size);
                int i13 = fullSpanItem.f9273a;
                if (i13 >= i11) {
                    fullSpanItem.f9273a = i13 + i12;
                }
            }
        }

        /* renamed from: m */
        public final void m12192m(int i11, int i12) {
            List list = this.f9272b;
            if (list == null) {
                return;
            }
            int i13 = i11 + i12;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f9272b.get(size);
                int i14 = fullSpanItem.f9273a;
                if (i14 >= i11) {
                    if (i14 < i13) {
                        this.f9272b.remove(size);
                    } else {
                        fullSpanItem.f9273a = i14 - i12;
                    }
                }
            }
        }

        /* renamed from: n */
        public void m12193n(int i11, C2590d c2590d) {
            m12182c(i11);
            this.f9271a[i11] = c2590d.f9301e;
        }

        /* renamed from: o */
        public int m12194o(int i11) {
            int length = this.f9271a.length;
            while (length <= i11) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new C2585a();

            /* renamed from: a */
            public int f9273a;

            /* renamed from: b */
            public int f9274b;

            /* renamed from: c */
            public int[] f9275c;

            /* renamed from: d */
            public boolean f9276d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$a */
            public class C2585a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i11) {
                    return new FullSpanItem[i11];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.f9273a = parcel.readInt();
                this.f9274b = parcel.readInt();
                this.f9276d = parcel.readInt() == 1;
                int i11 = parcel.readInt();
                if (i11 > 0) {
                    int[] iArr = new int[i11];
                    this.f9275c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* renamed from: a */
            public int m12195a(int i11) {
                int[] iArr = this.f9275c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i11];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f9273a + ", mGapDir=" + this.f9274b + ", mHasUnwantedGapAfter=" + this.f9276d + ", mGapPerSpan=" + Arrays.toString(this.f9275c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i11) {
                parcel.writeInt(this.f9273a);
                parcel.writeInt(this.f9274b);
                parcel.writeInt(this.f9276d ? 1 : 0);
                int[] iArr = this.f9275c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f9275c);
                }
            }

            public FullSpanItem() {
            }
        }
    }
}
