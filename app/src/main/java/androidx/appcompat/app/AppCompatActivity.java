package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.C0683y0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.AbstractC1536j;
import androidx.core.app.C1552z;
import androidx.core.os.C1591i;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC0435c0;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.C2768c;
import androidx.view.ViewTreeViewModelStoreOwner;
import androidx.view.contextaware.InterfaceC0439d;
import p503q0.AbstractC20332b;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements InterfaceC0517d, C1552z.a {

    /* renamed from: A */
    public AppCompatDelegate f1375A;

    /* renamed from: B */
    public Resources f1376B;

    /* renamed from: androidx.appcompat.app.AppCompatActivity$a */
    public class C0488a implements C2768c.c {
        public C0488a() {
        }

        @Override // androidx.view.C2768c.c
        /* renamed from: a */
        public Bundle mo1208a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.mo1333R1().mo1364B(bundle);
            return bundle;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatActivity$b */
    public class C0489b implements InterfaceC0439d {
        public C0489b() {
        }

        @Override // androidx.view.contextaware.InterfaceC0439d
        /* renamed from: a */
        public void mo1207a(Context context) {
            AppCompatDelegate appCompatDelegateMo1333R1 = AppCompatActivity.this.mo1333R1();
            appCompatDelegateMo1333R1.mo1384t();
            appCompatDelegateMo1333R1.mo1387x(AppCompatActivity.this.mo1138e0().m13074b("androidx:appcompat"));
        }
    }

    public AppCompatActivity() {
        m1335V1();
    }

    @Override // androidx.core.app.C1552z.a
    /* renamed from: A */
    public Intent mo1332A() {
        return AbstractC1536j.m6769a(this);
    }

    /* renamed from: R1 */
    public AppCompatDelegate mo1333R1() {
        if (this.f1375A == null) {
            this.f1375A = AppCompatDelegate.m1356h(this, this);
        }
        return this.f1375A;
    }

    /* renamed from: T1 */
    public ActionBar m1334T1() {
        return mo1333R1().mo1383s();
    }

    /* renamed from: V1 */
    public final void m1335V1() {
        mo1138e0().m13079h("androidx:appcompat", new C0488a());
        m1142m1(new C0489b());
    }

    /* renamed from: W1 */
    public final void m1336W1() {
        AbstractC2181w0.m10426a(getWindow().getDecorView(), this);
        ViewTreeViewModelStoreOwner.m10312b(getWindow().getDecorView(), this);
        AbstractC2771f.m13087a(getWindow().getDecorView(), this);
        AbstractC0435c0.m1202a(getWindow().getDecorView(), this);
    }

    /* renamed from: X1 */
    public void m1337X1(C1552z c1552z) {
        c1552z.m6893f(this);
    }

    /* renamed from: Y1 */
    public void m1338Y1(C1591i c1591i) {
    }

    /* renamed from: Z1 */
    public void m1339Z1(int i11) {
    }

    /* renamed from: a2 */
    public void m1340a2(C1552z c1552z) {
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1336W1();
        mo1333R1().mo1375e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(mo1333R1().mo1377g(context));
    }

    /* renamed from: b2 */
    public void m1341b2() {
    }

    /* renamed from: c2 */
    public boolean mo1342c2() {
        Intent intentMo1332A = mo1332A();
        if (intentMo1332A == null) {
            return false;
        }
        if (!m1346g2(intentMo1332A)) {
            m1345f2(intentMo1332A);
            return true;
        }
        C1552z c1552zM6890k = C1552z.m6890k(this);
        m1337X1(c1552zM6890k);
        m1340a2(c1552zM6890k);
        c1552zM6890k.m6895l();
        try {
            AbstractC1528b.m6726u(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar actionBarM1334T1 = m1334T1();
        if (getWindow().hasFeature(0)) {
            if (actionBarM1334T1 == null || !actionBarM1334T1.mo1280f()) {
                super.closeOptionsMenu();
            }
        }
    }

    /* renamed from: d2 */
    public final boolean m1343d2(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar actionBarM1334T1 = m1334T1();
        if (keyCode == 82 && actionBarM1334T1 != null && actionBarM1334T1.mo1290p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e2 */
    public void mo1344e2(Toolbar toolbar) {
        mo1333R1().mo1372L(toolbar);
    }

    /* renamed from: f2 */
    public void m1345f2(Intent intent) {
        AbstractC1536j.m6773e(this, intent);
    }

    @Override // android.app.Activity
    public View findViewById(int i11) {
        return mo1333R1().mo1379k(i11);
    }

    /* renamed from: g2 */
    public boolean m1346g2(Intent intent) {
        return AbstractC1536j.m6774f(this, intent);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return mo1333R1().mo1382q();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f1376B == null && C0683y0.m2497c()) {
            this.f1376B = new C0683y0(this, super.getResources());
        }
        Resources resources = this.f1376B;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        mo1333R1().mo1385u();
    }

    @Override // androidx.appcompat.app.InterfaceC0517d
    /* renamed from: l0 */
    public AbstractC20332b mo1348l0(AbstractC20332b.a aVar) {
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        mo1333R1().mo1386w(configuration);
        if (this.f1376B != null) {
            this.f1376B.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m1341b2();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        mo1333R1().mo1388y();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (m1343d2(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        ActionBar actionBarM1334T1 = m1334T1();
        if (menuItem.getItemId() != 16908332 || actionBarM1334T1 == null || (actionBarM1334T1.mo1283i() & 4) == 0) {
            return false;
        }
        return mo1342c2();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i11, Menu menu) {
        return super.onMenuOpened(i11, menu);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i11, Menu menu) {
        super.onPanelClosed(i11, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        mo1333R1().mo1389z(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        mo1333R1().mo1363A();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        mo1333R1().mo1365C();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        mo1333R1().mo1366D();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i11) {
        super.onTitleChanged(charSequence, i11);
        mo1333R1().mo1374N(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar actionBarM1334T1 = m1334T1();
        if (getWindow().hasFeature(0)) {
            if (actionBarM1334T1 == null || !actionBarM1334T1.mo1291q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int i11) {
        m1336W1();
        mo1333R1().mo1368H(i11);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i11) {
        super.setTheme(i11);
        mo1333R1().mo1373M(i11);
    }

    public AppCompatActivity(int i11) {
        super(i11);
        m1335V1();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m1336W1();
        mo1333R1().mo1369I(view);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1336W1();
        mo1333R1().mo1370J(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC0517d
    /* renamed from: i */
    public void mo1347i(AbstractC20332b abstractC20332b) {
    }

    @Override // androidx.appcompat.app.InterfaceC0517d
    /* renamed from: y0 */
    public void mo1349y0(AbstractC20332b abstractC20332b) {
    }
}
