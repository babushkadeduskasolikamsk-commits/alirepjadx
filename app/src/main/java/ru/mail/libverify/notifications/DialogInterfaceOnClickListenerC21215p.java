package ru.mail.libverify.notifications;

import android.content.DialogInterface;
import ru.mail.libverify.api.AbstractC21064g;

/* renamed from: ru.mail.libverify.notifications.p */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC21215p implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ SmsDialogsActivity f63016a;

    public DialogInterfaceOnClickListenerC21215p(SmsDialogsActivity smsDialogsActivity) {
        this.f63016a = smsDialogsActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        AbstractC21064g.m67480e(this.f63016a).mo67390i();
    }
}
