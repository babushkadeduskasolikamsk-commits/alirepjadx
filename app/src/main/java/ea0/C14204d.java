package ea0;

import ea0.C14208h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.d */
/* loaded from: classes3.dex */
public final class C14204d extends C14208h.b {

    /* renamed from: a */
    public final List f41979a;

    public C14204d(List collectors) {
        Intrinsics.checkNotNullParameter(collectors, "collectors");
        this.f41979a = collectors;
    }

    @Override // ea0.C14208h.b
    /* renamed from: a */
    public void mo50231a(int i11, String str, String message, Throwable th2, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        for (C14203c c14203c : this.f41979a) {
            C14208h.b bVarM50235a = c14203c.m50235a();
            int i12 = i11;
            String str2 = str;
            String str3 = message;
            Throwable th3 = th2;
            Object obj2 = obj;
            if ((c14203c.m50236b() & i11) != 0) {
                bVarM50235a.mo50231a(i12, str2, str3, th3, obj2);
            }
            i11 = i12;
            str = str2;
            message = str3;
            th2 = th3;
            obj = obj2;
        }
    }
}
