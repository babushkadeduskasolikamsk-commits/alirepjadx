package e30;

import h30.C15031c;
import h30.InterfaceC15030b;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: e30.g */
/* loaded from: classes5.dex */
public final class C14131g {

    /* renamed from: b */
    public static final C14131g f41795b = new C14131g();

    /* renamed from: c */
    public static final b f41796c = new b();

    /* renamed from: a */
    public final AtomicReference f41797a = new AtomicReference();

    /* renamed from: e30.g$b */
    public static class b implements InterfaceC15030b {
        public b() {
        }

        @Override // h30.InterfaceC15030b
        /* renamed from: a */
        public InterfaceC15030b.a mo50023a(C15031c c15031c, String str, String str2) {
            return AbstractC14130f.f41793a;
        }
    }

    /* renamed from: b */
    public static C14131g m50021b() {
        return f41795b;
    }

    /* renamed from: a */
    public InterfaceC15030b m50022a() {
        InterfaceC15030b interfaceC15030b = (InterfaceC15030b) this.f41797a.get();
        return interfaceC15030b == null ? f41796c : interfaceC15030b;
    }
}
