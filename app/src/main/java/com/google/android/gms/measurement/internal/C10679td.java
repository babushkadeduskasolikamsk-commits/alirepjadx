package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C9250c5;
import com.google.android.gms.internal.measurement.C9286e7;
import com.google.android.gms.internal.measurement.C9387k7;
import com.google.android.gms.internal.measurement.zzin;
import d00.AbstractC13910m;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.gms.measurement.internal.td */
/* loaded from: classes5.dex */
public final class C10679td extends AbstractC10583nd {
    public C10679td(C10472ge c10472ge) {
        super(c10472ge);
    }

    /* renamed from: k */
    private final String m37568k(String str) {
        String strM37632x = this.f31991b.m36981D0().m37632x(str);
        if (TextUtils.isEmpty(strM37632x)) {
            return (String) AbstractC10734x4.f32417r.m37656b(null);
        }
        Uri uri = Uri.parse((String) AbstractC10734x4.f32417r.m37656b(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM37632x).length() + 1 + String.valueOf(authority).length());
        sb2.append(strM37632x);
        sb2.append(".");
        sb2.append(authority);
        builderBuildUpon.authority(sb2.toString());
        return builderBuildUpon.build().toString();
    }

    /* renamed from: l */
    public static final boolean m37569l(String str) {
        String str2 = (String) AbstractC10734x4.f32421t.m37656b(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final C10663sd m37570i(String str) {
        C10384b6 c10384b6M37508L0;
        C10472ge c10472ge = this.f31991b;
        C10384b6 c10384b6M37508L02 = c10472ge.m36984F0().m37508L0(str);
        C10663sd c10663sd = null;
        if (c10384b6M37508L02 == null || !c10384b6M37508L02.m36777V()) {
            return new C10663sd(m37568k(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, null);
        }
        C9286e7 c9286e7M35105D = C9387k7.m35105D();
        c9286e7M35105D.m34885w(2);
        c9286e7M35105D.m34884v((zzin) AbstractC13910m.m49335l(zzin.zzb(c10384b6M37508L02.m36768M())));
        String strM36813p0 = c10384b6M37508L02.m36813p0();
        C9250c5 c9250c5M37631w = c10472ge.m36981D0().m37631w(str);
        if (c9250c5M37631w == null || (c10384b6M37508L0 = c10472ge.m36984F0().m37508L0(str)) == null || ((!c9250c5M37631w.m34821Q() || c9250c5M37631w.m34822R().m35160E() != 100) && !this.f31753a.m36874C().m37417P(str, c10384b6M37508L0.m36805l0()) && (TextUtils.isEmpty(strM36813p0) || Math.abs(strM36813p0.hashCode() % 100) >= c9250c5M37631w.m34822R().m35160E()))) {
            c9286e7M35105D.m34886x(3);
            return new C10663sd(m37568k(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, (C9387k7) c9286e7M35105D.m35209r());
        }
        String strM36811o0 = c10384b6M37508L02.m36811o0();
        c9286e7M35105D.m34885w(2);
        C9250c5 c9250c5M37631w2 = c10472ge.m36981D0().m37631w(c10384b6M37508L02.m36811o0());
        if (c9250c5M37631w2 == null || !c9250c5M37631w2.m34821Q()) {
            this.f31753a.mo36887a().m37588w().m37557b("[sgtm] Missing sgtm_setting in remote config. appId", strM36811o0);
            c9286e7M35105D.m34886x(4);
        } else {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(c10384b6M37508L02.m36805l0())) {
                map.put("x-gtm-server-preview", c10384b6M37508L02.m36805l0());
            }
            String strM35161F = c9250c5M37631w2.m34822R().m35161F();
            zzin zzinVarZzb = zzin.zzb(c10384b6M37508L02.m36768M());
            if (zzinVarZzb != null && zzinVarZzb != zzin.CLIENT_UPLOAD_ELIGIBLE) {
                c9286e7M35105D.m34884v(zzinVarZzb);
            } else if (m37569l(c10384b6M37508L02.m36811o0())) {
                c9286e7M35105D.m34884v(zzin.PINNED_TO_SERVICE_UPLOAD);
            } else if (TextUtils.isEmpty(strM35161F)) {
                c9286e7M35105D.m34884v(zzin.MISSING_SGTM_SERVER_URL);
            } else {
                this.f31753a.mo36887a().m37588w().m37557b("[sgtm] Eligible for client side upload. appId", strM36811o0);
                c9286e7M35105D.m34885w(3);
                c9286e7M35105D.m34884v(zzin.CLIENT_UPLOAD_ELIGIBLE);
                c10663sd = new C10663sd(strM35161F, map, zzlr.SGTM_CLIENT, (C9387k7) c9286e7M35105D.m35209r());
            }
            c9250c5M37631w2.m34822R().m35158C();
            c9250c5M37631w2.m34822R().m35159D();
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36889c();
            if (TextUtils.isEmpty(strM35161F)) {
                c9286e7M35105D.m34886x(6);
                c10433e7.mo36887a().m37588w().m37557b("[sgtm] Local service, missing sgtm_server_url", c10384b6M37508L02.m36811o0());
            } else {
                c10433e7.mo36887a().m37588w().m37557b("[sgtm] Eligible for local service direct upload. appId", strM36811o0);
                c9286e7M35105D.m34885w(5);
                c9286e7M35105D.m34886x(2);
                c10663sd = new C10663sd(strM35161F, map, zzlr.SGTM, (C9387k7) c9286e7M35105D.m35209r());
            }
        }
        return c10663sd != null ? c10663sd : new C10663sd(m37568k(str), Collections.EMPTY_MAP, zzlr.GOOGLE_ANALYTICS, (C9387k7) c9286e7M35105D.m35209r());
    }

    /* renamed from: j */
    public final boolean m37571j(String str, zzin zzinVar) {
        C9250c5 c9250c5M37631w;
        mo36698h();
        return (zzinVar != zzin.CLIENT_UPLOAD_ELIGIBLE || m37569l(str) || (c9250c5M37631w = this.f31991b.m36981D0().m37631w(str)) == null || !c9250c5M37631w.m34821Q() || c9250c5M37631w.m34822R().m35161F().isEmpty()) ? false : true;
    }
}
