package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: androidx.core.view.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1668b {

    /* renamed from: a */
    public final Context f6394a;

    /* renamed from: b */
    public a f6395b;

    /* renamed from: c */
    public b f6396c;

    /* renamed from: androidx.core.view.b$a */
    public interface a {
        /* renamed from: b */
        void mo1864b(boolean z11);
    }

    /* renamed from: androidx.core.view.b$b */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z11);
    }

    public AbstractC1668b(Context context) {
        this.f6394a = context;
    }

    /* renamed from: a */
    public abstract boolean mo7550a();

    /* renamed from: b */
    public abstract boolean mo7551b();

    /* renamed from: c */
    public abstract View mo7552c(MenuItem menuItem);

    /* renamed from: d */
    public abstract boolean mo7553d();

    /* renamed from: e */
    public abstract void mo7554e(SubMenu subMenu);

    /* renamed from: f */
    public abstract boolean mo7555f();

    /* renamed from: g */
    public void m7556g() {
        this.f6396c = null;
        this.f6395b = null;
    }

    /* renamed from: h */
    public void m7557h(a aVar) {
        this.f6395b = aVar;
    }

    /* renamed from: i */
    public abstract void mo7558i(b bVar);

    /* renamed from: j */
    public void m7559j(boolean z11) {
        a aVar = this.f6395b;
        if (aVar != null) {
            aVar.mo1864b(z11);
        }
    }
}
