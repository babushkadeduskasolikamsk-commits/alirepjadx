package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.datastore.preferences.protobuf.w0 */
/* loaded from: classes3.dex */
public final class C1934w0 {

    /* renamed from: c */
    public static final C1934w0 f6888c = new C1934w0();

    /* renamed from: d */
    public static boolean f6889d = false;

    /* renamed from: b */
    public final ConcurrentMap f6891b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC1884b1 f6890a = new C1895f0();

    /* renamed from: a */
    public static C1934w0 m9084a() {
        return f6888c;
    }

    /* renamed from: b */
    public InterfaceC1881a1 m9085b(Class cls, InterfaceC1881a1 interfaceC1881a1) {
        AbstractC1933w.m9077b(cls, "messageType");
        AbstractC1933w.m9077b(interfaceC1881a1, "schema");
        return (InterfaceC1881a1) this.f6891b.putIfAbsent(cls, interfaceC1881a1);
    }

    /* renamed from: c */
    public InterfaceC1881a1 m9086c(Class cls) {
        InterfaceC1881a1 interfaceC1881a1M9085b;
        AbstractC1933w.m9077b(cls, "messageType");
        InterfaceC1881a1 interfaceC1881a1Mo8454a = (InterfaceC1881a1) this.f6891b.get(cls);
        return (interfaceC1881a1Mo8454a != null || (interfaceC1881a1M9085b = m9085b(cls, (interfaceC1881a1Mo8454a = this.f6890a.mo8454a(cls)))) == null) ? interfaceC1881a1Mo8454a : interfaceC1881a1M9085b;
    }

    /* renamed from: d */
    public InterfaceC1881a1 m9087d(Object obj) {
        return m9086c(obj.getClass());
    }
}
