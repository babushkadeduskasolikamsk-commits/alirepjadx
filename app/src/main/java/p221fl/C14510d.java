package p221fl;

import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils.RuleStata;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fl.d */
/* loaded from: classes4.dex */
public final class C14510d {

    /* renamed from: a */
    public final int f42891a;

    /* renamed from: b */
    public final RuleStata f42892b;

    public C14510d(int i11, RuleStata state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f42891a = i11;
        this.f42892b = state;
    }

    /* renamed from: a */
    public final int m51063a() {
        return this.f42891a;
    }

    /* renamed from: b */
    public final RuleStata m51064b() {
        return this.f42892b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14510d)) {
            return false;
        }
        C14510d c14510d = (C14510d) obj;
        return this.f42891a == c14510d.f42891a && this.f42892b == c14510d.f42892b;
    }

    public int hashCode() {
        return (this.f42891a * 31) + this.f42892b.hashCode();
    }

    public String toString() {
        return "ValidationRuleResult(description=" + this.f42891a + ", state=" + this.f42892b + ")";
    }
}
