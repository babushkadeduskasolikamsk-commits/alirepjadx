package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.Ml */
/* loaded from: classes6.dex */
public final class C15803Ml {

    /* renamed from: a */
    public final Context f46558a;

    /* renamed from: b */
    public final C16173c5 f46559b;

    /* renamed from: c */
    public final InterfaceC16464nl f46560c;

    /* renamed from: d */
    public final C16514pl f46561d;

    /* renamed from: e */
    public volatile NetworkTask f46562e;

    /* renamed from: f */
    public final C15921Rk f46563f;

    /* renamed from: g */
    public final TimeProvider f46564g;

    /* renamed from: h */
    public final C16096Z3 f46565h;

    /* renamed from: i */
    public final C16172c4 f46566i;

    public C15803Ml(@NonNull Context context, @NonNull String str, @NonNull C16339il c16339il, @NonNull InterfaceC16464nl interfaceC16464nl) {
        this(context, new C15786M4(str), c16339il, interfaceC16464nl, new C16514pl(context), new C15741K7(context), new SystemTimeProvider(), C16278ga.m54855h().m54860d(), new C16172c4());
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final C16539ql m54058a(@NonNull C16439ml c16439ml, @NonNull C16389kl c16389kl, @NonNull Long l11) {
        String strM54160a = AbstractC15899Ql.m54160a(c16389kl.f48066h);
        Map map = c16389kl.f48067i.f46760a;
        String str = c16439ml.f48176j;
        String str2 = m54069e().f48426k;
        if (!AbstractC15899Ql.m54162a(AbstractC15899Ql.m54161a(str))) {
            str = AbstractC15899Ql.m54162a(AbstractC15899Ql.m54161a(str2)) ? str2 : null;
        }
        String str3 = m54069e().f48416a;
        if (TextUtils.isEmpty(str3)) {
            str3 = c16439ml.f48174h;
        }
        C16539ql c16539qlM54069e = m54069e();
        C16614tl c16614tl = new C16614tl(c16439ml.f48168b);
        String str4 = c16439ml.f48175i;
        c16614tl.f48641o = this.f46564g.currentTimeSeconds();
        c16614tl.f48627a = c16539qlM54069e.f48419d;
        c16614tl.f48629c = c16439ml.f48170d;
        c16614tl.f48632f = c16439ml.f48169c;
        c16614tl.f48633g = c16389kl.f48063e;
        c16614tl.f48628b = c16439ml.f48171e;
        c16614tl.f48630d = c16439ml.f48172f;
        c16614tl.f48631e = c16439ml.f48173g;
        c16614tl.f48634h = c16439ml.f48180n;
        c16614tl.f48635i = c16439ml.f48181o;
        c16614tl.f48636j = str;
        c16614tl.f48637k = strM54160a;
        this.f46566i.getClass();
        HashMap mapM54161a = AbstractC15899Ql.m54161a(str);
        c16614tl.f48643q = AbstractC16391kn.m55075a(map) ? AbstractC16391kn.m55075a((Map) mapM54161a) : mapM54161a.equals(map);
        c16614tl.f48638l = AbstractC15899Ql.m54160a(map);
        c16614tl.f48644r = c16439ml.f48179m;
        c16614tl.f48640n = c16439ml.f48177k;
        c16614tl.f48645s = c16439ml.f48182p;
        c16614tl.f48642p = true;
        c16614tl.f48646t = ((Long) WrapUtils.getOrDefault(l11, Long.valueOf((System.currentTimeMillis() / 1000) * 1000))).longValue();
        C16389kl c16389kl2 = (C16389kl) this.f46563f.m55468a();
        long jLongValue = l11.longValue();
        if (c16389kl2.f48072n == 0) {
            c16389kl2.f48072n = jLongValue;
        }
        c16614tl.f48647u = c16389kl2.f48072n;
        c16614tl.f48648v = false;
        c16614tl.f48649w = c16439ml.f48183q;
        c16614tl.f48651y = c16439ml.f48185s;
        c16614tl.f48650x = c16439ml.f48184r;
        c16614tl.f48652z = c16439ml.f48186t;
        c16614tl.f48624A = c16439ml.f48187u;
        c16614tl.f48625B = c16439ml.f48188v;
        c16614tl.f48626C = c16439ml.f48189w;
        return new C16539ql(str3, str4, new C16639ul(c16614tl));
    }

    @NonNull
    /* renamed from: b */
    public final Context m54065b() {
        return this.f46558a;
    }

    @Nullable
    /* renamed from: c */
    public final synchronized NetworkTask m54067c() throws Throwable {
        C15803Ml c15803Ml;
        try {
            try {
                if (!m54070f()) {
                    return null;
                }
                if (this.f46562e == null) {
                    C16389kl c16389kl = (C16389kl) this.f46563f.m55468a();
                    C16581sd c16581sd = C16581sd.f48556a;
                    C16289gl c16289gl = new C16289gl(new C15573Dd(), C16278ga.f47728C.m54868m());
                    FinalConfigProvider finalConfigProvider = new FinalConfigProvider(c16389kl);
                    SynchronizedBlockingExecutor synchronizedBlockingExecutor = new SynchronizedBlockingExecutor();
                    C16627u9 c16627u9 = new C16627u9(this.f46558a);
                    AllHostsExponentialBackoffPolicy allHostsExponentialBackoffPolicy = new AllHostsExponentialBackoffPolicy(C16581sd.f48556a.m55375a(EnumC16531qd.STARTUP));
                    try {
                        C15755Kl c15755Kl = new C15755Kl(this, new C16138al(), new FullUrlFormer(c16289gl, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider);
                        c15803Ml = this;
                        c15803Ml.f46562e = new NetworkTask(synchronizedBlockingExecutor, c16627u9, allHostsExponentialBackoffPolicy, c15755Kl, CollectionsKt.emptyList(), C16581sd.f48558c);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    c15803Ml = this;
                }
                return c15803Ml.f46562e;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @NonNull
    /* renamed from: d */
    public final C16389kl m54068d() {
        return (C16389kl) this.f46563f.m55468a();
    }

    @NonNull
    /* renamed from: e */
    public final C16539ql m54069e() {
        C16539ql c16539ql;
        C15921Rk c15921Rk = this.f46563f;
        synchronized (c15921Rk) {
            c16539ql = c15921Rk.f48687c.f46628a;
        }
        return c16539ql;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[PHI: r1
  0x005c: PHI (r1v4 boolean) = (r1v3 boolean), (r1v7 boolean), (r1v7 boolean) binds: [B:12:0x0025, B:21:0x0042, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m54070f() {
        /*
            r8 = this;
            monitor-enter(r8)
            io.appmetrica.analytics.impl.ql r0 = r8.m54069e()     // Catch: java.lang.Throwable -> L22
            java.util.Set r1 = io.appmetrica.analytics.impl.AbstractC16414ll.f48113a     // Catch: java.lang.Throwable -> L22
            boolean r1 = r0.f48438w     // Catch: java.lang.Throwable -> L22
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L24
            long r4 = r0.f48430o     // Catch: java.lang.Throwable -> L22
            io.appmetrica.analytics.impl.Nl r1 = r0.f48413A     // Catch: java.lang.Throwable -> L22
            int r1 = r1.f46608a     // Catch: java.lang.Throwable -> L22
            long r6 = (long) r1     // Catch: java.lang.Throwable -> L22
            long r4 = r4 + r6
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r1 = io.appmetrica.analytics.impl.AbstractC16414ll.f48114b     // Catch: java.lang.Throwable -> L22
            long r6 = r1.currentTimeSeconds()     // Catch: java.lang.Throwable -> L22
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 <= 0) goto L20
            goto L24
        L20:
            r1 = 0
            goto L25
        L22:
            r0 = move-exception
            goto L5f
        L24:
            r1 = 1
        L25:
            if (r1 != 0) goto L5c
            java.lang.String r1 = r0.f48419d     // Catch: java.lang.Throwable -> L22
            boolean r1 = io.appmetrica.analytics.impl.AbstractC16414ll.m55094a(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L40
            java.lang.String r1 = r0.f48416a     // Catch: java.lang.Throwable -> L22
            boolean r1 = io.appmetrica.analytics.impl.AbstractC16414ll.m55094a(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L40
            java.lang.String r1 = r0.f48417b     // Catch: java.lang.Throwable -> L22
            boolean r1 = io.appmetrica.analytics.impl.AbstractC16414ll.m55094a(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L40
            r2 = 1
        L40:
            r1 = r2 ^ 1
            if (r2 == 0) goto L5c
            io.appmetrica.analytics.impl.c4 r2 = r8.f46566i     // Catch: java.lang.Throwable -> L22
            io.appmetrica.analytics.impl.Rk r4 = r8.f46563f     // Catch: java.lang.Throwable -> L22
            io.appmetrica.analytics.networktasks.internal.BaseRequestConfig r4 = r4.m55468a()     // Catch: java.lang.Throwable -> L22
            io.appmetrica.analytics.impl.kl r4 = (io.appmetrica.analytics.impl.C16389kl) r4     // Catch: java.lang.Throwable -> L22
            java.util.Map r4 = r4.f48066h     // Catch: java.lang.Throwable -> L22
            io.appmetrica.analytics.impl.Z3 r5 = r8.f46565h     // Catch: java.lang.Throwable -> L22
            r2.getClass()     // Catch: java.lang.Throwable -> L22
            boolean r0 = io.appmetrica.analytics.impl.C16172c4.m54651a(r4, r0, r5)     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L5c
            goto L5d
        L5c:
            r3 = r1
        L5d:
            monitor-exit(r8)
            return r3
        L5f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L22
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C15803Ml.m54070f():boolean");
    }

    /* renamed from: g */
    public final synchronized void m54071g() {
        this.f46562e = null;
    }

    /* renamed from: b */
    public final synchronized void m54066b(C16539ql c16539ql) {
        this.f46563f.m55470a(c16539ql);
        C16514pl c16514pl = this.f46561d;
        c16514pl.f48364b.m55554a(c16539ql.f48416a);
        c16514pl.f48364b.m55556b(c16539ql.f48417b);
        c16514pl.f48363a.save(c16539ql.f48418c);
        C16278ga.f47728C.f47751u.mo53935a(c16539ql);
    }

    public C15803Ml(Context context, C15786M4 c15786m4, C16339il c16339il, InterfaceC16464nl interfaceC16464nl, C16514pl c16514pl, C15741K7 c15741k7, SystemTimeProvider systemTimeProvider, C16096Z3 c16096z3, C16172c4 c16172c4) {
        this(context, c15786m4, c16339il, interfaceC16464nl, c16514pl, c16514pl.m55239a(), c15741k7, systemTimeProvider, c16096z3, c16172c4);
    }

    public C15803Ml(Context context, C15786M4 c15786m4, C16339il c16339il, InterfaceC16464nl interfaceC16464nl, C16514pl c16514pl, C16539ql c16539ql, C15741K7 c15741k7, SystemTimeProvider systemTimeProvider, C16096Z3 c16096z3, C16172c4 c16172c4) {
        this(context, c15786m4, interfaceC16464nl, c16514pl, c16539ql, c15741k7, new C15921Rk(new C16364jl(context, c15786m4.m54653b()), c16539ql, c16339il), systemTimeProvider, c16096z3, c16172c4, C16278ga.m54855h().m54869n());
    }

    public C15803Ml(Context context, C15786M4 c15786m4, InterfaceC16464nl interfaceC16464nl, C16514pl c16514pl, C16539ql c16539ql, C15741K7 c15741k7, C15921Rk c15921Rk, SystemTimeProvider systemTimeProvider, C16096Z3 c16096z3, C16172c4 c16172c4, C16081Yc c16081Yc) {
        this.f46558a = context;
        this.f46559b = c15786m4;
        this.f46560c = interfaceC16464nl;
        this.f46561d = c16514pl;
        this.f46563f = c15921Rk;
        this.f46564g = systemTimeProvider;
        this.f46565h = c16096z3;
        this.f46566i = c16172c4;
        m54059a(c15741k7, c16081Yc, c16539ql);
    }

    /* renamed from: a */
    public final void m54059a(C15741K7 c15741k7, C16081Yc c16081Yc, C16539ql c16539ql) {
        C16489ol c16489olM55269a = c16539ql.m55269a();
        if (!C16491on.m55212a(c16539ql.f48419d)) {
            c16489olM55269a.f48305a.f48627a = c16081Yc.m54496a().f48947id;
        }
        String strM53943a = c15741k7.m53943a();
        if (TextUtils.isEmpty(c16539ql.f48416a)) {
            c16489olM55269a.f48306b = strM53943a;
            c16489olM55269a.f48307c = "";
        }
        String str = c16489olM55269a.f48306b;
        String str2 = c16489olM55269a.f48307c;
        C16614tl c16614tl = c16489olM55269a.f48305a;
        c16614tl.getClass();
        C16539ql c16539ql2 = new C16539ql(str, str2, new C16639ul(c16614tl));
        m54066b(c16539ql2);
        m54063a(c16539ql2);
    }

    @NonNull
    /* renamed from: a */
    public final C16173c5 m54057a() {
        return this.f46559b;
    }

    /* renamed from: a */
    public final synchronized boolean m54064a(@Nullable List<String> list, @NonNull Map<String, String> map) {
        return !AbstractC16414ll.m55093a(m54069e(), list, map, new C15779Ll(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m54062a(@androidx.annotation.NonNull io.appmetrica.analytics.impl.C16439ml r5, @androidx.annotation.NonNull io.appmetrica.analytics.impl.C16389kl r6, @androidx.annotation.Nullable java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = io.appmetrica.analytics.impl.AbstractC16391kn.m55075a(r7)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L34
            java.lang.String r0 = "Date"
            java.lang.Object r7 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.getFromMapIgnoreCase(r7, r0)     // Catch: java.lang.Throwable -> L32
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L32
            boolean r0 = io.appmetrica.analytics.impl.AbstractC16391kn.m55074a(r7)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L34
            r0 = 0
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L34
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L34
            java.lang.String r1 = "E, d MMM yyyy HH:mm:ss z"
            java.util.Locale r2 = java.util.Locale.US     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L34
            java.util.Date r7 = r0.parse(r7)     // Catch: java.lang.Throwable -> L34
            long r0 = r7.getTime()     // Catch: java.lang.Throwable -> L34
            java.lang.Long r7 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L34
            goto L35
        L32:
            r5 = move-exception
            goto L5b
        L34:
            r7 = 0
        L35:
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r7 = io.appmetrica.analytics.coreutils.internal.WrapUtils.getOrDefault(r7, r0)     // Catch: java.lang.Throwable -> L32
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L32
            java.lang.Long r0 = r5.f48178l     // Catch: java.lang.Throwable -> L32
            io.appmetrica.analytics.impl.rj r1 = io.appmetrica.analytics.impl.AbstractC16537qj.f48408a     // Catch: java.lang.Throwable -> L32
            long r2 = r7.longValue()     // Catch: java.lang.Throwable -> L32
            r1.m55358a(r2, r0)     // Catch: java.lang.Throwable -> L32
            io.appmetrica.analytics.impl.ql r5 = r4.m54058a(r5, r6, r7)     // Catch: java.lang.Throwable -> L32
            r4.m54071g()     // Catch: java.lang.Throwable -> L32
            r4.m54066b(r5)     // Catch: java.lang.Throwable -> L32
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            r4.m54063a(r5)
            return
        L5b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C15803Ml.m54062a(io.appmetrica.analytics.impl.ml, io.appmetrica.analytics.impl.kl, java.util.Map):void");
    }

    /* renamed from: a */
    public final void m54063a(C16539ql c16539ql) {
        ArrayList arrayList;
        InterfaceC16464nl interfaceC16464nl = this.f46560c;
        String str = this.f46559b.f47412a;
        C15850Ok c15850Ok = (C15850Ok) interfaceC16464nl;
        synchronized (c15850Ok.f46644a.f46745b) {
            try {
                C15898Qk c15898Qk = c15850Ok.f46644a;
                c15898Qk.f46746c = c16539ql;
                Collection collection = (Collection) c15898Qk.f46744a.f47904a.get(str);
                if (collection == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(collection);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC16113Zk) it.next()).mo53887a(c16539ql);
        }
    }

    /* renamed from: a */
    public final void m54060a(@NonNull EnumC15945Sk enumC15945Sk) {
        synchronized (this) {
            this.f46562e = null;
        }
        ((C15850Ok) this.f46560c).m54131a(this.f46559b.f47412a, enumC15945Sk, m54069e());
    }

    /* renamed from: a */
    public final synchronized void m54061a(@NonNull C16339il c16339il) {
        boolean z11;
        try {
            this.f46563f.mo54204a(c16339il);
            C16389kl c16389kl = (C16389kl) this.f46563f.m55468a();
            if (c16389kl.f48069k) {
                List list = c16389kl.f48068j;
                boolean z12 = true;
                C16489ol c16489olM55269a = null;
                if (!AbstractC16391kn.m55074a((Collection) list) || AbstractC16391kn.m55074a((Collection) c16389kl.f48063e)) {
                    z11 = false;
                } else {
                    C16489ol c16489olM55269a2 = m54069e().m55269a();
                    c16489olM55269a2.f48305a.f48633g = null;
                    c16489olM55269a = c16489olM55269a2;
                    z11 = true;
                }
                if (AbstractC16391kn.m55074a((Collection) list) || AbstractC16391kn.m55073a(list, c16389kl.f48063e)) {
                    z12 = z11;
                } else {
                    c16489olM55269a = m54069e().m55269a();
                    c16489olM55269a.f48305a.f48633g = list;
                }
                if (z12) {
                    String str = c16489olM55269a.f48306b;
                    String str2 = c16489olM55269a.f48307c;
                    C16614tl c16614tl = c16489olM55269a.f48305a;
                    c16614tl.getClass();
                    C16539ql c16539ql = new C16539ql(str, str2, new C16639ul(c16614tl));
                    m54066b(c16539ql);
                    m54063a(c16539ql);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
