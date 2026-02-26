package kotlinx.datetime.format;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: kotlinx.datetime.format.l */
/* loaded from: classes6.dex */
public abstract class AbstractC18589l {
    /* renamed from: a */
    public static final void m59792a(InterfaceC18587k interfaceC18587k, Function1[] alternativeFormats, Function1 primaryFormat) {
        Intrinsics.checkNotNullParameter(interfaceC18587k, "<this>");
        Intrinsics.checkNotNullParameter(alternativeFormats, "alternativeFormats");
        Intrinsics.checkNotNullParameter(primaryFormat, "primaryFormat");
        if (!(interfaceC18587k instanceof InterfaceC18569b)) {
            throw new IllegalStateException("impossible");
        }
        ((InterfaceC18569b) interfaceC18587k).mo59640e((Function1[]) Arrays.copyOf(alternativeFormats, alternativeFormats.length), (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(primaryFormat, 1));
    }

    /* renamed from: b */
    public static final void m59793b(InterfaceC18587k interfaceC18587k, char c11) {
        Intrinsics.checkNotNullParameter(interfaceC18587k, "<this>");
        interfaceC18587k.mo59765n(String.valueOf(c11));
    }

    /* renamed from: c */
    public static final void m59794c(InterfaceC18587k interfaceC18587k, String ifZero, Function1 format) {
        Intrinsics.checkNotNullParameter(interfaceC18587k, "<this>");
        Intrinsics.checkNotNullParameter(ifZero, "ifZero");
        Intrinsics.checkNotNullParameter(format, "format");
        if (!(interfaceC18587k instanceof InterfaceC18569b)) {
            throw new IllegalStateException("impossible");
        }
        ((InterfaceC18569b) interfaceC18587k).mo59639b(ifZero, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(format, 1));
    }

    /* renamed from: d */
    public static /* synthetic */ void m59795d(InterfaceC18587k interfaceC18587k, String str, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        m59794c(interfaceC18587k, str, function1);
    }
}
