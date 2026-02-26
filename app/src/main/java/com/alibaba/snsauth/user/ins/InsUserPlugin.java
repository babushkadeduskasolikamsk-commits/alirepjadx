package com.alibaba.snsauth.user.ins;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cc.AbstractC3653f;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import p490pb.InterfaceC20126a;
import p550rb.AbstractC20723a;
import p622tb.InterfaceC21833a;
import p642ub.C22197a;
import sb.AbstractC21502a;

/* loaded from: classes4.dex */
public class InsUserPlugin extends AbstractSnsUserPlugin {
    private static final String TAG = "InsUserPlugin";
    private String forceShowEnglish = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
    private Activity mActivity;
    private InterfaceC20126a mSnsAuthCallback;

    /* renamed from: com.alibaba.snsauth.user.ins.InsUserPlugin$a */
    public class C4490a implements InterfaceC21833a {
        public C4490a() {
        }

        @Override // p622tb.InterfaceC21833a
        /* renamed from: a */
        public void mo18855a(C22197a c22197a) {
            if (c22197a.f65840a == -102) {
                InsUserPlugin.this.onSnsAuthCancelCallback();
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 60000;
            snsAuthErrorInfo.err_msg = "get token failed" + c22197a.toString();
            InsUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // p622tb.InterfaceC21833a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResult(String str) {
            InsUserPlugin.this.getUserInfo(str);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ins.InsUserPlugin$b */
    public class C4491b implements InterfaceC21833a {
        public C4491b() {
        }

        @Override // p622tb.InterfaceC21833a
        /* renamed from: a */
        public void mo18855a(C22197a c22197a) {
            if (c22197a.f65840a == -107) {
                HashMap map = new HashMap();
                map.put("forceShowEnglish", InsUserPlugin.this.forceShowEnglish);
                AbstractC20723a.m66318c(InsUserPlugin.this.mActivity, map);
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_msg = "get userinfo failed" + c22197a.toString();
            int i11 = c22197a.f65840a;
            if (i11 == -105) {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_HTTP_REQUEST_FAILED;
            } else if (i11 == -104) {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_JSON_PARSE_FAILED;
            } else {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_OTHER_ERROR;
            }
            InsUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // p622tb.InterfaceC21833a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResult(InstagramUserInfo instagramUserInfo) {
            if (instagramUserInfo != null) {
                InsUserPlugin.this.onSnsAuthSuccessCallback(instagramUserInfo);
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_FAILED;
            snsAuthErrorInfo.err_msg = "get userinfo failed, userinfo is null";
            InsUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfo(String str) {
        try {
            AbstractC21502a.m69012c(str, new C4491b());
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthCancelCallback() {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c("instagram");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = "instagram";
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(InstagramUserInfo instagramUserInfo) {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18912b(instagramUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return "instagram";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context, Object obj) {
        if (context == null) {
            throw new IllegalArgumentException("context can not be null");
        }
        this.forceShowEnglish = (String) obj;
        AbstractC20723a.m66316a(context);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        try {
            if (AbstractC20723a.m66317b()) {
                AbstractC20723a.m66319d();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i11, int i12, Intent intent) {
        AbstractC3653f.m15846b(TAG, "onActivityResult requestCode: " + i11 + " resultCode: " + i12 + " data: " + intent);
        AbstractC20723a.m66320e(i11, i12, intent, new C4490a());
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) {
        String str = TAG;
        AbstractC3653f.m15846b(str, "snsAuthLogin begin");
        AbstractC3653f.m15846b(str, "snsAuthLogin activity: " + activity + " callback: " + interfaceC20126a);
        this.mActivity = activity;
        this.mSnsAuthCallback = interfaceC20126a;
        AbstractC3653f.m15846b(str, "snsAuthLogin user is not logged in , invoke login to authorize");
        HashMap map = new HashMap();
        map.put("forceShowEnglish", this.forceShowEnglish);
        AbstractC20723a.m66318c(activity, map);
        AbstractC3653f.m15846b(str, "snsAuthLogin end");
    }
}
