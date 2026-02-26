package ru.mail.libverify.notifications;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.text.TextUtils;
import android.view.Menu;
import android.widget.Toast;
import gf0.AbstractC14828b;
import gf0.AbstractC14829c;
import gf0.AbstractC14834h;
import gf0.AbstractC14836j;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import p613t2.AbstractC21672a;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.p574i.AbstractActivityC21143a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class SettingsActivity extends AbstractActivityC21143a {

    /* renamed from: ru.mail.libverify.notifications.SettingsActivity$a */
    public static class C21195a extends PreferenceFragment implements InterfaceC21206g {

        /* renamed from: a */
        public String f62973a;

        /* renamed from: b */
        public String f62974b;

        /* renamed from: c */
        public String f62975c;

        /* renamed from: ru.mail.libverify.notifications.SettingsActivity$a$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C21195a c21195a = C21195a.this;
                Activity activity = c21195a.getActivity();
                if (activity == null) {
                    return;
                }
                activity.finish();
                Toast.makeText(activity, c21195a.getResources().getString(AbstractC14834h.f43838C), 1).show();
                AbstractC18921a.m60820c(C21195a.this.getActivity(), AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_SETTINGS_REPORT_REUSE, C21195a.this.f62975c));
            }
        }

        @Override // ru.mail.libverify.notifications.InterfaceC21206g
        /* renamed from: b */
        public final void mo68195b(InterfaceC21073j.b bVar) throws Resources.NotFoundException {
            if (bVar == null || getActivity() == null || !TextUtils.equals(bVar.f62499f, this.f62975c)) {
                AbstractC15131a.m52859h("SettingsActivity", "no such notification with id %s or activity has been finished", this.f62975c);
                if (getActivity() != null) {
                    getActivity().finish();
                    return;
                }
                return;
            }
            AbstractC18921a.m60820c(getActivity(), AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_SETTINGS_SHOWN, this.f62975c));
            String string = bVar.f62498e;
            if (string.length() > 4) {
                StringBuilder sb2 = new StringBuilder(string.length());
                int length = string.length() - 4;
                for (int i11 = 0; i11 < length; i11++) {
                    sb2.append('*');
                }
                sb2.append(string.substring(length));
                string = sb2.toString();
            }
            this.f62973a = string;
            this.f62974b = bVar.f62495b;
            boolean z11 = bVar.f62502i;
            addPreferencesFromResource(AbstractC14836j.f43867a);
            Preference preferenceFindPreference = findPreference("preference_report_reuse");
            preferenceFindPreference.setTitle(String.format(getResources().getString(AbstractC14834h.f43836A), this.f62973a));
            preferenceFindPreference.setOnPreferenceClickListener(new C21209j(this));
            findPreference("preference_block_notifications").setOnPreferenceClickListener(new C21210k(this));
            Preference preferenceFindPreference2 = findPreference("preference_show_history");
            if (z11) {
                preferenceFindPreference2.setOnPreferenceClickListener(new C21211l(this));
            } else {
                getPreferenceScreen().removeAll();
                getPreferenceScreen().addPreference(preferenceFindPreference);
                getPreferenceScreen().addPreference(preferenceFindPreference2);
            }
            getActivity().setTitle(getResources().getString(AbstractC14834h.f43839D) + " (" + this.f62974b + ")");
        }

        /* renamed from: d */
        public final AlertDialog m68196d() {
            Activity activity = getActivity();
            if (activity == null) {
                return null;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(this.f62974b);
            Drawable drawableM69447r = AbstractC21672a.m69447r(getResources().getDrawable(AbstractC14829c.f43811a));
            AbstractC21672a.m69443n(drawableM69447r, getResources().getColor(AbstractC14828b.f43809a));
            builder.setIcon(drawableM69447r);
            builder.setMessage(String.format(getResources().getString(AbstractC14834h.f43837B), this.f62973a));
            builder.setPositiveButton(getString(AbstractC14834h.f43858s), new a());
            builder.setNegativeButton(getString(AbstractC14834h.f43857r), (DialogInterface.OnClickListener) null);
            return builder.create();
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            if (this.f62975c == null) {
                String string = getArguments().getString("notification_id");
                this.f62975c = string;
                if (TextUtils.isEmpty(string)) {
                    getActivity().finish();
                } else {
                    AbstractC18921a.m60820c(getActivity(), AbstractC21235e.m68296b(EnumC21234a.UI_NOTIFICATION_GET_INFO, this.f62975c, new C21205f(this)));
                }
            }
        }

        @Override // android.app.Fragment
        public final void setArguments(Bundle bundle) {
            super.setArguments(bundle);
            if (this.f62975c == null) {
                String string = getArguments().getString("notification_id");
                this.f62975c = string;
                if (TextUtils.isEmpty(string)) {
                    getActivity().finish();
                } else {
                    AbstractC18921a.m60820c(getActivity(), AbstractC21235e.m68296b(EnumC21234a.UI_NOTIFICATION_GET_INFO, this.f62975c, new C21205f(this)));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        AbstractC15131a.m52863l("SettingsActivity", "create with %s", AbstractC21229m.m68273c(intent.getExtras()));
        C21195a c21195a = new C21195a();
        c21195a.setArguments(getIntent().getExtras());
        getFragmentManager().beginTransaction().replace(R.id.content, c21195a).commit();
        AbstractC21214o.m68227f(this, AbstractC14829c.f43811a, getResources().getString(AbstractC14834h.f43839D), false, false);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }
}
