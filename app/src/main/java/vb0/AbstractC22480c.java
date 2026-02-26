package vb0;

import java.util.HashMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: vb0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22480c {

    /* renamed from: a */
    public static volatile InterfaceC22478a f66802a;

    /* renamed from: b */
    public static volatile InterfaceC22478a f66803b;

    /* renamed from: c */
    public static volatile ConcurrentHashMap f66804c = new ConcurrentHashMap();

    /* renamed from: vb0.c$a */
    /* loaded from: classes6.dex */
    public static class a implements InterfaceC22478a {

        /* renamed from: a */
        public InterfaceC22478a f66805a;

        public a(InterfaceC22478a interfaceC22478a) {
            this.f66805a = interfaceC22478a;
        }

        @Override // vb0.InterfaceC22478a
        /* renamed from: a */
        public void mo71755a(String str, HashMap map) {
            InterfaceC22478a interfaceC22478a = this.f66805a;
            if (interfaceC22478a != null) {
                interfaceC22478a.mo71755a(str, map);
            }
        }
    }

    /* renamed from: a */
    public static void m71758a(InterfaceC22478a interfaceC22478a) {
        f66803b = new a(interfaceC22478a);
    }

    /* renamed from: b */
    public static InterfaceC22478a m71759b() {
        return f66803b;
    }

    /* renamed from: c */
    public static InterfaceC22478a m71760c() {
        return f66802a;
    }

    /* renamed from: d */
    public static ConcurrentHashMap m71761d() {
        return f66804c;
    }
}
