package p239g4;

import android.view.View;

/* renamed from: g4.s */
/* loaded from: classes3.dex */
public abstract class AbstractC14735s extends AbstractC14740x {

    /* renamed from: e */
    public static boolean f43605e = true;

    @Override // p239g4.AbstractC14740x
    /* renamed from: c */
    public float mo51865c(View view) {
        if (f43605e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f43605e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // p239g4.AbstractC14740x
    /* renamed from: f */
    public void mo51867f(View view, float f11) {
        if (f43605e) {
            try {
                view.setTransitionAlpha(f11);
                return;
            } catch (NoSuchMethodError unused) {
                f43605e = false;
            }
        }
        view.setAlpha(f11);
    }

    @Override // p239g4.AbstractC14740x
    /* renamed from: a */
    public void mo51864a(View view) {
    }

    @Override // p239g4.AbstractC14740x
    /* renamed from: d */
    public void mo51866d(View view) {
    }
}
