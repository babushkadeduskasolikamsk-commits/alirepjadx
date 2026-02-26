package com.alibaba.snsauth.user.tiktok;

import ac.C0174b;
import ac.C0175c;
import ac.InterfaceC0173a;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ProgressBar;
import cc.AbstractC3652e;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.tiktok.TiktokUserPlugin;
import com.alibaba.snsauth.user.tiktok.pojo.AccessTokenInfo;
import com.alibaba.snsauth.user.tiktok.pojo.AccessTokenInfoResponse;
import com.alibaba.snsauth.user.tiktok.pojo.TiktokAuthErrorInfo;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.common.model.BaseReq;
import com.bytedance.sdk.open.aweme.common.model.BaseResp;
import java.io.IOException;
import okhttp3.InterfaceC19693e;
import p038bc.AbstractC3346b;
import p429nb.InterfaceC19415a;
import p513qb.InterfaceC20440b;
import p687vv.AbstractC22590a;
import p722wv.InterfaceC22837a;
import p722wv.InterfaceC22838b;
import p793yu.AbstractC23261a;
import p793yu.AbstractC23262b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes4.dex */
public class TikTokEntryActivity extends CoreActivity implements InterfaceC22837a {

    /* renamed from: D */
    public InterfaceC22838b f16282D;

    /* renamed from: E */
    public ProgressBar f16283E;

    /* renamed from: com.alibaba.snsauth.user.tiktok.TikTokEntryActivity$a */
    public class C4499a implements InterfaceC19415a {
        public C4499a() {
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: a */
        public void mo15110a(InterfaceC19693e interfaceC19693e, IOException iOException) {
            TiktokAuthErrorInfo tiktokAuthErrorInfo = new TiktokAuthErrorInfo(SnsAuthErrorInfo.Tiktok.GET_AUTH_FAILED, "Unknown Connection Error");
            if (iOException != null) {
                tiktokAuthErrorInfo.err_msg = iOException.getMessage();
            }
            AbstractC3652e.m15843d(new C0174b(), tiktokAuthErrorInfo);
            TikTokEntryActivity.this.finish();
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo15111b(InterfaceC19693e interfaceC19693e, AccessTokenInfoResponse accessTokenInfoResponse) {
            AccessTokenInfo accessTokenInfo;
            if (accessTokenInfoResponse == null || (accessTokenInfo = accessTokenInfoResponse.data) == null) {
                AbstractC3652e.m15843d(new C0174b(), new TiktokAuthErrorInfo(SnsAuthErrorInfo.Tiktok.GET_TOKEN_FAILED, "Invalid UserDataResponse"));
            } else {
                ((BaseSnsUserInfo) accessTokenInfo).accessToken = accessTokenInfo.accessToken;
                accessTokenInfo.from = "tiktok";
                accessTokenInfo.userId = accessTokenInfo.openid;
                AbstractC3652e.m15843d(new InterfaceC20440b() { // from class: ac.e
                    @Override // p513qb.InterfaceC20440b
                    /* renamed from: a */
                    public final void mo596a(Object obj) {
                        TiktokUserPlugin.onSnsAccessTokenGot((AccessTokenInfo) obj);
                    }
                }, accessTokenInfo);
            }
            TikTokEntryActivity.this.finish();
        }
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: Q0 */
    public void mo18884Q0(BaseReq baseReq) {
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: T */
    public void mo18885T(BaseResp baseResp) {
        if (baseResp == null || baseResp.getType() != 2) {
            AbstractC3652e.m15843d(new C0174b(), new TiktokAuthErrorInfo(SnsAuthErrorInfo.Tiktok.GET_TOKEN_FAILED, "Bad Response Type: " + baseResp));
            finish();
            return;
        }
        Authorization.Response response = (Authorization.Response) baseResp;
        if (baseResp.isSuccess()) {
            AbstractC3652e.m15843d(new InterfaceC20440b() { // from class: ac.d
                @Override // p513qb.InterfaceC20440b
                /* renamed from: a */
                public final void mo596a(Object obj) {
                    this.f447a.m18887i2((Authorization.Response) obj);
                }
            }, response);
            return;
        }
        String str = baseResp.errorMsg;
        if (str != null) {
            Log.e("TikTokEntryActivity", str);
        } else {
            Log.e("TikTokEntryActivity", "Unknown Error");
        }
        int i11 = baseResp.errorCode;
        if (i11 == -2) {
            new TiktokAuthErrorInfo(i11, baseResp.errorMsg);
            AbstractC3652e.m15844e(new C0175c());
        }
        AbstractC3652e.m15843d(new C0174b(), new TiktokAuthErrorInfo(baseResp.errorCode, baseResp.errorMsg));
        finish();
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: a0 */
    public void mo18886a0(Intent intent) {
        AbstractC3652e.m15843d(new C0174b(), new TiktokAuthErrorInfo(SnsAuthErrorInfo.Tiktok.GET_TOKEN_FAILED, "Error Intent"));
        finish();
    }

    /* renamed from: i2 */
    public final void m18887i2(Authorization.Response response) {
        AbstractC3346b.m15109a(response.authCode, InterfaceC0173a.f445a, InterfaceC0173a.f446b, "authorization_code", new C4499a());
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isFinishing()) {
            return;
        }
        AbstractC3652e.m15844e(new C0175c());
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC23262b.f69271a);
        InterfaceC22838b interfaceC22838bM71990a = AbstractC22590a.m71990a(this);
        this.f16282D = interfaceC22838bM71990a;
        interfaceC22838bM71990a.mo49133a(getIntent(), this);
        ProgressBar progressBar = (ProgressBar) findViewById(AbstractC23261a.f69270a);
        this.f16283E = progressBar;
        progressBar.setVisibility(0);
    }
}
