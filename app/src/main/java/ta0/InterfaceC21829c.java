package ta0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.AbstractC18721b;
import qa0.InterfaceC20416a;
import sa0.InterfaceC21492f;

/* renamed from: ta0.c */
/* loaded from: classes3.dex */
public interface InterfaceC21829c {

    /* renamed from: ta0.c$a */
    public static final class a {
        /* renamed from: a */
        public static int m69762a(InterfaceC21829c interfaceC21829c, InterfaceC21492f descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return -1;
        }

        /* renamed from: b */
        public static boolean m69763b(InterfaceC21829c interfaceC21829c) {
            return false;
        }

        /* renamed from: c */
        public static /* synthetic */ Object m69764c(InterfaceC21829c interfaceC21829c, InterfaceC21492f interfaceC21492f, int i11, InterfaceC20416a interfaceC20416a, Object obj, int i12, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i12 & 8) != 0) {
                obj = null;
            }
            return interfaceC21829c.mo60215u(interfaceC21492f, i11, interfaceC20416a, obj);
        }
    }

    /* renamed from: A */
    int mo60355A(InterfaceC21492f interfaceC21492f);

    /* renamed from: C */
    int mo60356C(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: D */
    String mo60357D(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: G */
    double mo60358G(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: a */
    AbstractC18721b mo60070a();

    /* renamed from: c */
    void mo60072c(InterfaceC21492f interfaceC21492f);

    /* renamed from: e */
    byte mo60360e(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: f */
    boolean mo60361f(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: g */
    char mo60362g(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: l */
    Object mo60363l(InterfaceC21492f interfaceC21492f, int i11, InterfaceC20416a interfaceC20416a, Object obj);

    /* renamed from: n */
    boolean mo60364n();

    /* renamed from: o */
    long mo60365o(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: p */
    InterfaceC21831e mo60366p(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: s */
    float mo60367s(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: u */
    Object mo60215u(InterfaceC21492f interfaceC21492f, int i11, InterfaceC20416a interfaceC20416a, Object obj);

    /* renamed from: w */
    int mo60093w(InterfaceC21492f interfaceC21492f);

    /* renamed from: z */
    short mo60368z(InterfaceC21492f interfaceC21492f, int i11);
}
