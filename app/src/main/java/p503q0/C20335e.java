package p503q0;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p503q0.AbstractC20332b;

/* renamed from: q0.e */
/* loaded from: classes3.dex */
public class C20335e extends AbstractC20332b implements C0545d.a {

    /* renamed from: c */
    public Context f59833c;

    /* renamed from: d */
    public ActionBarContextView f59834d;

    /* renamed from: e */
    public AbstractC20332b.a f59835e;

    /* renamed from: f */
    public WeakReference f59836f;

    /* renamed from: g */
    public boolean f59837g;

    /* renamed from: h */
    public boolean f59838h;

    /* renamed from: i */
    public C0545d f59839i;

    public C20335e(Context context, ActionBarContextView actionBarContextView, AbstractC20332b.a aVar, boolean z11) {
        this.f59833c = context;
        this.f59834d = actionBarContextView;
        this.f59835e = aVar;
        C0545d c0545dM1722X = new C0545d(actionBarContextView.getContext()).m1722X(1);
        this.f59839i = c0545dM1722X;
        c0545dM1722X.mo1721W(this);
        this.f59838h = z11;
    }

    @Override // androidx.appcompat.view.menu.C0545d.a
    /* renamed from: a */
    public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
        return this.f59835e.mo1481c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0545d.a
    /* renamed from: b */
    public void mo1435b(C0545d c0545d) {
        mo1622k();
        this.f59834d.m1814l();
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: c */
    public void mo1616c() {
        if (this.f59837g) {
            return;
        }
        this.f59837g = true;
        this.f59835e.mo1482d(this);
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: d */
    public View mo1617d() {
        WeakReference weakReference = this.f59836f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: e */
    public Menu mo1618e() {
        return this.f59839i;
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: f */
    public MenuInflater mo1619f() {
        return new C20337g(this.f59834d.getContext());
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: g */
    public CharSequence mo1620g() {
        return this.f59834d.getSubtitle();
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: i */
    public CharSequence mo1621i() {
        return this.f59834d.getTitle();
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: k */
    public void mo1622k() {
        this.f59835e.mo1480b(this, this.f59839i);
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: l */
    public boolean mo1623l() {
        return this.f59834d.m1812j();
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: m */
    public void mo1624m(View view) {
        this.f59834d.setCustomView(view);
        this.f59836f = view != null ? new WeakReference(view) : null;
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: n */
    public void mo1625n(int i11) {
        mo1626o(this.f59833c.getString(i11));
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: o */
    public void mo1626o(CharSequence charSequence) {
        this.f59834d.setSubtitle(charSequence);
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: q */
    public void mo1627q(int i11) {
        mo1628r(this.f59833c.getString(i11));
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: r */
    public void mo1628r(CharSequence charSequence) {
        this.f59834d.setTitle(charSequence);
    }

    @Override // p503q0.AbstractC20332b
    /* renamed from: s */
    public void mo1629s(boolean z11) {
        super.mo1629s(z11);
        this.f59834d.setTitleOptional(z11);
    }
}
