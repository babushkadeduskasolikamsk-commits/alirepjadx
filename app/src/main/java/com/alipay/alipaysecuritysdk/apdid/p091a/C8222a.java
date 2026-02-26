package com.alipay.alipaysecuritysdk.apdid.p091a;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import p315j$.util.Objects;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.a.a */
/* loaded from: classes.dex */
public final class C8222a {

    /* renamed from: a */
    private static Configuration f25321a;

    /* renamed from: a */
    public static void m30937a(Configuration configuration) {
        f25321a = configuration;
    }

    /* renamed from: b */
    public static void m30938b() {
        if (f25321a == null) {
            C8256b.m31040b("SEC_SDK-apdid", "configuration is null");
            return;
        }
        Objects.toString(f25321a.locale);
        String str = f25321a.gateway;
        boolean z11 = f25321a.needUmid;
        String str2 = f25321a.secret;
        int i11 = f25321a.envMode;
    }

    /* renamed from: a */
    public static Configuration m30936a() {
        Configuration configuration = f25321a;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalArgumentException("please invoke GlobalConfig.setConfiguration() method first");
    }
}
