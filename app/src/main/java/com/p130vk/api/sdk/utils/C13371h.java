package com.p130vk.api.sdk.utils;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.p130vk.api.sdk.AbstractC13350p;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19770y;

/* renamed from: com.vk.api.sdk.utils.h */
/* loaded from: classes5.dex */
public final class C13371h {

    /* renamed from: a */
    public static final C13371h f39820a = new C13371h();

    /* renamed from: a */
    public final byte[] m47792a(String url) throws Throwable {
        Throwable th2;
        AbstractC19689b0 abstractC19689b0M62859a;
        Intrinsics.checkNotNullParameter(url, "url");
        byte[] bArrM62892b = null;
        try {
            C19687a0 c19687a0Execute = FirebasePerfOkHttpClient.execute(new AbstractC13350p.b().mo47680a().mo62955a(new C19770y.a().m63678l(url).m63668b()));
            if (c19687a0Execute == null) {
                return null;
            }
            abstractC19689b0M62859a = c19687a0Execute.m62859a();
            if (abstractC19689b0M62859a != null) {
                try {
                    bArrM62892b = abstractC19689b0M62859a.m62892b();
                } catch (Exception unused) {
                    if (abstractC19689b0M62859a != null) {
                        abstractC19689b0M62859a.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (abstractC19689b0M62859a != null) {
                        abstractC19689b0M62859a.close();
                    }
                    throw th2;
                }
            }
            if (abstractC19689b0M62859a == null) {
                return bArrM62892b;
            }
            abstractC19689b0M62859a.close();
            return bArrM62892b;
        } catch (Exception unused2) {
            abstractC19689b0M62859a = null;
        } catch (Throwable th4) {
            th2 = th4;
            abstractC19689b0M62859a = null;
        }
    }
}
