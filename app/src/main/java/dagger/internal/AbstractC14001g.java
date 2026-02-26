package dagger.internal;

import ia0.InterfaceC15348a;

/* renamed from: dagger.internal.g */
/* loaded from: classes3.dex */
public abstract class AbstractC14001g {

    /* renamed from: dagger.internal.g$a */
    public class a implements InterfaceC14000f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC15348a f41506a;

        public a(InterfaceC15348a interfaceC15348a) {
            this.f41506a = interfaceC15348a;
        }

        @Override // ia0.InterfaceC15348a
        public Object get() {
            return this.f41506a.get();
        }
    }

    /* renamed from: a */
    public static InterfaceC14000f m49570a(InterfaceC15348a interfaceC15348a) {
        AbstractC13999e.m49566b(interfaceC15348a);
        return interfaceC15348a instanceof InterfaceC14000f ? (InterfaceC14000f) interfaceC15348a : new a(interfaceC15348a);
    }
}
