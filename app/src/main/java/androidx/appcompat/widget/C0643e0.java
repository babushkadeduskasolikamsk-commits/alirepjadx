package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0544c;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.appcompat.widget.e0 */
/* loaded from: classes3.dex */
public class C0643e0 extends ListPopupWindow implements InterfaceC0641d0 {

    /* renamed from: K */
    public static Method f2333K;

    /* renamed from: J */
    public InterfaceC0641d0 f2334J;

    /* renamed from: androidx.appcompat.widget.e0$a */
    public static class a {
        /* renamed from: a */
        public static void m2204a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* renamed from: b */
        public static void m2205b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* renamed from: androidx.appcompat.widget.e0$b */
    public static class b {
        /* renamed from: a */
        public static void m2206a(PopupWindow popupWindow, boolean z11) {
            popupWindow.setTouchModal(z11);
        }
    }

    /* renamed from: androidx.appcompat.widget.e0$c */
    public static class c extends C0635a0 {

        /* renamed from: n */
        public final int f2335n;

        /* renamed from: o */
        public final int f2336o;

        /* renamed from: p */
        public InterfaceC0641d0 f2337p;

        /* renamed from: q */
        public MenuItem f2338q;

        public c(Context context, boolean z11) {
            super(context, z11);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f2335n = 21;
                this.f2336o = 22;
            } else {
                this.f2335n = 22;
                this.f2336o = 21;
            }
        }

        @Override // androidx.appcompat.widget.C0635a0
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo2152d(int i11, int i12, int i13, int i14, int i15) {
            return super.mo2152d(i11, i12, i13, i14, i15);
        }

        @Override // androidx.appcompat.widget.C0635a0
        /* renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo2153e(MotionEvent motionEvent, int i11) {
            return super.mo2153e(motionEvent, i11);
        }

        @Override // androidx.appcompat.widget.C0635a0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C0635a0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C0635a0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C0635a0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C0635a0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0544c c0544c;
            int headersCount;
            int iPointToPosition;
            int i11;
            if (this.f2337p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c0544c = (C0544c) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0544c = (C0544c) adapter;
                    headersCount = 0;
                }
                C0547f item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i11 = iPointToPosition - headersCount) < 0 || i11 >= c0544c.getCount()) ? null : c0544c.getItem(i11);
                MenuItem menuItem = this.f2338q;
                if (menuItem != item) {
                    C0545d c0545dM1695b = c0544c.m1695b();
                    if (menuItem != null) {
                        this.f2337p.mo1667o(c0545dM1695b, menuItem);
                    }
                    this.f2338q = item;
                    if (item != null) {
                        this.f2337p.mo1666f(c0545dM1695b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i11, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i11 == this.f2335n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i11 != this.f2336o) {
                return super.onKeyDown(i11, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C0544c) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C0544c) adapter).m1695b().m1733e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.C0635a0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC0641d0 interfaceC0641d0) {
            this.f2337p = interfaceC0641d0;
        }

        @Override // androidx.appcompat.widget.C0635a0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2333K = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public C0643e0(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    /* renamed from: S */
    public void m2200S(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.m2204a(this.f2064F, (Transition) obj);
        }
    }

    /* renamed from: T */
    public void m2201T(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.m2205b(this.f2064F, (Transition) obj);
        }
    }

    /* renamed from: U */
    public void m2202U(InterfaceC0641d0 interfaceC0641d0) {
        this.f2334J = interfaceC0641d0;
    }

    /* renamed from: V */
    public void m2203V(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            b.m2206a(this.f2064F, z11);
            return;
        }
        Method method = f2333K;
        if (method != null) {
            try {
                method.invoke(this.f2064F, Boolean.valueOf(z11));
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0641d0
    /* renamed from: f */
    public void mo1666f(C0545d c0545d, MenuItem menuItem) {
        InterfaceC0641d0 interfaceC0641d0 = this.f2334J;
        if (interfaceC0641d0 != null) {
            interfaceC0641d0.mo1666f(c0545d, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0641d0
    /* renamed from: o */
    public void mo1667o(C0545d c0545d, MenuItem menuItem) {
        InterfaceC0641d0 interfaceC0641d0 = this.f2334J;
        if (interfaceC0641d0 != null) {
            interfaceC0641d0.mo1667o(c0545d, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    /* renamed from: s */
    public C0635a0 mo2007s(Context context, boolean z11) {
        c cVar = new c(context, z11);
        cVar.setHoverListener(this);
        return cVar;
    }
}
