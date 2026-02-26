package com.google.firebase.perf.config;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import r40.AbstractC20657a;

/* loaded from: classes.dex */
public final class ConfigurationConstants$LogSourceName extends AbstractC12179u {

    /* renamed from: a */
    public static ConfigurationConstants$LogSourceName f36609a;

    /* renamed from: b */
    public static final Map f36610b = Collections.unmodifiableMap(new HashMap<Long, String>() { // from class: com.google.firebase.perf.config.ConfigurationConstants$LogSourceName.1
        {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    });

    /* renamed from: e */
    public static synchronized ConfigurationConstants$LogSourceName m43681e() {
        try {
            if (f36609a == null) {
                f36609a = new ConfigurationConstants$LogSourceName();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36609a;
    }

    /* renamed from: f */
    public static String m43682f(long j11) {
        return (String) f36610b.get(Long.valueOf(j11));
    }

    /* renamed from: g */
    public static boolean m43683g(long j11) {
        return f36610b.containsKey(Long.valueOf(j11));
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_log_source";
    }

    /* renamed from: d */
    public String m43686d() {
        return AbstractC20657a.f60821c;
    }
}
