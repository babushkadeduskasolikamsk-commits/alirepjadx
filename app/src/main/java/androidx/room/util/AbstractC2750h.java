package androidx.room.util;

import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.util.h */
/* loaded from: classes3.dex */
public abstract class AbstractC2750h {
    /* renamed from: a */
    public static final int m13037a(InterfaceC3283b connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2("SELECT changes()");
        try {
            interfaceC3286eMo12822b2.mo12806X1();
            int i11 = (int) interfaceC3286eMo12822b2.getLong(0);
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return i11;
        } finally {
        }
    }
}
