package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.AbstractC1731h;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18824j;
import p539r0.InterfaceC20578f;

/* loaded from: classes3.dex */
public class ListPopupWindow implements InterfaceC20578f {

    /* renamed from: G */
    public static Method f2056G;

    /* renamed from: H */
    public static Method f2057H;

    /* renamed from: I */
    public static Method f2058I;

    /* renamed from: A */
    public Runnable f2059A;

    /* renamed from: B */
    public final Handler f2060B;

    /* renamed from: C */
    public final Rect f2061C;

    /* renamed from: D */
    public Rect f2062D;

    /* renamed from: E */
    public boolean f2063E;

    /* renamed from: F */
    public PopupWindow f2064F;

    /* renamed from: a */
    public Context f2065a;

    /* renamed from: b */
    public ListAdapter f2066b;

    /* renamed from: c */
    public C0635a0 f2067c;

    /* renamed from: d */
    public int f2068d;

    /* renamed from: e */
    public int f2069e;

    /* renamed from: f */
    public int f2070f;

    /* renamed from: g */
    public int f2071g;

    /* renamed from: h */
    public int f2072h;

    /* renamed from: i */
    public boolean f2073i;

    /* renamed from: j */
    public boolean f2074j;

    /* renamed from: k */
    public boolean f2075k;

    /* renamed from: l */
    public int f2076l;

    /* renamed from: m */
    public boolean f2077m;

    /* renamed from: n */
    public boolean f2078n;

    /* renamed from: o */
    public int f2079o;

    /* renamed from: p */
    public View f2080p;

    /* renamed from: q */
    public int f2081q;

    /* renamed from: r */
    public DataSetObserver f2082r;

    /* renamed from: s */
    public View f2083s;

    /* renamed from: t */
    public Drawable f2084t;

    /* renamed from: u */
    public AdapterView.OnItemClickListener f2085u;

    /* renamed from: v */
    public AdapterView.OnItemSelectedListener f2086v;

    /* renamed from: w */
    public final RunnableC0603i f2087w;

    /* renamed from: x */
    public final ViewOnTouchListenerC0602h f2088x;

    /* renamed from: y */
    public final C0601g f2089y;

