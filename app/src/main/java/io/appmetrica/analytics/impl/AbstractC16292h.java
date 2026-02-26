package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.h */
/* loaded from: classes6.dex */
public abstract class AbstractC16292h {

    /* renamed from: a */
    public final C16348j5 f47788a;

    /* renamed from: b */
    public final C16040Wj f47789b;

    /* renamed from: c */
    public final C16137ak f47790c;

    /* renamed from: d */
    public final C16016Vj f47791d;

    /* renamed from: e */
    public final InterfaceC15744Ka f47792e;

    /* renamed from: f */
    public final SystemTimeProvider f47793f;

    public AbstractC16292h(@NonNull C16348j5 c16348j5, @NonNull C16040Wj c16040Wj, @NonNull C16137ak c16137ak, @NonNull C16016Vj c16016Vj, @NonNull InterfaceC15744Ka interfaceC15744Ka, @NonNull SystemTimeProvider systemTimeProvider) {
        this.f47788a = c16348j5;
        this.f47789b = c16040Wj;
        this.f47790c = c16137ak;
        this.f47791d = c16016Vj;
        this.f47792e = interfaceC15744Ka;
        this.f47793f = systemTimeProvider;
    }

    @NonNull
    /* renamed from: a */
    public final /* bridge */ C15729Jj m54906a(@NonNull Object obj) {
        return m54905a((C15753Kj) obj);
    }

    @Nullable
    /* renamed from: b */
    public final C15729Jj m54908b() {
        if (this.f47790c.m54598h()) {
            return new C15729Jj(this.f47788a, this.f47790c, m54907a(), this.f47793f);
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public final C15729Jj m54905a(@NonNull C15753Kj c15753Kj) {
        if (this.f47790c.m54598h()) {
            this.f47792e.reportEvent("create session with non-empty storage");
        }
        C16348j5 c16348j5 = this.f47788a;
        C16137ak c16137ak = this.f47790c;
        long jM54406a = this.f47789b.m54406a();
        C16137ak c16137ak2 = this.f47790c;
        c16137ak2.m54587a(C16137ak.f47333f, Long.valueOf(jM54406a));
        c16137ak2.m54587a(C16137ak.f47331d, Long.valueOf(c15753Kj.f46406a));
        c16137ak2.m54587a(C16137ak.f47335h, Long.valueOf(c15753Kj.f46406a));
        c16137ak2.m54587a(C16137ak.f47334g, 0L);
        c16137ak2.m54587a(C16137ak.f47336i, Boolean.TRUE);
        c16137ak2.m54589b();
        this.f47788a.f47957f.m53977a(jM54406a, this.f47791d.f46986a, TimeUnit.MILLISECONDS.toSeconds(c15753Kj.f46407b));
        return new C15729Jj(c16348j5, c16137ak, m54907a(), new SystemTimeProvider());
    }

    /* renamed from: a */
    public final C15801Mj m54907a() {
        C15777Lj c15777Lj = new C15777Lj(this.f47791d);
        c15777Lj.f46471g = this.f47790c.m54599i();
        c15777Lj.f46470f = this.f47790c.f47339c.m54383a(C16137ak.f47334g);
        c15777Lj.f46468d = this.f47790c.f47339c.m54383a(C16137ak.f47335h);
        c15777Lj.f46467c = this.f47790c.f47339c.m54383a(C16137ak.f47333f);
        c15777Lj.f46472h = this.f47790c.f47339c.m54383a(C16137ak.f47331d);
        c15777Lj.f46465a = this.f47790c.f47339c.m54383a(C16137ak.f47332e);
        return new C15801Mj(c15777Lj);
    }
}
