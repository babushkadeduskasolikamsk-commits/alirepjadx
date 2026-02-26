package p552rd;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: rd.m */
/* loaded from: classes4.dex */
public final class C20757m implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61336a;

    /* renamed from: b */
    public final InterfaceC14000f f61337b;

    public C20757m(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        this.f61336a = c20746b;
        this.f61337b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20757m m66476a(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        return new C20757m(c20746b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC5769n m66477c(C20746b c20746b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC5769n) AbstractC13999e.m49569e(c20746b.m66444k(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5769n get() {
        return m66477c(this.f61336a, (InterfaceC23407a) this.f61337b.get());
    }
}
