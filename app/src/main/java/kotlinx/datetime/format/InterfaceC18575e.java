package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18616e;
import kotlinx.datetime.internal.format.InterfaceC18625n;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* renamed from: kotlinx.datetime.format.e */
/* loaded from: classes6.dex */
public interface InterfaceC18575e extends InterfaceC18587k.e {

    /* renamed from: kotlinx.datetime.format.e$a */
    public static final class a {
        /* renamed from: a */
        public static void m59687a(InterfaceC18575e interfaceC18575e, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof C18584i0) {
                interfaceC18575e.mo59686m(((C18584i0) format).mo59634c());
            }
        }

        /* renamed from: b */
        public static void m59688b(InterfaceC18575e interfaceC18575e, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18575e.mo59686m(new SignedFormatStructure(new C18616e(new C18590l0(padding)), true));
        }

        /* renamed from: c */
        public static void m59689c(InterfaceC18575e interfaceC18575e, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18575e.mo59686m(new C18616e(new C18586j0(padding)));
        }

        /* renamed from: d */
        public static void m59690d(InterfaceC18575e interfaceC18575e, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18575e.mo59686m(new C18616e(new C18588k0(padding)));
        }
    }

    /* renamed from: m */
    void mo59686m(InterfaceC18625n interfaceC18625n);
}
