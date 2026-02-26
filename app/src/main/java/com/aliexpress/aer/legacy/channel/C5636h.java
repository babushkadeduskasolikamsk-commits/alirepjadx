package com.aliexpress.aer.legacy.channel;

/* renamed from: com.aliexpress.aer.legacy.channel.h */
/* loaded from: classes.dex */
public class C5636h implements InterfaceC5643o, InterfaceC5630b {

    /* renamed from: d */
    public static String f19280d;

    /* renamed from: a */
    public final AbstractC5629a f19281a = new C5639k();

    /* renamed from: b */
    public final C5644p f19282b = new C5644p();

    /* renamed from: c */
    public final C5650v f19283c = new C5650v();

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5630b
    /* renamed from: a */
    public void mo22639a(String str) {
        C5632d.m22646e("ChannelStrategy", "onChannelChanged subChannel: " + str, new Object[0]);
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        synchronized (this) {
            this.f19283c.mo22639a(str);
            f19280d = null;
            C5632d.m22646e("ChannelStrategy", "set memory cached sChannel is null, need to refresh the channel", new Object[0]);
            mo22661e();
        }
    }

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() {
        String strMo22661e;
        String strMo22661e2 = f19280d;
        if (strMo22661e2 == null) {
            synchronized (this) {
                try {
                    strMo22661e2 = f19280d;
                    if (strMo22661e2 == null) {
                        strMo22661e2 = C5649u.m22681a().mo22661e();
                        C5632d.m22646e("ChannelStrategy", "PreInstalled channel: " + strMo22661e2, new Object[0]);
                        if (strMo22661e2 == null || strMo22661e2.trim().isEmpty()) {
                            strMo22661e2 = this.f19282b.mo22661e();
                            C5632d.m22646e("ChannelStrategy", "MultiChannelApk channel: " + strMo22661e2, new Object[0]);
                        }
                        if (strMo22661e2 == null || strMo22661e2.trim().isEmpty()) {
                            strMo22661e2 = this.f19281a.mo22661e();
                            C5632d.m22646e("ChannelStrategy", "DefaultChannel channel: " + strMo22661e2, new Object[0]);
                        }
                        if ("play".equals(strMo22661e2) && (strMo22661e = this.f19283c.mo22661e()) != null && !strMo22661e.trim().isEmpty()) {
                            strMo22661e2 = strMo22661e2 + "_" + strMo22661e;
                            C5632d.m22646e("ChannelStrategy", "ReferrerSubChannel channel: " + strMo22661e2, new Object[0]);
                        }
                        f19280d = strMo22661e2;
                    }
                } finally {
                }
            }
        }
        C5632d.m22646e("ChannelStrategy", "final channel: " + strMo22661e2, new Object[0]);
        return strMo22661e2;
    }
}
