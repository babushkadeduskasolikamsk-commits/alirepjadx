package p348jz;

import android.content.Context;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;

/* renamed from: jz.w0 */
/* loaded from: classes.dex */
public final class C17613w0 implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f50799a;

    /* renamed from: b */
    public final InterfaceC15348a f50800b;

    /* renamed from: c */
    public final InterfaceC15348a f50801c;

    public C17613w0(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f50799a = interfaceC15348a;
        this.f50800b = interfaceC15348a2;
        this.f50801c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C17613w0 m57470a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C17613w0(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static C17611v0 m57471c(Context context, String str, int i11) {
        return new C17611v0(context, str, i11);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17611v0 get() {
        return m57471c((Context) this.f50799a.get(), (String) this.f50800b.get(), ((Integer) this.f50801c.get()).intValue());
    }
}
