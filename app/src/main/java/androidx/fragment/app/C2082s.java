package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.fragment.app.s */
/* loaded from: classes.dex */
public class C2082s {

    /* renamed from: a */
    public final AbstractC2090v f7588a;

    public C2082s(AbstractC2090v abstractC2090v) {
        this.f7588a = abstractC2090v;
    }

    /* renamed from: b */
    public static C2082s m10068b(AbstractC2090v abstractC2090v) {
        return new C2082s((AbstractC2090v) AbstractC1614i.m7169h(abstractC2090v, "callbacks == null"));
    }

    /* renamed from: a */
    public void m10069a(Fragment fragment) {
        FragmentManager fragmentManagerM10111g = this.f7588a.m10111g();
        AbstractC2090v abstractC2090v = this.f7588a;
        fragmentManagerM10111g.m9788p(abstractC2090v, abstractC2090v, fragment);
    }

    /* renamed from: c */
    public void m10070c() {
        this.f7588a.m10111g().m9698D();
    }

    /* renamed from: d */
    public boolean m10071d(MenuItem menuItem) {
        return this.f7588a.m10111g().m9707G(menuItem);
    }

    /* renamed from: e */
    public void m10072e() {
        this.f7588a.m10111g().m9710H();
    }

    /* renamed from: f */
    public void m10073f() {
        this.f7588a.m10111g().m9716J();
    }

    /* renamed from: g */
    public void m10074g() {
        this.f7588a.m10111g().m9741S();
    }

    /* renamed from: h */
    public void m10075h() {
        this.f7588a.m10111g().m9748W();
    }

    /* renamed from: i */
    public void m10076i() {
        this.f7588a.m10111g().m9750X();
    }

    /* renamed from: j */
    public void m10077j() {
        this.f7588a.m10111g().m9754Z();
    }

    /* renamed from: k */
    public boolean m10078k() {
        return this.f7588a.m10111g().m9769h0(true);
    }

    /* renamed from: l */
    public FragmentManager m10079l() {
        return this.f7588a.m10111g();
    }

    /* renamed from: m */
    public void m10080m() {
        this.f7588a.m10111g().m9766f1();
    }

    /* renamed from: n */
    public View m10081n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f7588a.m10111g().m9711H0().onCreateView(view, str, context, attributeSet);
    }
}
