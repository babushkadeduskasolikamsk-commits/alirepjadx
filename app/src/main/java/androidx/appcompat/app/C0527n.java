package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;

/* renamed from: androidx.appcompat.app.n */
/* loaded from: classes.dex */
public class C0527n extends DialogInterfaceOnCancelListenerC2066k {
    public C0527n() {
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        return new DialogC0526m(m9594j2(), mo9960U4());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: c5 */
    public void mo1547c5(Dialog dialog, int i11) {
        if (!(dialog instanceof DialogC0526m)) {
            super.mo1547c5(dialog, i11);
            return;
        }
        DialogC0526m dialogC0526m = (DialogC0526m) dialog;
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC0526m.m1546j(1);
    }

    public C0527n(int i11) {
        super(i11);
    }
}
