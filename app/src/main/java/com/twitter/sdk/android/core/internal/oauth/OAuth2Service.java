package com.twitter.sdk.android.core.internal.oauth;

import a60.C0135j;
import b60.AbstractC3309f;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.C13056u;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterException;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import okio.ByteString;
import retrofit2.InterfaceC20781b;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public class OAuth2Service extends AbstractC13040d {

    /* renamed from: e */
    public OAuth2Api f38647e;

    public interface OAuth2Api {
        @FormUrlEncoded
        @Headers({"Content-Type: application/x-www-form-urlencoded;charset=UTF-8"})
        @POST("/oauth2/token")
        InterfaceC20781b<OAuth2Token> getAppAuthToken(@Header("Authorization") String str, @Field("grant_type") String str2);

        @POST("/1.1/guest/activate.json")
        InterfaceC20781b<GuestTokenResponse> getGuestToken(@Header("Authorization") String str);
    }

    /* renamed from: com.twitter.sdk.android.core.internal.oauth.OAuth2Service$a */
    public class C13034a extends AbstractC13014a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC13014a f38648a;

        /* renamed from: com.twitter.sdk.android.core.internal.oauth.OAuth2Service$a$a */
        public class a extends AbstractC13014a {

            /* renamed from: a */
            public final /* synthetic */ OAuth2Token f38650a;

            public a(OAuth2Token oAuth2Token) {
                this.f38650a = oAuth2Token;
            }

            @Override // com.twitter.sdk.android.core.AbstractC13014a
            /* renamed from: c */
            public void mo18894c(TwitterException twitterException) {
                C13051p.m46776g().mo46669e("Twitter", "Your app may not allow guest auth. Please talk to us regarding upgrading your consumer key.", twitterException);
                C13034a.this.f38648a.mo18894c(twitterException);
            }

            @Override // com.twitter.sdk.android.core.AbstractC13014a
            /* renamed from: d */
            public void mo18895d(C13049n c13049n) {
                C13034a.this.f38648a.mo18895d(new C13049n(new GuestAuthToken(this.f38650a.m46747b(), this.f38650a.m46746a(), ((GuestTokenResponse) c13049n.f38688a).guestToken), null));
            }
        }

        public C13034a(AbstractC13014a abstractC13014a) {
            this.f38648a = abstractC13014a;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to get app auth token", twitterException);
            AbstractC13014a abstractC13014a = this.f38648a;
            if (abstractC13014a != null) {
                abstractC13014a.mo18894c(twitterException);
            }
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            OAuth2Token oAuth2Token = (OAuth2Token) c13049n.f38688a;
            OAuth2Service.this.m46745j(new a(oAuth2Token), oAuth2Token);
        }
    }

    public OAuth2Service(C13056u c13056u, C0135j c0135j) {
        super(c13056u, c0135j);
        this.f38647e = (OAuth2Api) m46765c().m66607b(OAuth2Api.class);
    }

    /* renamed from: f */
    public final String m46741f() {
        TwitterAuthConfig twitterAuthConfigM46797g = m46766d().m46797g();
        return "Basic " + ByteString.encodeUtf8(AbstractC3309f.m14983c(twitterAuthConfigM46797g.m46653a()) + StringUtils.PROCESS_POSTFIX_DELIMITER + AbstractC3309f.m14983c(twitterAuthConfigM46797g.m46654b())).base64();
    }

    /* renamed from: g */
    public final String m46742g(OAuth2Token oAuth2Token) {
        return "Bearer " + oAuth2Token.m46746a();
    }

    /* renamed from: h */
    public void m46743h(AbstractC13014a abstractC13014a) {
        this.f38647e.getAppAuthToken(m46741f(), "client_credentials").mo66524d0(abstractC13014a);
    }

    /* renamed from: i */
    public void m46744i(AbstractC13014a abstractC13014a) {
        m46743h(new C13034a(abstractC13014a));
    }

    /* renamed from: j */
    public void m46745j(AbstractC13014a abstractC13014a, OAuth2Token oAuth2Token) {
        this.f38647e.getGuestToken(m46742g(oAuth2Token)).mo66524d0(abstractC13014a);
    }
}
