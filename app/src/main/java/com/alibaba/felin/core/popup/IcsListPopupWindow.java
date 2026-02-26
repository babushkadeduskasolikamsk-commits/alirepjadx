package com.alibaba.felin.core.popup;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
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
import com.p125uc.webview.export.extension.UCCore;

@SuppressLint({"NewApi"})
/* loaded from: classes4.dex */
public class IcsListPopupWindow {

    /* renamed from: a */
    public Context f14868a;

    /* renamed from: b */
    public PopupWindow f14869b;

    /* renamed from: c */
    public ListAdapter f14870c;

    /* renamed from: d */
    public C4321b f14871d;

    /* renamed from: e */
    public int f14872e;

    /* renamed from: f */
    public int f14873f;

    /* renamed from: g */
    public int f14874g;

    /* renamed from: h */
    public int f14875h;

    /* renamed from: i */
    public boolean f14876i;

    /* renamed from: j */
    public int f14877j;

    /* renamed from: k */
    public View f14878k;

    /* renamed from: l */
    public int f14879l;

    /* renamed from: m */
    public DataSetObserver f14880m;

    /* renamed from: n */
    public View f14881n;

    /* renamed from: o */
    public Drawable f14882o;

    /* renamed from: p */
    public AdapterView.OnItemClickListener f14883p;

    /* renamed from: q */
    public AdapterView.OnItemSelectedListener f14884q;

    /* renamed from: r */
    public final RunnableC4326g f14885r;

    /* renamed from: s */
    public final ViewOnTouchListenerC4325f f14886s;

    /* renamed from: t */
    public final C4324e f14887t;

    /* renamed from: u */
    public final RunnableC4322c f14888u;

    /* renamed from: v */
    public Handler f14889v;

    /* renamed from: w */
    public Rect f14890w;

    /* renamed from: x */
    public boolean f14891x;

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$a */
    public class C4320a implements AdapterView.OnItemSelectedListener {
        public C4320a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
            C4321b c4321b;
            if (i11 == -1 || (c4321b = IcsListPopupWindow.this.f14871d) == null) {
                return;
            }
            c4321b.f14893a = false;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$b */
    public static class C4321b extends ListView {

        /* renamed from: a */
        public boolean f14893a;

        /* renamed from: b */
        public boolean f14894b;

