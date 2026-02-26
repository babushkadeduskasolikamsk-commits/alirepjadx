package com.aliexpress.aer.legacy.channel;

import java.util.Map;

/* renamed from: com.aliexpress.aer.legacy.channel.i */
/* loaded from: classes.dex */
public class C5637i {

    /* renamed from: c */
    public static C5637i f19284c;

    /* renamed from: a */
    public InterfaceC5638j f19285a;

    /* renamed from: b */
    public InterfaceC5638j f19286b = new a();

    /* renamed from: com.aliexpress.aer.legacy.channel.i$a */
    public class a implements InterfaceC5638j {
        public a() {
        }

        @Override // com.aliexpress.aer.legacy.channel.InterfaceC5638j
        /* renamed from: a */
        public void mo22662a(String str, Map map) {
            C5632d.m22643a("ChannelTrackProxy", "Events cannot be reported, Please invoke setChannelTrackProxy(ChannelTrackProxy mChannelTrackProxy) method first, to provide a ChannelTrackProxy object", new Object[0]);
        }
    }

    /* renamed from: b */
    public static C5637i m22669b() {
        if (f19284c == null) {
            synchronized (C5637i.class) {
                try {
                    if (f19284c == null) {
                        f19284c = new C5637i();
                    }
                } finally {
                }
            }
        }
        return f19284c;
    }

    /* renamed from: c */
    public static void m22670c(String str, Map map) {
        InterfaceC5638j interfaceC5638jM22671a = m22669b().m22671a();
        if (interfaceC5638jM22671a != null) {
            interfaceC5638jM22671a.mo22662a(str, map);
        }
    }

    /* renamed from: a */
    public InterfaceC5638j m22671a() {
        InterfaceC5638j interfaceC5638j = this.f19285a;
        return interfaceC5638j == null ? this.f19286b : interfaceC5638j;
    }

    /* renamed from: d */
    public void m22672d(InterfaceC5638j interfaceC5638j) {
        this.f19285a = interfaceC5638j;
    }
}
