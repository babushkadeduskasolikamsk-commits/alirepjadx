package androidx.work.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.s */
/* loaded from: classes.dex */
public final class C2974s extends AbstractC0109b {

    /* renamed from: c */
    public final Context f10816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2974s(Context mContext, int i11, int i12) {
        super(i11, i12);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.f10816c = mContext;
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        if (this.f209b >= 10) {
            db2.mo12955Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f10816c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
