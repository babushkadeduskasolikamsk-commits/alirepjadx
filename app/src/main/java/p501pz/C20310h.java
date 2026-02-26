package p501pz;

import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.internal.auth.AbstractBinderC9011g1;
import java.io.IOException;

/* renamed from: pz.h */
/* loaded from: classes5.dex */
public final class C20310h implements InterfaceC20311i {

    /* renamed from: a */
    public final /* synthetic */ String f59774a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f59775b;

    public C20310h(String str, Bundle bundle) {
        this.f59774a = str;
        this.f59775b = bundle;
    }

    @Override // p501pz.InterfaceC20311i
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo64995a(IBinder iBinder) throws IOException, GoogleAuthException {
        Bundle bundleMo34454t0 = AbstractBinderC9011g1.m34423B2(iBinder).mo34454t0(this.f59774a, this.f59775b);
        AbstractC20312j.m65002g(bundleMo34454t0);
        String string = bundleMo34454t0.getString("Error");
        if (bundleMo34454t0.getBoolean("booleanResult")) {
            return null;
        }
        throw new GoogleAuthException(string);
    }
}
