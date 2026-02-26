package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.widget.C0643e0;
import java.lang.reflect.InvocationTargetException;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18821g;
import p539r0.AbstractC20576d;

/* renamed from: androidx.appcompat.view.menu.j */
/* loaded from: classes3.dex */
public final class ViewOnKeyListenerC0551j extends AbstractC20576d implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC0549h, View.OnKeyListener {

    /* renamed from: v */
    public static final int f1780v = AbstractC18821g.f54615o;

    /* renamed from: b */
    public final Context f1781b;

    /* renamed from: c */
    public final C0545d f1782c;

    /* renamed from: d */
    public final C0544c f1783d;

    /* renamed from: e */
    public final boolean f1784e;

    /* renamed from: f */
    public final int f1785f;

    /* renamed from: g */
    public final int f1786g;

    /* renamed from: h */
    public final int f1787h;

    /* renamed from: i */
    public final C0643e0 f1788i;

    /* renamed from: l */
    public PopupWindow.OnDismissListener f1791l;

    /* renamed from: m */
    public View f1792m;

    /* renamed from: n */
    public View f1793n;

    /* renamed from: o */
    public InterfaceC0549h.a f1794o;

    /* renamed from: p */
    public ViewTreeObserver f1795p;

    /* renamed from: q */
    public boolean f1796q;

    /* renamed from: r */
    public boolean f1797r;

    /* renamed from: s */
    public int f1798s;

    /* renamed from: u */
    public boolean f1800u;

    /* renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f1789j = new a();

    /* renamed from: k */
    public final View.OnAttachStateChangeListener f1790k = new b();

    /* renamed from: t */
    public int f1799t = 0;

    /* renamed from: androidx.appcompat.view.menu.j$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!ViewOnKeyListenerC0551j.this.mo1648b() || ViewOnKeyListenerC0551j.this.f1788i.m1982B()) {
                return;
            }
            View view = ViewOnKeyListenerC0551j.this.f1793n;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0551j.this.dismiss();
            } else {
                ViewOnKeyListenerC0551j.this.f1788i.mo1649d();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0551j.this.f1795p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0551j.this.f1795p = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0551j viewOnKeyListenerC0551j = ViewOnKeyListenerC0551j.this;
                viewOnKeyListenerC0551j.f1795p.removeGlobalOnLayoutListener(viewOnKeyListenerC0551j.f1789j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0551j(Context context, C0545d c0545d, View view, int i11, int i12, boolean z11) {
        this.f1781b = context;
        this.f1782c = c0545d;
        this.f1784e = z11;
        this.f1783d = new C0544c(c0545d, LayoutInflater.from(context), z11, f1780v);
        this.f1786g = i11;
        this.f1787h = i12;
        Resources resources = context.getResources();
        this.f1785f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC18818d.f54496b));
        this.f1792m = view;
        this.f1788i = new C0643e0(context, null, i11, i12);
        c0545d.m1729c(this, context);
    }

    /* renamed from: B */
    public final boolean m1803B() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        if (mo1648b()) {
            return true;
        }
        if (this.f1796q || (view = this.f1792m) == null) {
            return false;
        }
        this.f1793n = view;
        this.f1788i.m1991K(this);
        this.f1788i.m1992L(this);
        this.f1788i.m1990J(true);
        View view2 = this.f1793n;
        boolean z11 = this.f1795p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1795p = viewTreeObserver;
        if (z11) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1789j);
        }
        view2.addOnAttachStateChangeListener(this.f1790k);
        this.f1788i.m1984D(view2);
        this.f1788i.m1987G(this.f1799t);
        if (!this.f1797r) {
            this.f1798s = AbstractC20576d.m65785q(this.f1783d, null, this.f1781b, this.f1785f);
            this.f1797r = true;
        }
        this.f1788i.m1986F(this.f1798s);
        this.f1788i.m1989I(2);
        this.f1788i.m1988H(m65787o());
        this.f1788i.mo1649d();
        ListView listViewMo1658p = this.f1788i.mo1658p();
        listViewMo1658p.setOnKeyListener(this);
        if (this.f1800u && this.f1782c.m1758z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1781b).inflate(AbstractC18821g.f54614n, (ViewGroup) listViewMo1658p, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1782c.m1758z());
            }
            frameLayout.setEnabled(false);
            listViewMo1658p.addHeaderView(frameLayout, null, false);
        }
        this.f1788i.mo1928n(this.f1783d);
        this.f1788i.mo1649d();
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        if (c0545d != this.f1782c) {
            return;
        }
        dismiss();
        InterfaceC0549h.a aVar = this.f1794o;
        if (aVar != null) {
            aVar.mo1477a(c0545d, z11);
        }
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: b */
    public boolean mo1648b() {
        return !this.f1796q && this.f1788i.mo1648b();
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: d */
    public void mo1649d() {
        if (!m1803B()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // p539r0.InterfaceC20578f
    public void dismiss() {
        if (mo1648b()) {
            this.f1788i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: e */
    public void mo1650e(InterfaceC0549h.a aVar) {
        this.f1794o = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        if (subMenuC0552k.hasVisibleItems()) {
            C0548g c0548g = new C0548g(this.f1781b, subMenuC0552k, this.f1793n, this.f1784e, this.f1786g, this.f1787h);
            c0548g.m1798j(this.f1794o);
            c0548g.m1795g(AbstractC20576d.m65786z(subMenuC0552k));
            c0548g.m1797i(this.f1791l);
            this.f1791l = null;
            this.f1782c.m1733e(false);
            int iM2001e = this.f1788i.m2001e();
            int iM2004m = this.f1788i.m2004m();
            if ((Gravity.getAbsoluteGravity(this.f1799t, this.f1792m.getLayoutDirection()) & 7) == 5) {
                iM2001e += this.f1792m.getWidth();
            }
            if (c0548g.m1802n(iM2001e, iM2004m)) {
                InterfaceC0549h.a aVar = this.f1794o;
                if (aVar == null) {
                    return true;
                }
                aVar.mo1478b(subMenuC0552k);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        this.f1797r = false;
        C0544c c0544c = this.f1783d;
        if (c0544c != null) {
            c0544c.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        return false;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: m */
    public void mo1656m(C0545d c0545d) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1796q = true;
        this.f1782c.close();
        ViewTreeObserver viewTreeObserver = this.f1795p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1795p = this.f1793n.getViewTreeObserver();
            }
            this.f1795p.removeGlobalOnLayoutListener(this.f1789j);
            this.f1795p = null;
        }
        this.f1793n.removeOnAttachStateChangeListener(this.f1790k);
        PopupWindow.OnDismissListener onDismissListener = this.f1791l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: p */
    public ListView mo1658p() {
        return this.f1788i.mo1658p();
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: r */
    public void mo1659r(View view) {
        this.f1792m = view;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: t */
    public void mo1660t(boolean z11) {
        this.f1783d.m1697d(z11);
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: u */
    public void mo1661u(int i11) {
        this.f1799t = i11;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: v */
    public void mo1662v(int i11) {
        this.f1788i.m2002g(i11);
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: w */
    public void mo1663w(PopupWindow.OnDismissListener onDismissListener) {
        this.f1791l = onDismissListener;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: x */
    public void mo1664x(boolean z11) {
        this.f1800u = z11;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: y */
    public void mo1665y(int i11) {
        this.f1788i.m2003j(i11);
    }
}
