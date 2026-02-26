package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.j2 */
/* loaded from: classes5.dex */
public final class C9030j2 implements InterfaceC8989c3 {

    /* renamed from: b */
    public static final InterfaceC9052n2 f28645b = new C9018h2();

    /* renamed from: a */
    public final InterfaceC9052n2 f28646a;

    public C9030j2() {
        InterfaceC9052n2 interfaceC9052n2;
        C9076s1 c9076s1M34529c = C9076s1.m34529c();
        try {
            interfaceC9052n2 = (InterfaceC9052n2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC9052n2 = f28645b;
        }
        C9024i2 c9024i2 = new C9024i2(c9076s1M34529c, interfaceC9052n2);
        AbstractC9101x1.m34597f(c9024i2, "messageInfoFactory");
        this.f28646a = c9024i2;
    }

    /* renamed from: b */
    public static boolean m34437b(InterfaceC9047m2 interfaceC9047m2) {
        return interfaceC9047m2.mo34370c() == 1;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8989c3
    /* renamed from: a */
    public final InterfaceC8983b3 mo34400a(Class cls) {
        AbstractC8995d3.m34408g(cls);
        InterfaceC9047m2 interfaceC9047m2Mo34433a = this.f28646a.mo34433a(cls);
        return interfaceC9047m2Mo34433a.zzb() ? AbstractC9086u1.class.isAssignableFrom(cls) ? C9087u2.m34580h(AbstractC8995d3.m34404c(), AbstractC9066q1.m34492b(), interfaceC9047m2Mo34433a.zza()) : C9087u2.m34580h(AbstractC8995d3.m34402a(), AbstractC9066q1.m34491a(), interfaceC9047m2Mo34433a.zza()) : AbstractC9086u1.class.isAssignableFrom(cls) ? m34437b(interfaceC9047m2Mo34433a) ? C9077s2.m34535t(cls, interfaceC9047m2Mo34433a, AbstractC9097w2.m34591b(), AbstractC9012g2.m34425d(), AbstractC8995d3.m34404c(), AbstractC9066q1.m34492b(), AbstractC9042l2.m34447b()) : C9077s2.m34535t(cls, interfaceC9047m2Mo34433a, AbstractC9097w2.m34591b(), AbstractC9012g2.m34425d(), AbstractC8995d3.m34404c(), null, AbstractC9042l2.m34447b()) : m34437b(interfaceC9047m2Mo34433a) ? C9077s2.m34535t(cls, interfaceC9047m2Mo34433a, AbstractC9097w2.m34590a(), AbstractC9012g2.m34424c(), AbstractC8995d3.m34402a(), AbstractC9066q1.m34491a(), AbstractC9042l2.m34446a()) : C9077s2.m34535t(cls, interfaceC9047m2Mo34433a, AbstractC9097w2.m34590a(), AbstractC9012g2.m34424c(), AbstractC8995d3.m34403b(), null, AbstractC9042l2.m34446a());
    }
}
