package p239g4;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: g4.w */
/* loaded from: classes3.dex */
public class C14739w extends C14738v {
    @Override // p239g4.AbstractC14735s, p239g4.AbstractC14740x
    /* renamed from: c */
    public float mo51865c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p239g4.C14737u, p239g4.AbstractC14740x
    /* renamed from: e */
    public void mo51870e(View view, int i11, int i12, int i13, int i14) {
        view.setLeftTopRightBottom(i11, i12, i13, i14);
    }

    @Override // p239g4.AbstractC14735s, p239g4.AbstractC14740x
    /* renamed from: f */
    public void mo51867f(View view, float f11) {
        view.setTransitionAlpha(f11);
    }

    @Override // p239g4.C14738v, p239g4.AbstractC14740x
    /* renamed from: g */
    public void mo51871g(View view, int i11) {
        view.setTransitionVisibility(i11);
    }

    @Override // p239g4.C14736t, p239g4.AbstractC14740x
    /* renamed from: h */
    public void mo51868h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p239g4.C14736t, p239g4.AbstractC14740x
    /* renamed from: i */
    public void mo51869i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
