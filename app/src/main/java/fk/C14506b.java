package fk;

import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fk.b */
/* loaded from: classes4.dex */
public final class C14506b {

    /* renamed from: a */
    public final SnsLoginInfo f42884a;

    /* renamed from: b */
    public final Boolean f42885b;

    public C14506b(SnsLoginInfo snsLoginInfo, Boolean bool) {
        this.f42884a = snsLoginInfo;
        this.f42885b = bool;
    }

    /* renamed from: a */
    public final SnsLoginInfo m51052a() {
        return this.f42884a;
    }

    /* renamed from: b */
    public final Boolean m51053b() {
        return this.f42885b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14506b)) {
            return false;
        }
        C14506b c14506b = (C14506b) obj;
        return Intrinsics.areEqual(this.f42884a, c14506b.f42884a) && Intrinsics.areEqual(this.f42885b, c14506b.f42885b);
    }

    public int hashCode() {
        SnsLoginInfo snsLoginInfo = this.f42884a;
        int iHashCode = (snsLoginInfo == null ? 0 : snsLoginInfo.hashCode()) * 31;
        Boolean bool = this.f42885b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SnsSuccessInfo(snsLoginInfo=" + this.f42884a + ", isJv=" + this.f42885b + ")";
    }
}
