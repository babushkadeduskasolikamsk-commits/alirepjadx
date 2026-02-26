package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.v4.media.AbstractC0272a;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.widget.C0671s0;
import androidx.appcompat.widget.InterfaceC0674u;
import androidx.appcompat.widget.Toolbar;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.app.s */
/* loaded from: classes3.dex */
public class C0532s extends ActionBar {

    /* renamed from: a */
    public final InterfaceC0674u f1530a;

    /* renamed from: b */
    public final Window.Callback f1531b;

    /* renamed from: c */
    public final AppCompatDelegateImpl.InterfaceC0500f f1532c;

    /* renamed from: d */
    public boolean f1533d;

    /* renamed from: e */
    public boolean f1534e;

    /* renamed from: f */
    public boolean f1535f;

    /* renamed from: g */
    public ArrayList f1536g = new ArrayList();

    /* renamed from: h */
    public final Runnable f1537h = new a();

    /* renamed from: i */
    public final Toolbar.InterfaceC0632h f1538i;

    /* renamed from: androidx.appcompat.app.s$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0532s.this.m1583E();
        }
    }

    /* renamed from: androidx.appcompat.app.s$b */
    public class b implements Toolbar.InterfaceC0632h {
        public b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.InterfaceC0632h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C0532s.this.f1531b.onMenuItemSelected(0, menuItem);
        }
    }

    /* renamed from: androidx.appcompat.app.s$c */
    public final class c implements InterfaceC0549h.a {

        /* renamed from: a */
        public boolean f1541a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: a */
        public void mo1477a(C0545d c0545d, boolean z11) {
            if (this.f1541a) {
                return;
            }
            this.f1541a = true;
            C0532s.this.f1530a.mo2468s();
            C0532s.this.f1531b.onPanelClosed(108, c0545d);
            this.f1541a = false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: b */
        public boolean mo1478b(C0545d c0545d) {
            C0532s.this.f1531b.onMenuOpened(108, c0545d);
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.s$d */
    public final class d implements C0545d.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
            if (C0532s.this.f1530a.mo2455f()) {
                C0532s.this.f1531b.onPanelClosed(108, c0545d);
            } else if (C0532s.this.f1531b.onPreparePanel(0, null, c0545d)) {
                C0532s.this.f1531b.onMenuOpened(108, c0545d);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.s$e */
    public class e implements AppCompatDelegateImpl.InterfaceC0500f {
        public e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC0500f
        /* renamed from: a */
        public boolean mo1476a(int i11) {
            if (i11 != 0) {
                return false;
            }
            C0532s c0532s = C0532s.this;
            if (c0532s.f1533d) {
                return false;
            }
            c0532s.f1530a.mo2456g();
            C0532s.this.f1533d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC0500f
        public View onCreatePanelView(int i11) {
            if (i11 == 0) {
                return new View(C0532s.this.f1530a.getContext());
            }
            return null;
        }
    }

    public C0532s(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f1538i = bVar;
        AbstractC1614i.m7168g(toolbar);
        C0671s0 c0671s0 = new C0671s0(toolbar, false);
        this.f1530a = c0671s0;
        this.f1531b = (Window.Callback) AbstractC1614i.m7168g(callback);
        c0671s0.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        c0671s0.setWindowTitle(charSequence);
        this.f1532c = new e();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: A */
    public void mo1277A(CharSequence charSequence) {
        this.f1530a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: B */
    public void mo1278B() {
        this.f1530a.mo2472w(0);
    }

    /* renamed from: D */
    public final Menu m1582D() {
        if (!this.f1534e) {
            this.f1530a.mo2471v(new c(), new d());
            this.f1534e = true;
        }
        return this.f1530a.mo2461l();
    }

    /* renamed from: E */
    public void m1583E() {
        Menu menuM1582D = m1582D();
        C0545d c0545d = menuM1582D instanceof C0545d ? (C0545d) menuM1582D : null;
        if (c0545d != null) {
            c0545d.m1742i0();
        }
        try {
            menuM1582D.clear();
            if (!this.f1531b.onCreatePanelMenu(0, menuM1582D) || !this.f1531b.onPreparePanel(0, null, menuM1582D)) {
                menuM1582D.clear();
            }
            if (c0545d != null) {
                c0545d.m1740h0();
            }
        } catch (Throwable th2) {
            if (c0545d != null) {
                c0545d.m1740h0();
            }
            throw th2;
        }
    }

    /* renamed from: F */
    public void m1584F(int i11, int i12) {
        this.f1530a.mo2459j((i11 & i12) | ((~i12) & this.f1530a.mo2473x()));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: f */
    public boolean mo1280f() {
        return this.f1530a.mo2452c();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: g */
    public boolean mo1281g() {
        if (!this.f1530a.mo2458i()) {
            return false;
        }
        this.f1530a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public void mo1282h(boolean z11) {
        if (z11 == this.f1535f) {
            return;
        }
        this.f1535f = z11;
        if (this.f1536g.size() <= 0) {
            return;
        }
        AbstractC0272a.m854a(this.f1536g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public int mo1283i() {
        return this.f1530a.mo2473x();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public Context mo1284j() {
        return this.f1530a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public void mo1285k() {
        this.f1530a.mo2472w(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: l */
    public boolean mo1286l() {
        this.f1530a.mo2464o().removeCallbacks(this.f1537h);
        ViewCompat.m7286q0(this.f1530a.mo2464o(), this.f1537h);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo1287m(Configuration configuration) {
        super.mo1287m(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: n */
    public void mo1288n() {
        this.f1530a.mo2464o().removeCallbacks(this.f1537h);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo1289o(int i11, KeyEvent keyEvent) {
        Menu menuM1582D = m1582D();
        if (menuM1582D == null) {
            return false;
        }
        menuM1582D.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM1582D.performShortcut(i11, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: p */
    public boolean mo1290p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo1291q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: q */
    public boolean mo1291q() {
        return this.f1530a.mo2453d();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: r */
    public void mo1292r(Drawable drawable) {
        this.f1530a.mo2450a(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: s */
    public void mo1293s(boolean z11) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public void mo1294t(boolean z11) {
        m1584F(z11 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: u */
    public void mo1295u(boolean z11) {
        m1584F(z11 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: v */
    public void mo1296v(Drawable drawable) {
        this.f1530a.mo2475z(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: w */
    public void mo1297w(boolean z11) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public void mo1298x(CharSequence charSequence) {
        this.f1530a.mo2460k(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public void mo1299y(int i11) {
        InterfaceC0674u interfaceC0674u = this.f1530a;
        interfaceC0674u.setTitle(i11 != 0 ? interfaceC0674u.getContext().getText(i11) : null);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: z */
    public void mo1300z(CharSequence charSequence) {
        this.f1530a.setTitle(charSequence);
    }
}
