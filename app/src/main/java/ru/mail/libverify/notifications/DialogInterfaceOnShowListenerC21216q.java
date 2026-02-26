package ru.mail.libverify.notifications;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import gf0.AbstractC14828b;

/* renamed from: ru.mail.libverify.notifications.q */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnShowListenerC21216q implements DialogInterface.OnShowListener {

    /* renamed from: a */
    public final /* synthetic */ AlertDialog f63017a;

    /* renamed from: b */
    public final /* synthetic */ Context f63018b;

    public DialogInterfaceOnShowListenerC21216q(AlertDialog alertDialog, Context context) {
        this.f63017a = alertDialog;
        this.f63018b = context;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.f63017a.getButton(-1).setTextColor(this.f63018b.getResources().getColor(AbstractC14828b.f43810b));
        this.f63017a.getButton(-2).setTextColor(this.f63018b.getResources().getColor(AbstractC14828b.f43810b));
    }
}
