package b60;

import com.twitter.sdk.android.core.C13016c;
import com.twitter.sdk.android.core.C13017d;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: b60.a */
/* loaded from: classes5.dex */
public class C3304a implements InterfaceC19766u {

    /* renamed from: a */
    public final C13017d f11735a;

    public C3304a(C13017d c13017d) {
        this.f11735a = c13017d;
    }

    /* renamed from: a */
    public static void m14967a(C19770y.a aVar, GuestAuthToken guestAuthToken) {
        aVar.m63671e("Authorization", guestAuthToken.m46747b() + " " + guestAuthToken.m46746a());
        aVar.m63671e("x-guest-token", guestAuthToken.m46731c());
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a aVar) {
        C19770y c19770yMo57731b = aVar.mo57731b();
        C13016c c13016cM46674b = this.f11735a.m46674b();
        GuestAuthToken guestAuthToken = c13016cM46674b == null ? null : (GuestAuthToken) c13016cM46674b.m46650a();
        if (guestAuthToken == null) {
            return aVar.mo57730a(c19770yMo57731b);
        }
        C19770y.a aVarM63663i = c19770yMo57731b.m63663i();
        m14967a(aVarM63663i, guestAuthToken);
        return aVar.mo57730a(aVarM63663i.m63668b());
    }
}
