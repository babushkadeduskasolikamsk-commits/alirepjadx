package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.C13056u;
import com.twitter.sdk.android.core.InterfaceC13050o;
import com.twitter.sdk.android.core.Session;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.TwitterSession;
import com.twitter.sdk.android.core.models.User;
import com.twitter.sdk.android.core.services.AccountService;

/* renamed from: com.twitter.sdk.android.core.identity.h */
/* loaded from: classes5.dex */
public class C13032h {

    /* renamed from: a */
    public final C13056u f38635a;

    /* renamed from: b */
    public final C13026b f38636b;

    /* renamed from: c */
    public final InterfaceC13050o f38637c;

    /* renamed from: d */
    public final TwitterAuthConfig f38638d;

    /* renamed from: com.twitter.sdk.android.core.identity.h$a */
    public class a extends AbstractC13014a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC13014a f38639a;

        public a(AbstractC13014a abstractC13014a) {
            this.f38639a = abstractC13014a;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            this.f38639a.mo18894c(twitterException);
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            this.f38639a.mo18895d(new C13049n(((User) c13049n.f38688a).email, null));
        }
    }

    /* renamed from: com.twitter.sdk.android.core.identity.h$b */
    public static class b {

        /* renamed from: a */
        public static final C13026b f38641a = new C13026b();
    }

    /* renamed from: com.twitter.sdk.android.core.identity.h$c */
    public static class c extends AbstractC13014a {

        /* renamed from: a */
        public final InterfaceC13050o f38642a;

        /* renamed from: b */
        public final AbstractC13014a f38643b;

        public c(InterfaceC13050o interfaceC13050o, AbstractC13014a abstractC13014a) {
            this.f38642a = interfaceC13050o;
            this.f38643b = abstractC13014a;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            C13051p.m46776g().mo46669e("Twitter", "Authorization completed with an error", twitterException);
            this.f38643b.mo18894c(twitterException);
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            C13051p.m46776g().mo46667d("Twitter", "Authorization completed successfully");
            this.f38642a.mo46680b((Session) c13049n.f38688a);
            this.f38643b.mo18895d(c13049n);
        }
    }

    public C13032h() {
        this(C13056u.m46791k(), C13056u.m46791k().m46797g(), C13056u.m46791k().m46801l(), b.f38641a);
    }

    /* renamed from: a */
    public void m46723a(Activity activity, AbstractC13014a abstractC13014a) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity must not be null.");
        }
        if (abstractC13014a == null) {
            throw new IllegalArgumentException("Callback must not be null.");
        }
        if (activity.isFinishing()) {
            C13051p.m46776g().mo46669e("Twitter", "Cannot authorize, activity is finishing.", null);
        } else {
            m46727e(activity, abstractC13014a);
        }
    }

    /* renamed from: b */
    public final boolean m46724b(Activity activity, c cVar) {
        C13051p.m46776g().mo46667d("Twitter", "Using OAuth");
        C13026b c13026b = this.f38636b;
        TwitterAuthConfig twitterAuthConfig = this.f38638d;
        return c13026b.m46699a(activity, new C13028d(twitterAuthConfig, cVar, twitterAuthConfig.m46655c()));
    }

    /* renamed from: c */
    public final boolean m46725c(Activity activity, c cVar) {
        if (!C13031g.m46721g(activity)) {
            return false;
        }
        C13051p.m46776g().mo46667d("Twitter", "Using SSO");
        C13026b c13026b = this.f38636b;
        TwitterAuthConfig twitterAuthConfig = this.f38638d;
        return c13026b.m46699a(activity, new C13031g(twitterAuthConfig, cVar, twitterAuthConfig.m46655c()));
    }

    /* renamed from: d */
    public int m46726d() {
        return this.f38638d.m46655c();
    }

    /* renamed from: e */
    public final void m46727e(Activity activity, AbstractC13014a abstractC13014a) {
        c cVar = new c(this.f38637c, abstractC13014a);
        if (m46725c(activity, cVar) || m46724b(activity, cVar)) {
            return;
        }
        cVar.mo18894c(new TwitterAuthException("Authorize failed."));
    }

    /* renamed from: f */
    public void m46728f(int i11, int i12, Intent intent) {
        C13051p.m46776g().mo46667d("Twitter", "onActivityResult called with " + i11 + " " + i12);
        if (!this.f38636b.m46702d()) {
            C13051p.m46776g().mo46669e("Twitter", "Authorize not in progress", null);
            return;
        }
        AbstractC13025a abstractC13025aM46701c = this.f38636b.m46701c();
        if (abstractC13025aM46701c == null || !abstractC13025aM46701c.m46698d(i11, i12, intent)) {
            return;
        }
        this.f38636b.m46700b();
    }

    /* renamed from: g */
    public void m46729g(TwitterSession twitterSession, AbstractC13014a abstractC13014a) {
        AccountService accountServiceM46786d = this.f38635a.m46796f(twitterSession).m46786d();
        Boolean bool = Boolean.FALSE;
        accountServiceM46786d.verifyCredentials(bool, bool, Boolean.TRUE).mo66524d0(new a(abstractC13014a));
    }

    public C13032h(C13056u c13056u, TwitterAuthConfig twitterAuthConfig, InterfaceC13050o interfaceC13050o, C13026b c13026b) {
        this.f38635a = c13056u;
        this.f38636b = c13026b;
        this.f38638d = twitterAuthConfig;
        this.f38637c = interfaceC13050o;
    }
}
