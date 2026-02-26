package x10;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: x10.b */
/* loaded from: classes5.dex */
public final class C22876b {

    /* renamed from: a */
    public final View f67790a;

    /* renamed from: b */
    public boolean f67791b = false;

    /* renamed from: c */
    public int f67792c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C22876b(InterfaceC22875a interfaceC22875a) {
        this.f67790a = (View) interfaceC22875a;
    }

    /* renamed from: a */
    public final void m72512a() {
        ViewParent parent = this.f67790a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m6507g(this.f67790a);
        }
    }

    /* renamed from: b */
    public int m72513b() {
        return this.f67792c;
    }

    /* renamed from: c */
    public boolean m72514c() {
        return this.f67791b;
    }

    /* renamed from: d */
    public void m72515d(Bundle bundle) {
        this.f67791b = bundle.getBoolean("expanded", false);
        this.f67792c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f67791b) {
            m72512a();
        }
    }

    /* renamed from: e */
    public Bundle m72516e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f67791b);
        bundle.putInt("expandedComponentIdHint", this.f67792c);
        return bundle;
    }

    /* renamed from: f */
    public void m72517f(int i11) {
        this.f67792c = i11;
    }
}
