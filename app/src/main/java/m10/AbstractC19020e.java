package m10;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: m10.e */
/* loaded from: classes5.dex */
public abstract class AbstractC19020e extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: a */
    public C19021f f55411a;

    /* renamed from: b */
    public int f55412b;

    /* renamed from: c */
    public int f55413c;

    public AbstractC19020e() {
        this.f55412b = 0;
        this.f55413c = 0;
    }

    /* renamed from: I */
    public int mo37812I() {
        C19021f c19021f = this.f55411a;
        if (c19021f != null) {
            return c19021f.m60996c();
        }
        return 0;
    }

    /* renamed from: J */
    public void mo60989J(CoordinatorLayout coordinatorLayout, View view, int i11) {
        coordinatorLayout.m6493I(view, i11);
    }

    /* renamed from: K */
    public boolean mo37813K(int i11) {
        C19021f c19021f = this.f55411a;
        if (c19021f != null) {
            return c19021f.m60999f(i11);
        }
        this.f55412b = i11;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        mo60989J(coordinatorLayout, view, i11);
        if (this.f55411a == null) {
            this.f55411a = new C19021f(view);
        }
        this.f55411a.m60997d();
        this.f55411a.m60994a();
        int i12 = this.f55412b;
        if (i12 != 0) {
            this.f55411a.m60999f(i12);
            this.f55412b = 0;
        }
        int i13 = this.f55413c;
        if (i13 == 0) {
            return true;
        }
        this.f55411a.m60998e(i13);
        this.f55413c = 0;
        return true;
    }

    public AbstractC19020e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55412b = 0;
        this.f55413c = 0;
    }
}
