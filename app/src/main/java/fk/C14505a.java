package fk;

import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fk.a */
/* loaded from: classes4.dex */
public final class C14505a {

    /* renamed from: a */
    public final LoginErrorInfo f42882a;

    /* renamed from: b */
    public final Boolean f42883b;

    public C14505a(LoginErrorInfo loginErrorInfo, Boolean bool) {
        this.f42882a = loginErrorInfo;
        this.f42883b = bool;
    }

    /* renamed from: a */
    public final LoginErrorInfo m51050a() {
        return this.f42882a;
    }

    /* renamed from: b */
    public final Boolean m51051b() {
        return this.f42883b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14505a)) {
            return false;
        }
        C14505a c14505a = (C14505a) obj;
        return Intrinsics.areEqual(this.f42882a, c14505a.f42882a) && Intrinsics.areEqual(this.f42883b, c14505a.f42883b);
    }

    public int hashCode() {
        LoginErrorInfo loginErrorInfo = this.f42882a;
        int iHashCode = (loginErrorInfo == null ? 0 : loginErrorInfo.hashCode()) * 31;
        Boolean bool = this.f42883b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SnsErrorInfo(loginErrorInfo=" + this.f42882a + ", isJv=" + this.f42883b + ")";
    }
}
