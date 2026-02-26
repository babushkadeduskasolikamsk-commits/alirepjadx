package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1678g;
import androidx.view.AbstractC0435c0;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.DialogC0446j;
import p378l0.AbstractC18815a;
import p503q0.AbstractC20332b;

/* renamed from: androidx.appcompat.app.m */
/* loaded from: classes.dex */
public class DialogC0526m extends DialogC0446j implements InterfaceC0517d {

    /* renamed from: d */
    public AppCompatDelegate f1507d;

    /* renamed from: e */
    public final AbstractC1678g.a f1508e;

    public DialogC0526m(Context context, int i11) {
        super(context, m1542f(context, i11));
        this.f1508e = new AbstractC1678g.a() { // from class: androidx.appcompat.app.l
            @Override // androidx.core.view.AbstractC1678g.a
            /* renamed from: G */
            public final boolean mo1541G(KeyEvent keyEvent) {
                return this.f1506a.m1545h(keyEvent);
            }
        };
        AppCompatDelegate appCompatDelegateM1544e = m1544e();
        appCompatDelegateM1544e.mo1373M(m1542f(context, i11));
        appCompatDelegateM1544e.mo1387x(null);
    }

    /* renamed from: f */
    private static int m1542f(Context context, int i11) {
        if (i11 != 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC18815a.f54483x, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: g */
    private void m1543g() {
        AbstractC2181w0.m10426a(getWindow().getDecorView(), this);
        AbstractC2771f.m13087a(getWindow().getDecorView(), this);
        AbstractC0435c0.m1202a(getWindow().getDecorView(), this);
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1544e().mo1375e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m1544e().mo1388y();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC1678g.m7594e(this.f1508e, getWindow().getDecorView(), this, keyEvent);
    }

    /* renamed from: e */
    public AppCompatDelegate m1544e() {
        if (this.f1507d == null) {
            this.f1507d = AppCompatDelegate.m1357i(this, this);
        }
        return this.f1507d;
    }

    @Override // android.app.Dialog
    public View findViewById(int i11) {
        return m1544e().mo1379k(i11);
    }

    /* renamed from: h */
    public boolean m1545h(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m1544e().mo1385u();
    }

    /* renamed from: j */
    public boolean m1546j(int i11) {
        return m1544e().mo1367G(i11);
    }

    @Override // androidx.appcompat.app.InterfaceC0517d
    /* renamed from: l0 */
    public AbstractC20332b mo1348l0(AbstractC20332b.a aVar) {
        return null;
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m1544e().mo1384t();
        super.onCreate(bundle);
        m1544e().mo1387x(bundle);
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void onStop() {
        super.onStop();
        m1544e().mo1366D();
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(int i11) {
        m1543g();
        m1544e().mo1368H(i11);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m1544e().mo1374N(charSequence);
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(View view) {
        m1543g();
        m1544e().mo1369I(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i11) {
        super.setTitle(i11);
        m1544e().mo1374N(getContext().getString(i11));
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1543g();
        m1544e().mo1370J(view, layoutParams);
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
