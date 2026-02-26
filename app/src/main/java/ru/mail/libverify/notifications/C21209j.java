package ru.mail.libverify.notifications;

import android.app.AlertDialog;
import android.preference.Preference;
import ru.mail.libverify.notifications.SettingsActivity;

/* renamed from: ru.mail.libverify.notifications.j */
/* loaded from: classes6.dex */
public final class C21209j implements Preference.OnPreferenceClickListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsActivity.C21195a f62999a;

    public C21209j(SettingsActivity.C21195a c21195a) {
        this.f62999a = c21195a;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        AlertDialog alertDialogM68196d = this.f62999a.m68196d();
        if (alertDialogM68196d == null) {
            return false;
        }
        alertDialogM68196d.show();
        return true;
    }
}
