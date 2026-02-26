package b00;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import d00.AbstractC13910m;
import d00.C13883d;
import f10.AbstractC14399d;
import f10.InterfaceC14400e;
import g10.AbstractBinderC14681c;
import java.util.Set;

/* renamed from: b00.z1 */
/* loaded from: classes5.dex */
public final class BinderC3232z1 extends AbstractBinderC14681c implements AbstractC8910d.b, AbstractC8910d.c {

    /* renamed from: m */
    public static final C8907a.a f11624m = AbstractC14399d.f42609c;

    /* renamed from: a */
    public final Context f11625a;

    /* renamed from: g */
    public final Handler f11626g;

    /* renamed from: h */
    public final C8907a.a f11627h;

    /* renamed from: i */
    public final Set f11628i;

    /* renamed from: j */
    public final C13883d f11629j;

    /* renamed from: k */
    public InterfaceC14400e f11630k;

    /* renamed from: l */
    public InterfaceC3228y1 f11631l;

    public BinderC3232z1(Context context, Handler handler, C13883d c13883d) {
        C8907a.a aVar = f11624m;
        this.f11625a = context;
        this.f11626g = handler;
        this.f11629j = (C13883d) AbstractC13910m.m49336m(c13883d, "ClientSettings must not be null");
        this.f11628i = c13883d.m49256g();
        this.f11627h = aVar;
    }

    /* renamed from: C2 */
    public final void m14890C2(InterfaceC3228y1 interfaceC3228y1) {
        InterfaceC14400e interfaceC14400e = this.f11630k;
        if (interfaceC14400e != null) {
            interfaceC14400e.disconnect();
        }
        C13883d c13883d = this.f11629j;
        c13883d.m49261l(Integer.valueOf(System.identityHashCode(this)));
        C8907a.a aVar = this.f11627h;
        Context context = this.f11625a;
        Handler handler = this.f11626g;
        this.f11630k = (InterfaceC14400e) aVar.mo34020d(context, handler.getLooper(), c13883d, c13883d.m49259j(), this, this);
        this.f11631l = interfaceC3228y1;
        Set set = this.f11628i;
        if (set == null || set.isEmpty()) {
            handler.post(new RunnableC3220w1(this));
        } else {
            this.f11630k.mo50770a();
        }
    }

    /* renamed from: D2 */
    public final void m14891D2() {
        InterfaceC14400e interfaceC14400e = this.f11630k;
        if (interfaceC14400e != null) {
            interfaceC14400e.disconnect();
        }
    }

    /* renamed from: E2 */
    public final /* synthetic */ void m14892E2(zak zakVar) {
        ConnectionResult connectionResultM37714i = zakVar.m37714i();
        if (connectionResultM37714i.m33989x0()) {
            zav zavVar = (zav) AbstractC13910m.m49335l(zakVar.m37715k());
            ConnectionResult connectionResultM34159k = zavVar.m34159k();
            if (!connectionResultM34159k.m33989x0()) {
                String strValueOf = String.valueOf(connectionResultM34159k);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                this.f11631l.mo14709d(connectionResultM34159k);
                this.f11630k.disconnect();
                return;
            }
            this.f11631l.mo14708c(zavVar.m34158i(), this.f11628i);
        } else {
            this.f11631l.mo14709d(connectionResultM37714i);
        }
        this.f11630k.disconnect();
    }

    /* renamed from: F2 */
    public final /* synthetic */ InterfaceC3228y1 m14893F2() {
        return this.f11631l;
    }

    @Override // g10.InterfaceC14683e
    /* renamed from: G */
    public final void mo14741G(zak zakVar) {
        this.f11626g.post(new RunnableC3224x1(this, zakVar));
    }

    @Override // b00.InterfaceC3146e
    public final void onConnected(Bundle bundle) {
        this.f11630k.mo50773n(this);
    }

    @Override // b00.InterfaceC3178m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f11631l.mo14709d(connectionResult);
    }

    @Override // b00.InterfaceC3146e
    public final void onConnectionSuspended(int i11) {
        this.f11631l.mo14707b(i11);
    }
}
