package ta0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.AbstractC18721b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;

/* renamed from: ta0.f */
/* loaded from: classes3.dex */
public interface InterfaceC21832f {
    /* renamed from: A */
    void mo60098A();

    /* renamed from: E */
    void mo60136E(int i11);

    /* renamed from: F */
    void mo60135F(String str);

    /* renamed from: a */
    AbstractC18721b mo60112a();

    /* renamed from: b */
    InterfaceC21830d mo60114b(InterfaceC21492f interfaceC21492f);

    /* renamed from: f */
    void mo60222f(double d11);

    /* renamed from: g */
    InterfaceC21832f mo60117g(InterfaceC21492f interfaceC21492f);

    /* renamed from: h */
    void mo60138h(byte b11);

    /* renamed from: l */
    InterfaceC21830d mo69756l(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: n */
    void mo60139n(long j11);

    /* renamed from: o */
    void mo60126o(InterfaceC20427l interfaceC20427l, Object obj);

    /* renamed from: q */
    void mo60223q(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: r */
    void mo60130r();

    /* renamed from: t */
    void mo60140t(short s11);

    /* renamed from: v */
    void mo60224v(boolean z11);

    /* renamed from: x */
    void mo60225x(float f11);

    /* renamed from: z */
    void mo60226z(char c11);

    /* renamed from: ta0.f$a */
    public static final class a {
        /* renamed from: a */
        public static InterfaceC21830d m69767a(InterfaceC21832f interfaceC21832f, InterfaceC21492f descriptor, int i11) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return interfaceC21832f.mo60114b(descriptor);
        }

        /* renamed from: c */
        public static void m69769c(InterfaceC21832f interfaceC21832f, InterfaceC20427l serializer, Object obj) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            if (serializer.getDescriptor().mo68980b()) {
                interfaceC21832f.mo60126o(serializer, obj);
            } else if (obj == null) {
                interfaceC21832f.mo60130r();
            } else {
                interfaceC21832f.mo60098A();
                interfaceC21832f.mo60126o(serializer, obj);
            }
        }

        /* renamed from: d */
        public static void m69770d(InterfaceC21832f interfaceC21832f, InterfaceC20427l serializer, Object obj) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            serializer.serialize(interfaceC21832f, obj);
        }

        /* renamed from: b */
        public static void m69768b(InterfaceC21832f interfaceC21832f) {
        }
    }
}
