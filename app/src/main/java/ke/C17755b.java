package ke;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import uk.InterfaceC22261f;

/* renamed from: ke.b */
/* loaded from: classes4.dex */
public final class C17755b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f52640a;

    /* renamed from: b */
    public final InterfaceC14000f f52641b;

    public C17755b(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        this.f52640a = interfaceC14000f;
        this.f52641b = interfaceC14000f2;
    }

    /* renamed from: a */
    public static C17755b m57780a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2) {
        return new C17755b(interfaceC14000f, interfaceC14000f2);
    }

    /* renamed from: c */
    public static C17754a m57781c(InterfaceC22261f interfaceC22261f, InterfaceC22261f interfaceC22261f2) {
        return new C17754a(interfaceC22261f, interfaceC22261f2);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17754a get() {
        return m57781c((InterfaceC22261f) this.f52640a.get(), (InterfaceC22261f) this.f52641b.get());
    }
}
