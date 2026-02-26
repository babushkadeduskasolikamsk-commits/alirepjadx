package g10;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import d00.AbstractC13880c;
import d00.AbstractC13886e;
import d00.AbstractC13910m;
import d00.C13883d;
import f10.InterfaceC14400e;
import p763xz.C23054b;

/* renamed from: g10.a */
/* loaded from: classes5.dex */
public class C14679a extends AbstractC13886e implements InterfaceC14400e {

    /* renamed from: O */
    public static final /* synthetic */ int f43555O = 0;

    /* renamed from: K */
    public final boolean f43556K;

    /* renamed from: L */
    public final C13883d f43557L;

    /* renamed from: M */
    public final Bundle f43558M;

    /* renamed from: N */
    public final Integer f43559N;

    public C14679a(Context context, Looper looper, boolean z11, C13883d c13883d, Bundle bundle, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
        super(context, looper, 44, c13883d, bVar, cVar);
        this.f43556K = true;
        this.f43557L = c13883d;
        this.f43558M = bundle;
        this.f43559N = c13883d.m49260k();
    }

    /* renamed from: s0 */
    public static Bundle m51772s0(C13883d c13883d) {
        c13883d.m49259j();
        Integer numM49260k = c13883d.m49260k();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c13883d.m49250a());
        if (numM49260k != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numM49260k.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: E */
    public final Bundle mo34436E() {
        C13883d c13883d = this.f43557L;
        if (!m49196C().getPackageName().equals(c13883d.m49255f())) {
            this.f43558M.putString("com.google.android.gms.signin.internal.realClientPackageName", c13883d.m49255f());
        }
        return this.f43558M;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // f10.InterfaceC14400e
    /* renamed from: a */
    public final void mo50770a() {
        m49237s(new AbstractC13880c.d(this));
    }

    @Override // f10.InterfaceC14400e
    /* renamed from: d */
    public final void mo50771d(InterfaceC8929b interfaceC8929b, boolean z11) {
        try {
            ((C14684f) m49200H()).m51774F2(interfaceC8929b, ((Integer) AbstractC13910m.m49335l(this.f43559N)).intValue(), z11);
        } catch (RemoteException unused) {
        }
    }

    @Override // f10.InterfaceC14400e
    /* renamed from: i */
    public final void mo50772i() {
        try {
            ((C14684f) m49200H()).m51773E2(((Integer) AbstractC13910m.m49335l(this.f43559N)).intValue());
        } catch (RemoteException unused) {
        }
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: k */
    public final boolean mo34030k() {
        return this.f43556K;
    }

    @Override // f10.InterfaceC14400e
    /* renamed from: n */
    public final void mo50773n(InterfaceC14683e interfaceC14683e) {
        AbstractC13910m.m49336m(interfaceC14683e, "Expecting a valid ISignInCallbacks");
        try {
            Account accountM49252c = this.f43557L.m49252c();
            ((C14684f) m49200H()).m51775G2(new zai(1, new zat(accountM49252c, ((Integer) AbstractC13910m.m49335l(this.f43559N)).intValue(), "<<default account>>".equals(accountM49252c.name) ? C23054b.m73027b(m49196C()).m73030c() : null)), interfaceC14683e);
        } catch (RemoteException e11) {
            try {
                interfaceC14683e.mo14741G(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e11);
            }
        }
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 12451000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C14684f ? (C14684f) iInterfaceQueryLocalInterface : new C14684f(iBinder);
    }
}
