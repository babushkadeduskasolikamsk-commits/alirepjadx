package p239g4;

import android.os.Build;
import android.view.View;

/* renamed from: g4.v */
/* loaded from: classes3.dex */
public class C14738v extends C14737u {

    /* renamed from: i */
    public static boolean f43609i = true;

    @Override // p239g4.AbstractC14740x
    /* renamed from: g */
    public void mo51871g(View view, int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo51871g(view, i11);
        } else if (f43609i) {
            try {
                view.setTransitionVisibility(i11);
            } catch (NoSuchMethodError unused) {
                f43609i = false;
            }
        }
    }
}
