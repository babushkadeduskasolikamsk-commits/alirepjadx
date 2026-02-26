package a00;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.FragmentManager;
import d00.AbstractC13910m;

/* renamed from: a00.j */
/* loaded from: classes5.dex */
public class C0024j extends DialogInterfaceOnCancelListenerC2066k {

    /* renamed from: J0 */
    public Dialog f41J0;

    /* renamed from: K0 */
    public DialogInterface.OnCancelListener f42K0;

    /* renamed from: L0 */
    public Dialog f43L0;

    /* renamed from: e5 */
    public static C0024j m73e5(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C0024j c0024j = new C0024j();
        Dialog dialog2 = (Dialog) AbstractC13910m.m49336m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c0024j.f41J0 = dialog2;
        if (onCancelListener != null) {
            c0024j.f42K0 = onCancelListener;
        }
        return c0024j;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        Dialog dialog = this.f41J0;
        if (dialog != null) {
            return dialog;
        }
        m9965a5(false);
        if (this.f43L0 == null) {
            this.f43L0 = new AlertDialog.Builder((Context) AbstractC13910m.m49335l(m9594j2())).create();
        }
        return this.f43L0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: d5 */
    public void mo75d5(FragmentManager fragmentManager, String str) {
        super.mo75d5(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f42K0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
