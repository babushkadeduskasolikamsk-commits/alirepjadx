package ru.mail.libverify.notifications;

import android.app.Activity;
import android.preference.Preference;
import android.widget.Toast;
import gf0.AbstractC14834h;
import lf0.AbstractC18921a;
import ru.mail.libverify.notifications.SettingsActivity;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* renamed from: ru.mail.libverify.notifications.k */
/* loaded from: classes6.dex */
public final class C21210k implements Preference.OnPreferenceClickListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsActivity.C21195a f63000a;

    /* renamed from: ru.mail.libverify.notifications.k$a */
    public class a implements Preference.OnPreferenceChangeListener {
        public a() {
        }

        @Override // android.preference.Preference.OnPreferenceChangeListener
        public final boolean onPreferenceChange(Preference preference, Object obj) {
            SettingsActivity.C21195a c21195a = C21210k.this.f63000a;
            Activity activity = c21195a.getActivity();
            if (activity == null) {
                return false;
            }
            activity.finish();
            Toast.makeText(activity, c21195a.getResources().getString(AbstractC14834h.f43838C), 1).show();
            AbstractC18921a.m60820c(C21210k.this.f63000a.getActivity(), AbstractC21235e.m68296b(EnumC21234a.UI_NOTIFICATION_SETTINGS_BLOCK, C21210k.this.f63000a.f62975c, Integer.valueOf(Integer.parseInt(obj.toString()))));
            return true;
        }
    }

    public C21210k(SettingsActivity.C21195a c21195a) {
        this.f63000a = c21195a;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        preference.setOnPreferenceChangeListener(new a());
        return true;
    }
}
