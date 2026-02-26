package p819zk;

import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zk.a */
/* loaded from: classes4.dex */
public final class C23424a {

    /* renamed from: a */
    public final String f69811a;

    /* renamed from: b */
    public final VerificationChannel f69812b;

    /* renamed from: c */
    public final String f69813c;

    /* renamed from: d */
    public final int f69814d;

    /* renamed from: e */
    public final List f69815e;

    /* renamed from: f */
    public final int f69816f;

    public C23424a(String credential, VerificationChannel channel, String flowSessionId, int i11, List verifyChannels, int i12) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(verifyChannels, "verifyChannels");
        this.f69811a = credential;
        this.f69812b = channel;
        this.f69813c = flowSessionId;
        this.f69814d = i11;
        this.f69815e = verifyChannels;
        this.f69816f = i12;
    }

    /* renamed from: a */
    public final ConfirmCodeFreshFragment.Config m74144a() {
        return new ConfirmCodeFreshFragment.Config(this.f69811a, this.f69812b, this.f69815e, this.f69814d, this.f69813c, false, this.f69816f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23424a)) {
            return false;
        }
        C23424a c23424a = (C23424a) obj;
        return Intrinsics.areEqual(this.f69811a, c23424a.f69811a) && this.f69812b == c23424a.f69812b && Intrinsics.areEqual(this.f69813c, c23424a.f69813c) && this.f69814d == c23424a.f69814d && Intrinsics.areEqual(this.f69815e, c23424a.f69815e) && this.f69816f == c23424a.f69816f;
    }

    public int hashCode() {
        return (((((((((this.f69811a.hashCode() * 31) + this.f69812b.hashCode()) * 31) + this.f69813c.hashCode()) * 31) + this.f69814d) * 31) + this.f69815e.hashCode()) * 31) + this.f69816f;
    }

    public String toString() {
        return "RequestCodeData(credential=" + this.f69811a + ", channel=" + this.f69812b + ", flowSessionId=" + this.f69813c + ", resendIntervalSec=" + this.f69814d + ", verifyChannels=" + this.f69815e + ", codeLength=" + this.f69816f + ")";
    }
}
