package com.alibaba.snsauth.user.p062ok;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cc.AbstractC3653f;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.google.bean.OkUserInfo;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.p125uc.webview.export.extension.UCCore;
import jh0.C17512a;
import jh0.InterfaceC17513b;
import jh0.InterfaceC17514c;
import org.json.JSONException;
import org.json.JSONObject;
import p414mb.C19084d;
import p490pb.InterfaceC20126a;
import ru.p590ok.android.sdk.OkRequestMode;
import ru.p590ok.android.sdk.util.OkAuthType;

/* loaded from: classes4.dex */
public class OkUserPlugin extends AbstractSnsUserPlugin {
    private static final String TAG = "OkUserPlugin";
    String appId;
    private Activity mActivity;
    private InterfaceC20126a mSnsAuthCallback;

    /* renamed from: ok */
    private C17512a f16275ok;

    /* renamed from: com.alibaba.snsauth.user.ok.OkUserPlugin$a */
    public class C4494a implements InterfaceC17513b {
        public C4494a() {
        }

        @Override // jh0.InterfaceC17514c
        /* renamed from: a */
        public void mo18879a(JSONObject jSONObject) {
            OkUserPlugin.this.getOkUserInfoAndNotify(jSONObject.optString(InsAccessToken.ACCESS_TOKEN, null));
        }

        @Override // jh0.InterfaceC17513b
        /* renamed from: b */
        public void mo18880b(String str) {
            OkUserPlugin.this.onSnsAuthCancelCallback();
        }

        @Override // jh0.InterfaceC17514c
        public void onError(String str) {
            OkUserPlugin.this.f16275ok.m57234q(OkUserPlugin.this.mActivity, "okauth://ok" + OkUserPlugin.this.appId, OkAuthType.ANY, "VALUABLE_ACCESS", "GET_EMAIL");
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ok.OkUserPlugin$b */
    public class C4495b implements InterfaceC17514c {
        public C4495b() {
        }

        @Override // jh0.InterfaceC17514c
        /* renamed from: a */
        public void mo18879a(JSONObject jSONObject) {
            OkUserPlugin.this.getOkUserInfoAndNotify(jSONObject.optString(InsAccessToken.ACCESS_TOKEN, null));
        }

        @Override // jh0.InterfaceC17514c
        public void onError(String str) {
            if ("Canceled".equals(str) || "Authorization was canceled".equals(str)) {
                OkUserPlugin.this.onSnsAuthCancelCallback();
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Ok_AUTH_OTHER_ERROR;
            snsAuthErrorInfo.err_msg = str;
            OkUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ok.OkUserPlugin$c */
    public class C4496c implements InterfaceC4498e {
        public C4496c() {
        }

        @Override // com.alibaba.snsauth.user.p062ok.OkUserPlugin.InterfaceC4498e
        /* renamed from: a */
        public void mo18881a(int i11, String str) {
            AbstractC3653f.m15846b(OkUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i11 + " err_msg: " + str);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Ok_AUTH_FAILED_GET_USER_INFO_FAILED;
            snsAuthErrorInfo.err_msg = "get user info failed";
            OkUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // com.alibaba.snsauth.user.p062ok.OkUserPlugin.InterfaceC4498e
        /* renamed from: b */
        public void mo18882b(OkUserInfo okUserInfo) {
            AbstractC3653f.m15846b(OkUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + okUserInfo);
            OkUserPlugin.this.onSnsAuthSuccessCallback(okUserInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ok.OkUserPlugin$d */
    public class C4497d implements InterfaceC17514c {

        /* renamed from: a */
        public final /* synthetic */ OkUserInfo f16279a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4498e f16280b;

        public C4497d(OkUserInfo okUserInfo, InterfaceC4498e interfaceC4498e) {
            this.f16279a = okUserInfo;
            this.f16280b = interfaceC4498e;
        }

        @Override // jh0.InterfaceC17514c
        /* renamed from: a */
        public void mo18879a(JSONObject jSONObject) {
            this.f16279a.userId = jSONObject.optString("uid", null);
            this.f16279a.firstName = jSONObject.optString("first_name", null);
            this.f16279a.lastName = jSONObject.optString("last_name", null);
            this.f16279a.email = jSONObject.optString("email", null);
            InterfaceC4498e interfaceC4498e = this.f16280b;
            if (interfaceC4498e != null) {
                interfaceC4498e.mo18882b(this.f16279a);
            }
            AbstractC3653f.m15846b(OkUserPlugin.TAG, "getUserInfo get user info success transform UserInfo: " + this.f16279a);
        }

        @Override // jh0.InterfaceC17514c
        public void onError(String str) {
            AbstractC3653f.m15846b(OkUserPlugin.TAG, "getUserInfo get user info error transform UserInfo: " + this.f16279a);
            InterfaceC4498e interfaceC4498e = this.f16280b;
            if (interfaceC4498e != null) {
                interfaceC4498e.mo18881a(SnsAuthErrorInfo.Ok_AUTH_FAILED_GET_USER_INFO_FAILED, str);
            }
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ok.OkUserPlugin$e */
    public interface InterfaceC4498e {
        /* renamed from: a */
        void mo18881a(int i11, String str);

        /* renamed from: b */
        void mo18882b(OkUserInfo okUserInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getOkUserInfoAndNotify(String str) {
        getUserInfo(str, new C4496c());
    }

    private void getUserInfo(String str, InterfaceC4498e interfaceC4498e) {
        String str2 = TAG;
        AbstractC3653f.m15846b(str2, "getUserInfo begin");
        AbstractC3653f.m15846b(str2, "getUserInfo accessToken: " + str + " callback: " + interfaceC4498e);
        if (str == null || "".equals(str)) {
            if (interfaceC4498e != null) {
                interfaceC4498e.mo18881a(1001, "accessToken is null");
                return;
            }
            return;
        }
        try {
            OkUserInfo okUserInfo = new OkUserInfo();
            okUserInfo.from = "ok";
            okUserInfo.accessToken = str;
            this.f16275ok.m57233p("users.getCurrentUser", null, OkRequestMode.DEFAULT, new C4497d(okUserInfo, interfaceC4498e));
        } catch (Exception e11) {
            AbstractC3653f.m15846b(TAG, "getUserInfo get user info failed exception: " + e11);
            if (interfaceC4498e != null) {
                interfaceC4498e.mo18881a(1002, UCCore.EVENT_EXCEPTION);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthCancelCallback() {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c("ok");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = "ok";
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(OkUserInfo okUserInfo) {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18912b(okUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return "ok";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        super.initialize(context);
        this.appId = C19084d.m61182a("okAuthId");
        this.f16275ok = C17512a.m57219e(context, this.appId, C19084d.m61182a("okAuthKey"));
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        try {
            C17512a.m57220h().m57223d();
        } catch (Exception unused) {
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i11, int i12, Intent intent) throws JSONException {
        super.onActivityResult(i11, i12, intent);
        if (this.f16275ok.m57226i(i11)) {
            this.f16275ok.m57229l(i11, i12, intent, new C4495b());
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) {
        AbstractC3653f.m15846b(TAG, "snsAuthLogin activity: " + activity + ", callback: " + interfaceC20126a);
        if (activity != null) {
            this.mActivity = activity;
            this.mSnsAuthCallback = interfaceC20126a;
            this.f16275ok.m57221b(new C4494a());
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.Ok_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL;
            snsAuthErrorInfo.err_msg = "snsAuthLogin activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }
}
