package androidx.room;

import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.h */
/* loaded from: classes3.dex */
public abstract class AbstractC2677h {
    /* renamed from: a */
    public abstract void mo12885a(InterfaceC3286e interfaceC3286e, Object obj);

    /* renamed from: b */
    public abstract String mo12886b();

    /* renamed from: c */
    public final void m12887c(InterfaceC3283b connection, Iterable iterable) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (iterable == null) {
            return;
        }
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2(mo12886b());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    mo12885a(interfaceC3286eMo12822b2, obj);
                    interfaceC3286eMo12822b2.mo12806X1();
                    interfaceC3286eMo12822b2.reset();
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
        } finally {
        }
    }

    /* renamed from: d */
    public final void m12888d(InterfaceC3283b connection, Object obj) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (obj == null) {
            return;
        }
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2(mo12886b());
        try {
            mo12885a(interfaceC3286eMo12822b2, obj);
            interfaceC3286eMo12822b2.mo12806X1();
            AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
        } finally {
        }
    }
}
