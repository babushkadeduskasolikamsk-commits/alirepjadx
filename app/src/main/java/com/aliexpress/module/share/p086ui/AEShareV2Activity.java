package com.aliexpress.module.share.p086ui;

import android.os.Bundle;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.share.service.FinishListener;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.List;
import java.util.UUID;
import mt.C19208b;
import mt.C19209c;
import nr.C19505a;
import nr.InterfaceC19507c;
import p140ct.C13837d;
import p342jt.C17539c;
import pt.C20284a;
import pt.C20285b;

/* loaded from: classes4.dex */
public class AEShareV2Activity extends AEBasicActivity {

    /* renamed from: p0 */
    public IShareCallback f24865p0;

    /* renamed from: q0 */
    public ShareContext f24866q0;

    /* renamed from: r0 */
    public IShareCallback f24867r0 = new C8084d();

    /* renamed from: com.aliexpress.module.share.ui.AEShareV2Activity$a */
    public class C8081a implements FinishListener {
        public C8081a() {
        }

        @Override // com.aliexpress.module.share.service.FinishListener
        public void onFinishDialog() {
            AEShareV2Activity.this.finish();
        }
    }

    /* renamed from: com.aliexpress.module.share.ui.AEShareV2Activity$b */
    public class C8082b implements FinishListener {
        public C8082b() {
        }

        @Override // com.aliexpress.module.share.service.FinishListener
        public void onFinishDialog() {
            AEShareV2Activity.this.finish();
        }
    }

    /* renamed from: com.aliexpress.module.share.ui.AEShareV2Activity$c */
    public class C8083c implements InterfaceC19507c {
        public C8083c() {
        }

        @Override // nr.InterfaceC19507c
        public void onConfigUpdate(String str) {
            C17539c.m57284b().m57285a(str);
        }
    }

    /* renamed from: com.aliexpress.module.share.ui.AEShareV2Activity$d */
    public class C8084d implements IShareCallback {
        public C8084d() {
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return AEShareV2Activity.this.f24865p0.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return AEShareV2Activity.this.f24865p0.getShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
            if (AEShareV2Activity.this.f24866q0 != null && AEShareV2Activity.this.f24866q0.requestCode > 0) {
                AEShareV2Activity.this.setResult(-20000);
            }
            if (AEShareV2Activity.this.f24865p0 != null) {
                AEShareV2Activity.this.f24865p0.onShareFailed(iShareUnit, shareMessage, str, str2);
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
            if (AEShareV2Activity.this.f24866q0 != null && AEShareV2Activity.this.f24866q0.requestCode > 0) {
                AEShareV2Activity.this.setResult(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
            }
            if (AEShareV2Activity.this.f24865p0 != null) {
                AEShareV2Activity.this.f24865p0.onShareSucceed(iShareUnit, shareMessage);
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
            if (AEShareV2Activity.this.f24865p0 != null) {
                AEShareV2Activity.this.f24865p0.onStartShare(iShareUnit, shareMessage);
            }
        }
    }

    /* renamed from: L2 */
    public final boolean m30336L2(C19208b c19208b) {
        List list;
        ShareMessage shareMessage;
        return c19208b == null || (list = c19208b.f56029a) == null || list.isEmpty() || (shareMessage = c19208b.f56030b) == null || !shareMessage.isParamsValid();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19208b c19208bM61538a = C19209c.m61537b().m61538a(getIntent().getStringExtra("ae.share.params"));
        if (m30336L2(c19208bM61538a) || bundle != null) {
            finish();
        } else {
            IShareCallback iShareCallback = c19208bM61538a.f56032d;
            this.f24865p0 = iShareCallback;
            this.f24866q0 = c19208bM61538a.f56031c;
            if ((iShareCallback instanceof C13837d.a) || !c19208bM61538a.f56030b.isUseNewStrategy()) {
                AbstractC8190i.m30863a(ShareLog.TAG, "build v2 Fragment", new Object[0]);
                C20284a c20284a = new C20284a();
                c20284a.m64912v5(c19208bM61538a.f56029a);
                c20284a.m64911u5(c19208bM61538a.f56030b);
                c20284a.m64910t5(c19208bM61538a.f56031c);
                c20284a.m64909s5(this.f24867r0);
                c20284a.m64908r5(new C8081a());
                c20284a.mo75d5(m9661l1(), "share.service." + UUID.randomUUID().toString());
            } else {
                AbstractC8190i.m30863a(ShareLog.TAG, "build v3 Fragment", new Object[0]);
                C20285b c20285b = new C20285b();
                c20285b.m64929w5(c19208bM61538a.f56029a);
                c20285b.m64928v5(c19208bM61538a.f56030b);
                c20285b.m64927u5(c19208bM61538a.f56031c);
                c20285b.m64926t5(this.f24867r0);
                c20285b.m64925s5(new C8082b());
                c20285b.mo75d5(m9661l1(), "share.service." + UUID.randomUUID().toString());
            }
        }
        C17539c.m57284b().m57285a(C19505a.m62525c("sns_share_template_grayscale", new C8083c()));
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C19505a.m62526d().m62527e(new String[]{"sns_share_template_grayscale"});
    }
}
