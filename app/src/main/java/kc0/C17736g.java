package kc0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19697i;
import okhttp3.InterfaceC19766u;
import okhttp3.internal.connection.C19711c;
import okhttp3.internal.connection.C19713e;

/* renamed from: kc0.g */
/* loaded from: classes3.dex */
public final class C17736g implements InterfaceC19766u.a {

    /* renamed from: a */
    public int f52599a;

    /* renamed from: b */
    public final C19713e f52600b;

    /* renamed from: c */
    public final List f52601c;

    /* renamed from: d */
    public final int f52602d;

    /* renamed from: e */
    public final C19711c f52603e;

    /* renamed from: f */
    public final C19770y f52604f;

    /* renamed from: g */
    public final int f52605g;

    /* renamed from: h */
    public final int f52606h;

    /* renamed from: i */
    public final int f52607i;

    public C17736g(C19713e call, List interceptors, int i11, C19711c c19711c, C19770y request, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f52600b = call;
        this.f52601c = interceptors;
        this.f52602d = i11;
        this.f52603e = c19711c;
        this.f52604f = request;
        this.f52605g = i12;
        this.f52606h = i13;
        this.f52607i = i14;
    }

    /* renamed from: e */
    public static /* synthetic */ C17736g m57729e(C17736g c17736g, int i11, C19711c c19711c, C19770y c19770y, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = c17736g.f52602d;
        }
        if ((i15 & 2) != 0) {
            c19711c = c17736g.f52603e;
        }
        if ((i15 & 4) != 0) {
            c19770y = c17736g.f52604f;
        }
        if ((i15 & 8) != 0) {
            i12 = c17736g.f52605g;
        }
        if ((i15 & 16) != 0) {
            i13 = c17736g.f52606h;
        }
        if ((i15 & 32) != 0) {
            i14 = c17736g.f52607i;
        }
        int i16 = i13;
        int i17 = i14;
        return c17736g.m57733d(i11, c19711c, c19770y, i12, i16, i17);
    }

    @Override // okhttp3.InterfaceC19766u.a
    /* renamed from: a */
    public C19687a0 mo57730a(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!(this.f52602d < this.f52601c.size())) {
            throw new IllegalStateException("Check failed.");
        }
        this.f52599a++;
        C19711c c19711c = this.f52603e;
        if (c19711c != null) {
            if (!c19711c.m63097j().m63116g(request.m63666l())) {
                throw new IllegalStateException(("network interceptor " + ((InterfaceC19766u) this.f52601c.get(this.f52602d - 1)) + " must retain the same host and port").toString());
            }
            if (!(this.f52599a == 1)) {
                throw new IllegalStateException(("network interceptor " + ((InterfaceC19766u) this.f52601c.get(this.f52602d - 1)) + " must call proceed() exactly once").toString());
            }
        }
        C17736g c17736gM57729e = m57729e(this, this.f52602d + 1, null, request, 0, 0, 0, 58, null);
        InterfaceC19766u interfaceC19766u = (InterfaceC19766u) this.f52601c.get(this.f52602d);
        C19687a0 c19687a0Intercept = interfaceC19766u.intercept(c17736gM57729e);
        if (c19687a0Intercept == null) {
            throw new NullPointerException("interceptor " + interfaceC19766u + " returned null");
        }
        if (this.f52603e != null) {
            if (!(this.f52602d + 1 >= this.f52601c.size() || c17736gM57729e.f52599a == 1)) {
                throw new IllegalStateException(("network interceptor " + interfaceC19766u + " must call proceed() exactly once").toString());
            }
        }
        if (c19687a0Intercept.m62859a() != null) {
            return c19687a0Intercept;
        }
        throw new IllegalStateException(("interceptor " + interfaceC19766u + " returned a response with no body").toString());
    }

    @Override // okhttp3.InterfaceC19766u.a
    /* renamed from: b */
    public C19770y mo57731b() {
        return this.f52604f;
    }

    @Override // okhttp3.InterfaceC19766u.a
    /* renamed from: c */
    public InterfaceC19697i mo57732c() {
        C19711c c19711c = this.f52603e;
        if (c19711c != null) {
            return c19711c.m63095h();
        }
        return null;
    }

    @Override // okhttp3.InterfaceC19766u.a
    public InterfaceC19693e call() {
        return this.f52600b;
    }

    /* renamed from: d */
    public final C17736g m57733d(int i11, C19711c c19711c, C19770y request, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new C17736g(this.f52600b, this.f52601c, i11, c19711c, request, i12, i13, i14);
    }

    /* renamed from: f */
    public final C19713e m57734f() {
        return this.f52600b;
    }

    /* renamed from: g */
    public final int m57735g() {
        return this.f52605g;
    }

    /* renamed from: h */
    public final C19711c m57736h() {
        return this.f52603e;
    }

    /* renamed from: i */
    public final int m57737i() {
        return this.f52606h;
    }

    /* renamed from: j */
    public final C19770y m57738j() {
        return this.f52604f;
    }

    /* renamed from: k */
    public final int m57739k() {
        return this.f52607i;
    }

    /* renamed from: l */
    public int m57740l() {
        return this.f52606h;
    }
}
