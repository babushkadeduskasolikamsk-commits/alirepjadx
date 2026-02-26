package p810zb;

import cc.AbstractC3648a;
import cc.AbstractC3652e;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.mailru.api.AccessTokenResponse;
import com.alibaba.snsauth.user.mailru.api.UserInfoResponse;
import java.io.IOException;
import okhttp3.InterfaceC19693e;
import p315j$.util.Objects;
import p429nb.C19416b;
import p429nb.C19417c;
import p429nb.InterfaceC19415a;
import p513qb.InterfaceC20439a;
import ru.mail.auth.sdk.MailRuAuthSdk;
import ru.mail.auth.sdk.OAuthParams;

/* renamed from: zb.c */
/* loaded from: classes4.dex */
public abstract class AbstractC23381c {

    /* renamed from: zb.c$a */
    public class a implements InterfaceC19415a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19415a f69656a;

        public a(InterfaceC19415a interfaceC19415a) {
            this.f69656a = interfaceC19415a;
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: a */
        public void mo15110a(InterfaceC19693e interfaceC19693e, IOException iOException) {
            InterfaceC19415a interfaceC19415a = this.f69656a;
            if (interfaceC19415a != null) {
                Objects.requireNonNull(interfaceC19415a);
                AbstractC3652e.m15842c(new C23379a(interfaceC19415a), interfaceC19693e, iOException);
            }
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo15111b(InterfaceC19693e interfaceC19693e, AccessTokenResponse accessTokenResponse) {
            final InterfaceC19415a interfaceC19415a = this.f69656a;
            if (interfaceC19415a != null) {
                Objects.requireNonNull(interfaceC19415a);
                AbstractC3652e.m15842c(new InterfaceC20439a() { // from class: zb.b
                    @Override // p513qb.InterfaceC20439a
                    /* renamed from: a */
                    public final void mo15108a(Object obj, Object obj2) {
                        interfaceC19415a.mo15111b((InterfaceC19693e) obj, (AccessTokenResponse) obj2);
                    }
                }, interfaceC19693e, accessTokenResponse);
            }
        }
    }

    /* renamed from: zb.c$b */
    public class b implements InterfaceC19415a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19415a f69657a;

        public b(InterfaceC19415a interfaceC19415a) {
            this.f69657a = interfaceC19415a;
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: a */
        public void mo15110a(InterfaceC19693e interfaceC19693e, IOException iOException) {
            InterfaceC19415a interfaceC19415a = this.f69657a;
            if (interfaceC19415a != null) {
                Objects.requireNonNull(interfaceC19415a);
                AbstractC3652e.m15842c(new C23379a(interfaceC19415a), interfaceC19693e, iOException);
            }
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo15111b(InterfaceC19693e interfaceC19693e, UserInfoResponse userInfoResponse) {
            final InterfaceC19415a interfaceC19415a = this.f69657a;
            if (interfaceC19415a != null) {
                Objects.requireNonNull(interfaceC19415a);
                AbstractC3652e.m15842c(new InterfaceC20439a() { // from class: zb.d
                    @Override // p513qb.InterfaceC20439a
                    /* renamed from: a */
                    public final void mo15108a(Object obj, Object obj2) {
                        interfaceC19415a.mo15111b((InterfaceC19693e) obj, (UserInfoResponse) obj2);
                    }
                }, interfaceC19693e, userInfoResponse);
            }
        }
    }

    /* renamed from: a */
    public static void m74009a(String str, String str2, String str3, InterfaceC19415a interfaceC19415a) {
        OAuthParams oAuthParamsM67339d = MailRuAuthSdk.m67335b().m67339d();
        new C19416b().m62233c(AbstractC3648a.m15839b("https:\\oauth.mail.ru/token", new String[]{"code", "client_id", "client_secret", "grant_type", "redirect_uri", "code_verifier"}, new String[]{str, oAuthParamsM67339d.getClientId(), str3, "authorization_code", oAuthParamsM67339d.getRedirectUrl(), str2}), new C19417c(AccessTokenResponse.class, new a(interfaceC19415a)));
    }

    /* renamed from: b */
    public static void m74010b(String str, InterfaceC19415a interfaceC19415a) {
        new C19416b().m62233c(AbstractC3648a.m15839b("https:\\oauth.mail.ru/userinfo", new String[]{InsAccessToken.ACCESS_TOKEN}, new String[]{str}), new C19417c(UserInfoResponse.class, new b(interfaceC19415a)));
    }
}
