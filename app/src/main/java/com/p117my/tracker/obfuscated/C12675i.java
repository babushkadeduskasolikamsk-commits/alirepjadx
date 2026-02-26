package com.p117my.tracker.obfuscated;

import android.content.Intent;
import android.net.Uri;

/* renamed from: com.my.tracker.obfuscated.i */
/* loaded from: classes.dex */
public final class C12675i {

    /* renamed from: a */
    private final C12691m f38015a;

    private C12675i(C12691m c12691m) {
        this.f38015a = c12691m;
    }

    /* renamed from: a */
    public static C12675i m46054a(C12691m c12691m) {
        return new C12675i(c12691m);
    }

    /* renamed from: a */
    public String m46055a(Intent intent) {
        C12728v0.m46439a("DeeplinkHandler: handling deeplink");
        if (intent == null) {
            C12728v0.m46439a("DeeplinkHandler: intent is null");
            return null;
        }
        try {
            Uri data = intent.getData();
            if (data == null) {
                C12728v0.m46439a("DeeplinkHandler: intent data is null");
                return null;
            }
            C12728v0.m46439a("DeeplinkHandler: intent data: " + data);
            String queryParameter = data.getQueryParameter("mt_deeplink");
            String queryParameter2 = data.getQueryParameter("mt_click_id");
            if (queryParameter != null) {
                C12728v0.m46439a("DeeplinkHandler: found mt_deeplink in intent");
            } else {
                C12728v0.m46439a("DeeplinkHandler: mt_deeplink not found in intent");
                queryParameter = data.toString();
            }
            C12728v0.m46439a("DeeplinkHandler: deeplink " + queryParameter);
            C12728v0.m46439a("DeeplinkHandler: clickId " + queryParameter2);
            this.f38015a.m46209a(queryParameter, queryParameter2);
            return queryParameter;
        } catch (Throwable th2) {
            C12728v0.m46444b("DeeplinkHandler error: ", th2);
            return null;
        }
    }
}
