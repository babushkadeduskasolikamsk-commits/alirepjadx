package cz;

import android.content.Context;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import p402lz.InterfaceC19001a;

/* renamed from: cz.h */
/* loaded from: classes.dex */
public final class C13862h implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f41204a;

    /* renamed from: b */
    public final InterfaceC15348a f41205b;

    /* renamed from: c */
    public final InterfaceC15348a f41206c;

    public C13862h(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f41204a = interfaceC15348a;
        this.f41205b = interfaceC15348a2;
        this.f41206c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13862h m49162a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13862h(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static C13861g m49163c(Context context, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2) {
        return new C13861g(context, interfaceC19001a, interfaceC19001a2);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13861g get() {
        return m49163c((Context) this.f41204a.get(), (InterfaceC19001a) this.f41205b.get(), (InterfaceC19001a) this.f41206c.get());
    }
}
