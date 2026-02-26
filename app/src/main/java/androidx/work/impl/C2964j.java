package androidx.work.impl;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.j */
/* loaded from: classes.dex */
public final class C2964j extends AbstractC0109b {

    /* renamed from: c */
    public static final C2964j f10754c = new C2964j();

    public C2964j() {
        super(3, 4);
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        if (Build.VERSION.SDK_INT >= 23) {
            db2.mo12945B("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
        }
    }
}
