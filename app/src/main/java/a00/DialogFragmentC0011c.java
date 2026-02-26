package a00;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import d00.AbstractC13910m;

/* renamed from: a00.c */
/* loaded from: classes5.dex */
public class DialogFragmentC0011c extends DialogFragment {

    /* renamed from: a */
    public Dialog f10a;

    /* renamed from: b */
    public DialogInterface.OnCancelListener f11b;

    /* renamed from: c */
    public Dialog f12c;

    /* renamed from: a */
    public static DialogFragmentC0011c m7a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0011c dialogFragmentC0011c = new DialogFragmentC0011c();
        Dialog dialog2 = (Dialog) AbstractC13910m.m49336m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC0011c.f10a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC0011c.f11b = onCancelListener;
        }
        return dialogFragmentC0011c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f10a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f12c == null) {
            this.f12c = new AlertDialog.Builder((Context) AbstractC13910m.m49335l(getActivity())).create();
        }
        return this.f12c;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
