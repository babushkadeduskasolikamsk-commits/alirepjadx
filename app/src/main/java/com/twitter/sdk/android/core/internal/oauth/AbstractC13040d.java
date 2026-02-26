package com.twitter.sdk.android.core.internal.oauth;

import a60.C0135j;
import b60.AbstractC3308e;
import com.twitter.sdk.android.core.C13056u;
import okhttp3.C19687a0;
import okhttp3.C19769x;
import okhttp3.InterfaceC19766u;
import retrofit2.C20801v;
import xc0.C22968a;

/* renamed from: com.twitter.sdk.android.core.internal.oauth.d */
/* loaded from: classes5.dex */
public abstract class AbstractC13040d {

    /* renamed from: a */
    public final C13056u f38663a;

    /* renamed from: b */
    public final C0135j f38664b;

    /* renamed from: c */
    public final String f38665c;

    /* renamed from: d */
    public final C20801v f38666d = new C20801v.b().m66617b(m46764b().m476c()).m66621f(new C19769x.a().m63627a(new InterfaceC19766u() { // from class: com.twitter.sdk.android.core.internal.oauth.c
        @Override // okhttp3.InterfaceC19766u
        public final C19687a0 intercept(InterfaceC19766u.a aVar) {
            return AbstractC13040d.m46763a(this.f38662a, aVar);
        }
    }).m63632f(AbstractC3308e.m14978c()).m63630d()).m66616a(C22968a.m72818f()).m66619d();

    public AbstractC13040d(C13056u c13056u, C0135j c0135j) {
        this.f38663a = c13056u;
        this.f38664b = c0135j;
        this.f38665c = C0135j.m472b("TwitterAndroidSDK", c13056u.m46802m());
    }

    /* renamed from: a */
    public static /* synthetic */ C19687a0 m46763a(AbstractC13040d abstractC13040d, InterfaceC19766u.a aVar) {
        abstractC13040d.getClass();
        return aVar.mo57730a(aVar.mo57731b().m63663i().m63671e("User-Agent", abstractC13040d.m46767e()).m63668b());
    }

    /* renamed from: b */
    public C0135j m46764b() {
        return this.f38664b;
    }

    /* renamed from: c */
    public C20801v m46765c() {
        return this.f38666d;
    }

    /* renamed from: d */
    public C13056u m46766d() {
        return this.f38663a;
    }

    /* renamed from: e */
    public String m46767e() {
        return this.f38665c;
    }
}
