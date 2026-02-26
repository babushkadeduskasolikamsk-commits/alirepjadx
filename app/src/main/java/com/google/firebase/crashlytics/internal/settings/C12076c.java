package com.google.firebase.crashlytics.internal.settings;

import android.text.TextUtils;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.crashlytics.internal.common.C12028y;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import t30.C21734g;
import x30.C22900a;
import x30.C22901b;
import x30.C22902c;

/* renamed from: com.google.firebase.crashlytics.internal.settings.c */
/* loaded from: classes.dex */
public class C12076c implements InterfaceC12084k {

    /* renamed from: a */
    public final String f36384a;

    /* renamed from: b */
    public final C22901b f36385b;

    /* renamed from: c */
    public final C21734g f36386c;

    public C12076c(String str, C22901b c22901b) {
        this(str, c22901b, C21734g.m69545f());
    }

    @Override // com.google.firebase.crashlytics.internal.settings.InterfaceC12084k
    /* renamed from: a */
    public JSONObject mo43411a(C12083j c12083j, boolean z11) {
        CrashlyticsWorkers.m43373d();
        if (!z11) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapM43416f = m43416f(c12083j);
            C22900a c22900aM43412b = m43412b(m43414d(mapM43416f), c12083j);
            this.f36386c.m69547b("Requesting settings from " + this.f36384a);
            this.f36386c.m69553i("Settings query params were: " + mapM43416f);
            return m43417g(c22900aM43412b.m72555c());
        } catch (IOException e11) {
            this.f36386c.m69550e("Settings request failed.", e11);
            return null;
        }
    }

    /* renamed from: b */
    public final C22900a m43412b(C22900a c22900a, C12083j c12083j) {
        m43413c(c22900a, "X-CRASHLYTICS-GOOGLE-APP-ID", c12083j.f36413a);
        m43413c(c22900a, "X-CRASHLYTICS-API-CLIENT-TYPE", ConstantDeviceInfo.APP_PLATFORM);
        m43413c(c22900a, "X-CRASHLYTICS-API-CLIENT-VERSION", C12028y.m43351n());
        m43413c(c22900a, "Accept", MimeType.JSON);
        m43413c(c22900a, "X-CRASHLYTICS-DEVICE-MODEL", c12083j.f36414b);
        m43413c(c22900a, "X-CRASHLYTICS-OS-BUILD-VERSION", c12083j.f36415c);
        m43413c(c22900a, "X-CRASHLYTICS-OS-DISPLAY-VERSION", c12083j.f36416d);
        m43413c(c22900a, "X-CRASHLYTICS-INSTALLATION-ID", c12083j.f36417e.mo43224a().mo43175c());
        return c22900a;
    }

    /* renamed from: c */
    public final void m43413c(C22900a c22900a, String str, String str2) {
        if (str2 != null) {
            c22900a.m72556d(str, str2);
        }
    }

    /* renamed from: d */
    public C22900a m43414d(Map map) {
        return this.f36385b.m72558a(this.f36384a, map).m72556d("User-Agent", "Crashlytics Android SDK/" + C12028y.m43351n()).m72556d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* renamed from: e */
    public final JSONObject m43415e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e11) {
            this.f36386c.m69556l("Failed to parse settings JSON from " + this.f36384a, e11);
            this.f36386c.m69555k("Settings response " + str);
            return null;
        }
    }

    /* renamed from: f */
    public final Map m43416f(C12083j c12083j) {
        HashMap map = new HashMap();
        map.put("build_version", c12083j.f36420h);
        map.put("display_version", c12083j.f36419g);
        map.put("source", Integer.toString(c12083j.f36421i));
        String str = c12083j.f36418f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    /* renamed from: g */
    public JSONObject m43417g(C22902c c22902c) {
        int iM72560b = c22902c.m72560b();
        this.f36386c.m69553i("Settings response code was: " + iM72560b);
        if (m43418h(iM72560b)) {
            return m43415e(c22902c.m72559a());
        }
        this.f36386c.m69549d("Settings request failed; (status: " + iM72560b + ") from " + this.f36384a);
        return null;
    }

    /* renamed from: h */
    public boolean m43418h(int i11) {
        return i11 == 200 || i11 == 201 || i11 == 202 || i11 == 203;
    }

    public C12076c(String str, C22901b c22901b, C21734g c21734g) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f36386c = c21734g;
        this.f36385b = c22901b;
        this.f36384a = str;
    }
}
