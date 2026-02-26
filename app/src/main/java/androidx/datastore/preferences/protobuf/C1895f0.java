package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.f0 */
/* loaded from: classes3.dex */
public final class C1895f0 implements InterfaceC1884b1 {

    /* renamed from: b */
    public static final InterfaceC1912l0 f6737b = new a();

    /* renamed from: a */
    public final InterfaceC1912l0 f6738a;

    /* renamed from: androidx.datastore.preferences.protobuf.f0$a */
    public class a implements InterfaceC1912l0 {
        @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
        /* renamed from: a */
        public InterfaceC1910k0 mo8598a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
        /* renamed from: b */
        public boolean mo8599b(Class cls) {
            return false;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f0$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6739a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f6739a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f0$c */
    public static class c implements InterfaceC1912l0 {

        /* renamed from: a */
        public InterfaceC1912l0[] f6740a;

        public c(InterfaceC1912l0... interfaceC1912l0Arr) {
            this.f6740a = interfaceC1912l0Arr;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
        /* renamed from: a */
        public InterfaceC1910k0 mo8598a(Class cls) {
            for (InterfaceC1912l0 interfaceC1912l0 : this.f6740a) {
                if (interfaceC1912l0.mo8599b(cls)) {
                    return interfaceC1912l0.mo8598a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
        /* renamed from: b */
        public boolean mo8599b(Class cls) {
            for (InterfaceC1912l0 interfaceC1912l0 : this.f6740a) {
                if (interfaceC1912l0.mo8599b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C1895f0() {
        this(m8594c());
    }

    /* renamed from: b */
    public static boolean m8593b(InterfaceC1910k0 interfaceC1910k0) {
        return b.f6739a[interfaceC1910k0.mo8945c().ordinal()] != 1;
    }

    /* renamed from: c */
    public static InterfaceC1912l0 m8594c() {
        return new c(C1929u.m9074c(), m8595d());
    }

    /* renamed from: d */
    public static InterfaceC1912l0 m8595d() {
        if (C1934w0.f6889d) {
            return f6737b;
        }
        try {
            return (InterfaceC1912l0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f6737b;
        }
    }

    /* renamed from: e */
    public static InterfaceC1881a1 m8596e(Class cls, InterfaceC1910k0 interfaceC1910k0) {
        if (m8597f(cls)) {
            return C1920p0.m8975T(cls, interfaceC1910k0, AbstractC1928t0.m9072b(), AbstractC1889d0.m8518b(), AbstractC1887c1.m8469K(), m8593b(interfaceC1910k0) ? AbstractC1923r.m9044b() : null, AbstractC1907j0.m8832b());
        }
        InterfaceC1924r0 interfaceC1924r0M9071a = AbstractC1928t0.m9071a();
        AbstractC1919p abstractC1919pM9043a = null;
        InterfaceC1883b0 interfaceC1883b0M8517a = AbstractC1889d0.m8517a();
        AbstractC1899g1 abstractC1899g1M8468J = AbstractC1887c1.m8468J();
        if (m8593b(interfaceC1910k0)) {
            abstractC1919pM9043a = AbstractC1923r.m9043a();
        }
        return C1920p0.m8975T(cls, interfaceC1910k0, interfaceC1924r0M9071a, interfaceC1883b0M8517a, abstractC1899g1M8468J, abstractC1919pM9043a, AbstractC1907j0.m8831a());
    }

    /* renamed from: f */
    public static boolean m8597f(Class cls) {
        return C1934w0.f6889d || GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1884b1
    /* renamed from: a */
    public InterfaceC1881a1 mo8454a(Class cls) {
        AbstractC1887c1.m8465G(cls);
        InterfaceC1910k0 interfaceC1910k0Mo8598a = this.f6738a.mo8598a(cls);
        return interfaceC1910k0Mo8598a.mo8943a() ? m8597f(cls) ? C1922q0.m9040m(AbstractC1887c1.m8469K(), AbstractC1923r.m9044b(), interfaceC1910k0Mo8598a.mo8944b()) : C1922q0.m9040m(AbstractC1887c1.m8468J(), AbstractC1923r.m9043a(), interfaceC1910k0Mo8598a.mo8944b()) : m8596e(cls, interfaceC1910k0Mo8598a);
    }

    public C1895f0(InterfaceC1912l0 interfaceC1912l0) {
        this.f6738a = (InterfaceC1912l0) AbstractC1933w.m9077b(interfaceC1912l0, "messageInfoFactory");
    }
}
