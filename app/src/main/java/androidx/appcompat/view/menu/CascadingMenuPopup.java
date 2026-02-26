package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.widget.C0643e0;
import androidx.appcompat.widget.InterfaceC0641d0;
import androidx.core.view.AbstractC1676f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18821g;
import p539r0.AbstractC20576d;

/* loaded from: classes3.dex */
public final class CascadingMenuPopup extends AbstractC20576d implements InterfaceC0549h, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: B */
    public static final int f1619B = AbstractC18821g.f54607g;

    /* renamed from: A */
    public boolean f1620A;

    /* renamed from: b */
    public final Context f1621b;

    /* renamed from: c */
    public final int f1622c;

    /* renamed from: d */
    public final int f1623d;

    /* renamed from: e */
    public final int f1624e;

    /* renamed from: f */
    public final boolean f1625f;

    /* renamed from: g */
    public final Handler f1626g;

    /* renamed from: o */
    public View f1634o;

    /* renamed from: p */
    public View f1635p;

    /* renamed from: r */
    public boolean f1637r;

    /* renamed from: s */
    public boolean f1638s;

    /* renamed from: t */
    public int f1639t;

    /* renamed from: u */
    public int f1640u;

    /* renamed from: w */
    public boolean f1642w;

    /* renamed from: x */
    public InterfaceC0549h.a f1643x;

    /* renamed from: y */
    public ViewTreeObserver f1644y;

    /* renamed from: z */
    public PopupWindow.OnDismissListener f1645z;

    /* renamed from: h */
    public final List f1627h = new ArrayList();

    /* renamed from: i */
    public final List f1628i = new ArrayList();

    /* renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f1629j = new ViewTreeObserverOnGlobalLayoutListenerC0538a();

    /* renamed from: k */
    public final View.OnAttachStateChangeListener f1630k = new ViewOnAttachStateChangeListenerC0539b();

    /* renamed from: l */
    public final InterfaceC0641d0 f1631l = new C0540c();

    /* renamed from: m */
    public int f1632m = 0;

    /* renamed from: n */
    public int f1633n = 0;

    /* renamed from: v */
    public boolean f1641v = false;

    /* renamed from: q */
    public int f1636q = m1644F();

    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC0538a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0538a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!CascadingMenuPopup.this.mo1648b() || CascadingMenuPopup.this.f1628i.size() <= 0 || ((C0541d) CascadingMenuPopup.this.f1628i.get(0)).f1653a.m1982B()) {
                return;
            }
            View view = CascadingMenuPopup.this.f1635p;
            if (view == null || !view.isShown()) {
                CascadingMenuPopup.this.dismiss();
                return;
            }
            Iterator it = CascadingMenuPopup.this.f1628i.iterator();
            while (it.hasNext()) {
                ((C0541d) it.next()).f1653a.mo1649d();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$b */
    public class ViewOnAttachStateChangeListenerC0539b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0539b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f1644y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f1644y = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.f1644y.removeGlobalOnLayoutListener(cascadingMenuPopup.f1629j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$c */
    public class C0540c implements InterfaceC0641d0 {

        /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$c$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ C0541d f1649a;

            /* renamed from: b */
            public final /* synthetic */ MenuItem f1650b;

            /* renamed from: c */
            public final /* synthetic */ C0545d f1651c;

            public a(C0541d c0541d, MenuItem menuItem, C0545d c0545d) {
                this.f1649a = c0541d;
                this.f1650b = menuItem;
                this.f1651c = c0545d;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0541d c0541d = this.f1649a;
                if (c0541d != null) {
                    CascadingMenuPopup.this.f1620A = true;
                    c0541d.f1654b.m1733e(false);
                    CascadingMenuPopup.this.f1620A = false;
                }
                if (this.f1650b.isEnabled() && this.f1650b.hasSubMenu()) {
                    this.f1651c.m1713O(this.f1650b, 4);
                }
            }
        }

        public C0540c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC0641d0
        /* renamed from: f */
        public void mo1666f(C0545d c0545d, MenuItem menuItem) {
            CascadingMenuPopup.this.f1626g.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f1628i.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (c0545d == ((C0541d) CascadingMenuPopup.this.f1628i.get(i11)).f1654b) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 == -1) {
                return;
            }
            int i12 = i11 + 1;
            CascadingMenuPopup.this.f1626g.postAtTime(new a(i12 < CascadingMenuPopup.this.f1628i.size() ? (C0541d) CascadingMenuPopup.this.f1628i.get(i12) : null, menuItem, c0545d), c0545d, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC0641d0
        /* renamed from: o */
        public void mo1667o(C0545d c0545d, MenuItem menuItem) {
            CascadingMenuPopup.this.f1626g.removeCallbacksAndMessages(c0545d);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.CascadingMenuPopup$d */
    public static class C0541d {

        /* renamed from: a */
        public final C0643e0 f1653a;

        /* renamed from: b */
        public final C0545d f1654b;

        /* renamed from: c */
        public final int f1655c;

        public C0541d(C0643e0 c0643e0, C0545d c0545d, int i11) {
            this.f1653a = c0643e0;
            this.f1654b = c0545d;
            this.f1655c = i11;
        }

        /* renamed from: a */
        public ListView m1668a() {
            return this.f1653a.mo1658p();
        }
    }

    public CascadingMenuPopup(Context context, View view, int i11, int i12, boolean z11) {
        this.f1621b = context;
        this.f1634o = view;
        this.f1623d = i11;
        this.f1624e = i12;
        this.f1625f = z11;
        Resources resources = context.getResources();
        this.f1622c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC18818d.f54496b));
        this.f1626g = new Handler();
    }

    /* renamed from: B */
    public final C0643e0 m1640B() {
        C0643e0 c0643e0 = new C0643e0(this.f1621b, null, this.f1623d, this.f1624e);
        c0643e0.m2202U(this.f1631l);
        c0643e0.m1992L(this);
        c0643e0.m1991K(this);
        c0643e0.m1984D(this.f1634o);
        c0643e0.m1987G(this.f1633n);
        c0643e0.m1990J(true);
        c0643e0.m1989I(2);
        return c0643e0;
    }

    /* renamed from: C */
    public final int m1641C(C0545d c0545d) {
        int size = this.f1628i.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (c0545d == ((C0541d) this.f1628i.get(i11)).f1654b) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: D */
    public final MenuItem m1642D(C0545d c0545d, C0545d c0545d2) {
        int size = c0545d.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = c0545d.getItem(i11);
            if (item.hasSubMenu() && c0545d2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: E */
    public final View m1643E(C0541d c0541d, C0545d c0545d) {
        C0544c c0544c;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM1642D = m1642D(c0541d.f1654b, c0545d);
        if (menuItemM1642D == null) {
            return null;
        }
        ListView listViewM1668a = c0541d.m1668a();
        ListAdapter adapter = listViewM1668a.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c0544c = (C0544c) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0544c = (C0544c) adapter;
            headersCount = 0;
        }
        int count = c0544c.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            }
            if (menuItemM1642D == c0544c.getItem(i11)) {
                break;
            }
            i11++;
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + headersCount) - listViewM1668a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM1668a.getChildCount()) {
            return listViewM1668a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* renamed from: F */
    public final int m1644F() {
        return this.f1634o.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* renamed from: G */
    public final int m1645G(int i11) {
        List list = this.f1628i;
        ListView listViewM1668a = ((C0541d) list.get(list.size() - 1)).m1668a();
        int[] iArr = new int[2];
        listViewM1668a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1635p.getWindowVisibleDisplayFrame(rect);
        return this.f1636q == 1 ? (iArr[0] + listViewM1668a.getWidth()) + i11 > rect.right ? 0 : 1 : iArr[0] - i11 < 0 ? 1 : 0;
    }

    /* renamed from: H */
    public final void m1646H(C0545d c0545d) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C0541d c0541d;
        View viewM1643E;
        int i11;
        int i12;
        int i13;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1621b);
        C0544c c0544c = new C0544c(c0545d, layoutInflaterFrom, this.f1625f, f1619B);
        if (!mo1648b() && this.f1641v) {
            c0544c.m1697d(true);
        } else if (mo1648b()) {
            c0544c.m1697d(AbstractC20576d.m65786z(c0545d));
        }
        int iM65785q = AbstractC20576d.m65785q(c0544c, null, this.f1621b, this.f1622c);
        C0643e0 c0643e0M1640B = m1640B();
        c0643e0M1640B.mo1928n(c0544c);
        c0643e0M1640B.m1986F(iM65785q);
        c0643e0M1640B.m1987G(this.f1633n);
        if (this.f1628i.size() > 0) {
            List list = this.f1628i;
            c0541d = (C0541d) list.get(list.size() - 1);
            viewM1643E = m1643E(c0541d, c0545d);
        } else {
            c0541d = null;
            viewM1643E = null;
        }
        if (viewM1643E != null) {
            c0643e0M1640B.m2203V(false);
            c0643e0M1640B.m2200S(null);
            int iM1645G = m1645G(iM65785q);
            boolean z11 = iM1645G == 1;
            this.f1636q = iM1645G;
            if (Build.VERSION.SDK_INT >= 26) {
                c0643e0M1640B.m1984D(viewM1643E);
                i12 = 0;
                i11 = 0;
            } else {
                int[] iArr = new int[2];
                this.f1634o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM1643E.getLocationOnScreen(iArr2);
                if ((this.f1633n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f1634o.getWidth();
                    iArr2[0] = iArr2[0] + viewM1643E.getWidth();
                }
                i11 = iArr2[0] - iArr[0];
                i12 = iArr2[1] - iArr[1];
            }
            if ((this.f1633n & 5) == 5) {
                if (!z11) {
                    iM65785q = viewM1643E.getWidth();
                    i13 = i11 - iM65785q;
                }
                i13 = i11 + iM65785q;
            } else {
                if (z11) {
                    iM65785q = viewM1643E.getWidth();
                    i13 = i11 + iM65785q;
                }
                i13 = i11 - iM65785q;
            }
            c0643e0M1640B.m2002g(i13);
            c0643e0M1640B.m1994N(true);
            c0643e0M1640B.m2003j(i12);
        } else {
            if (this.f1637r) {
                c0643e0M1640B.m2002g(this.f1639t);
            }
            if (this.f1638s) {
                c0643e0M1640B.m2003j(this.f1640u);
            }
            c0643e0M1640B.m1988H(m65787o());
        }
        this.f1628i.add(new C0541d(c0643e0M1640B, c0545d, this.f1636q));
        c0643e0M1640B.mo1649d();
        ListView listViewMo1658p = c0643e0M1640B.mo1658p();
        listViewMo1658p.setOnKeyListener(this);
        if (c0541d == null && this.f1642w && c0545d.m1758z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(AbstractC18821g.f54614n, (ViewGroup) listViewMo1658p, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0545d.m1758z());
            listViewMo1658p.addHeaderView(frameLayout, null, false);
            c0643e0M1640B.mo1649d();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        int iM1641C = m1641C(c0545d);
        if (iM1641C < 0) {
            return;
        }
        int i11 = iM1641C + 1;
        if (i11 < this.f1628i.size()) {
            ((C0541d) this.f1628i.get(i11)).f1654b.m1733e(false);
        }
        C0541d c0541d = (C0541d) this.f1628i.remove(iM1641C);
        c0541d.f1654b.m1716R(this);
        if (this.f1620A) {
            c0541d.f1653a.m2201T(null);
            c0541d.f1653a.m1985E(0);
        }
        c0541d.f1653a.dismiss();
        int size = this.f1628i.size();
        if (size > 0) {
            this.f1636q = ((C0541d) this.f1628i.get(size - 1)).f1655c;
        } else {
            this.f1636q = m1644F();
        }
        if (size != 0) {
            if (z11) {
                ((C0541d) this.f1628i.get(0)).f1654b.m1733e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0549h.a aVar = this.f1643x;
        if (aVar != null) {
            aVar.mo1477a(c0545d, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1644y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1644y.removeGlobalOnLayoutListener(this.f1629j);
            }
            this.f1644y = null;
        }
        this.f1635p.removeOnAttachStateChangeListener(this.f1630k);
        this.f1645z.onDismiss();
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: b */
    public boolean mo1648b() {
        return this.f1628i.size() > 0 && ((C0541d) this.f1628i.get(0)).f1653a.mo1648b();
    }

    @Override // p539r0.InterfaceC20578f
    /* renamed from: d */
    public void mo1649d() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (mo1648b()) {
            return;
        }
        Iterator it = this.f1627h.iterator();
        while (it.hasNext()) {
            m1646H((C0545d) it.next());
        }
        this.f1627h.clear();
        View view = this.f1634o;
        this.f1635p = view;
        if (view != null) {
            boolean z11 = this.f1644y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1644y = viewTreeObserver;
            if (z11) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1629j);
            }
            this.f1635p.addOnAttachStateChangeListener(this.f1630k);
        }
    }

    @Override // p539r0.InterfaceC20578f
    public void dismiss() {
        int size = this.f1628i.size();
        if (size > 0) {
            C0541d[] c0541dArr = (C0541d[]) this.f1628i.toArray(new C0541d[size]);
            for (int i11 = size - 1; i11 >= 0; i11--) {
                C0541d c0541d = c0541dArr[i11];
                if (c0541d.f1653a.mo1648b()) {
                    c0541d.f1653a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: e */
    public void mo1650e(InterfaceC0549h.a aVar) {
        this.f1643x = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        for (C0541d c0541d : this.f1628i) {
            if (subMenuC0552k == c0541d.f1654b) {
                c0541d.m1668a().requestFocus();
                return true;
            }
        }
        if (!subMenuC0552k.hasVisibleItems()) {
            return false;
        }
        mo1656m(subMenuC0552k);
        InterfaceC0549h.a aVar = this.f1643x;
        if (aVar != null) {
            aVar.mo1478b(subMenuC0552k);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        Iterator it = this.f1628i.iterator();
        while (it.hasNext()) {
            AbstractC20576d.m65784A(((C0541d) it.next()).m1668a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        return false;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: m */
    public void mo1656m(C0545d c0545d) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        c0545d.m1729c(this, this.f1621b);
        if (mo1648b()) {
            m1646H(c0545d);
        } else {
            this.f1627h.add(c0545d);
        }
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: n */
    public boolean mo1657n() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0541d c0541d;
        int size = this.f1628i.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                c0541d = null;
                break;
            }
            c0541d = (C0541d) this.f1628i.get(i11);
            if (!c0541d.f1653a.mo1648b()) {
                break;
            } else {
                i11++;
            }
        }
        if (c0541d != null) {
            c0541d.f1654b.m1733e(false);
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
        if (this.f1628i.isEmpty()) {
            return null;
        }
        return ((C0541d) this.f1628i.get(r0.size() - 1)).m1668a();
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: r */
    public void mo1659r(View view) {
        if (this.f1634o != view) {
            this.f1634o = view;
            this.f1633n = AbstractC1676f.m7584b(this.f1632m, view.getLayoutDirection());
        }
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: t */
    public void mo1660t(boolean z11) {
        this.f1641v = z11;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: u */
    public void mo1661u(int i11) {
        if (this.f1632m != i11) {
            this.f1632m = i11;
            this.f1633n = AbstractC1676f.m7584b(i11, this.f1634o.getLayoutDirection());
        }
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: v */
    public void mo1662v(int i11) {
        this.f1637r = true;
        this.f1639t = i11;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: w */
    public void mo1663w(PopupWindow.OnDismissListener onDismissListener) {
        this.f1645z = onDismissListener;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: x */
    public void mo1664x(boolean z11) {
        this.f1642w = z11;
    }

    @Override // p539r0.AbstractC20576d
    /* renamed from: y */
    public void mo1665y(int i11) {
        this.f1638s = true;
        this.f1640u = i11;
    }
}
