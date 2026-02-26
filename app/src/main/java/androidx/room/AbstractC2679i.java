package androidx.room;

import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.room.i */
/* loaded from: classes.dex */
public abstract class AbstractC2679i extends AbstractC2678h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2679i(RoomDatabase database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    /* renamed from: j */
    public abstract void mo12898j(InterfaceC3598h interfaceC3598h, Object obj);

    /* renamed from: k */
    public final void m12899k(Object obj) {
        InterfaceC3598h interfaceC3598hM12891b = m12891b();
        try {
            mo12898j(interfaceC3598hM12891b, obj);
            interfaceC3598hM12891b.mo12979K0();
        } finally {
            m12897h(interfaceC3598hM12891b);
        }
    }
}
