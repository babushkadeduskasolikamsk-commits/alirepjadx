package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.firebase.messaging.Constants;

/* renamed from: com.google.android.gms.measurement.internal.ve */
/* loaded from: classes5.dex */
public final class C10712ve {

    /* renamed from: a */
    public final C10433e7 f32265a;

    public C10712ve(C10433e7 c10433e7) {
        this.f32265a = c10433e7;
    }

    /* renamed from: a */
    public final void m37638a() {
        C10433e7 c10433e7 = this.f32265a;
        c10433e7.mo36888b().mo36698h();
        if (m37642e()) {
            if (m37641d()) {
                c10433e7.m36905x().f31807x.m37058b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                c10433e7.m36873B().m37318t("auto", "_cmpx", bundle);
            } else {
                String strM37057a = c10433e7.m36905x().f31807x.m37057a();
                if (TextUtils.isEmpty(strM37057a)) {
                    c10433e7.mo36887a().m37581p().m37556a("Cache still valid but referrer not found");
                } else {
                    long jM36933a = c10433e7.m36905x().f31808y.m36933a() / 3600000;
                    Uri uri = Uri.parse(strM37057a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jM36933a - 1) * 3600000);
                    Object obj = pair.first;
                    c10433e7.m36873B().m37318t(obj == null ? "app" : (String) obj, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                }
                c10433e7.m36905x().f31807x.m37058b(null);
            }
            c10433e7.m36905x().f31808y.m36934b(0L);
        }
    }

    /* renamed from: b */
    public final void m37639b(String str, Bundle bundle) {
        String string;
        C10433e7 c10433e7 = this.f32265a;
        c10433e7.mo36888b().mo36698h();
        if (c10433e7.m36893g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        c10433e7.m36905x().f31807x.m37058b(string);
        c10433e7.m36905x().f31808y.m36934b(c10433e7.mo36891e().currentTimeMillis());
    }

    /* renamed from: c */
    public final void m37640c() {
        if (m37642e() && m37641d()) {
            this.f32265a.m36905x().f31807x.m37058b(null);
        }
    }

    /* renamed from: d */
    public final boolean m37641d() {
        if (!m37642e()) {
            return false;
        }
        C10433e7 c10433e7 = this.f32265a;
        return c10433e7.mo36891e().currentTimeMillis() - c10433e7.m36905x().f31808y.m36933a() > c10433e7.m36904w().m37138D(null, AbstractC10734x4.f32403k0);
    }

    /* renamed from: e */
    public final boolean m37642e() {
        return this.f32265a.m36905x().f31808y.m36933a() > 0;
    }
}
