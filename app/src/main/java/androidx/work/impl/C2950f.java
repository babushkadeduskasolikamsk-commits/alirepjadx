package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.f */
/* loaded from: classes.dex */
public final class C2950f extends AbstractC0109b {

    /* renamed from: c */
    public static final C2950f f10707c = new C2950f();

    public C2950f() {
        super(11, 12);
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo12945B("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
