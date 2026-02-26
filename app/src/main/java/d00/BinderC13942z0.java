package d00;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.internal.zzj;

/* renamed from: d00.z0 */
/* loaded from: classes.dex */
public final class BinderC13942z0 extends AbstractBinderC13924q1 {

    /* renamed from: a */
    public AbstractC13880c f41369a;

    /* renamed from: g */
    public final int f41370g;

    public BinderC13942z0(AbstractC13880c abstractC13880c, int i11) {
        this.f41369a = abstractC13880c;
        this.f41370g = i11;
    }

    @Override // d00.InterfaceC13895h
    /* renamed from: P1 */
    public final void mo49292P1(int i11, IBinder iBinder, zzj zzjVar) {
        AbstractC13880c abstractC13880c = this.f41369a;
        AbstractC13910m.m49336m(abstractC13880c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC13910m.m49335l(zzjVar);
        abstractC13880c.m49214a0(zzjVar);
        mo49293c0(i11, iBinder, zzjVar.f28287a);
    }

    @Override // d00.InterfaceC13895h
    /* renamed from: c0 */
    public final void mo49293c0(int i11, IBinder iBinder, Bundle bundle) {
        AbstractC13910m.m49336m(this.f41369a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f41369a.m49206R(i11, iBinder, bundle, this.f41370g);
        this.f41369a = null;
    }

    @Override // d00.InterfaceC13895h
    /* renamed from: o1 */
    public final void mo49294o1(int i11, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
