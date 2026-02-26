package androidx.work.impl;

import androidx.room.RoomDatabase;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.c */
/* loaded from: classes.dex */
public final class C2944c extends RoomDatabase.AbstractC2629b {

    /* renamed from: a */
    public static final C2944c f10687a = new C2944c();

    @Override // androidx.room.RoomDatabase.AbstractC2629b
    /* renamed from: f */
    public void mo12663f(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo12663f(db2);
        db2.mo12966v();
        try {
            db2.mo12945B(m13884h());
            db2.mo12954Y();
        } finally {
            db2.mo12962k0();
        }
    }

    /* renamed from: g */
    public final long m13883g() {
        return System.currentTimeMillis() - AbstractC2991z.f10871a;
    }

    /* renamed from: h */
    public final String m13884h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + m13883g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }
}
