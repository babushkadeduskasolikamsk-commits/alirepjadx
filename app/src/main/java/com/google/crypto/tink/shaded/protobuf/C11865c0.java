package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c0 */
/* loaded from: classes.dex */
public final class C11865c0 implements InterfaceC11914y0 {

    /* renamed from: b */
    public static final InterfaceC11882i0 f35864b = new a();

    /* renamed from: a */
    public final InterfaceC11882i0 f35865a;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.c0$a */
    public class a implements InterfaceC11882i0 {
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
        /* renamed from: a */
        public InterfaceC11880h0 mo42343a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
        /* renamed from: b */
        public boolean mo42344b(Class cls) {
            return false;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.c0$b */
    public static class b implements InterfaceC11882i0 {

        /* renamed from: a */
        public InterfaceC11882i0[] f35866a;

        public b(InterfaceC11882i0... interfaceC11882i0Arr) {
            this.f35866a = interfaceC11882i0Arr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
        /* renamed from: a */
        public InterfaceC11880h0 mo42343a(Class cls) {
            for (InterfaceC11882i0 interfaceC11882i0 : this.f35866a) {
                if (interfaceC11882i0.mo42344b(cls)) {
                    return interfaceC11882i0.mo42343a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
        /* renamed from: b */
        public boolean mo42344b(Class cls) {
            for (InterfaceC11882i0 interfaceC11882i0 : this.f35866a) {
                if (interfaceC11882i0.mo42344b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C11865c0() {
        this(m42338b());
    }

    /* renamed from: b */
    public static InterfaceC11882i0 m42338b() {
        return new b(C11905u.m42822c(), m42339c());
    }

    /* renamed from: c */
    public static InterfaceC11882i0 m42339c() {
        try {
            return (InterfaceC11882i0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f35864b;
        }
    }

    /* renamed from: d */
    public static boolean m42340d(InterfaceC11880h0 interfaceC11880h0) {
        return interfaceC11880h0.mo42548c() == ProtoSyntax.PROTO2;
    }

    /* renamed from: e */
    public static InterfaceC11912x0 m42341e(Class cls, InterfaceC11880h0 interfaceC11880h0) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? m42340d(interfaceC11880h0) ? C11890m0.m42711Q(cls, interfaceC11880h0, AbstractC11898q0.m42804b(), AbstractC11859a0.m42322b(), AbstractC11916z0.m42861L(), AbstractC11899r.m42807b(), AbstractC11877g0.m42470b()) : C11890m0.m42711Q(cls, interfaceC11880h0, AbstractC11898q0.m42804b(), AbstractC11859a0.m42322b(), AbstractC11916z0.m42861L(), null, AbstractC11877g0.m42470b()) : m42340d(interfaceC11880h0) ? C11890m0.m42711Q(cls, interfaceC11880h0, AbstractC11898q0.m42803a(), AbstractC11859a0.m42321a(), AbstractC11916z0.m42856G(), AbstractC11899r.m42806a(), AbstractC11877g0.m42469a()) : C11890m0.m42711Q(cls, interfaceC11880h0, AbstractC11898q0.m42803a(), AbstractC11859a0.m42321a(), AbstractC11916z0.m42857H(), null, AbstractC11877g0.m42469a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11914y0
    /* renamed from: a */
    public InterfaceC11912x0 mo42342a(Class cls) {
        AbstractC11916z0.m42858I(cls);
        InterfaceC11880h0 interfaceC11880h0Mo42343a = this.f35865a.mo42343a(cls);
        return interfaceC11880h0Mo42343a.mo42546a() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? C11892n0.m42787m(AbstractC11916z0.m42861L(), AbstractC11899r.m42807b(), interfaceC11880h0Mo42343a.mo42547b()) : C11892n0.m42787m(AbstractC11916z0.m42856G(), AbstractC11899r.m42806a(), interfaceC11880h0Mo42343a.mo42547b()) : m42341e(cls, interfaceC11880h0Mo42343a);
    }

    public C11865c0(InterfaceC11882i0 interfaceC11882i0) {
        this.f35865a = (InterfaceC11882i0) AbstractC11909w.m42833b(interfaceC11882i0, "messageInfoFactory");
    }
}
