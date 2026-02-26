package com.twitter.sdk.android.core;

import a60.C0135j;
import b60.AbstractC3308e;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.twitter.sdk.android.core.models.BindingValuesAdapter;
import com.twitter.sdk.android.core.models.C13047a;
import com.twitter.sdk.android.core.models.SafeListAdapter;
import com.twitter.sdk.android.core.models.SafeMapAdapter;
import com.twitter.sdk.android.core.services.AccountService;
import okhttp3.C19769x;
import p315j$.util.concurrent.ConcurrentHashMap;
import retrofit2.C20801v;
import xc0.C22968a;

/* renamed from: com.twitter.sdk.android.core.q */
/* loaded from: classes5.dex */
public class C13052q {

    /* renamed from: a */
    public final ConcurrentHashMap f38698a;

    /* renamed from: b */
    public final C20801v f38699b;

    public C13052q() {
        this(AbstractC3308e.m14979d(C13056u.m46791k().m46799i()), new C0135j());
    }

    /* renamed from: a */
    public final ConcurrentHashMap m46783a() {
        return new ConcurrentHashMap();
    }

    /* renamed from: b */
    public final Gson m46784b() {
        return new C12364d().m44621f(new SafeListAdapter()).m44621f(new SafeMapAdapter()).m44620e(C13047a.class, new BindingValuesAdapter()).m44618c();
    }

    /* renamed from: c */
    public final C20801v m46785c(C19769x c19769x, C0135j c0135j) {
        return new C20801v.b().m66621f(c19769x).m66617b(c0135j.m476c()).m66616a(C22968a.m72819g(m46784b())).m66619d();
    }

    /* renamed from: d */
    public AccountService m46786d() {
        return (AccountService) m46787e(AccountService.class);
    }

    /* renamed from: e */
    public Object m46787e(Class cls) {
        if (!this.f38698a.contains(cls)) {
            this.f38698a.putIfAbsent(cls, this.f38699b.m66607b(cls));
        }
        return this.f38698a.get(cls);
    }

    public C13052q(TwitterSession twitterSession) {
        this(AbstractC3308e.m14980e(twitterSession, C13056u.m46791k().m46797g()), new C0135j());
    }

    public C13052q(C19769x c19769x, C0135j c0135j) {
        this.f38698a = m46783a();
        this.f38699b = m46785c(c19769x, c0135j);
    }
}
