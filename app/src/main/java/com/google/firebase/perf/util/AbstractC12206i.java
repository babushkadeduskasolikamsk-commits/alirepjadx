package com.google.firebase.perf.util;

import android.content.Context;
import android.content.res.Resources;
import java.net.URI;
import w40.C22673a;

/* renamed from: com.google.firebase.perf.util.i */
/* loaded from: classes.dex */
public abstract class AbstractC12206i {

    /* renamed from: a */
    public static String[] f36714a;

    /* renamed from: a */
    public static boolean m43885a(URI uri, Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier == 0) {
            return true;
        }
        C22673a.m72213e().m72214a("Detected domain allowlist, only allowlisted domains will be measured.");
        if (f36714a == null) {
            f36714a = resources.getStringArray(identifier);
        }
        String host = uri.getHost();
        if (host == null) {
            return true;
        }
        for (String str : f36714a) {
            if (host.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
