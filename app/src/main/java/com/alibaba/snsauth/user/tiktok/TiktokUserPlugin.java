package com.alibaba.snsauth.user.tiktok;

import ac.InterfaceC0173a;
import android.app.Activity;
import android.content.Context;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.tiktok.pojo.AccessTokenInfo;
import com.alibaba.snsauth.user.tiktok.pojo.TiktokAuthErrorInfo;
import com.alibaba.snsauth.user.tiktok.pojo.TiktokUserInfo;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import java.util.concurrent.atomic.AtomicReference;
import p490pb.InterfaceC20126a;
import p687vv.AbstractC22590a;
import p687vv.C22591b;
import p722wv.InterfaceC22838b;

/* loaded from: classes4.dex */
public class TiktokUserPlugin extends AbstractSnsUserPlugin {
    private static final String TAG = "TiktokUserPlugin";
    private static final String[] Scope = {"user_info"};
    private static int targetAppId = 2;
    private static AtomicReference<InterfaceC20126a> mSnsAuthCallback = new AtomicReference<>(null);

    public static void onSnsAccessTokenGot(AccessTokenInfo accessTokenInfo) {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18912b(accessTokenInfo);
        }
    }

    public static void onSnsAuthCancelCallback() {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18913c("tiktok");
        }
    }

    public static void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = "tiktok";
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18911a(snsAuthErrorInfo);
        }
    }

    public static void onSnsAuthSuccessCall(TiktokUserInfo tiktokUserInfo) {
        InterfaceC20126a andSet = mSnsAuthCallback.getAndSet(null);
        if (andSet != null) {
            andSet.mo18912b(tiktokUserInfo);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return null;
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        super.initialize(context);
        AbstractC22590a.m71992c(new C22591b(InterfaceC0173a.f445a));
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onDestroy(Activity activity) {
        super.onDestroy(activity);
        AtomicReference<InterfaceC20126a> atomicReference = mSnsAuthCallback;
        if (atomicReference != null) {
            atomicReference.lazySet(null);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onResume(Activity activity) {
        super.onResume(activity);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) {
        InterfaceC22838b interfaceC22838bM71991b = AbstractC22590a.m71991b(activity, targetAppId);
        Authorization.Request request = new Authorization.Request();
        request.callerLocalEntry = "com.alibaba.snsauth.user.tiktok.TikTokEntryActivity";
        request.scope = "user_info";
        request.state = "ww";
        mSnsAuthCallback.set(interfaceC20126a);
        if (interfaceC22838bM71991b.mo49134b(request)) {
            return;
        }
        onSnsAuthFailedCallback(new TiktokAuthErrorInfo(SnsAuthErrorInfo.Tiktok.GET_AUTH_FAILED, "Unknown Error"));
    }
}
