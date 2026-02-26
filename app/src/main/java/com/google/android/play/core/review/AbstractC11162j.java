package com.google.android.play.core.review;

import android.os.Bundle;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import r20.C20633i;

/* renamed from: com.google.android.play.core.review.j */
/* loaded from: classes5.dex */
public abstract class AbstractC11162j {

    /* renamed from: a */
    public static final Set f34841a = new HashSet(Arrays.asList("native", PluginErrorDetails.Platform.UNITY));

    /* renamed from: b */
    public static final Map f34842b = new HashMap();

    /* renamed from: c */
    public static final C20633i f34843c = new C20633i("PlayCoreVersion");

    /* renamed from: a */
    public static Bundle m40433a() {
        Bundle bundle = new Bundle();
        Map mapM40434b = m40434b();
        bundle.putInt("playcore_version_code", ((Integer) mapM40434b.get("java")).intValue());
        if (mapM40434b.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) mapM40434b.get("native")).intValue());
        }
        if (mapM40434b.containsKey(PluginErrorDetails.Platform.UNITY)) {
            bundle.putInt("playcore_unity_version", ((Integer) mapM40434b.get(PluginErrorDetails.Platform.UNITY)).intValue());
        }
        return bundle;
    }

    /* renamed from: b */
    public static synchronized Map m40434b() {
        Map map;
        map = f34842b;
        map.put("java", 11004);
        return map;
    }
}
