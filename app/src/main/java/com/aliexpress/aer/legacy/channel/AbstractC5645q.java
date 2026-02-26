package com.aliexpress.aer.legacy.channel;

/* renamed from: com.aliexpress.aer.legacy.channel.q */
/* loaded from: classes.dex */
public abstract class AbstractC5645q extends AbstractC5629a {
    /* renamed from: b */
    public abstract boolean mo22673b(String str);

    /* renamed from: c */
    public abstract String mo22674c();

    /* renamed from: d */
    public abstract void mo22675d(boolean z11);

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() {
        boolean zMo22673b;
        try {
            zMo22673b = mo22673b(C5631c.m22640b().m22642a().getPackageName());
        } catch (Throwable unused) {
            zMo22673b = false;
        }
        try {
            mo22675d(zMo22673b);
        } catch (Exception unused2) {
        }
        if (!zMo22673b) {
            return null;
        }
        String strMo22674c = mo22674c();
        if (strMo22674c == null || strMo22674c.length() == 0) {
            throw new ChannelIdNotValidException("Invalid channel id, you need to provide a unique channel id");
        }
        return strMo22674c;
    }
}
