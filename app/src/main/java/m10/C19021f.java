package m10;

import android.view.View;
import androidx.core.view.ViewCompat;

/* renamed from: m10.f */
/* loaded from: classes5.dex */
public class C19021f {

    /* renamed from: a */
    public final View f55414a;

    /* renamed from: b */
    public int f55415b;

    /* renamed from: c */
    public int f55416c;

    /* renamed from: d */
    public int f55417d;

    /* renamed from: e */
    public int f55418e;

    /* renamed from: f */
    public boolean f55419f = true;

    /* renamed from: g */
    public boolean f55420g = true;

    public C19021f(View view) {
        this.f55414a = view;
    }

    /* renamed from: a */
    public void m60994a() {
        View view = this.f55414a;
        ViewCompat.m7272j0(view, this.f55417d - (view.getTop() - this.f55415b));
        View view2 = this.f55414a;
        ViewCompat.m7270i0(view2, this.f55418e - (view2.getLeft() - this.f55416c));
    }

    /* renamed from: b */
    public int m60995b() {
        return this.f55415b;
    }

    /* renamed from: c */
    public int m60996c() {
        return this.f55417d;
    }

    /* renamed from: d */
    public void m60997d() {
        this.f55415b = this.f55414a.getTop();
        this.f55416c = this.f55414a.getLeft();
    }

    /* renamed from: e */
    public boolean m60998e(int i11) {
        if (!this.f55420g || this.f55418e == i11) {
            return false;
        }
        this.f55418e = i11;
        m60994a();
        return true;
    }

    /* renamed from: f */
    public boolean m60999f(int i11) {
        if (!this.f55419f || this.f55417d == i11) {
            return false;
        }
        this.f55417d = i11;
        m60994a();
        return true;
    }
}
