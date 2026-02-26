package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18616e;
import kotlinx.datetime.internal.format.InterfaceC18625n;

/* renamed from: kotlinx.datetime.format.c */
/* loaded from: classes6.dex */
public interface InterfaceC18571c extends InterfaceC18587k.a {

    /* renamed from: kotlinx.datetime.format.c$a */
    public static final class a {
        /* renamed from: a */
        public static void m59647a(InterfaceC18571c interfaceC18571c, InterfaceC18585j format) {
            Intrinsics.checkNotNullParameter(format, "format");
            if (format instanceof C18600u) {
                interfaceC18571c.mo59646y(((C18600u) format).mo59634c());
            }
        }

        /* renamed from: b */
        public static void m59648b(InterfaceC18571c interfaceC18571c, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18571c.mo59646y(new C18616e(new C18591m(padding)));
        }

        /* renamed from: c */
        public static void m59649c(InterfaceC18571c interfaceC18571c, DayOfWeekNames names) {
            Intrinsics.checkNotNullParameter(names, "names");
            interfaceC18571c.mo59646y(new C18616e(new C18593n(names)));
        }

        /* renamed from: d */
        public static void m59650d(InterfaceC18571c interfaceC18571c, MonthNames names) {
            Intrinsics.checkNotNullParameter(names, "names");
            interfaceC18571c.mo59646y(new C18616e(new C18605z(names)));
        }

        /* renamed from: e */
        public static void m59651e(InterfaceC18571c interfaceC18571c, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18571c.mo59646y(new C18616e(new C18604y(padding)));
        }

        /* renamed from: f */
        public static void m59652f(InterfaceC18571c interfaceC18571c, Padding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            interfaceC18571c.mo59646y(new C18616e(new C18592m0(padding, false, 2, null)));
        }

        /* renamed from: g */
        public static void m59653g(InterfaceC18571c interfaceC18571c, int i11) {
            interfaceC18571c.mo59646y(new C18616e(new C18568a0(i11, false, 2, null)));
        }
    }

    /* renamed from: y */
    void mo59646y(InterfaceC18625n interfaceC18625n);
}
