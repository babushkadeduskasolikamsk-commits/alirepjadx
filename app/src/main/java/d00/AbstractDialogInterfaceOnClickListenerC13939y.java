package d00;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import b00.InterfaceC3166j;

/* renamed from: d00.y */
/* loaded from: classes5.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC13939y implements DialogInterface.OnClickListener {
    /* renamed from: b */
    public static AbstractDialogInterfaceOnClickListenerC13939y m49380b(Activity activity, Intent intent, int i11) {
        return new C13935w(intent, activity, i11);
    }

    /* renamed from: c */
    public static AbstractDialogInterfaceOnClickListenerC13939y m49381c(InterfaceC3166j interfaceC3166j, Intent intent, int i11) {
        return new C13937x(intent, interfaceC3166j, 2);
    }

    /* renamed from: a */
    public abstract void mo49377a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        try {
            try {
                mo49377a();
            } catch (ActivityNotFoundException e11) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e11);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
