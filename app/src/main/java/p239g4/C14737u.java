package p239g4;

import android.view.View;

/* renamed from: g4.u */
/* loaded from: classes3.dex */
public class C14737u extends C14736t {

    /* renamed from: h */
    public static boolean f43608h = true;

    @Override // p239g4.AbstractC14740x
    /* renamed from: e */
    public void mo51870e(View view, int i11, int i12, int i13, int i14) {
        if (f43608h) {
            try {
                view.setLeftTopRightBottom(i11, i12, i13, i14);
            } catch (NoSuchMethodError unused) {
                f43608h = false;
            }
        }
    }
}
