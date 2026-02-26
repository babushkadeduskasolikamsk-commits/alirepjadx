package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.Vh */
/* loaded from: classes6.dex */
public final class C16014Vh implements InterfaceC16662vj {

    /* renamed from: a */
    public final C16318i0 f46982a;

    /* renamed from: b */
    public final C16587sj f46983b;

    /* renamed from: c */
    public final ICommonExecutor f46984c;

    public C16014Vh(@NonNull C16318i0 c16318i0, @NonNull C16587sj c16587sj) {
        this(c16318i0, c16587sj, C16647v4.m55487h().m55493e().m55177c());
    }

    /* renamed from: a */
    public final void m54353a(C16061Xg c16061Xg) {
        AbstractCallableC16109Zg c16484og;
        ICommonExecutor iCommonExecutor = this.f46984c;
        if (c16061Xg.f47092b) {
            C16587sj c16587sj = this.f46983b;
            c16484og = new C16274g6(c16587sj.f48584a, c16587sj.f48585b, c16587sj.f48586c, c16061Xg);
        } else {
            C16587sj c16587sj2 = this.f46983b;
            c16484og = new C16484og(c16587sj2.f48585b, c16587sj2.f48586c, c16061Xg);
        }
        iCommonExecutor.submit(c16484og);
    }

    /* renamed from: b */
    public final void m54355b(@NonNull C16061Xg c16061Xg) {
        C16587sj c16587sj = this.f46983b;
        C16274g6 c16274g6 = new C16274g6(c16587sj.f48584a, c16587sj.f48585b, c16587sj.f48586c, c16061Xg);
        if (this.f46982a.m54944a()) {
            try {
                this.f46984c.submit(c16274g6).get(4L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        if (c16274g6.f47258c) {
            return;
        }
        try {
            c16274g6.mo54534a();
        } catch (Throwable unused2) {
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16662vj
    public final void reportData(int i11, @NonNull Bundle bundle) {
        ICommonExecutor iCommonExecutor = this.f46984c;
        C16587sj c16587sj = this.f46983b;
        iCommonExecutor.submit(new C15804Mm(c16587sj.f48585b, c16587sj.f48586c, i11, bundle));
    }

    public C16014Vh(C16318i0 c16318i0, C16587sj c16587sj, ICommonExecutor iCommonExecutor) {
        this.f46984c = iCommonExecutor;
        this.f46983b = c16587sj;
        this.f46982a = c16318i0;
    }

    /* renamed from: b */
    public final void m54354b(@NonNull C16035We c16035We) {
        ICommonExecutor iCommonExecutor = this.f46984c;
        C16587sj c16587sj = this.f46983b;
        iCommonExecutor.submit(new C16161bi(c16587sj.f48585b, c16587sj.f48586c, c16035We));
    }

    /* renamed from: a */
    public final void m54352a(@NonNull C16035We c16035We) {
        ICommonExecutor iCommonExecutor = this.f46984c;
        C16587sj c16587sj = this.f46983b;
        iCommonExecutor.submit(new C15819Nd(c16587sj.f48585b, c16587sj.f48586c, c16035We));
    }
}
