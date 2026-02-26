package p239g4;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: g4.t */
/* loaded from: classes3.dex */
public class C14736t extends AbstractC14735s {

    /* renamed from: f */
    public static boolean f43606f = true;

    /* renamed from: g */
    public static boolean f43607g = true;

    @Override // p239g4.AbstractC14740x
    /* renamed from: h */
    public void mo51868h(View view, Matrix matrix) {
        if (f43606f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f43606f = false;
            }
        }
    }

    @Override // p239g4.AbstractC14740x
    /* renamed from: i */
    public void mo51869i(View view, Matrix matrix) {
        if (f43607g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f43607g = false;
            }
        }
    }
}
