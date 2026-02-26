package com.twitter.sdk.android.core.internal.oauth;

import a60.C0135j;
import android.net.Uri;
import b60.AbstractC3309f;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.C13056u;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;
import okhttp3.AbstractC19689b0;
import retrofit2.InterfaceC20781b;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public class OAuth1aService extends AbstractC13040d {

    /* renamed from: e */
    public OAuthApi f38644e;

    public interface OAuthApi {
        @POST("/oauth/access_token")
        InterfaceC20781b<AbstractC19689b0> getAccessToken(@Header("Authorization") String str, @Query("oauth_verifier") String str2);

        @POST("/oauth/request_token")
        InterfaceC20781b<AbstractC19689b0> getTempToken(@Header("Authorization") String str);
    }

    /* renamed from: com.twitter.sdk.android.core.internal.oauth.OAuth1aService$a */
    public class C13033a extends AbstractC13014a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC13014a f38645a;

        public C13033a(AbstractC13014a abstractC13014a) {
            this.f38645a = abstractC13014a;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            this.f38645a.mo18894c(twitterException);
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) throws Throwable {
            StringBuilder sb2 = new StringBuilder();
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(((AbstractC19689b0) c13049n.f38688a).m62891a()));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb2.append(line);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                    String string = sb2.toString();
                    OAuthResponse oAuthResponseM46733k = OAuth1aService.m46733k(string);
                    if (oAuthResponseM46733k != null) {
                        this.f38645a.mo18895d(new C13049n(oAuthResponseM46733k, null));
                        return;
                    }
                    this.f38645a.mo18894c(new TwitterAuthException("Failed to parse auth response: " + string));
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e11) {
                this.f38645a.mo18894c(new TwitterAuthException(e11.getMessage(), e11));
            }
        }
    }

    public OAuth1aService(C13056u c13056u, C0135j c0135j) {
        super(c13056u, c0135j);
        this.f38644e = (OAuthApi) m46765c().m66607b(OAuthApi.class);
    }

    /* renamed from: k */
    public static OAuthResponse m46733k(String str) {
        TreeMap treeMapM14981a = AbstractC3309f.m14981a(str, false);
        String str2 = (String) treeMapM14981a.get("oauth_token");
        String str3 = (String) treeMapM14981a.get("oauth_token_secret");
        String str4 = (String) treeMapM14981a.get("screen_name");
        long j11 = treeMapM14981a.containsKey(InsAccessToken.USER_ID) ? Long.parseLong((String) treeMapM14981a.get(InsAccessToken.USER_ID)) : 0L;
        if (str2 == null || str3 == null) {
            return null;
        }
        return new OAuthResponse(new TwitterAuthToken(str2, str3), str4, j11);
    }

    /* renamed from: f */
    public String m46734f(TwitterAuthConfig twitterAuthConfig) {
        return Uri.parse("twittersdk://callback").buildUpon().appendQueryParameter("version", m46766d().m46802m()).appendQueryParameter("app", twitterAuthConfig.m46653a()).build().toString();
    }

    /* renamed from: g */
    public String m46735g() {
        return m46764b().m476c() + "/oauth/access_token";
    }

    /* renamed from: h */
    public String m46736h(TwitterAuthToken twitterAuthToken) {
        return m46764b().m475a("oauth", "authorize").appendQueryParameter("oauth_token", twitterAuthToken.token).build().toString();
    }

    /* renamed from: i */
    public AbstractC13014a m46737i(AbstractC13014a abstractC13014a) {
        return new C13033a(abstractC13014a);
    }

    /* renamed from: j */
    public String m46738j() {
        return m46764b().m476c() + "/oauth/request_token";
    }

    /* renamed from: l */
    public void m46739l(AbstractC13014a abstractC13014a, TwitterAuthToken twitterAuthToken, String str) {
        this.f38644e.getAccessToken(new C13037a().m46752a(m46766d().m46797g(), twitterAuthToken, null, "POST", m46735g(), null), str).mo66524d0(m46737i(abstractC13014a));
    }

    /* renamed from: m */
    public void m46740m(AbstractC13014a abstractC13014a) {
        TwitterAuthConfig twitterAuthConfigM46797g = m46766d().m46797g();
        this.f38644e.getTempToken(new C13037a().m46752a(twitterAuthConfigM46797g, null, m46734f(twitterAuthConfigM46797g), "POST", m46738j(), null)).mo66524d0(m46737i(abstractC13014a));
    }
}