        public C4321b(Context context, boolean z11) {
            super(context, null, R.attr.dropDownListViewStyle);
            this.f14894b = z11;
            setCacheColorHint(0);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean hasFocus() {
            return this.f14894b || super.hasFocus();
        }

        @Override // android.view.View
        public boolean hasWindowFocus() {
            return this.f14894b || super.hasWindowFocus();
        }

        @Override // android.view.View
        public boolean isFocused() {
            return this.f14894b || super.isFocused();
        }

        @Override // android.view.View
        public boolean isInTouchMode() {
            return (this.f14894b && this.f14893a) || super.isInTouchMode();
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$c */
    public class RunnableC4322c implements Runnable {
        public RunnableC4322c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IcsListPopupWindow.this.m18208h();
        }

        public /* synthetic */ RunnableC4322c(IcsListPopupWindow icsListPopupWindow, C4320a c4320a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$d */
    public class C4323d extends DataSetObserver {
        public C4323d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (IcsListPopupWindow.this.m18213m()) {
                IcsListPopupWindow.this.m18223w();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            IcsListPopupWindow.this.m18209i();
        }

        public /* synthetic */ C4323d(IcsListPopupWindow icsListPopupWindow, C4320a c4320a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$e */
    public class C4324e implements AbsListView.OnScrollListener {
        public C4324e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (i11 != 1 || IcsListPopupWindow.this.m18212l() || IcsListPopupWindow.this.f14869b.getContentView() == null) {
                return;
            }
            IcsListPopupWindow.this.f14889v.removeCallbacks(IcsListPopupWindow.this.f14885r);
            IcsListPopupWindow.this.f14885r.run();
        }

        public /* synthetic */ C4324e(IcsListPopupWindow icsListPopupWindow, C4320a c4320a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$f */
    public class ViewOnTouchListenerC4325f implements View.OnTouchListener {
        public ViewOnTouchListenerC4325f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            if (action == 0 && IcsListPopupWindow.this.f14869b != null && IcsListPopupWindow.this.f14869b.isShowing() && x11 >= 0 && x11 < IcsListPopupWindow.this.f14869b.getWidth() && y11 >= 0 && y11 < IcsListPopupWindow.this.f14869b.getHeight()) {
                IcsListPopupWindow.this.f14889v.postDelayed(IcsListPopupWindow.this.f14885r, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            IcsListPopupWindow.this.f14889v.removeCallbacks(IcsListPopupWindow.this.f14885r);
            return false;
        }

        public /* synthetic */ ViewOnTouchListenerC4325f(IcsListPopupWindow icsListPopupWindow, C4320a c4320a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.core.popup.IcsListPopupWindow$g */
    public class RunnableC4326g implements Runnable {
        public RunnableC4326g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (IcsListPopupWindow.this.f14871d == null || IcsListPopupWindow.this.f14871d.getCount() <= IcsListPopupWindow.this.f14871d.getChildCount() || IcsListPopupWindow.this.f14871d.getChildCount() > IcsListPopupWindow.this.f14877j) {
                return;
            }
            IcsListPopupWindow.this.f14869b.setInputMethodMode(2);
            IcsListPopupWindow.this.m18223w();
        }

        public /* synthetic */ RunnableC4326g(IcsListPopupWindow icsListPopupWindow, C4320a c4320a) {
            this();
        }
    }

    public IcsListPopupWindow(Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    /* renamed from: g */
    public final int m18207g() {
        int measuredHeight;
        int i11;
        if (this.f14871d == null) {
            Context context = this.f14868a;
            C4321b c4321b = new C4321b(context, !this.f14891x);
            this.f14871d = c4321b;
            Drawable drawable = this.f14882o;
            if (drawable != null) {
                c4321b.setSelector(drawable);
            }
            this.f14871d.setAdapter(this.f14870c);
            this.f14871d.setOnItemClickListener(this.f14883p);
            this.f14871d.setFocusable(true);
            this.f14871d.setFocusableInTouchMode(true);
            this.f14871d.setOnItemSelectedListener(new C4320a());
            this.f14871d.setOnScrollListener(this.f14887t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f14884q;
            if (onItemSelectedListener != null) {
                this.f14871d.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f14871d;
            View view2 = this.f14878k;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f14879l;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i12 == 1) {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(this.f14873f, Integer.MIN_VALUE), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f14869b.setContentView(view);
        } else {
            View view3 = this.f14878k;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f14869b.getBackground();
        if (background != null) {
            background.getPadding(this.f14890w);
            Rect rect = this.f14890w;
            int i13 = rect.top;
            i11 = rect.bottom + i13;
            if (!this.f14876i) {
                this.f14875h = -i13;
            }
        } else {
            i11 = 0;
        }
        int iM18211k = m18211k(this.f14881n, this.f14875h, this.f14869b.getInputMethodMode() == 2);
        if (this.f14872e == -1) {
            return iM18211k + i11;
        }
        int iM18214n = m18214n(0, 0, -1, iM18211k - measuredHeight, -1);
        if (iM18214n > 0) {
            measuredHeight += i11;
        }
        return iM18214n + measuredHeight;
    }

    /* renamed from: h */
    public void m18208h() {
        C4321b c4321b = this.f14871d;
        if (c4321b != null) {
            c4321b.f14893a = true;
            c4321b.requestLayout();
        }
    }

    /* renamed from: i */
    public void m18209i() {
        this.f14869b.dismiss();
        View view = this.f14878k;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f14878k);
            }
        }
        this.f14869b.setContentView(null);
        this.f14871d = null;
        this.f14889v.removeCallbacks(this.f14885r);
    }

    /* renamed from: j */
    public ListView m18210j() {
        return this.f14871d;
    }

    /* renamed from: k */
    public final int m18211k(View view, int i11, boolean z11) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i12 = rect.bottom;
        if (z11) {
            i12 = view.getContext().getResources().getDisplayMetrics().heightPixels;
        }
        int iMax = Math.max((i12 - (iArr[1] + view.getHeight())) - i11, (iArr[1] - rect.top) + i11);
        if (this.f14869b.getBackground() == null) {
            return iMax;
        }
        this.f14869b.getBackground().getPadding(this.f14890w);
        Rect rect2 = this.f14890w;
        return iMax - (rect2.top + rect2.bottom);
    }

    /* renamed from: l */
    public final boolean m18212l() {
        return this.f14869b.getInputMethodMode() == 2;
    }

    /* renamed from: m */
    public boolean m18213m() {
        return this.f14869b.isShowing();
    }

    /* renamed from: n */
    public final int m18214n(int i11, int i12, int i13, int i14, int i15) {
        ListAdapter listAdapter = this.f14870c;
        if (listAdapter == null) {
            return this.f14871d.getListPaddingTop() + this.f14871d.getListPaddingBottom();
        }
        int listPaddingTop = this.f14871d.getListPaddingTop() + this.f14871d.getListPaddingBottom();
        int i16 = 0;
        int dividerHeight = (this.f14871d.getDividerHeight() <= 0 || this.f14871d.getDivider() == null) ? 0 : this.f14871d.getDividerHeight();
        if (i13 == -1) {
            i13 = listAdapter.getCount() - 1;
        }
        while (i12 <= i13) {
            View view = this.f14870c.getView(i12, null, this.f14871d);
            if (this.f14871d.getCacheColorHint() != 0) {
                view.setDrawingCacheBackgroundColor(this.f14871d.getCacheColorHint());
            }
            m18215o(view, i12, i11);
            if (i12 > 0) {
                listPaddingTop += dividerHeight;
            }
            listPaddingTop += view.getMeasuredHeight();
            if (listPaddingTop >= i14) {
                return (i15 < 0 || i12 <= i15 || i16 <= 0 || listPaddingTop == i14) ? i14 : i16;
            }
            if (i15 >= 0 && i12 >= i15) {
                i16 = listPaddingTop;
            }
            i12++;
        }
        return listPaddingTop;
    }

    /* renamed from: o */
    public final void m18215o(View view, int i11, int i12) {
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2, 0);
            view.setLayoutParams(layoutParams);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, this.f14871d.getPaddingLeft() + this.f14871d.getPaddingRight(), layoutParams.width);
        int i13 = layoutParams.height;
        view.measure(childMeasureSpec, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, UCCore.VERIFY_POLICY_QUICK) : View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    /* renamed from: p */
    public void m18216p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f14880m;
        if (dataSetObserver == null) {
            this.f14880m = new C4323d(this, null);
        } else {
            ListAdapter listAdapter2 = this.f14870c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f14870c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f14880m);
        }
        C4321b c4321b = this.f14871d;
        if (c4321b != null) {
            c4321b.setAdapter(this.f14870c);
        }
    }

    /* renamed from: q */
    public void m18217q(View view) {
        this.f14881n = view;
    }

    /* renamed from: r */
    public void m18218r(int i11) {
        PopupWindow popupWindow = this.f14869b;
        if (popupWindow != null) {
            popupWindow.setAnimationStyle(i11);
        }
    }

    /* renamed from: s */
    public void m18219s(Drawable drawable) {
        this.f14869b.setBackgroundDrawable(drawable);
    }

    /* renamed from: t */
    public void m18220t(int i11) {
        Drawable background = this.f14869b.getBackground();
        if (background == null) {
            this.f14873f = i11;
            return;
        }
        background.getPadding(this.f14890w);
        Rect rect = this.f14890w;
        this.f14873f = rect.left + rect.right + i11;
    }

    /* renamed from: u */
    public void m18221u(boolean z11) {
        this.f14891x = true;
        this.f14869b.setFocusable(z11);
    }

    /* renamed from: v */
    public void m18222v(int i11) {
        this.f14875h = i11;
        this.f14876i = true;
    }

    /* renamed from: w */
    public void m18223w() {
        int i11;
        int i12;
        int i13;
        int iM18207g = m18207g();
        boolean zM18212l = m18212l();
        if (this.f14869b.isShowing()) {
            int width = this.f14873f;
            if (width == -1) {
                i12 = -1;
            } else {
                if (width == -2) {
                    width = this.f14881n.getWidth();
                }
                i12 = width;
            }
            int i14 = this.f14872e;
            if (i14 != -1) {
                if (i14 != -2) {
                    i13 = i14;
                }
                this.f14869b.setOutsideTouchable(true);
                this.f14869b.update(this.f14881n, this.f14874g, this.f14875h, i12, i13);
                return;
            }
            if (!zM18212l) {
                iM18207g = -1;
            }
            if (zM18212l) {
                this.f14869b.setWindowLayoutMode(this.f14873f != -1 ? 0 : -1, 0);
            } else {
                this.f14869b.setWindowLayoutMode(this.f14873f == -1 ? -1 : 0, -1);
            }
            i13 = iM18207g;
            this.f14869b.setOutsideTouchable(true);
            this.f14869b.update(this.f14881n, this.f14874g, this.f14875h, i12, i13);
            return;
        }
        int i15 = this.f14873f;
        if (i15 == -1) {
            i11 = -1;
        } else {
            if (i15 == -2) {
                this.f14869b.setWidth(this.f14881n.getWidth());
            } else {
                this.f14869b.setWidth(i15);
            }
            i11 = 0;
        }
        int i16 = this.f14872e;
        if (i16 == -1) {
            i = -1;
        } else if (i16 == -2) {
            this.f14869b.setHeight(iM18207g);
        } else {
            this.f14869b.setHeight(i16);
        }
        this.f14869b.setWindowLayoutMode(i11, i);
        this.f14869b.setOutsideTouchable(true);
        this.f14869b.setTouchInterceptor(this.f14886s);
        this.f14869b.showAsDropDown(this.f14881n, this.f14874g, this.f14875h);
        this.f14871d.setSelection(-1);
        if (!this.f14891x || this.f14871d.isInTouchMode()) {
            m18208h();
        }
        if (this.f14891x) {
            return;
        }
        this.f14889v.post(this.f14888u);
    }

    public IcsListPopupWindow(Context context, AttributeSet attributeSet, int i11) {
        this.f14872e = -2;
        this.f14873f = -2;
        this.f14877j = Integer.MAX_VALUE;
        this.f14879l = 0;
        C4320a c4320a = null;
        this.f14885r = new RunnableC4326g(this, c4320a);
        this.f14886s = new ViewOnTouchListenerC4325f(this, c4320a);
        this.f14887t = new C4324e(this, c4320a);
        this.f14888u = new RunnableC4322c(this, c4320a);
        this.f14889v = new Handler();
        this.f14890w = new Rect();
        this.f14868a = context;
        PopupWindow popupWindow = new PopupWindow(context, attributeSet, i11);
        this.f14869b = popupWindow;
        popupWindow.setInputMethodMode(1);
    }
}
