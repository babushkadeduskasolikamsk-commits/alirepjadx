package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.core.view.AbstractC1676f;
import p378l0.AbstractC18818d;
import p539r0.AbstractC20576d;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes3.dex */
public class C0548g {

    /* renamed from: a */
    public final Context f1767a;

    /* renamed from: b */
    public final C0545d f1768b;

    /* renamed from: c */
    public final boolean f1769c;

    /* renamed from: d */
    public final int f1770d;

    /* renamed from: e */
    public final int f1771e;

    /* renamed from: f */
    public View f1772f;

    /* renamed from: g */
    public int f1773g;

    /* renamed from: h */
    public boolean f1774h;

    /* renamed from: i */
    public InterfaceC0549h.a f1775i;

    /* renamed from: j */
    public AbstractC20576d f1776j;

    /* renamed from: k */
    public PopupWindow.OnDismissListener f1777k;

    /* renamed from: l */
    public final PopupWindow.OnDismissListener f1778l;

    /* renamed from: androidx.appcompat.view.menu.g$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0548g.this.mo1793e();
        }
    }

    public C0548g(Context context, C0545d c0545d, View view, boolean z11, int i11) {
        this(context, c0545d, view, z11, i11, 0);
    }

    /* renamed from: a */
    public final AbstractC20576d m1789a() {
        Display defaultDisplay = ((WindowManager) this.f1767a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC20576d cascadingMenuPopup = Math.min(point.x, point.y) >= this.f1767a.getResources().getDimensionPixelSize(AbstractC18818d.f54495a) ? new CascadingMenuPopup(this.f1767a, this.f1772f, this.f1770d, this.f1771e, this.f1769c) : new ViewOnKeyListenerC0551j(this.f1767a, this.f1768b, this.f1772f, this.f1770d, this.f1771e, this.f1769c);
        cascadingMenuPopup.mo1656m(this.f1768b);
        cascadingMenuPopup.mo1663w(this.f1778l);
        cascadingMenuPopup.mo1659r(this.f1772f);
        cascadingMenuPopup.mo1650e(this.f1775i);
        cascadingMenuPopup.mo1660t(this.f1774h);
        cascadingMenuPopup.mo1661u(this.f1773g);
        return cascadingMenuPopup;
    }

    /* renamed from: b */
    public void m1790b() {
        if (m1792d()) {
            this.f1776j.dismiss();
        }
    }

    /* renamed from: c */
    public AbstractC20576d m1791c() {
        if (this.f1776j == null) {
            this.f1776j = m1789a();
        }
        return this.f1776j;
    }

    /* renamed from: d */
    public boolean m1792d() {
        AbstractC20576d abstractC20576d = this.f1776j;
        return abstractC20576d != null && abstractC20576d.mo1648b();
    }

    /* renamed from: e */
    public void mo1793e() {
        this.f1776j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1777k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void m1794f(View view) {
        this.f1772f = view;
    }

    /* renamed from: g */
    public void m1795g(boolean z11) {
        this.f1774h = z11;
        AbstractC20576d abstractC20576d = this.f1776j;
        if (abstractC20576d != null) {
            abstractC20576d.mo1660t(z11);
        }
    }

    /* renamed from: h */
    public void m1796h(int i11) {
        this.f1773g = i11;
    }

    /* renamed from: i */
    public void m1797i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1777k = onDismissListener;
    }

    /* renamed from: j */
    public void m1798j(InterfaceC0549h.a aVar) {
        this.f1775i = aVar;
        AbstractC20576d abstractC20576d = this.f1776j;
        if (abstractC20576d != null) {
            abstractC20576d.mo1650e(aVar);
        }
    }

    /* renamed from: k */
    public void m1799k() {
        if (!m1801m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: l */
    public final void m1800l(int i11, int i12, boolean z11, boolean z12) {
        AbstractC20576d abstractC20576dM1791c = m1791c();
        abstractC20576dM1791c.mo1664x(z12);
        if (z11) {
            if ((AbstractC1676f.m7584b(this.f1773g, this.f1772f.getLayoutDirection()) & 7) == 5) {
                i11 -= this.f1772f.getWidth();
            }
            abstractC20576dM1791c.mo1662v(i11);
            abstractC20576dM1791c.mo1665y(i12);
            int i13 = (int) ((this.f1767a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC20576dM1791c.m65788s(new Rect(i11 - i13, i12 - i13, i11 + i13, i12 + i13));
        }
        abstractC20576dM1791c.mo1649d();
    }

    /* renamed from: m */
    public boolean m1801m() {
        if (m1792d()) {
            return true;
        }
        if (this.f1772f == null) {
            return false;
        }
        m1800l(0, 0, false, false);
        return true;
    }

    /* renamed from: n */
    public boolean m1802n(int i11, int i12) {
        if (m1792d()) {
            return true;
        }
        if (this.f1772f == null) {
            return false;
        }
        m1800l(i11, i12, true, true);
        return true;
    }

    public C0548g(Context context, C0545d c0545d, View view, boolean z11, int i11, int i12) {
        this.f1773g = 8388611;
        this.f1778l = new a();
        this.f1767a = context;
        this.f1768b = c0545d;
        this.f1772f = view;
        this.f1769c = z11;
        this.f1770d = i11;
        this.f1771e = i12;
    }
}
