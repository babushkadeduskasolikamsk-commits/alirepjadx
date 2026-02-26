package d00;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import p315j$.util.Objects;

/* renamed from: d00.c1 */
/* loaded from: classes.dex */
public final class C13882c1 extends AbstractC13917o0 {

    /* renamed from: g */
    public final /* synthetic */ AbstractC13880c f41275g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13882c1(AbstractC13880c abstractC13880c, int i11, Bundle bundle) {
        super(abstractC13880c, i11, bundle);
        Objects.requireNonNull(abstractC13880c);
        this.f41275g = abstractC13880c;
    }

    @Override // d00.AbstractC13917o0
    /* renamed from: e */
    public final boolean mo49192e() {
        this.f41275g.f41254p.mo14664a(ConnectionResult.f28102e);
        return true;
    }

    @Override // d00.AbstractC13917o0
    /* renamed from: f */
    public final void mo49193f(ConnectionResult connectionResult) {
        AbstractC13880c abstractC13880c = this.f41275g;
        if (abstractC13880c.m49240x() && abstractC13880c.m49219e0()) {
            abstractC13880c.m49218d0(16);
        } else {
            abstractC13880c.f41254p.mo14664a(connectionResult);
            abstractC13880c.m49205P(connectionResult);
        }
    }
}
