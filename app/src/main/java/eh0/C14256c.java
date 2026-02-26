package eh0;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: eh0.c */
/* loaded from: classes6.dex */
public final class C14256c {

    /* renamed from: a */
    public final boolean f42092a;

    /* renamed from: b */
    public final Long f42093b;

    public C14256c(boolean z11, Long l11) {
        this.f42092a = z11;
        this.f42093b = l11;
    }

    /* renamed from: a */
    public final long m50335a() {
        Long l11 = this.f42093b;
        if (l11 != null) {
            return l11.longValue();
        }
        return 0L;
    }

    /* renamed from: b */
    public final boolean m50336b() {
        return this.f42093b != null;
    }

    /* renamed from: c */
    public final boolean m50337c() {
        return this.f42092a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14256c)) {
            return false;
        }
        C14256c c14256c = (C14256c) obj;
        return this.f42092a == c14256c.f42092a && Intrinsics.areEqual(this.f42093b, c14256c.f42093b);
    }

    public final int hashCode() {
        int iM11299a = AbstractC2394o.m11299a(this.f42092a) * 31;
        Long l11 = this.f42093b;
        return iM11299a + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        return "";
    }
}
