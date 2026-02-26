package com.twitter.sdk.android.core;

import a60.C0132g;
import a60.C0135j;
import a60.C0136k;
import android.content.Context;
import c60.C3618b;
import com.twitter.sdk.android.core.C13016c;
import com.twitter.sdk.android.core.TwitterSession;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Service;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.twitter.sdk.android.core.u */
/* loaded from: classes5.dex */
public class C13056u {

    /* renamed from: i */
    public static volatile C13056u f38712i;

    /* renamed from: a */
    public InterfaceC13050o f38713a;

    /* renamed from: b */
    public InterfaceC13050o f38714b;

    /* renamed from: c */
    public C0132g f38715c;

    /* renamed from: d */
    public final TwitterAuthConfig f38716d;

    /* renamed from: e */
    public final ConcurrentHashMap f38717e;

    /* renamed from: f */
    public final Context f38718f;

    /* renamed from: g */
    public volatile C13052q f38719g;

    /* renamed from: h */
    public volatile C13017d f38720h;

    public C13056u(TwitterAuthConfig twitterAuthConfig) {
        this(twitterAuthConfig, new ConcurrentHashMap(), null);
    }

    /* renamed from: k */
    public static C13056u m46791k() {
        if (f38712i == null) {
            synchronized (C13056u.class) {
                try {
                    if (f38712i == null) {
                        f38712i = new C13056u(C13051p.m46775f().m46782h());
                        C13051p.m46775f().m46781e().execute(new Runnable() { // from class: com.twitter.sdk.android.core.t
                            @Override // java.lang.Runnable
                            public final void run() {
                                C13056u.f38712i.m46794d();
                            }
                        });
                    }
                } finally {
                }
            }
        }
        return f38712i;
    }

    /* renamed from: b */
    public final synchronized void m46792b() {
        if (this.f38719g == null) {
            this.f38719g = new C13052q();
        }
    }

    /* renamed from: c */
    public final synchronized void m46793c() {
        if (this.f38720h == null) {
            this.f38720h = new C13017d(new OAuth2Service(this, new C0135j()), this.f38714b);
        }
    }

    /* renamed from: d */
    public void m46794d() {
        this.f38713a.mo46682d();
        this.f38714b.mo46682d();
        m46799i();
        this.f38715c.m464a(C13051p.m46775f().m46779c());
    }

    /* renamed from: e */
    public C13052q m46795e() {
        TwitterSession twitterSession = (TwitterSession) this.f38713a.mo46682d();
        return twitterSession == null ? m46798h() : m46796f(twitterSession);
    }

    /* renamed from: f */
    public C13052q m46796f(TwitterSession twitterSession) {
        if (!this.f38717e.containsKey(twitterSession)) {
            this.f38717e.putIfAbsent(twitterSession, new C13052q(twitterSession));
        }
        return (C13052q) this.f38717e.get(twitterSession);
    }

    /* renamed from: g */
    public TwitterAuthConfig m46797g() {
        return this.f38716d;
    }

    /* renamed from: h */
    public C13052q m46798h() {
        if (this.f38719g == null) {
            m46792b();
        }
        return this.f38719g;
    }

    /* renamed from: i */
    public C13017d m46799i() {
        if (this.f38720h == null) {
            m46793c();
        }
        return this.f38720h;
    }

    /* renamed from: j */
    public String m46800j() {
        return "com.twitter.sdk.android:twitter-core";
    }

    /* renamed from: l */
    public InterfaceC13050o m46801l() {
        return this.f38713a;
    }

    /* renamed from: m */
    public String m46802m() {
        return "3.3.0.12";
    }

    public C13056u(TwitterAuthConfig twitterAuthConfig, ConcurrentHashMap concurrentHashMap, C13052q c13052q) {
        this.f38716d = twitterAuthConfig;
        this.f38717e = concurrentHashMap;
        this.f38719g = c13052q;
        Context contextM46780d = C13051p.m46775f().m46780d(m46800j());
        this.f38718f = contextM46780d;
        this.f38713a = new C13020g(new C3618b(contextM46780d, "session_store"), new TwitterSession.C13013a(), "active_twittersession", "twittersession");
        this.f38714b = new C13020g(new C3618b(contextM46780d, "session_store"), new C13016c.a(), "active_guestsession", "guestsession");
        this.f38715c = new C0132g(this.f38713a, C13051p.m46775f().m46781e(), new C0136k());
    }
}
