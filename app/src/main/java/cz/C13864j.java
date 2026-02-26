package cz;

import android.content.Context;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;

/* renamed from: cz.j */
/* loaded from: classes.dex */
public final class C13864j implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f41212a;

    /* renamed from: b */
    public final InterfaceC15348a f41213b;

    public C13864j(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f41212a = interfaceC15348a;
        this.f41213b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C13864j m49169a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C13864j(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static C13863i m49170c(Context context, Object obj) {
        return new C13863i(context, (C13861g) obj);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13863i get() {
        return m49170c((Context) this.f41212a.get(), this.f41213b.get());
    }
}
