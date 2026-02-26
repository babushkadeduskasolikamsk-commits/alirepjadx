package com.aliexpress.aer.legacy.channel;

/* renamed from: com.aliexpress.aer.legacy.channel.t */
/* loaded from: classes.dex */
public class C5648t {

    /* renamed from: a */
    public static boolean f19291a = false;

    /* renamed from: a */
    public void m22680a() {
        if (f19291a) {
            return;
        }
        synchronized (this) {
            try {
                if (!f19291a) {
                    f19291a = true;
                    C5632d.m22646e("PreInstalledFraudDetector", "start fraud detect thread", new Object[0]);
                    new C5640l().start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
