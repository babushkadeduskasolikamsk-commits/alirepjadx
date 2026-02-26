package g70;

import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* renamed from: g70.a */
/* loaded from: classes4.dex */
public final class C14773a {

    /* renamed from: a */
    public final long f43678a;

    public C14773a(long j11) {
        this.f43678a = j11;
    }

    /* renamed from: a */
    public final long m51939a() {
        return DurationKt.toDuration(System.currentTimeMillis() - this.f43678a, DurationUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public final long m51940b() {
        return this.f43678a;
    }
}
