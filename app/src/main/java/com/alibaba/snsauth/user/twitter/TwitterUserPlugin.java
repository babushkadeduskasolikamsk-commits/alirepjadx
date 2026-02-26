package com.alibaba.snsauth.user.twitter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import cc.AbstractC3653f;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.twitter.bean.TwitterUserInfo;
import com.p125uc.webview.export.extension.UCCore;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.C13053r;
import com.twitter.sdk.android.core.C13056u;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.TwitterSession;
import com.twitter.sdk.android.core.identity.C13032h;
import com.twitter.sdk.android.core.identity.TwitterLoginButton;
import com.twitter.sdk.android.core.models.User;
import com.twitter.sdk.android.core.services.AccountService;
import p414mb.C19084d;
import p490pb.InterfaceC20126a;

/* loaded from: classes4.dex */
public class TwitterUserPlugin extends AbstractSnsUserPlugin {
    private static final String TAG = "TwitterUserPlugin";
    volatile C13032h authClient;
    private InterfaceC4503d getUserInfoCallback = new C4502c();
    private Activity mActivity;
    private InterfaceC20126a mSnsAuthCallback;

    /* renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$a */
    public class C4500a extends AbstractC13014a {

        /* renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$a$a */
        public class a extends AbstractC13014a {

            /* renamed from: a */
            public final /* synthetic */ TwitterAuthToken f16286a;

            public a(TwitterAuthToken twitterAuthToken) {
                this.f16286a = twitterAuthToken;
            }

            @Override // com.twitter.sdk.android.core.AbstractC13014a
            /* renamed from: c */
            public void mo18894c(TwitterException twitterException) {
                twitterException.printStackTrace();
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_TOKEN_FAILED;
                snsAuthErrorInfo.err_msg = "";
                TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }

            @Override // com.twitter.sdk.android.core.AbstractC13014a
            /* renamed from: d */
            public void mo18895d(C13049n c13049n) {
                TwitterUserPlugin twitterUserPlugin = TwitterUserPlugin.this;
                twitterUserPlugin.getUserInfo(this.f16286a, (User) c13049n.f38688a, twitterUserPlugin.getUserInfoCallback);
            }
        }

        public C4500a() {
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_TOKEN_FAILED;
            snsAuthErrorInfo.err_msg = "";
            TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            TwitterAuthToken twitterAuthToken = (TwitterAuthToken) ((TwitterSession) C13056u.m46791k().m46801l().mo46682d()).m46650a();
            AccountService accountServiceM46786d = C13056u.m46791k().m46795e().m46786d();
            Boolean bool = Boolean.FALSE;
            accountServiceM46786d.verifyCredentials(bool, bool, Boolean.TRUE).mo66524d0(new a(twitterAuthToken));
        }
    }

    /* renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$b */
    public class C4501b extends AbstractC13014a {

        /* renamed from: a */
        public final /* synthetic */ Context f16288a;

        public C4501b(Context context) {
            this.f16288a = context;
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            Toast.makeText(this.f16288a, twitterException.getMessage(), 0).show();
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            Toast.makeText(this.f16288a, (CharSequence) c13049n.f38688a, 0).show();
        }
    }

    /* renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$c */
    public class C4502c implements InterfaceC4503d {
        public C4502c() {
        }

        @Override // com.alibaba.snsauth.user.twitter.TwitterUserPlugin.InterfaceC4503d
        /* renamed from: a */
        public void mo18896a(int i11, String str) {
            AbstractC3653f.m15846b(TwitterUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i11 + " err_msg: " + str);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Ok_AUTH_FAILED_GET_USER_INFO_FAILED;
            snsAuthErrorInfo.err_msg = "get user info failed";
            TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // com.alibaba.snsauth.user.twitter.TwitterUserPlugin.InterfaceC4503d
        /* renamed from: b */
        public void mo18897b(TwitterUserInfo twitterUserInfo) {
            AbstractC3653f.m15846b(TwitterUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + twitterUserInfo);
            TwitterUserPlugin.this.onSnsAuthSuccessCallback(twitterUserInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$d */
    public interface InterfaceC4503d {
        /* renamed from: a */
        void mo18896a(int i11, String str);

        /* renamed from: b */
        void mo18897b(TwitterUserInfo twitterUserInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfo(TwitterAuthToken twitterAuthToken, User user, InterfaceC4503d interfaceC4503d) {
        String str = TAG;
        AbstractC3653f.m15846b(str, "getUserInfo begin");
        AbstractC3653f.m15846b(str, "getUserInfo accessToken: " + twitterAuthToken + " callback: " + interfaceC4503d);
        if (twitterAuthToken == null || "".equals(twitterAuthToken.token) || user == null) {
            if (interfaceC4503d != null) {
                interfaceC4503d.mo18896a(1001, "accessToken is null");
                return;
            }
            return;
        }
        try {
            TwitterUserInfo twitterUserInfo = new TwitterUserInfo();
            twitterUserInfo.from = "twitter";
            twitterUserInfo.accessToken = twitterAuthToken.token;
            twitterUserInfo.snsTokenSecret = twitterAuthToken.secret;
            twitterUserInfo.email = user.email;
            twitterUserInfo.userId = user.idStr;
            twitterUserInfo.picture = user.profileImageUrl;
            twitterUserInfo.locale = user.location;
            twitterUserInfo.link = user.url;
            AbstractC3653f.m15846b(str, "getUserInfo get user info success transform UserInfo: " + twitterUserInfo);
            if (interfaceC4503d != null) {
                interfaceC4503d.mo18897b(twitterUserInfo);
            }
        } catch (Exception e11) {
            AbstractC3653f.m15846b(TAG, "getUserInfo get user info failed exception: " + e11);
            if (interfaceC4503d != null) {
                interfaceC4503d.mo18896a(1002, UCCore.EVENT_EXCEPTION);
            }
        }
        AbstractC3653f.m15846b(TAG, "getUserInfo end");
    }

    private void onSnsAuthCancelCallback() {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c("twitter");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = "twitter";
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(TwitterUserInfo twitterUserInfo) {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18912b(twitterUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    private static void requestEmailAddress(Context context, TwitterSession twitterSession) {
        new C13032h().m46729g(twitterSession, new C4501b(context));
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return "twitter";
    }

    public C13032h getTwitterAuthClient() {
        if (this.authClient == null) {
            synchronized (TwitterLoginButton.class) {
                try {
                    if (this.authClient == null) {
                        this.authClient = new C13032h();
                    }
                } finally {
                }
            }
        }
        return this.authClient;
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        super.initialize(context);
        C13051p.m46777i(new C13053r.b(context).m46789b(new TwitterAuthConfig(C19084d.m61182a("twitterAuthKey"), C19084d.m61182a("twitterAuthSecret"))).m46788a());
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == getTwitterAuthClient().m46726d()) {
            if (i12 == 0) {
                onSnsAuthCancelCallback();
            }
            getTwitterAuthClient().m46728f(i11, i12, intent);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) {
        AbstractC3653f.m15846b(TAG, "snsAuthLogin activity: " + activity + ", callback: " + interfaceC20126a);
        if (activity != null) {
            this.mActivity = activity;
            this.mSnsAuthCallback = interfaceC20126a;
            getTwitterAuthClient().m46723a(activity, new C4500a());
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 40000;
            snsAuthErrorInfo.err_msg = "snsAuthLogin activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }
}
