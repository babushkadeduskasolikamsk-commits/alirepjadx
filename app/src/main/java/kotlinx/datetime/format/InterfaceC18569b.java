package kotlinx.datetime.format;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.C18614c;
import kotlinx.datetime.internal.format.C18615d;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.C18621j;
import kotlinx.datetime.internal.format.OptionalFormatStructure;

/* renamed from: kotlinx.datetime.format.b */
/* loaded from: classes6.dex */
public interface InterfaceC18569b extends InterfaceC18587k {

    /* renamed from: kotlinx.datetime.format.b$a */
    public static final class a {
        /* renamed from: a */
        public static void m59642a(InterfaceC18569b interfaceC18569b, Function1[] otherFormats, Function1 mainFormat) {
            Intrinsics.checkNotNullParameter(otherFormats, "otherFormats");
            Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
            ArrayList arrayList = new ArrayList(otherFormats.length);
            for (Function1 function1 : otherFormats) {
                InterfaceC18569b interfaceC18569bMo59641k = interfaceC18569b.mo59641k();
                function1.invoke(interfaceC18569bMo59641k);
                arrayList.add(interfaceC18569bMo59641k.mo59638a().m59863b());
            }
            InterfaceC18569b interfaceC18569bMo59641k2 = interfaceC18569b.mo59641k();
            mainFormat.invoke(interfaceC18569bMo59641k2);
            interfaceC18569b.mo59638a().m59862a(new C18614c(interfaceC18569bMo59641k2.mo59638a().m59863b(), arrayList));
        }

        /* renamed from: b */
        public static void m59643b(InterfaceC18569b interfaceC18569b, String onZero, Function1 format) {
            Intrinsics.checkNotNullParameter(onZero, "onZero");
            Intrinsics.checkNotNullParameter(format, "format");
            C18615d c18615dMo59638a = interfaceC18569b.mo59638a();
            InterfaceC18569b interfaceC18569bMo59641k = interfaceC18569b.mo59641k();
            format.invoke(interfaceC18569bMo59641k);
            Unit unit = Unit.INSTANCE;
            c18615dMo59638a.m59862a(new OptionalFormatStructure(onZero, interfaceC18569bMo59641k.mo59638a().m59863b()));
        }

        /* renamed from: c */
        public static C18617f m59644c(InterfaceC18569b interfaceC18569b) {
            return new C18617f(interfaceC18569b.mo59638a().m59863b().m59865c());
        }

        /* renamed from: d */
        public static void m59645d(InterfaceC18569b interfaceC18569b, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            interfaceC18569b.mo59638a().m59862a(new C18621j(value));
        }
    }

    /* renamed from: a */
    C18615d mo59638a();

    /* renamed from: b */
    void mo59639b(String str, Function1 function1);

    /* renamed from: e */
    void mo59640e(Function1[] function1Arr, Function1 function1);

    /* renamed from: k */
    InterfaceC18569b mo59641k();
}
