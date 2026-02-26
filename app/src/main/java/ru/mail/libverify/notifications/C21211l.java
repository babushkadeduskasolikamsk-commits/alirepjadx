package ru.mail.libverify.notifications;

import android.content.Intent;
import android.preference.Preference;
import ru.mail.libverify.notifications.SettingsActivity;

/* renamed from: ru.mail.libverify.notifications.l */
/* loaded from: classes6.dex */
public final class C21211l implements Preference.OnPreferenceClickListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsActivity.C21195a f63002a;

    public C21211l(SettingsActivity.C21195a c21195a) {
        this.f63002a = c21195a;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        if (this.f63002a.getActivity() == null) {
            return false;
        }
        this.f63002a.getActivity().startActivity(new Intent(this.f63002a.getActivity(), (Class<?>) SmsDialogsActivity.class));
        return true;
    }
}
