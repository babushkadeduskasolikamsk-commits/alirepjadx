package c10;

import com.google.android.gms.location.zzb;
import d00.AbstractC13910m;

/* renamed from: c10.i */
/* loaded from: classes5.dex */
public final class C3543i {

    /* renamed from: a */
    public long f12224a = Long.MIN_VALUE;

    /* renamed from: a */
    public final C3543i m15520a(long j11) {
        AbstractC13910m.m49325b(j11 >= 0, "intervalMillis can't be negative.");
        this.f12224a = j11;
        return this;
    }

    /* renamed from: b */
    public final zzb m15521b() {
        AbstractC13910m.m49340q(this.f12224a != Long.MIN_VALUE, "Must set intervalMillis.");
        return new zzb(this.f12224a, true, null, null, null, false, null, 0L, null);
    }
}
