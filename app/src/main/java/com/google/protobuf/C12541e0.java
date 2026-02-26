package com.google.protobuf;

/* renamed from: com.google.protobuf.e0 */
/* loaded from: classes.dex */
public final class C12541e0 implements InterfaceC12588z0 {

    /* renamed from: b */
    public static final InterfaceC12558k0 f37573b = new a();

    /* renamed from: a */
    public final InterfaceC12558k0 f37574a;

    /* renamed from: com.google.protobuf.e0$a */
    public class a implements InterfaceC12558k0 {
        @Override // com.google.protobuf.InterfaceC12558k0
        /* renamed from: a */
        public InterfaceC12556j0 mo45361a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.InterfaceC12558k0
        /* renamed from: b */
        public boolean mo45362b(Class cls) {
            return false;
        }
    }

    /* renamed from: com.google.protobuf.e0$b */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37575a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f37575a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.google.protobuf.e0$c */
    public static class c implements InterfaceC12558k0 {

        /* renamed from: a */
        public InterfaceC12558k0[] f37576a;

        public c(InterfaceC12558k0... interfaceC12558k0Arr) {
            this.f37576a = interfaceC12558k0Arr;
        }

        @Override // com.google.protobuf.InterfaceC12558k0
        /* renamed from: a */
        public InterfaceC12556j0 mo45361a(Class cls) {
            for (InterfaceC12558k0 interfaceC12558k0 : this.f37576a) {
                if (interfaceC12558k0.mo45362b(cls)) {
                    return interfaceC12558k0.mo45361a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.InterfaceC12558k0
        /* renamed from: b */
        public boolean mo45362b(Class cls) {
            for (InterfaceC12558k0 interfaceC12558k0 : this.f37576a) {
                if (interfaceC12558k0.mo45362b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C12541e0() {
        this(m45357c());
    }

    /* renamed from: b */
    public static boolean m45356b(InterfaceC12556j0 interfaceC12556j0) {
        return b.f37575a[interfaceC12556j0.mo45571c().ordinal()] != 1;
    }

    /* renamed from: c */
    public static InterfaceC12558k0 m45357c() {
        return new c(C12575t.m45695c(), m45358d());
    }

    /* renamed from: d */
    public static InterfaceC12558k0 m45358d() {
        try {
            return (InterfaceC12558k0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f37573b;
        }
    }

    /* renamed from: e */
    public static InterfaceC12586y0 m45359e(Class cls, InterfaceC12556j0 interfaceC12556j0) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? m45356b(interfaceC12556j0) ? C12566o0.m45595Q(cls, interfaceC12556j0, AbstractC12574s0.m45693b(), AbstractC12535c0.m45299b(), AbstractC12530a1.m45222K(), AbstractC12569q.m45666b(), AbstractC12553i0.m45486b()) : C12566o0.m45595Q(cls, interfaceC12556j0, AbstractC12574s0.m45693b(), AbstractC12535c0.m45299b(), AbstractC12530a1.m45222K(), null, AbstractC12553i0.m45486b()) : m45356b(interfaceC12556j0) ? C12566o0.m45595Q(cls, interfaceC12556j0, AbstractC12574s0.m45692a(), AbstractC12535c0.m45298a(), AbstractC12530a1.m45221J(), AbstractC12569q.m45665a(), AbstractC12553i0.m45485a()) : C12566o0.m45595Q(cls, interfaceC12556j0, AbstractC12574s0.m45692a(), AbstractC12535c0.m45298a(), AbstractC12530a1.m45221J(), null, AbstractC12553i0.m45485a());
    }

    @Override // com.google.protobuf.InterfaceC12588z0
    /* renamed from: a */
    public InterfaceC12586y0 mo45360a(Class cls) {
        AbstractC12530a1.m45218G(cls);
        InterfaceC12556j0 interfaceC12556j0Mo45361a = this.f37574a.mo45361a(cls);
        return interfaceC12556j0Mo45361a.mo45569a() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? C12568p0.m45663k(AbstractC12530a1.m45222K(), AbstractC12569q.m45666b(), interfaceC12556j0Mo45361a.mo45570b()) : C12568p0.m45663k(AbstractC12530a1.m45221J(), AbstractC12569q.m45665a(), interfaceC12556j0Mo45361a.mo45570b()) : m45359e(cls, interfaceC12556j0Mo45361a);
    }

    public C12541e0(InterfaceC12558k0 interfaceC12558k0) {
        this.f37574a = (InterfaceC12558k0) AbstractC12579v.m45708b(interfaceC12558k0, "messageInfoFactory");
    }
}
