package o10;

import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Iterator;
import java.util.List;
import l10.AbstractC18834a;

/* renamed from: o10.b */
/* loaded from: classes.dex */
public class C19556b extends WindowInsetsAnimationCompat.Callback {

    /* renamed from: c */
    public final View f57456c;

    /* renamed from: d */
    public int f57457d;

    /* renamed from: e */
    public int f57458e;

    /* renamed from: f */
    public final int[] f57459f;

    public C19556b(View view) {
        super(0);
        this.f57459f = new int[2];
        this.f57456c = view;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* renamed from: b */
    public void mo7423b(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f57456c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* renamed from: c */
    public void mo7424c(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f57456c.getLocationOnScreen(this.f57459f);
        this.f57457d = this.f57459f[1];
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* renamed from: d */
    public WindowInsetsCompat mo7425d(WindowInsetsCompat windowInsetsCompat, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((WindowInsetsAnimationCompat) it.next()).m7420c() & WindowInsetsCompat.Type.m7478b()) != 0) {
                this.f57456c.setTranslationY(AbstractC18834a.m60536c(this.f57458e, 0, r0.m7419b()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* renamed from: e */
    public WindowInsetsAnimationCompat.C1648a mo7426e(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.C1648a c1648a) {
        this.f57456c.getLocationOnScreen(this.f57459f);
        int i11 = this.f57457d - this.f57459f[1];
        this.f57458e = i11;
        this.f57456c.setTranslationY(i11);
        return c1648a;
    }
}
