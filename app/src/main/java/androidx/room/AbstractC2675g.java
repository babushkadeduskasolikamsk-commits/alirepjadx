package androidx.room;

import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.room.g */
/* loaded from: classes.dex */
public abstract class AbstractC2675g extends AbstractC2678h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2675g(RoomDatabase database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    /* renamed from: j */
    public abstract void mo12883j(InterfaceC3598h interfaceC3598h, Object obj);

    /* renamed from: k */
    public final int m12884k(Object obj) {
        InterfaceC3598h interfaceC3598hM12891b = m12891b();
        try {
            mo12883j(interfaceC3598hM12891b, obj);
            return interfaceC3598hM12891b.mo12978F();
        } finally {
            m12897h(interfaceC3598hM12891b);
        }
    }
}
