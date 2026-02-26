package com.twitter.sdk.android.core;

import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Service;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.twitter.sdk.android.core.d */
/* loaded from: classes5.dex */
public class C13017d {

    /* renamed from: a */
    public final OAuth2Service f38596a;

    /* renamed from: b */
    public final InterfaceC13050o f38597b;

    /* renamed from: com.twitter.sdk.android.core.d$a */
    public class a extends AbstractC13014a {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f38598a;

        public a(CountDownLatch countDownLatch) {
            this.f38598a = countDownLatch;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            C13017d.this.f38597b.mo46679a(0L);
            this.f38598a.countDown();
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            C13017d.this.f38597b.mo46680b(new C13016c((GuestAuthToken) c13049n.f38688a));
            this.f38598a.countDown();
        }
    }

    public C13017d(OAuth2Service oAuth2Service, InterfaceC13050o interfaceC13050o) {
        this.f38596a = oAuth2Service;
        this.f38597b = interfaceC13050o;
    }

    /* renamed from: b */
    public synchronized C13016c m46674b() {
        C13016c c13016c = (C13016c) this.f38597b.mo46682d();
        if (m46675c(c13016c)) {
            return c13016c;
        }
        m46677e();
        return (C13016c) this.f38597b.mo46682d();
    }

    /* renamed from: c */
    public boolean m46675c(C13016c c13016c) {
        return (c13016c == null || c13016c.m46650a() == null || ((GuestAuthToken) c13016c.m46650a()).m46732d()) ? false : true;
    }

    /* renamed from: d */
    public synchronized C13016c m46676d(C13016c c13016c) {
        try {
            C13016c c13016c2 = (C13016c) this.f38597b.mo46682d();
            if (c13016c != null && c13016c.equals(c13016c2)) {
                m46677e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (C13016c) this.f38597b.mo46682d();
    }

    /* renamed from: e */
    public void m46677e() throws InterruptedException {
        C13051p.m46776g().mo46667d("GuestSessionProvider", "Refreshing expired guest session.");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f38596a.m46744i(new a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            this.f38597b.mo46679a(0L);
        }
    }
}
