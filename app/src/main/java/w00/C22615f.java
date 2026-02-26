package w00;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC8910d;
import d00.AbstractC13886e;
import d00.C13883d;
import p537qz.AbstractC20558a;

/* renamed from: w00.f */
/* loaded from: classes5.dex */
public final class C22615f extends AbstractC13886e {

    /* renamed from: K */
    public final AbstractC20558a.a f67237K;

    public C22615f(Context context, Looper looper, C13883d c13883d, AbstractC20558a.a aVar, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
        super(context, looper, 68, c13883d, bVar, cVar);
        AbstractC20558a.a.C23819a c23819a = new AbstractC20558a.a.C23819a(aVar == null ? AbstractC20558a.a.f60550d : aVar);
        c23819a.m65748a(AbstractC22612c.m72009a());
        this.f67237K = new AbstractC20558a.a(c23819a);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: E */
    public final Bundle mo34436E() {
        return this.f67237K.m65747a();
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 12800000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof C22617h ? (C22617h) iInterfaceQueryLocalInterface : new C22617h(iBinder);
    }
}
