package com.aliexpress.module.traffic;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import java.util.Map;

/* renamed from: com.aliexpress.module.traffic.t */
/* loaded from: classes.dex */
public class C8125t {

    /* renamed from: c */
    public static volatile C8125t f25019c;

    /* renamed from: a */
    public InterfaceC8126u f25020a = new a();

    /* renamed from: b */
    public InterfaceC8126u f25021b;

    /* renamed from: com.aliexpress.module.traffic.t$a */
    public class a implements InterfaceC8126u {
        public a() {
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8126u
        /* renamed from: a */
        public void mo30576a(String str, Map map) {
            try {
                TrackUtil.onCommitEvent(str, map);
            } catch (Exception e11) {
                C8118n.m30552b("Traffic.Traffic", e11, new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public static C8125t m30577a() {
        if (f25019c == null) {
            synchronized (C8125t.class) {
                try {
                    if (f25019c == null) {
                        f25019c = new C8125t();
                    }
                } finally {
                }
            }
        }
        return f25019c;
    }

    /* renamed from: c */
    public static void m30578c(String str, Map map) {
        InterfaceC8126u interfaceC8126uM30579b = m30577a().m30579b();
        if (interfaceC8126uM30579b != null) {
            interfaceC8126uM30579b.mo30576a(str, map);
        }
    }

    /* renamed from: b */
    public InterfaceC8126u m30579b() {
        InterfaceC8126u interfaceC8126u = this.f25021b;
        return interfaceC8126u == null ? this.f25020a : interfaceC8126u;
    }

    /* renamed from: d */
    public void m30580d(InterfaceC8126u interfaceC8126u) {
        this.f25021b = interfaceC8126u;
    }
}
