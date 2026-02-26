package com.aliexpress.common.p085io.net.akita.net;

/* loaded from: classes4.dex */
public class TracerouteItem {

    /* renamed from: ip */
    public String f23978ip;
    public String time;
    public int ttl;

    public TracerouteItem(String str, String str2, int i11) {
        this.f23978ip = str;
        this.time = str2;
        this.ttl = i11;
    }

    public String toString() {
        return "[ip:" + this.f23978ip + " - time:" + this.time + " - ttl:" + this.ttl + "]";
    }
}
