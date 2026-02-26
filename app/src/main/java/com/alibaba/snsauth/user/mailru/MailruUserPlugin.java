package com.alibaba.snsauth.user.mailru;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cc.AbstractC3652e;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.mailru.MailruUserPlugin;
import com.alibaba.snsauth.user.mailru.api.AccessTokenResponse;
import com.alibaba.snsauth.user.mailru.api.UserInfoResponse;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.InterfaceC19693e;
import p414mb.C19084d;
import p429nb.InterfaceC19415a;
import p490pb.InterfaceC20126a;
import p513qb.InterfaceC20440b;
import p776yb.C23172a;
import p776yb.C23173b;
import p810zb.AbstractC23381c;
import ru.mail.auth.sdk.AuthError;
import ru.mail.auth.sdk.C21023a;
import ru.mail.auth.sdk.InterfaceC21024b;
import ru.mail.auth.sdk.MailRuAuthSdk;

/* loaded from: classes4.dex */
public final class MailruUserPlugin extends AbstractSnsUserPlugin {
    private static final String TAG = "MailruUserPlugin";
    private static AtomicReference<InterfaceC20126a> mSnsAuthCallback = new AtomicReference<>(null);

    /* renamed from: com.alibaba.snsauth.user.mailru.MailruUserPlugin$a */
    public class C4493a implements InterfaceC21024b {

        /* renamed from: com.alibaba.snsauth.user.mailru.MailruUserPlugin$a$a */
        public class a implements InterfaceC19415a {

            /* renamed from: com.alibaba.snsauth.user.mailru.MailruUserPlugin$a$a$a, reason: collision with other inner class name */
            public class C23538a implements InterfaceC19415a {

                /* renamed from: a */
                public final /* synthetic */ AccessTokenResponse f16272a;

                public C23538a(AccessTokenResponse accessTokenResponse) {
                    this.f16272a = accessTokenResponse;
                }

                @Override // p429nb.InterfaceC19415a
                /* renamed from: a */
                public void mo15110a(InterfaceC19693e interfaceC19693e, IOException iOException) {
                    AbstractC3652e.m15843d(new C23173b(), new C23172a(SnsAuthErrorInfo.Mailru.GET_USER_INFO_FAILED));
                }

                @Override // p429nb.InterfaceC19415a
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void mo15111b(InterfaceC19693e interfaceC19693e, UserInfoResponse userInfoResponse) {
                    BaseSnsUserInfo baseSnsUserInfoAsBaseSnsUserInfo = userInfoResponse.asBaseSnsUserInfo();
                    baseSnsUserInfoAsBaseSnsUserInfo.from = "mailru";
                    baseSnsUserInfoAsBaseSnsUserInfo.accessToken = this.f16272a.accessToken;
                    AbstractC3652e.m15843d(new InterfaceC20440b() { // from class: yb.c
                        @Override // p513qb.InterfaceC20440b
                        /* renamed from: a */
                        public final void mo596a(Object obj) {
                            MailruUserPlugin.onUserInfoGot((BaseSnsUserInfo) obj);
                        }
                    }, baseSnsUserInfoAsBaseSnsUserInfo);
                }
            }

            public a() {
            }

            @Override // p429nb.InterfaceC19415a
            /* renamed from: a */
            public void mo15110a(InterfaceC19693e interfaceC19693e, IOException iOException) {
                C23172a c23172a = new C23172a(SnsAuthErrorInfo.Mailru.GET_TOKEN_FAILED);
                if (iOException != null) {
                    c23172a.err_msg = iOException.getMessage();
                }
                AbstractC3652e.m15843d(new C23173b(), c23172a);
            }

            @Override // p429nb.InterfaceC19415a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo15111b(InterfaceC19693e interfaceC19693e, AccessTokenResponse accessTokenResponse) {
                String str;
                if (accessTokenResponse == null || (str = accessTokenResponse.accessToken) == null) {
                    AbstractC3652e.m15843d(new C23173b(), new C23172a(SnsAuthErrorInfo.Mailru.GET_TOKEN_FAILED));
                } else {
                    AbstractC23381c.m74010b(str, new C23538a(accessTokenResponse));
                }
            }
        }

        public C4493a() {
        }

        @Override // ru.mail.auth.sdk.InterfaceC21024b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo18867a(AuthError authError) {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Mailru.GET_AUTH_FAILED;
            if (authError != null) {
                snsAuthErrorInfo.err_msg = authError.getErrorReason();
            } else {
                snsAuthErrorInfo.err_msg = "Error Unknown";
            }
            MailruUserPlugin.onSnsAuthFailed(snsAuthErrorInfo);
        }

        @Override // ru.mail.auth.sdk.InterfaceC21024b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(C21023a c21023a) {
            String strM61182a = C19084d.m61182a("mailruAuthSecret");
            if (TextUtils.isEmpty(strM61182a)) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Mailru.GET_TOKEN_FAILED;
                snsAuthErrorInfo.err_msg = "Empty Secret";
                MailruUserPlugin.onSnsAuthFailed(snsAuthErrorInfo);
                return;
            }
            if (c21023a != null) {
                AbstractC23381c.m74009a(c21023a.m67359a(), c21023a.m67360b(), strM61182a, new a());
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.Mailru.GET_AUTH_FAILED;
            snsAuthErrorInfo2.err_msg = "Error Unknown";
            MailruUserPlugin.onSnsAuthFailed(snsAuthErrorInfo2);
        }
    }

    public static void onSnsAcessTokenGot(MailruTokenInfo mailruTokenInfo) {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18912b(mailruTokenInfo);
        }
    }

    public static void onSnsAuthCanceled() {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18913c("mailru");
        }
    }

    public static void onSnsAuthFailed(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = "mailru";
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18911a(snsAuthErrorInfo);
        }
    }

    public static void onUserInfoGot(BaseSnsUserInfo baseSnsUserInfo) {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18912b(baseSnsUserInfo);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return "Mailru";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        super.initialize(context);
        MailRuAuthSdk.m67336g(context);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (MailRuAuthSdk.m67335b().m67341f(i11, i12, intent, new C4493a())) {
            return;
        }
        super.onActivityResult(i11, i12, intent);
        onSnsAuthFailed(new C23172a(SnsAuthErrorInfo.Mailru.GET_AUTH_FAILED));
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) {
        mSnsAuthCallback.set(interfaceC20126a);
        MailRuAuthSdk.m67335b().m67343i(activity);
    }
}
