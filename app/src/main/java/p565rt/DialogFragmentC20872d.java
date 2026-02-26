package p565rt;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* renamed from: rt.d */
/* loaded from: classes4.dex */
public class DialogFragmentC20872d extends DialogFragment {

    /* renamed from: a */
    public a f61828a;

    /* renamed from: rt.d$a */
    public interface a {
        void onCancel();

        void onDismiss();
    }

    /* renamed from: a */
    public void m66767a(a aVar) {
        this.f61828a = aVar;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        a aVar = this.f61828a;
        if (aVar != null) {
            aVar.onCancel();
            this.f61828a = null;
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new ProgressDialog(getActivity());
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f61828a;
        if (aVar != null) {
            aVar.onDismiss();
            this.f61828a = null;
        }
    }
}
