package androidx.room;

import androidx.room.util.AbstractC2750h;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.f */
/* loaded from: classes3.dex */
public abstract class AbstractC2673f {
    /* renamed from: a */
    public abstract void mo12878a(InterfaceC3286e interfaceC3286e, Object obj);

    /* renamed from: b */
    public abstract String mo12879b();

    /* renamed from: c */
    public final int m12880c(InterfaceC3283b connection, Object obj) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return 0;
        }
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2(mo12879b());
        try {
            mo12878a(interfaceC3286eMo12822b2, obj);
            interfaceC3286eMo12822b2.mo12806X1();
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return AbstractC2750h.m13037a(connection);
        } finally {
        }
    }

    /* renamed from: d */
    public final int m12881d(InterfaceC3283b connection, Iterable iterable) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iM13037a = 0;
        if (iterable == null) {
            return 0;
        }
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2(mo12879b());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    mo12878a(interfaceC3286eMo12822b2, obj);
                    interfaceC3286eMo12822b2.mo12806X1();
                    interfaceC3286eMo12822b2.reset();
                    iM13037a += AbstractC2750h.m13037a(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
            return iM13037a;
        } finally {
        }
    }
}
