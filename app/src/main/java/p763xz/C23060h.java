package p763xz;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.Scope;
import d00.AbstractC13886e;
import d00.C13883d;
import java.util.Iterator;
import w00.AbstractC22612c;

/* renamed from: xz.h */
/* loaded from: classes5.dex */
public final class C23060h extends AbstractC13886e {

    /* renamed from: K */
    public final GoogleSignInOptions f68440K;

    public C23060h(Context context, Looper looper, C13883d c13883d, GoogleSignInOptions googleSignInOptions, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
        super(context, looper, 91, c13883d, bVar, cVar);
        GoogleSignInOptions.C8903a c8903a = googleSignInOptions != null ? new GoogleSignInOptions.C8903a(googleSignInOptions) : new GoogleSignInOptions.C8903a();
        c8903a.m33965e(AbstractC22612c.m72009a());
        if (!c13883d.m49253d().isEmpty()) {
            Iterator it = c13883d.m49253d().iterator();
            while (it.hasNext()) {
                c8903a.m33964d((Scope) it.next(), new Scope[0]);
            }
        }
        this.f68440K = c8903a.m33961a();
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: c */
    public final boolean mo34024c() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 12451000;
    }

    /* renamed from: s0 */
    public final GoogleSignInOptions m73040s0() {
        return this.f68440K;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: t */
    public final Intent mo34038t() {
        return AbstractC23066n.m73041a(m49196C(), this.f68440K);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C23072t ? (C23072t) iInterfaceQueryLocalInterface : new C23072t(iBinder);
    }
}
