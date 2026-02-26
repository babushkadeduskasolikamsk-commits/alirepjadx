package b60;

import com.twitter.sdk.android.core.C13016c;
import com.twitter.sdk.android.core.C13017d;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import okhttp3.C19687a0;
import okhttp3.C19691c0;
import okhttp3.C19729s;
import okhttp3.C19770y;
import okhttp3.InterfaceC19688b;

/* renamed from: b60.c */
/* loaded from: classes5.dex */
public class C3306c implements InterfaceC19688b {

    /* renamed from: d */
    public final C13017d f11736d;

    public C3306c(C13017d c13017d) {
        this.f11736d = c13017d;
    }

    @Override // okhttp3.InterfaceC19688b
    /* renamed from: a */
    public C19770y mo14968a(C19691c0 c19691c0, C19687a0 c19687a0) {
        return m14971d(c19687a0);
    }

    /* renamed from: b */
    public boolean m14969b(C19687a0 c19687a0) {
        int i11 = 1;
        while (true) {
            c19687a0 = c19687a0.m62854I();
            if (c19687a0 == null) {
                break;
            }
            i11++;
        }
        return i11 < 2;
    }

    /* renamed from: c */
    public C13016c m14970c(C19687a0 c19687a0) {
        C19729s c19729sM63660f = c19687a0.m62857S().m63660f();
        String strM63262b = c19729sM63660f.m63262b("Authorization");
        String strM63262b2 = c19729sM63660f.m63262b("x-guest-token");
        if (strM63262b == null || strM63262b2 == null) {
            return null;
        }
        return new C13016c(new GuestAuthToken("bearer", strM63262b.replace("bearer ", ""), strM63262b2));
    }

    /* renamed from: d */
    public C19770y m14971d(C19687a0 c19687a0) {
        if (m14969b(c19687a0)) {
            C13016c c13016cM46676d = this.f11736d.m46676d(m14970c(c19687a0));
            GuestAuthToken guestAuthToken = c13016cM46676d == null ? null : (GuestAuthToken) c13016cM46676d.m46650a();
            if (guestAuthToken != null) {
                return m14972e(c19687a0.m62857S(), guestAuthToken);
            }
        }
        return null;
    }

    /* renamed from: e */
    public C19770y m14972e(C19770y c19770y, GuestAuthToken guestAuthToken) {
        C19770y.a aVarM63663i = c19770y.m63663i();
        C3304a.m14967a(aVarM63663i, guestAuthToken);
        return aVarM63663i.m63668b();
    }
}
