package ea0;

import ea0.C14208h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC14202b {
    /* renamed from: a */
    public static final C14208h m50233a(C14208h.c cVar, int i11, String str, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.m50255a(C14201a.f41976a, C14207g.f41981b, i11, str, function1, function12);
    }

    /* renamed from: b */
    public static /* synthetic */ C14208h m50234b(C14208h.c cVar, int i11, String str, Function1 function1, Function1 function12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 15;
        }
        if ((i12 & 2) != 0) {
            str = null;
        }
        if ((i12 & 4) != 0) {
            function1 = null;
        }
        if ((i12 & 8) != 0) {
            function12 = null;
        }
        return m50233a(cVar, i11, str, function1, function12);
    }
}
