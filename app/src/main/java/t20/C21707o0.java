package t20;

import android.content.Context;
import android.content.Intent;

/* renamed from: t20.o0 */
/* loaded from: classes5.dex */
public final class C21707o0 implements InterfaceC21721z {

    /* renamed from: a */
    public final /* synthetic */ AbstractC21682c f64099a;

    /* renamed from: b */
    public final /* synthetic */ Intent f64100b;

    /* renamed from: c */
    public final /* synthetic */ Context f64101c;

    /* renamed from: d */
    public final /* synthetic */ C21711q0 f64102d;

    public C21707o0(C21711q0 c21711q0, AbstractC21682c abstractC21682c, Intent intent, Context context) {
        this.f64102d = c21711q0;
        this.f64099a = abstractC21682c;
        this.f64100b = intent;
        this.f64101c = context;
    }

    @Override // t20.InterfaceC21721z
    /* renamed from: a */
    public final void mo69508a(int i11) {
        C21711q0 c21711q0 = this.f64102d;
        c21711q0.f64109g.post(new RunnableC21709p0(c21711q0, this.f64099a, 6, i11));
    }

    @Override // t20.InterfaceC21721z
    /* renamed from: c */
    public final void mo69509c() {
        if (this.f64100b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.f64102d.f34898a.m40446b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.f64100b.putExtra("triggered_from_app_after_verification", true);
            this.f64101c.sendBroadcast(this.f64100b);
        }
    }

    @Override // t20.InterfaceC21721z
    public final void zza() {
        C21711q0 c21711q0 = this.f64102d;
        c21711q0.f64109g.post(new RunnableC21709p0(c21711q0, this.f64099a, 5, 0));
    }
}
