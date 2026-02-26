package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18616e;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.f */
/* loaded from: classes6.dex */
public interface InterfaceC18577f extends InterfaceC18587k.d {

    /* renamed from: kotlinx.datetime.format.f$a */
    public static final class a {
        /* renamed from: a */
        public static void m59692a(InterfaceC18577f interfaceC18577f, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18577f.mo59691q(new C18616e(new C18595p(padding)));
        }

        /* renamed from: b */
        public static void m59693b(InterfaceC18577f interfaceC18577f, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18577f.mo59691q(new C18616e(new C18603x(padding)));
        }

        /* renamed from: c */
        public static void m59694c(InterfaceC18577f interfaceC18577f, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18577f.mo59691q(new C18616e(new C18570b0(padding)));
        }

        /* renamed from: d */
        public static void m59695d(InterfaceC18577f interfaceC18577f, int i11) {
            InterfaceC18587k.d.a.m59788d(interfaceC18577f, i11);
        }

        /* renamed from: e */
        public static void m59696e(InterfaceC18577f interfaceC18577f, int i11, int i12) {
            interfaceC18577f.mo59691q(new C18616e(new C18594o(i11, i12, null, 4, null)));
        }

        /* renamed from: f */
        public static void m59697f(InterfaceC18577f interfaceC18577f, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof C18602w) {
                interfaceC18577f.mo59691q(((C18602w) format).mo59634c());
            }
        }
    }

    /* renamed from: q */
    void mo59691q(InterfaceC18625n interfaceC18625n);
}
