package anet.channel.strategy;

import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: anet.channel.strategy.l */
/* loaded from: classes.dex */
public class C3056l {

    /* renamed from: a */
    public Map f11166a = new ConcurrentHashMap();

    /* renamed from: anet.channel.strategy.l$a */
    public static class a {

        /* renamed from: a */
        public static C3056l f11167a = new C3056l();
    }

    /* renamed from: b */
    public static C3056l m14352b() {
        return a.f11167a;
    }

    /* renamed from: a */
    public ConnProtocol m14353a(String str) {
        return (ConnProtocol) this.f11166a.get(str);
    }

    /* renamed from: c */
    public void m14354c(String str, ConnProtocol connProtocol) {
        if (connProtocol != null) {
            this.f11166a.put(str, connProtocol);
            try {
                InterfaceC3048d interfaceC3048dM14339a = AbstractC3052h.m14339a();
                if (interfaceC3048dM14339a instanceof C3053i) {
                    ((C3053i) interfaceC3048dM14339a).f11124b.f11096c.m14333c(str, connProtocol);
                }
            } catch (Exception unused) {
            }
        }
    }
}
