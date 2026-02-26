package com.aliexpress.aer.legacy.channel;

/* renamed from: com.aliexpress.aer.legacy.channel.u */
/* loaded from: classes.dex */
public class C5649u implements InterfaceC5643o {

    /* renamed from: b */
    public static C5649u f19292b = null;

    /* renamed from: c */
    public static boolean f19293c = true;

    /* renamed from: a */
    public final C5646r f19294a = new C5646r();

    /* renamed from: a */
    public static C5649u m22681a() {
        if (f19292b == null) {
            synchronized (C5649u.class) {
                try {
                    if (f19292b == null) {
                        f19292b = new C5649u();
                    }
                } finally {
                }
            }
        }
        return f19292b;
    }

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() {
        return !f19293c ? "" : this.f19294a.mo22661e();
    }
}
