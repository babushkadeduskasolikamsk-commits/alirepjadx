package a60;

import com.twitter.sdk.android.core.C13052q;
import com.twitter.sdk.android.core.TwitterSession;
import com.twitter.sdk.android.core.services.AccountService;
import java.io.IOException;

/* renamed from: a60.k */
/* loaded from: classes5.dex */
public class C0136k implements InterfaceC0133h {

    /* renamed from: a */
    public final a f303a;

    /* renamed from: a60.k$a */
    public static class a {
        /* renamed from: a */
        public AccountService m478a(TwitterSession twitterSession) {
            return new C13052q(twitterSession).m46786d();
        }
    }

    public C0136k() {
        this(new a());
    }

    @Override // a60.InterfaceC0133h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo470a(TwitterSession twitterSession) {
        AccountService accountServiceM478a = this.f303a.m478a(twitterSession);
        try {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = Boolean.FALSE;
            accountServiceM478a.verifyCredentials(bool, bool2, bool2).execute();
        } catch (IOException | RuntimeException unused) {
        }
    }

    public C0136k(a aVar) {
        this.f303a = aVar;
    }
}