    /* renamed from: z */
    public final RunnableC0599e f2090z;

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$a */
    public class RunnableC0595a implements Runnable {
        public RunnableC0595a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            View viewM2008t = ListPopupWindow.this.m2008t();
            if (viewM2008t == null || viewM2008t.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.mo1649d();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$b */
    public class C0596b implements AdapterView.OnItemSelectedListener {
        public C0596b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
            C0635a0 c0635a0;
            if (i11 == -1 || (c0635a0 = ListPopupWindow.this.f2067c) == null) {
                return;
            }
            c0635a0.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$c */
    public static class C0597c {
        /* renamed from: a */
        public static int m2015a(PopupWindow popupWindow, View view, int i11, boolean z11) {
            return popupWindow.getMaxAvailableHeight(view, i11, z11);
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$d */
    public static class C0598d {
        /* renamed from: a */
        public static void m2016a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* renamed from: b */
        public static void m2017b(PopupWindow popupWindow, boolean z11) {
            popupWindow.setIsClippedToScreen(z11);
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$e */
    public class RunnableC0599e implements Runnable {
        public RunnableC0599e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m2006r();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$f */
    public class C0600f extends DataSetObserver {
        public C0600f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (ListPopupWindow.this.mo1648b()) {
                ListPopupWindow.this.mo1649d();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$g */
    public class C0601g implements AbsListView.OnScrollListener {
        public C0601g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (i11 != 1 || ListPopupWindow.this.m1981A() || ListPopupWindow.this.f2064F.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f2060B.removeCallbacks(listPopupWindow.f2087w);
            ListPopupWindow.this.f2087w.run();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$h */
    public class ViewOnTouchListenerC0602h implements View.OnTouchListener {
        public ViewOnTouchListenerC0602h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f2064F) != null && popupWindow.isShowing() && x11 >= 0 && x11 < ListPopupWindow.this.f2064F.getWidth() && y11 >= 0 && y11 < ListPopupWindow.this.f2064F.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f2060B.postDelayed(listPopupWindow.f2087w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f2060B.removeCallbacks(listPopupWindow2.f2087w);
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$i */
    public class RunnableC0603i implements Runnable {
        public RunnableC0603i() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            C0635a0 c0635a0 = ListPopupWindow.this.f2067c;
            if (c0635a0 == null || !c0635a0.isAttachedToWindow() || ListPopupWindow.this.f2067c.getCount() <= ListPopupWindow.this.f2067c.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f2067c.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f2079o) {
                listPopupWindow.f2064F.setInputMethodMode(2);
                ListPopupWindow.this.mo1649d();
            }
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i11 <= 28) {
            try {
                f2056G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
            }
            try {
                f2058I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f2057H = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, AbstractC18815a.f54449D);
    }

    /* renamed from: A */
    public boolean m1981A() {
        return this.f2064F.getInputMethodMode() == 2;
    }

    /* renamed from: B */
    public boolean m1982B() {
        return this.f2063E;
    }

    /* renamed from: C */
    public final void m1983C() {
        View view = this.f2080p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f2080p);
            }
        }
    }

    /* renamed from: D */
    public void m1984D(View view) {
        this.f2083s = view;
    }

    /* renamed from: E */
    public void m1985E(int i11) {
        this.f2064F.setAnimationStyle(i11);
    }

    /* renamed from: F */
    public void m1986F(int i11) {
        Drawable background = this.f2064F.getBackground();
        if (background == null) {
            m1998R(i11);
            return;
        }
        background.getPadding(this.f2061C);
        Rect rect = this.f2061C;
        this.f2069e = rect.left + rect.right + i11;
    }

    /* renamed from: G */
    public void m1987G(int i11) {
        this.f2076l = i11;
    }

    /* renamed from: H */
    public void m1988H(Rect rect) {
        this.f2062D = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: I */
    public void m1989I(int i11) {
        this.f2064F.setInputMethodMode(i11);
    }

    /* renamed from: J */
    public void m1990J(boolean z11) {
        this.f2063E = z11;
        this.f2064F.setFocusable(z11);
    }

    /* renamed from: K */
    public void m1991K(PopupWindow.OnDismissListener onDismissListener) {
        this.f2064F.setOnDismissListener(onDismissListener);
    }

    /* renamed from: L */
    public void m1992L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f2085u = onItemClickListener;
    }

    /* renamed from: M */
    public void m1993M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f2086v = onItemSelectedListener;
    }

    /* renamed from: N */
    public void m1994N(boolean z11) {
        this.f2075k = true;
        this.f2074j = z11;
    }

    /* renamed from: O */
    public final void m1995O(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            C0598d.m2017b(this.f2064F, z11);
            return;
        }
        Method method = f2056G;
        if (method != null) {
            try {
                method.invoke(this.f2064F, Boolean.valueOf(z11));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: P */
    public void m1996P(int i11) {
        this.f2081q = i11;
    }

    /* renamed from: Q */
    public void m1997Q(int i11) {
        C0635a0 c0635a0 = this.f2067c;
        if (!mo1648b() || c0635a0 == null) {
            return;
        }
        c0635a0.setListSelectionHidden(false);
        c0635a0.setSelection(i11);
        if (c0635a0.getChoiceMode() != 0) {
            c0635a0.setItemChecked(i11, true);
        }
    }

    /* renamed from: R */
    public void m1998R(int i11) {
        this.f2069e = i11;
    }

    /* renamed from: a */
    public void m1999a(Drawable drawable) {
        this.f2064F.setBackgroundDrawable(drawable);
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: b */
    public boolean mo1648b() {
        return this.f2064F.isShowing();
    }

    /* renamed from: c */
    public Drawable m2000c() {
        return this.f2064F.getBackground();
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: d */
    public void mo1649d() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM2005q = m2005q();
        boolean zM1981A = m1981A();
        AbstractC1731h.m7902b(this.f2064F, this.f2072h);
        if (this.f2064F.isShowing()) {
            if (m2008t().isAttachedToWindow()) {
                int width = this.f2069e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m2008t().getWidth();
                }
                int i11 = this.f2068d;
                if (i11 == -1) {
                    if (!zM1981A) {
                        iM2005q = -1;
                    }
                    if (zM1981A) {
                        this.f2064F.setWidth(this.f2069e == -1 ? -1 : 0);
                        this.f2064F.setHeight(0);
                    } else {
                        this.f2064F.setWidth(this.f2069e == -1 ? -1 : 0);
                        this.f2064F.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    iM2005q = i11;
                }
                this.f2064F.setOutsideTouchable((this.f2078n || this.f2077m) ? false : true);
                this.f2064F.update(m2008t(), this.f2070f, this.f2071g, width < 0 ? -1 : width, iM2005q < 0 ? -1 : iM2005q);
                return;
            }
            return;
        }
        int width2 = this.f2069e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m2008t().getWidth();
        }
        int i12 = this.f2068d;
        if (i12 == -1) {
            iM2005q = -1;
        } else if (i12 != -2) {
            iM2005q = i12;
        }
        this.f2064F.setWidth(width2);
        this.f2064F.setHeight(iM2005q);
        m1995O(true);
        this.f2064F.setOutsideTouchable((this.f2078n || this.f2077m) ? false : true);
        this.f2064F.setTouchInterceptor(this.f2088x);
        if (this.f2075k) {
            AbstractC1731h.m7901a(this.f2064F, this.f2074j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f2058I;
            if (method != null) {
                try {
                    method.invoke(this.f2064F, this.f2062D);
                } catch (Exception e11) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e11);
                }
            }
        } else {
            C0598d.m2016a(this.f2064F, this.f2062D);
        }
        AbstractC1731h.m7903c(this.f2064F, m2008t(), this.f2070f, this.f2071g, this.f2076l);
        this.f2067c.setSelection(-1);
        if (!this.f2063E || this.f2067c.isInTouchMode()) {
            m2006r();
        }
        if (this.f2063E) {
            return;
        }
        this.f2060B.post(this.f2090z);
    }

    @Override // p539r0.InterfaceC20578f
    public void dismiss() {
        this.f2064F.dismiss();
        m1983C();
        this.f2064F.setContentView(null);
        this.f2067c = null;
        this.f2060B.removeCallbacks(this.f2087w);
    }

    /* renamed from: e */
    public int m2001e() {
        return this.f2070f;
    }

    /* renamed from: g */
    public void m2002g(int i11) {
        this.f2070f = i11;
    }

    /* renamed from: j */
    public void m2003j(int i11) {
        this.f2071g = i11;
        this.f2073i = true;
    }

    /* renamed from: m */
    public int m2004m() {
        if (this.f2073i) {
            return this.f2071g;
        }
        return 0;
    }

    /* renamed from: n */
    public void mo1928n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f2082r;
        if (dataSetObserver == null) {
            this.f2082r = new C0600f();
        } else {
            ListAdapter listAdapter2 = this.f2066b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2066b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2082r);
        }
        C0635a0 c0635a0 = this.f2067c;
        if (c0635a0 != null) {
            c0635a0.setAdapter(this.f2066b);
        }
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: p */
    public ListView mo1658p() {
        return this.f2067c;
    }

    /* renamed from: q */
    public final int m2005q() {
        int measuredHeight;
        int i11;
        int iMakeMeasureSpec;
        int i12;
        if (this.f2067c == null) {
            Context context = this.f2065a;
            this.f2059A = new RunnableC0595a();
            C0635a0 c0635a0Mo2007s = mo2007s(context, !this.f2063E);
            this.f2067c = c0635a0Mo2007s;
            Drawable drawable = this.f2084t;
            if (drawable != null) {
                c0635a0Mo2007s.setSelector(drawable);
            }
            this.f2067c.setAdapter(this.f2066b);
            this.f2067c.setOnItemClickListener(this.f2085u);
            this.f2067c.setFocusable(true);
            this.f2067c.setFocusableInTouchMode(true);
            this.f2067c.setOnItemSelectedListener(new C0596b());
            this.f2067c.setOnScrollListener(this.f2089y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2086v;
            if (onItemSelectedListener != null) {
                this.f2067c.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f2067c;
            View view2 = this.f2080p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i13 = this.f2081q;
                if (i13 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i13 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f2081q);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i14 = this.f2069e;
                if (i14 >= 0) {
                    i12 = Integer.MIN_VALUE;
                } else {
                    i14 = 0;
                    i12 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i14, i12), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f2064F.setContentView(view);
        } else {
            View view3 = this.f2080p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f2064F.getBackground();
        if (background != null) {
            background.getPadding(this.f2061C);
            Rect rect = this.f2061C;
            int i15 = rect.top;
            i11 = rect.bottom + i15;
            if (!this.f2073i) {
                this.f2071g = -i15;
            }
        } else {
            this.f2061C.setEmpty();
            i11 = 0;
        }
        int iM2009u = m2009u(m2008t(), this.f2071g, this.f2064F.getInputMethodMode() == 2);
        if (this.f2077m || this.f2068d == -1) {
            return iM2009u + i11;
        }
        int i16 = this.f2069e;
        if (i16 == -2) {
            int i17 = this.f2065a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f2061C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i16 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, UCCore.VERIFY_POLICY_QUICK);
        } else {
            int i18 = this.f2065a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f2061C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - (rect3.left + rect3.right), UCCore.VERIFY_POLICY_QUICK);
        }
        int iMo2152d = this.f2067c.mo2152d(iMakeMeasureSpec, 0, -1, iM2009u - measuredHeight, -1);
        if (iMo2152d > 0) {
            measuredHeight += i11 + this.f2067c.getPaddingTop() + this.f2067c.getPaddingBottom();
        }
        return iMo2152d + measuredHeight;
    }

    /* renamed from: r */
    public void m2006r() {
        C0635a0 c0635a0 = this.f2067c;
        if (c0635a0 != null) {
            c0635a0.setListSelectionHidden(true);
            c0635a0.requestLayout();
        }
    }

    /* renamed from: s */
    public C0635a0 mo2007s(Context context, boolean z11) {
        return new C0635a0(context, z11);
    }

    /* renamed from: t */
    public View m2008t() {
        return this.f2083s;
    }

    /* renamed from: u */
    public final int m2009u(View view, int i11, boolean z11) {
        if (Build.VERSION.SDK_INT > 23) {
            return C0597c.m2015a(this.f2064F, view, i11, z11);
        }
        Method method = f2057H;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f2064F, view, Integer.valueOf(i11), Boolean.valueOf(z11))).intValue();
            } catch (Exception unused) {
            }
        }
        return this.f2064F.getMaxAvailableHeight(view, i11);
    }

    /* renamed from: v */
    public Object m2010v() {
        if (mo1648b()) {
            return this.f2067c.getSelectedItem();
        }
        return null;
    }

    /* renamed from: w */
    public long m2011w() {
        if (mo1648b()) {
            return this.f2067c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* renamed from: x */
    public int m2012x() {
        if (mo1648b()) {
            return this.f2067c.getSelectedItemPosition();
        }
        return -1;
    }

    /* renamed from: y */
    public View m2013y() {
        if (mo1648b()) {
            return this.f2067c.getSelectedView();
        }
        return null;
    }

    /* renamed from: z */
    public int m2014z() {
        return this.f2069e;
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f2068d = -2;
        this.f2069e = -2;
        this.f2072h = 1002;
        this.f2076l = 0;
        this.f2077m = false;
        this.f2078n = false;
        this.f2079o = Integer.MAX_VALUE;
        this.f2081q = 0;
        this.f2087w = new RunnableC0603i();
        this.f2088x = new ViewOnTouchListenerC0602h();
        this.f2089y = new C0601g();
        this.f2090z = new RunnableC0599e();
        this.f2061C = new Rect();
        this.f2065a = context;
        this.f2060B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54885v1, i11, i12);
        this.f2070f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC18824j.f54890w1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC18824j.f54895x1, 0);
        this.f2071g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2073i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i11, i12);
        this.f2064F = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }
}
