package t20;

import android.app.PendingIntent;
import java.util.List;

/* renamed from: t20.e */
/* loaded from: classes5.dex */
public final class C21686e extends AbstractC21682c {

    /* renamed from: a */
    public final int f64061a;

    /* renamed from: b */
    public final int f64062b;

    /* renamed from: c */
    public final int f64063c;

    /* renamed from: d */
    public final long f64064d;

    /* renamed from: e */
    public final long f64065e;

    /* renamed from: f */
    public final List f64066f;

    /* renamed from: g */
    public final List f64067g;

    /* renamed from: h */
    public final PendingIntent f64068h;

    /* renamed from: i */
    public final List f64069i;

    public C21686e(int i11, int i12, int i13, long j11, long j12, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.f64061a = i11;
        this.f64062b = i12;
        this.f64063c = i13;
        this.f64064d = j11;
        this.f64065e = j12;
        this.f64066f = list;
        this.f64067g = list2;
        this.f64068h = pendingIntent;
        this.f64069i = list3;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: a */
    public final long mo69478a() {
        return this.f64064d;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: b */
    public final int mo69479b() {
        return this.f64063c;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: e */
    public final PendingIntent mo69482e() {
        return this.f64068h;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC21682c) {
            AbstractC21682c abstractC21682c = (AbstractC21682c) obj;
            if (this.f64061a == abstractC21682c.mo69483f() && this.f64062b == abstractC21682c.mo69484g() && this.f64063c == abstractC21682c.mo69479b() && this.f64064d == abstractC21682c.mo69478a() && this.f64065e == abstractC21682c.mo69485h() && ((list = this.f64066f) != null ? list.equals(abstractC21682c.mo69487j()) : abstractC21682c.mo69487j() == null) && ((list2 = this.f64067g) != null ? list2.equals(abstractC21682c.mo69486i()) : abstractC21682c.mo69486i() == null) && ((pendingIntent = this.f64068h) != null ? pendingIntent.equals(abstractC21682c.mo69482e()) : abstractC21682c.mo69482e() == null) && ((list3 = this.f64069i) != null ? list3.equals(abstractC21682c.mo69488k()) : abstractC21682c.mo69488k() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: f */
    public final int mo69483f() {
        return this.f64061a;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: g */
    public final int mo69484g() {
        return this.f64062b;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: h */
    public final long mo69485h() {
        return this.f64065e;
    }

    public final int hashCode() {
        int i11 = ((((this.f64061a ^ 1000003) * 1000003) ^ this.f64062b) * 1000003) ^ this.f64063c;
        long j11 = this.f64064d;
        long j12 = j11 ^ (j11 >>> 32);
        long j13 = this.f64065e;
        long j14 = j13 ^ (j13 >>> 32);
        List list = this.f64066f;
        int iHashCode = ((((((i11 * 1000003) ^ ((int) j12)) * 1000003) ^ ((int) j14)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f64067g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.f64068h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.f64069i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // t20.AbstractC21682c
    /* renamed from: i */
    public final List mo69486i() {
        return this.f64067g;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: j */
    public final List mo69487j() {
        return this.f64066f;
    }

    @Override // t20.AbstractC21682c
    /* renamed from: k */
    public final List mo69488k() {
        return this.f64069i;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.f64061a + ", status=" + this.f64062b + ", errorCode=" + this.f64063c + ", bytesDownloaded=" + this.f64064d + ", totalBytesToDownload=" + this.f64065e + ", moduleNamesNullable=" + String.valueOf(this.f64066f) + ", languagesNullable=" + String.valueOf(this.f64067g) + ", resolutionIntent=" + String.valueOf(this.f64068h) + ", splitFileIntents=" + String.valueOf(this.f64069i) + "}";
    }
}
