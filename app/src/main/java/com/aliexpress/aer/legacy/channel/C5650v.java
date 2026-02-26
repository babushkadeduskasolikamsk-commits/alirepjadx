package com.aliexpress.aer.legacy.channel;

import dk.C14059a;

/* renamed from: com.aliexpress.aer.legacy.channel.v */
/* loaded from: classes.dex */
public class C5650v extends AbstractC5651w implements InterfaceC5630b {

    /* renamed from: a */
    public String f19295a = null;

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5630b
    /* renamed from: a */
    public void mo22639a(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        C5632d.m22646e("ReferrerSubChannel", "onChannelChanged referrer subChannel: " + str, new Object[0]);
        C5632d.m22646e("ReferrerSubChannel", "update memory cached referrer subChannel to " + str, new Object[0]);
        C5632d.m22646e("ReferrerSubChannel", "update disk cached referrer subChannel to " + str, new Object[0]);
        synchronized (this) {
            this.f19295a = str;
            C14059a.m49704b().m49714k("channelKey", str);
        }
    }

    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() {
        String strM49710g = this.f19295a;
        if (strM49710g == null || strM49710g.trim().isEmpty()) {
            synchronized (this) {
                try {
                    strM49710g = this.f19295a;
                    if (strM49710g == null || strM49710g.trim().isEmpty()) {
                        strM49710g = C14059a.m49704b().m49710g("channelKey", "");
                        this.f19295a = strM49710g;
                        C5632d.m22646e("ReferrerSubChannel", "disk cached referrer subChannel: " + strM49710g, new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            C5632d.m22646e("ReferrerSubChannel", "memory cached referrer subChannel: " + strM49710g, new Object[0]);
        }
        C5632d.m22646e("ReferrerSubChannel", "final referrer subChannel: " + strM49710g, new Object[0]);
        return strM49710g;
    }
}
