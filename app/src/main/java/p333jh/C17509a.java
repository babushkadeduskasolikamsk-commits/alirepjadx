package p333jh;

import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import pe.C20167d;

/* renamed from: jh.a */
/* loaded from: classes.dex */
public final class C17509a implements InterfaceC19766u {
    /* renamed from: c */
    private final C19770y m57215c(C19770y c19770y) {
        C19770y.a aVarM63663i = c19770y.m63663i();
        C19729s.a aVarM63266k = c19770y.m63660f().m63266k();
        for (Map.Entry entry : C5206e.f18077a.m21245e().entrySet()) {
            aVarM63266k.m63275f((String) entry.getKey(), (String) entry.getValue());
        }
        Map mapM19817g = AbstractC4750c.m19865a().m19817g();
        m57216a(aVarM63266k, "x-aer-current-pvid", C20167d.m75821getPageLoadIdimpl(mapM19817g));
        m57216a(aVarM63266k, "x-aer-previous-pvid", C20167d.m75825getPreviousPageLoadIdimpl(mapM19817g));
        return aVarM63663i.m63672f(aVarM63266k.m63276g()).m63668b();
    }

    /* renamed from: a */
    public final void m57216a(C19729s.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.m63271b(str, str2);
        }
    }

    /* renamed from: b */
    public final C19687a0 m57217b(InterfaceC19766u.a aVar) {
        return aVar.mo57730a(m57215c(aVar.mo57731b()));
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return m57217b(chain);
    }
}
