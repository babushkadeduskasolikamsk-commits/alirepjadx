package of0;

import android.content.Context;
import dagger.internal.C13996b;
import dagger.internal.InterfaceC13997c;
import eg0.InterfaceC14247g;
import gh0.C14865m;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import ru.mail.libverify.p568c.C21121g;
import uf0.InterfaceC22225d;

/* renamed from: of0.d */
/* loaded from: classes6.dex */
public final class C19659d implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f57642a;

    /* renamed from: b */
    public final InterfaceC15348a f57643b;

    /* renamed from: c */
    public final InterfaceC15348a f57644c;

    /* renamed from: d */
    public final InterfaceC15348a f57645d;

    /* renamed from: e */
    public final InterfaceC15348a f57646e;

    /* renamed from: f */
    public final InterfaceC15348a f57647f;

    public C19659d(C14865m c14865m, InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f57642a = c14865m;
        this.f57643b = interfaceC15348a;
        this.f57644c = interfaceC15348a2;
        this.f57645d = interfaceC15348a3;
        this.f57646e = interfaceC15348a4;
        this.f57647f = interfaceC15348a5;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C19658c((Context) this.f57642a.get(), (InterfaceC14247g) this.f57643b.get(), (InterfaceC22225d) this.f57644c.get(), (InterfaceC15398a) this.f57645d.get(), (C21121g) this.f57646e.get(), C13996b.m49557c(this.f57647f));
    }
}
