package b00;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.internal.InterfaceC8929b;
import d00.AbstractC13880c;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: b00.g1 */
/* loaded from: classes5.dex */
public final class C3156g1 implements AbstractC13880c.c, InterfaceC3228y1 {

    /* renamed from: a */
    public final C8907a.f f11432a;

    /* renamed from: b */
    public final C3133b f11433b;

    /* renamed from: c */
    public InterfaceC8929b f11434c;

    /* renamed from: d */
    public Set f11435d;

    /* renamed from: e */
    public boolean f11436e;

    /* renamed from: f */
    public final /* synthetic */ C3150f f11437f;

    public C3156g1(C3150f c3150f, C8907a.f fVar, C3133b c3133b) {
        Objects.requireNonNull(c3150f);
        this.f11437f = c3150f;
        this.f11434c = null;
        this.f11435d = null;
        this.f11436e = false;
        this.f11432a = fVar;
        this.f11433b = c3133b;
    }

    @Override // d00.AbstractC13880c.c
    /* renamed from: a */
    public final void mo14664a(ConnectionResult connectionResult) {
        this.f11437f.m14685g().post(new RunnableC3152f1(this, connectionResult));
    }

    @Override // b00.InterfaceC3228y1
    /* renamed from: b */
    public final void mo14707b(int i11) {
        C3144d1 c3144d1 = (C3144d1) this.f11437f.m14682d().get(this.f11433b);
        if (c3144d1 != null) {
            if (c3144d1.m14635b()) {
                c3144d1.m14649p(new ConnectionResult(17));
            } else {
                c3144d1.onConnectionSuspended(i11);
            }
        }
    }

    @Override // b00.InterfaceC3228y1
    /* renamed from: c */
    public final void mo14708c(InterfaceC8929b interfaceC8929b, Set set) {
        if (interfaceC8929b == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            mo14709d(new ConnectionResult(4));
        } else {
            this.f11434c = interfaceC8929b;
            this.f11435d = set;
            m14710e();
        }
    }

    @Override // b00.InterfaceC3228y1
    /* renamed from: d */
    public final void mo14709d(ConnectionResult connectionResult) {
        C3144d1 c3144d1 = (C3144d1) this.f11437f.m14682d().get(this.f11433b);
        if (c3144d1 != null) {
            c3144d1.m14649p(connectionResult);
        }
    }

    /* renamed from: f */
    public final /* synthetic */ C8907a.f m14711f() {
        return this.f11432a;
    }

    /* renamed from: g */
    public final /* synthetic */ C3133b m14712g() {
        return this.f11433b;
    }

    /* renamed from: h */
    public final /* synthetic */ void m14713h(boolean z11) {
        this.f11436e = true;
    }

    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void m14710e() {
        InterfaceC8929b interfaceC8929b;
        if (!this.f11436e || (interfaceC8929b = this.f11434c) == null) {
            return;
        }
        this.f11432a.m34032m(interfaceC8929b, this.f11435d);
    }
}
