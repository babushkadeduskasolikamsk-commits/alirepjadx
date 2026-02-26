package androidx.work.impl;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;
import p008a4.InterfaceC0108a;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.b */
/* loaded from: classes.dex */
public final class C2935b implements InterfaceC0108a {
    @Override // p008a4.InterfaceC0108a
    /* renamed from: a */
    public void mo380a(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo12945B("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        db2.mo12961j1("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}
