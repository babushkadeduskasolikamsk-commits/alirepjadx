package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;
import p176e3.C14124c;
import p256h3.AbstractC15026a;
import p256h3.AbstractC15027b;
import p256h3.AbstractC15028c;
import p598s2.C21374c;
import p613t2.AbstractC21672a;

/* loaded from: classes3.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: L */
    public static final int[] f6909L = {R.attr.colorPrimaryDark};

    /* renamed from: M */
    public static final int[] f6910M = {R.attr.layout_gravity};

    /* renamed from: N */
    public static final boolean f6911N;

    /* renamed from: O */
    public static final boolean f6912O;

    /* renamed from: P */
    public static boolean f6913P;

    /* renamed from: A */
    public CharSequence f6914A;

    /* renamed from: B */
    public Object f6915B;

    /* renamed from: C */
    public boolean f6916C;

    /* renamed from: D */
    public Drawable f6917D;

    /* renamed from: E */
    public Drawable f6918E;

    /* renamed from: F */
    public Drawable f6919F;

    /* renamed from: G */
    public Drawable f6920G;

    /* renamed from: H */
    public final ArrayList f6921H;

    /* renamed from: I */
    public Rect f6922I;

    /* renamed from: J */
    public Matrix f6923J;

    /* renamed from: K */
    public final InterfaceC0082b0 f6924K;

    /* renamed from: a */
    public final C1945d f6925a;

    /* renamed from: b */
    public float f6926b;

    /* renamed from: c */
    public int f6927c;

    /* renamed from: d */
    public int f6928d;

    /* renamed from: e */
    public float f6929e;

    /* renamed from: f */
    public Paint f6930f;

    /* renamed from: g */
    public final C14124c f6931g;

    /* renamed from: h */
    public final C14124c f6932h;

    /* renamed from: i */
    public final C1949h f6933i;

    /* renamed from: j */
    public final C1949h f6934j;

    /* renamed from: k */
    public int f6935k;

    /* renamed from: l */
    public boolean f6936l;

    /* renamed from: m */
    public boolean f6937m;

    /* renamed from: n */
    public int f6938n;

    /* renamed from: o */
    public int f6939o;

    /* renamed from: p */
    public int f6940p;

    /* renamed from: q */
    public int f6941q;

    /* renamed from: r */
    public boolean f6942r;

    /* renamed from: s */
    public InterfaceC1946e f6943s;

    /* renamed from: t */
    public List f6944t;

    /* renamed from: u */
    public float f6945u;

    /* renamed from: v */
    public float f6946v;

    /* renamed from: w */
    public Drawable f6947w;

    /* renamed from: x */
    public Drawable f6948x;

    /* renamed from: y */
    public Drawable f6949y;

    /* renamed from: z */
    public CharSequence f6950z;

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    public class C1942a implements InterfaceC0082b0 {
        public C1942a() {
        }

        @Override // p007a3.InterfaceC0082b0
        /* renamed from: a */
        public boolean mo229a(View view, InterfaceC0082b0.a aVar) {
            if (!DrawerLayout.this.m9105A(view) || DrawerLayout.this.m9138p(view) == 2) {
                return false;
            }
            DrawerLayout.this.m9126d(view);
            return true;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    public class ViewOnApplyWindowInsetsListenerC1943b implements View.OnApplyWindowInsetsListener {
        public ViewOnApplyWindowInsetsListenerC1943b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m9117M(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    public class C1944c extends C1665a {

        /* renamed from: d */
        public final Rect f6958d = new Rect();

        public C1944c() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: a */
        public boolean mo7526a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo7526a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM9136n = DrawerLayout.this.m9136n();
            if (viewM9136n == null) {
                return true;
            }
            CharSequence charSequenceM9139q = DrawerLayout.this.m9139q(DrawerLayout.this.m9140r(viewM9136n));
            if (charSequenceM9139q == null) {
                return true;
            }
            text.add(charSequenceM9139q);
            return true;
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7530f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            if (DrawerLayout.f6911N) {
                super.mo7531g(view, c0105y);
            } else {
                C0105y c0105yM254b0 = C0105y.m254b0(c0105y);
                super.mo7531g(view, c0105yM254b0);
                c0105y.m287O0(view);
                Object objM7223O = ViewCompat.m7223O(view);
                if (objM7223O instanceof View) {
                    c0105y.m271G0((View) objM7223O);
                }
                m9150o(c0105y, c0105yM254b0);
                c0105yM254b0.m312e0();
                m9149n(c0105y, (ViewGroup) view);
            }
            c0105y.m331o0("androidx.drawerlayout.widget.DrawerLayout");
            c0105y.m346w0(false);
            c0105y.m348x0(false);
            c0105y.m314f0(C0105y.a.f175e);
            c0105y.m314f0(C0105y.a.f176f);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: i */
        public boolean mo7533i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f6911N || DrawerLayout.m9104y(view)) {
                return super.mo7533i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: n */
        public final void m9149n(C0105y c0105y, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (DrawerLayout.m9104y(childAt)) {
                    c0105y.m308c(childAt);
                }
            }
        }

        /* renamed from: o */
        public final void m9150o(C0105y c0105y, C0105y c0105y2) {
            Rect rect = this.f6958d;
            c0105y2.m328n(rect);
            c0105y.m323k0(rect);
            c0105y.m299U0(c0105y2.m305Z());
            c0105y.m267E0(c0105y2.m351z());
            c0105y.m331o0(c0105y2.m334q());
            c0105y.m338s0(c0105y2.m339t());
            c0105y.m342u0(c0105y2.m286O());
            c0105y.m348x0(c0105y2.m290Q());
            c0105y.m318h0(c0105y2.m276J());
            c0105y.m283M0(c0105y2.m302W());
            c0105y.m306a(c0105y2.m322k());
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    public static final class C1945d extends C1665a {
        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            if (DrawerLayout.m9104y(view)) {
                return;
            }
            c0105y.m271G0(null);
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    public interface InterfaceC1946e {
        /* renamed from: a */
        void mo9151a(View view);

        /* renamed from: b */
        void mo9152b(View view);

        /* renamed from: c */
        void mo9153c(int i11);

        /* renamed from: d */
        void mo9154d(View view, float f11);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$g */
    public static abstract class AbstractC1948g implements InterfaceC1946e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC1946e
        /* renamed from: c */
        public void mo9153c(int i11) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC1946e
        /* renamed from: d */
        public void mo9154d(View view, float f11) {
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    public class C1949h extends C14124c.c {

        /* renamed from: a */
        public final int f6964a;

        /* renamed from: b */
        public C14124c f6965b;

        /* renamed from: c */
        public final Runnable f6966c = new a();

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1949h.this.m9167o();
            }
        }

        public C1949h(int i11) {
            this.f6964a = i11;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: a */
        public int mo9155a(View view, int i11, int i12) {
            if (DrawerLayout.this.m9125c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i11, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i11, width));
        }

        @Override // p176e3.C14124c.c
        /* renamed from: b */
        public int mo9156b(View view, int i11, int i12) {
            return view.getTop();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: d */
        public int mo9157d(View view) {
            if (DrawerLayout.this.m9106B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: f */
        public void mo9158f(int i11, int i12) {
            View viewM9134l = (i11 & 1) == 1 ? DrawerLayout.this.m9134l(3) : DrawerLayout.this.m9134l(5);
            if (viewM9134l == null || DrawerLayout.this.m9138p(viewM9134l) != 0) {
                return;
            }
            this.f6965b.m49976c(viewM9134l, i12);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: g */
        public boolean mo9159g(int i11) {
            return false;
        }

        @Override // p176e3.C14124c.c
        /* renamed from: h */
        public void mo9160h(int i11, int i12) {
            DrawerLayout.this.postDelayed(this.f6966c, 160L);
        }

        @Override // p176e3.C14124c.c
        /* renamed from: i */
        public void mo9161i(View view, int i11) {
            ((C1947f) view.getLayoutParams()).f6962c = false;
            m9166n();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: j */
        public void mo9162j(int i11) {
            DrawerLayout.this.m9122R(i11, this.f6965b.m49994w());
        }

        @Override // p176e3.C14124c.c
        /* renamed from: k */
        public void mo9163k(View view, int i11, int i12, int i13, int i14) {
            float width = (DrawerLayout.this.m9125c(view, 3) ? i11 + r3 : DrawerLayout.this.getWidth() - i11) / view.getWidth();
            DrawerLayout.this.m9119O(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: l */
        public void mo9164l(View view, float f11, float f12) {
            int i11;
            float fM9141s = DrawerLayout.this.m9141s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m9125c(view, 3)) {
                i11 = (f11 > 0.0f || (f11 == 0.0f && fM9141s > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f11 < 0.0f || (f11 == 0.0f && fM9141s > 0.5f)) {
                    width2 -= width;
                }
                i11 = width2;
            }
            this.f6965b.m49970P(i11, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p176e3.C14124c.c
        /* renamed from: m */
        public boolean mo9165m(View view, int i11) {
            return DrawerLayout.this.m9106B(view) && DrawerLayout.this.m9125c(view, this.f6964a) && DrawerLayout.this.m9138p(view) == 0;
        }

        /* renamed from: n */
        public final void m9166n() {
            View viewM9134l = DrawerLayout.this.m9134l(this.f6964a == 3 ? 5 : 3);
            if (viewM9134l != null) {
                DrawerLayout.this.m9126d(viewM9134l);
            }
        }

        /* renamed from: o */
        public void m9167o() {
            View viewM9134l;
            int width;
            int iM49996y = this.f6965b.m49996y();
            boolean z11 = this.f6964a == 3;
            if (z11) {
                viewM9134l = DrawerLayout.this.m9134l(3);
                width = (viewM9134l != null ? -viewM9134l.getWidth() : 0) + iM49996y;
            } else {
                viewM9134l = DrawerLayout.this.m9134l(5);
                width = DrawerLayout.this.getWidth() - iM49996y;
            }
            if (viewM9134l != null) {
                if (((!z11 || viewM9134l.getLeft() >= width) && (z11 || viewM9134l.getLeft() <= width)) || DrawerLayout.this.m9138p(viewM9134l) != 0) {
                    return;
                }
                C1947f c1947f = (C1947f) viewM9134l.getLayoutParams();
                this.f6965b.m49972R(viewM9134l, width, viewM9134l.getTop());
                c1947f.f6962c = true;
                DrawerLayout.this.invalidate();
                m9166n();
                DrawerLayout.this.m9124b();
            }
        }

        /* renamed from: p */
        public void m9168p() {
            DrawerLayout.this.removeCallbacks(this.f6966c);
        }

        /* renamed from: q */
        public void m9169q(C14124c c14124c) {
            this.f6965b = c14124c;
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f6911N = true;
        f6912O = true;
        f6913P = i11 >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC15026a.f44438a);
    }

    /* renamed from: u */
    public static String m9102u(int i11) {
        return (i11 & 3) == 3 ? "LEFT" : (i11 & 5) == 5 ? "RIGHT" : Integer.toHexString(i11);
    }

    /* renamed from: v */
    public static boolean m9103v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: y */
    public static boolean m9104y(View view) {
        return (ViewCompat.m7205F(view) == 4 || ViewCompat.m7205F(view) == 2) ? false : true;
    }

    /* renamed from: A */
    public boolean m9105A(View view) {
        if (m9106B(view)) {
            return (((C1947f) view.getLayoutParams()).f6963d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: B */
    public boolean m9106B(View view) {
        int iM7584b = AbstractC1676f.m7584b(((C1947f) view.getLayoutParams()).f6960a, ViewCompat.m7209H(view));
        return ((iM7584b & 3) == 0 && (iM7584b & 5) == 0) ? false : true;
    }

    /* renamed from: C */
    public boolean m9107C(View view) {
        if (m9106B(view)) {
            return ((C1947f) view.getLayoutParams()).f6961b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: D */
    public final boolean m9108D(float f11, float f12, View view) {
        if (this.f6922I == null) {
            this.f6922I = new Rect();
        }
        view.getHitRect(this.f6922I);
        return this.f6922I.contains((int) f11, (int) f12);
    }

    /* renamed from: E */
    public final void m9109E(Drawable drawable, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (drawable == null || !AbstractC21672a.m69437h(drawable)) {
            return;
        }
        AbstractC21672a.m69442m(drawable, i11);
    }

    /* renamed from: F */
    public void m9110F(View view, float f11) {
        float fM9141s = m9141s(view);
        float width = view.getWidth();
        int i11 = ((int) (width * f11)) - ((int) (fM9141s * width));
        if (!m9125c(view, 3)) {
            i11 = -i11;
        }
        view.offsetLeftAndRight(i11);
        m9119O(view, f11);
    }

    /* renamed from: G */
    public void m9111G(View view) {
        m9112H(view, true);
    }

    /* renamed from: H */
    public void m9112H(View view, boolean z11) {
        if (!m9106B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C1947f c1947f = (C1947f) view.getLayoutParams();
        if (this.f6937m) {
            c1947f.f6961b = 1.0f;
            c1947f.f6963d = 1;
            m9121Q(view, true);
            m9120P(view);
        } else if (z11) {
            c1947f.f6963d |= 2;
            if (m9125c(view, 3)) {
                this.f6931g.m49972R(view, 0, view.getTop());
            } else {
                this.f6932h.m49972R(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m9110F(view, 1.0f);
            m9122R(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: I */
    public void m9113I(InterfaceC1946e interfaceC1946e) {
        List list;
        if (interfaceC1946e == null || (list = this.f6944t) == null) {
            return;
        }
        list.remove(interfaceC1946e);
    }

    /* renamed from: J */
    public final Drawable m9114J() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM7209H = ViewCompat.m7209H(this);
        if (iM7209H == 0) {
            Drawable drawable = this.f6917D;
            if (drawable != null) {
                m9109E(drawable, iM7209H);
                return this.f6917D;
            }
        } else {
            Drawable drawable2 = this.f6918E;
            if (drawable2 != null) {
                m9109E(drawable2, iM7209H);
                return this.f6918E;
            }
        }
        return this.f6919F;
    }

    /* renamed from: K */
    public final Drawable m9115K() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM7209H = ViewCompat.m7209H(this);
        if (iM7209H == 0) {
            Drawable drawable = this.f6918E;
            if (drawable != null) {
                m9109E(drawable, iM7209H);
                return this.f6918E;
            }
        } else {
            Drawable drawable2 = this.f6917D;
            if (drawable2 != null) {
                m9109E(drawable2, iM7209H);
                return this.f6917D;
            }
        }
        return this.f6920G;
    }

    /* renamed from: L */
    public final void m9116L() {
        if (f6912O) {
            return;
        }
        this.f6948x = m9114J();
        this.f6949y = m9115K();
    }

    /* renamed from: M */
    public void m9117M(Object obj, boolean z11) {
        this.f6915B = obj;
        this.f6916C = z11;
        setWillNotDraw(!z11 && getBackground() == null);
        requestLayout();
    }

    /* renamed from: N */
    public void m9118N(int i11, int i12) {
        View viewM9134l;
        int iM7584b = AbstractC1676f.m7584b(i12, ViewCompat.m7209H(this));
        if (i12 == 3) {
            this.f6938n = i11;
        } else if (i12 == 5) {
            this.f6939o = i11;
        } else if (i12 == 8388611) {
            this.f6940p = i11;
        } else if (i12 == 8388613) {
            this.f6941q = i11;
        }
        if (i11 != 0) {
            (iM7584b == 3 ? this.f6931g : this.f6932h).m49975b();
        }
        if (i11 != 1) {
            if (i11 == 2 && (viewM9134l = m9134l(iM7584b)) != null) {
                m9111G(viewM9134l);
                return;
            }
            return;
        }
        View viewM9134l2 = m9134l(iM7584b);
        if (viewM9134l2 != null) {
            m9126d(viewM9134l2);
        }
    }

    /* renamed from: O */
    public void m9119O(View view, float f11) {
        C1947f c1947f = (C1947f) view.getLayoutParams();
        if (f11 == c1947f.f6961b) {
            return;
        }
        c1947f.f6961b = f11;
        m9132j(view, f11);
    }

    /* renamed from: P */
    public final void m9120P(View view) {
        C0105y.a aVar = C0105y.a.f195y;
        ViewCompat.m7290s0(view, aVar.m354b());
        if (!m9105A(view) || m9138p(view) == 2) {
            return;
        }
        ViewCompat.m7294u0(view, aVar, null, this.f6924K);
    }

    /* renamed from: Q */
    public final void m9121Q(View view, boolean z11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((z11 || m9106B(childAt)) && !(z11 && childAt == view)) {
                ViewCompat.m7220M0(childAt, 4);
            } else {
                ViewCompat.m7220M0(childAt, 1);
            }
        }
    }

    /* renamed from: R */
    public void m9122R(int i11, View view) {
        int i12;
        int iM49956B = this.f6931g.m49956B();
        int iM49956B2 = this.f6932h.m49956B();
        if (iM49956B == 1 || iM49956B2 == 1) {
            i12 = 1;
        } else {
            i12 = 2;
            if (iM49956B != 2 && iM49956B2 != 2) {
                i12 = 0;
            }
        }
        if (view != null && i11 == 0) {
            float f11 = ((C1947f) view.getLayoutParams()).f6961b;
            if (f11 == 0.0f) {
                m9130h(view);
            } else if (f11 == 1.0f) {
                m9131i(view);
            }
        }
        if (i12 != this.f6935k) {
            this.f6935k = i12;
            List list = this.f6944t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((InterfaceC1946e) this.f6944t.get(size)).mo9153c(i12);
                }
            }
        }
    }

    /* renamed from: a */
    public void m9123a(InterfaceC1946e interfaceC1946e) {
        if (interfaceC1946e == null) {
            return;
        }
        if (this.f6944t == null) {
            this.f6944t = new ArrayList();
        }
        this.f6944t.add(interfaceC1946e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i11, int i12) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (!m9106B(childAt)) {
                this.f6921H.add(childAt);
            } else if (m9105A(childAt)) {
                childAt.addFocusables(arrayList, i11, i12);
                z11 = true;
            }
        }
        if (!z11) {
            int size = this.f6921H.size();
            for (int i14 = 0; i14 < size; i14++) {
                View view = (View) this.f6921H.get(i14);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i11, i12);
                }
            }
        }
        this.f6921H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        if (m9135m() != null || m9106B(view)) {
            ViewCompat.m7220M0(view, 4);
        } else {
            ViewCompat.m7220M0(view, 1);
        }
        if (f6911N) {
            return;
        }
        ViewCompat.m7196A0(view, this.f6925a);
    }

    /* renamed from: b */
    public void m9124b() {
        if (this.f6942r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            getChildAt(i11).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f6942r = true;
    }

    /* renamed from: c */
    public boolean m9125c(View view, int i11) {
        return (m9140r(view) & i11) == i11;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1947f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < childCount; i11++) {
            fMax = Math.max(fMax, ((C1947f) getChildAt(i11).getLayoutParams()).f6961b);
        }
        this.f6929e = fMax;
        boolean zM49987n = this.f6931g.m49987n(true);
        boolean zM49987n2 = this.f6932h.m49987n(true);
        if (zM49987n || zM49987n2) {
            ViewCompat.m7284p0(this);
        }
    }

    /* renamed from: d */
    public void m9126d(View view) {
        m9127e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f6929e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            View childAt = getChildAt(i11);
            if (m9108D(x11, y11, childAt) && !m9145z(childAt) && m9133k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        int height = getHeight();
        boolean zM9145z = m9145z(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i11 = 0;
        if (zM9145z) {
            int childCount = getChildCount();
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt != view && childAt.getVisibility() == 0 && m9103v(childAt) && m9106B(childAt) && childAt.getHeight() >= height) {
                    if (m9125c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i12) {
                            i12 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i12, 0, width, getHeight());
            i11 = i12;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j11);
        canvas.restoreToCount(iSave);
        float f11 = this.f6929e;
        if (f11 > 0.0f && zM9145z) {
            this.f6930f.setColor((this.f6928d & 16777215) | (((int) ((((-16777216) & r14) >>> 24) * f11)) << 24));
            canvas.drawRect(i11, 0.0f, width, getHeight(), this.f6930f);
            return zDrawChild;
        }
        if (this.f6948x != null && m9125c(view, 3)) {
            int intrinsicWidth = this.f6948x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f6931g.m49996y(), 1.0f));
            this.f6948x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f6948x.setAlpha((int) (fMax * 255.0f));
            this.f6948x.draw(canvas);
            return zDrawChild;
        }
        if (this.f6949y != null && m9125c(view, 5)) {
            int intrinsicWidth2 = this.f6949y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f6932h.m49996y(), 1.0f));
            this.f6949y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f6949y.setAlpha((int) (fMax2 * 255.0f));
            this.f6949y.draw(canvas);
        }
        return zDrawChild;
    }

    /* renamed from: e */
    public void m9127e(View view, boolean z11) {
        if (!m9106B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C1947f c1947f = (C1947f) view.getLayoutParams();
        if (this.f6937m) {
            c1947f.f6961b = 0.0f;
            c1947f.f6963d = 0;
        } else if (z11) {
            c1947f.f6963d |= 4;
            if (m9125c(view, 3)) {
                this.f6931g.m49972R(view, -view.getWidth(), view.getTop());
            } else {
                this.f6932h.m49972R(view, getWidth(), view.getTop());
            }
        } else {
            m9110F(view, 0.0f);
            m9122R(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m9128f() {
        m9129g(false);
    }

    /* renamed from: g */
    public void m9129g(boolean z11) {
        int childCount = getChildCount();
        boolean zM49972R = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C1947f c1947f = (C1947f) childAt.getLayoutParams();
            if (m9106B(childAt) && (!z11 || c1947f.f6962c)) {
                zM49972R |= m9125c(childAt, 3) ? this.f6931g.m49972R(childAt, -childAt.getWidth(), childAt.getTop()) : this.f6932h.m49972R(childAt, getWidth(), childAt.getTop());
                c1947f.f6962c = false;
            }
        }
        this.f6933i.m9168p();
        this.f6934j.m9168p();
        if (zM49972R) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1947f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1947f ? new C1947f((C1947f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1947f((ViewGroup.MarginLayoutParams) layoutParams) : new C1947f(layoutParams);
    }

    public float getDrawerElevation() {
        if (f6912O) {
            return this.f6926b;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f6947w;
    }

    /* renamed from: h */
    public void m9130h(View view) {
        View rootView;
        C1947f c1947f = (C1947f) view.getLayoutParams();
        if ((c1947f.f6963d & 1) == 1) {
            c1947f.f6963d = 0;
            List list = this.f6944t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((InterfaceC1946e) this.f6944t.get(size)).mo9152b(view);
                }
            }
            m9121Q(view, false);
            m9120P(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: i */
    public void m9131i(View view) {
        C1947f c1947f = (C1947f) view.getLayoutParams();
        if ((c1947f.f6963d & 1) == 0) {
            c1947f.f6963d = 1;
            List list = this.f6944t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((InterfaceC1946e) this.f6944t.get(size)).mo9151a(view);
                }
            }
            m9121Q(view, true);
            m9120P(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: j */
    public void m9132j(View view, float f11) {
        List list = this.f6944t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((InterfaceC1946e) this.f6944t.get(size)).mo9154d(view, f11);
            }
        }
    }

    /* renamed from: k */
    public final boolean m9133k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM9142t = m9142t(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM9142t);
            motionEventM9142t.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* renamed from: l */
    public View m9134l(int i11) {
        int iM7584b = AbstractC1676f.m7584b(i11, ViewCompat.m7209H(this)) & 7;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if ((m9140r(childAt) & 7) == iM7584b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    public View m9135m() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((((C1947f) childAt.getLayoutParams()).f6963d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    public View m9136n() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (m9106B(childAt) && m9107C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: o */
    public int m9137o(int i11) {
        int iM7209H = ViewCompat.m7209H(this);
        if (i11 == 3) {
            int i12 = this.f6938n;
            if (i12 != 3) {
                return i12;
            }
            int i13 = iM7209H == 0 ? this.f6940p : this.f6941q;
            if (i13 != 3) {
                return i13;
            }
            return 0;
        }
        if (i11 == 5) {
            int i14 = this.f6939o;
            if (i14 != 3) {
                return i14;
            }
            int i15 = iM7209H == 0 ? this.f6941q : this.f6940p;
            if (i15 != 3) {
                return i15;
            }
            return 0;
        }
        if (i11 == 8388611) {
            int i16 = this.f6940p;
            if (i16 != 3) {
                return i16;
            }
            int i17 = iM7209H == 0 ? this.f6938n : this.f6939o;
            if (i17 != 3) {
                return i17;
            }
            return 0;
        }
        if (i11 != 8388613) {
            return 0;
        }
        int i18 = this.f6941q;
        if (i18 != 3) {
            return i18;
        }
        int i19 = iM7209H == 0 ? this.f6939o : this.f6938n;
        if (i19 != 3) {
            return i19;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6937m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6937m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f6916C || this.f6947w == null) {
            return;
        }
        Object obj = this.f6915B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f6947w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f6947w.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            e3.c r1 = r6.f6931g
            boolean r1 = r1.m49971Q(r7)
            e3.c r2 = r6.f6932h
            boolean r2 = r2.m49971Q(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            e3.c r7 = r6.f6931g
            boolean r7 = r7.m49978e(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f6933i
            r7.m9168p()
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f6934j
            r7.m9168p()
            goto L36
        L31:
            r6.m9129g(r2)
            r6.f6942r = r3
        L36:
            r7 = 0
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f6945u = r0
            r6.f6946v = r7
            float r4 = r6.f6929e
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            e3.c r4 = r6.f6931g
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.m49992u(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.m9145z(r7)
            if (r7 == 0) goto L5d
            r7 = 1
            goto L5e
        L5d:
            r7 = 0
        L5e:
            r6.f6942r = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.m9143w()
            if (r7 != 0) goto L70
            boolean r7 = r6.f6942r
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 != 4 || !m9144x()) {
            return super.onKeyDown(i11, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 != 4) {
            return super.onKeyUp(i11, keyEvent);
        }
        View viewM9136n = m9136n();
        if (viewM9136n != null && m9138p(viewM9136n) == 0) {
            m9128f();
        }
        return viewM9136n != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        WindowInsets rootWindowInsets;
        float f11;
        int i15;
        this.f6936l = true;
        int i16 = i13 - i11;
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C1947f c1947f = (C1947f) childAt.getLayoutParams();
                if (m9145z(childAt)) {
                    int i18 = ((ViewGroup.MarginLayoutParams) c1947f).leftMargin;
                    childAt.layout(i18, ((ViewGroup.MarginLayoutParams) c1947f).topMargin, childAt.getMeasuredWidth() + i18, ((ViewGroup.MarginLayoutParams) c1947f).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m9125c(childAt, 3)) {
                        float f12 = measuredWidth;
                        i15 = (-measuredWidth) + ((int) (c1947f.f6961b * f12));
                        f11 = (measuredWidth + i15) / f12;
                    } else {
                        float f13 = measuredWidth;
                        f11 = (i16 - r11) / f13;
                        i15 = i16 - ((int) (c1947f.f6961b * f13));
                    }
                    boolean z12 = f11 != c1947f.f6961b;
                    int i19 = c1947f.f6960a & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
                    if (i19 == 16) {
                        int i21 = i14 - i12;
                        int i22 = (i21 - measuredHeight) / 2;
                        int i23 = ((ViewGroup.MarginLayoutParams) c1947f).topMargin;
                        if (i22 < i23) {
                            i22 = i23;
                        } else {
                            int i24 = i22 + measuredHeight;
                            int i25 = ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin;
                            if (i24 > i21 - i25) {
                                i22 = (i21 - i25) - measuredHeight;
                            }
                        }
                        childAt.layout(i15, i22, measuredWidth + i15, measuredHeight + i22);
                    } else if (i19 != 80) {
                        int i26 = ((ViewGroup.MarginLayoutParams) c1947f).topMargin;
                        childAt.layout(i15, i26, measuredWidth + i15, measuredHeight + i26);
                    } else {
                        int i27 = i14 - i12;
                        childAt.layout(i15, (i27 - ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i15, i27 - ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin);
                    }
                    if (z12) {
                        m9119O(childAt, f11);
                    }
                    int i28 = c1947f.f6961b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i28) {
                        childAt.setVisibility(i28);
                    }
                }
            }
        }
        if (f6913P && (rootWindowInsets = getRootWindowInsets()) != null) {
            C21374c c21374cM7462h = WindowInsetsCompat.m7453x(rootWindowInsets).m7462h();
            C14124c c14124c = this.f6931g;
            c14124c.m49967M(Math.max(c14124c.m49995x(), c21374cM7462h.f63316a));
            C14124c c14124c2 = this.f6932h;
            c14124c2.m49967M(Math.max(c14124c2.m49995x(), c21374cM7462h.f63318c));
        }
        this.f6936l = false;
        this.f6937m = false;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z11 = this.f6915B != null && ViewCompat.m7203E(this);
        int iM7209H = ViewCompat.m7209H(this);
        int childCount = getChildCount();
        boolean z12 = false;
        boolean z13 = false;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C1947f c1947f = (C1947f) childAt.getLayoutParams();
                if (z11) {
                    int iM7584b = AbstractC1676f.m7584b(c1947f.f6960a, iM7209H);
                    if (ViewCompat.m7203E(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f6915B;
                        if (iM7584b == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM7584b == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f6915B;
                        if (iM7584b == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM7584b == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c1947f).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c1947f).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c1947f).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m9145z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c1947f).leftMargin) - ((ViewGroup.MarginLayoutParams) c1947f).rightMargin, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c1947f).topMargin) - ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin, UCCore.VERIFY_POLICY_QUICK));
                } else {
                    if (!m9106B(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i13 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f6912O) {
                        float fM7197B = ViewCompat.m7197B(childAt);
                        float f11 = this.f6926b;
                        if (fM7197B != f11) {
                            ViewCompat.m7214J0(childAt, f11);
                        }
                    }
                    int iM9140r = m9140r(childAt) & 7;
                    boolean z14 = iM9140r == 3;
                    if ((z14 && z12) || (!z14 && z13)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m9102u(iM9140r) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z14) {
                        z12 = true;
                    } else {
                        z13 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i11, this.f6927c + ((ViewGroup.MarginLayoutParams) c1947f).leftMargin + ((ViewGroup.MarginLayoutParams) c1947f).rightMargin, ((ViewGroup.MarginLayoutParams) c1947f).width), ViewGroup.getChildMeasureSpec(i12, ((ViewGroup.MarginLayoutParams) c1947f).topMargin + ((ViewGroup.MarginLayoutParams) c1947f).bottomMargin, ((ViewGroup.MarginLayoutParams) c1947f).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM9134l;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        int i11 = savedState.f6951c;
        if (i11 != 0 && (viewM9134l = m9134l(i11)) != null) {
            m9111G(viewM9134l);
        }
        int i12 = savedState.f6952d;
        if (i12 != 3) {
            m9118N(i12, 3);
        }
        int i13 = savedState.f6953e;
        if (i13 != 3) {
            m9118N(i13, 5);
        }
        int i14 = savedState.f6954f;
        if (i14 != 3) {
            m9118N(i14, 8388611);
        }
        int i15 = savedState.f6955g;
        if (i15 != 3) {
            m9118N(i15, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i11) {
        m9116L();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            C1947f c1947f = (C1947f) getChildAt(i11).getLayoutParams();
            int i12 = c1947f.f6963d;
            boolean z11 = i12 == 1;
            boolean z12 = i12 == 2;
            if (z11 || z12) {
                savedState.f6951c = c1947f.f6960a;
                break;
            }
        }
        savedState.f6952d = this.f6938n;
        savedState.f6953e = this.f6939o;
        savedState.f6954f = this.f6940p;
        savedState.f6955g = this.f6941q;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            e3.c r0 = r6.f6931g
            r0.m49961G(r7)
            e3.c r0 = r6.f6932h
            r0.m49961G(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L62
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L70
        L1a:
            r6.m9129g(r2)
            r6.f6942r = r1
            goto L70
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            e3.c r3 = r6.f6931g
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.m49992u(r4, r5)
            if (r3 == 0) goto L5d
            boolean r3 = r6.m9145z(r3)
            if (r3 == 0) goto L5d
            float r3 = r6.f6945u
            float r0 = r0 - r3
            float r3 = r6.f6946v
            float r7 = r7 - r3
            e3.c r3 = r6.f6931g
            int r3 = r3.m49955A()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5d
            android.view.View r7 = r6.m9135m()
            if (r7 == 0) goto L5d
            int r7 = r6.m9138p(r7)
            r0 = 2
            if (r7 != r0) goto L5e
        L5d:
            r1 = 1
        L5e:
            r6.m9129g(r1)
            goto L70
        L62:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f6945u = r0
            r6.f6946v = r7
            r6.f6942r = r1
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public int m9138p(View view) {
        if (m9106B(view)) {
            return m9137o(((C1947f) view.getLayoutParams()).f6960a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: q */
    public CharSequence m9139q(int i11) {
        int iM7584b = AbstractC1676f.m7584b(i11, ViewCompat.m7209H(this));
        if (iM7584b == 3) {
            return this.f6950z;
        }
        if (iM7584b == 5) {
            return this.f6914A;
        }
        return null;
    }

    /* renamed from: r */
    public int m9140r(View view) {
        return AbstractC1676f.m7584b(((C1947f) view.getLayoutParams()).f6960a, ViewCompat.m7209H(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        super.requestDisallowInterceptTouchEvent(z11);
        if (z11) {
            m9129g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f6936l) {
            return;
        }
        super.requestLayout();
    }

    /* renamed from: s */
    public float m9141s(View view) {
        return ((C1947f) view.getLayoutParams()).f6961b;
    }

    public void setDrawerElevation(float f11) {
        this.f6926b = f11;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (m9106B(childAt)) {
                ViewCompat.m7214J0(childAt, this.f6926b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC1946e interfaceC1946e) {
        InterfaceC1946e interfaceC1946e2 = this.f6943s;
        if (interfaceC1946e2 != null) {
            m9113I(interfaceC1946e2);
        }
        if (interfaceC1946e != null) {
            m9123a(interfaceC1946e);
        }
        this.f6943s = interfaceC1946e;
    }

    public void setDrawerLockMode(int i11) {
        m9118N(i11, 3);
        m9118N(i11, 5);
    }

    public void setScrimColor(@ColorInt int i11) {
        this.f6928d = i11;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f6947w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i11) {
        this.f6947w = new ColorDrawable(i11);
        invalidate();
    }

    /* renamed from: t */
    public final MotionEvent m9142t(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f6923J == null) {
                this.f6923J = new Matrix();
            }
            matrix.invert(this.f6923J);
            motionEventObtain.transform(this.f6923J);
        }
        return motionEventObtain;
    }

    /* renamed from: w */
    public final boolean m9143w() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (((C1947f) getChildAt(i11).getLayoutParams()).f6962c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public final boolean m9144x() {
        return m9136n() != null;
    }

    /* renamed from: z */
    public boolean m9145z(View view) {
        return ((C1947f) view.getLayoutParams()).f6960a == 0;
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f6925a = new C1945d();
        this.f6928d = -1728053248;
        this.f6930f = new Paint();
        this.f6937m = true;
        this.f6938n = 3;
        this.f6939o = 3;
        this.f6940p = 3;
        this.f6941q = 3;
        this.f6917D = null;
        this.f6918E = null;
        this.f6919F = null;
        this.f6920G = null;
        this.f6924K = new C1942a();
        setDescendantFocusability(262144);
        float f11 = getResources().getDisplayMetrics().density;
        this.f6927c = (int) ((64.0f * f11) + 0.5f);
        float f12 = f11 * 400.0f;
        C1949h c1949h = new C1949h(3);
        this.f6933i = c1949h;
        C1949h c1949h2 = new C1949h(5);
        this.f6934j = c1949h2;
        C14124c c14124cM49953o = C14124c.m49953o(this, 1.0f, c1949h);
        this.f6931g = c14124cM49953o;
        c14124cM49953o.m49968N(1);
        c14124cM49953o.m49969O(f12);
        c1949h.m9169q(c14124cM49953o);
        C14124c c14124cM49953o2 = C14124c.m49953o(this, 1.0f, c1949h2);
        this.f6932h = c14124cM49953o2;
        c14124cM49953o2.m49968N(2);
        c14124cM49953o2.m49969O(f12);
        c1949h2.m9169q(c14124cM49953o2);
        setFocusableInTouchMode(true);
        ViewCompat.m7220M0(this, 1);
        ViewCompat.m7196A0(this, new C1944c());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.m7203E(this)) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1943b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f6909L);
            try {
                this.f6947w = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC15028c.f44441b, i11, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(AbstractC15028c.f44442c)) {
                this.f6926b = typedArrayObtainStyledAttributes2.getDimension(AbstractC15028c.f44442c, 0.0f);
            } else {
                this.f6926b = getResources().getDimension(AbstractC15027b.f44439a);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f6921H = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i11) {
        this.f6947w = i11 != 0 ? ContextCompat.m6903g(getContext(), i11) : null;
        invalidate();
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    public static class C1947f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f6960a;

        /* renamed from: b */
        public float f6961b;

        /* renamed from: c */
        public boolean f6962c;

        /* renamed from: d */
        public int f6963d;

        public C1947f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6960a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f6910M);
            this.f6960a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C1947f(int i11, int i12) {
            super(i11, i12);
            this.f6960a = 0;
        }

        public C1947f(C1947f c1947f) {
            super((ViewGroup.MarginLayoutParams) c1947f);
            this.f6960a = 0;
            this.f6960a = c1947f.f6960a;
        }

        public C1947f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6960a = 0;
        }

        public C1947f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6960a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1947f(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1941a();

        /* renamed from: c */
        public int f6951c;

        /* renamed from: d */
        public int f6952d;

        /* renamed from: e */
        public int f6953e;

        /* renamed from: f */
        public int f6954f;

        /* renamed from: g */
        public int f6955g;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$SavedState$a */
        public class C1941a implements Parcelable.ClassLoaderCreator {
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
            this.f6951c = 0;
            this.f6951c = parcel.readInt();
            this.f6952d = parcel.readInt();
            this.f6953e = parcel.readInt();
            this.f6954f = parcel.readInt();
            this.f6955g = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f6951c);
            parcel.writeInt(this.f6952d);
            parcel.writeInt(this.f6953e);
            parcel.writeInt(this.f6954f);
            parcel.writeInt(this.f6955g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f6951c = 0;
        }
    }
}
