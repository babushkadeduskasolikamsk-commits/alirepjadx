package d00;

import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.Status;
import d00.AbstractC13907l;
import i10.C15270j;
import java.util.concurrent.TimeUnit;

/* renamed from: d00.h0 */
/* loaded from: classes5.dex */
public final class C13896h0 implements AbstractC8912f.a {

    /* renamed from: a */
    public final /* synthetic */ AbstractC8912f f41305a;

    /* renamed from: b */
    public final /* synthetic */ C15270j f41306b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC13907l.a f41307c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC13902j0 f41308d;

    public C13896h0(AbstractC8912f abstractC8912f, C15270j c15270j, AbstractC13907l.a aVar, InterfaceC13902j0 interfaceC13902j0) {
        this.f41305a = abstractC8912f;
        this.f41306b = c15270j;
        this.f41307c = aVar;
        this.f41308d = interfaceC13902j0;
    }

    @Override // com.google.android.gms.common.api.AbstractC8912f.a
    /* renamed from: a */
    public final void mo14876a(Status status) {
        if (!status.m34007Q0()) {
            this.f41306b.m53168b(AbstractC13874a.m49189a(status));
        } else {
            this.f41306b.m53169c(this.f41307c.mo49300a(this.f41305a.mo34068c(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
