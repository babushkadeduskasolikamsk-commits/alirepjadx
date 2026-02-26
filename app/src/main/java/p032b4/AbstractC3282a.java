package p032b4;

import android.database.SQLException;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b4.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3282a {
    /* renamed from: a */
    public static final void m14926a(InterfaceC3283b interfaceC3283b, String sql) throws Exception {
        Intrinsics.checkNotNullParameter(interfaceC3283b, "<this>");
        Intrinsics.checkNotNullParameter(sql, "sql");
        InterfaceC3286e interfaceC3286eMo12822b2 = interfaceC3283b.mo12822b2(sql);
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
        } finally {
        }
    }

    /* renamed from: b */
    public static final Void m14927b(int i11, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i11);
        if (str != null) {
            sb2.append(", message: " + str);
        }
        throw new SQLException(sb2.toString());
    }
}
