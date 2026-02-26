package com.alibaba.snsauth.user.p063ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import cc.AbstractC3653f;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.exception.UnsupportedUserPluginException;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import p414mb.AbstractC19081a;
import p414mb.AbstractC19083c;
import p414mb.C19085e;
import p490pb.InterfaceC20126a;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes4.dex */
public class SnsAuthActivity extends CoreActivity {

    /* renamed from: D */
    public ISnsUserPlugin f16290D;

    /* renamed from: E */
    public long f16291E;

    /* renamed from: F */
    public String f16292F;

    /* renamed from: G */
    public String f16293G = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;

    /* renamed from: H */
    public ProgressDialog f16294H;

    /* renamed from: I */
    public Handler f16295I;

    /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$a */
    public class RunnableC4504a implements Runnable {
        public RunnableC4504a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsAuthActivity.this.m18906o2();
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$b */
    public class C4505b implements InterfaceC20126a {

        /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ BaseSnsUserInfo f16298a;

            public a(BaseSnsUserInfo baseSnsUserInfo) {
                this.f16298a = baseSnsUserInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsAuthActivity.this.m18902s2(this.f16298a);
            }
        }

        /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$b$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ SnsAuthErrorInfo f16300a;

            public b(SnsAuthErrorInfo snsAuthErrorInfo) {
                this.f16300a = snsAuthErrorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsAuthActivity.this.m18909r2(this.f16300a);
            }
        }

        /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$b$c */
        public class c implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f16302a;

            public c(String str) {
                this.f16302a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsAuthActivity.this.m18908q2(this.f16302a);
            }
        }

        public C4505b() {
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: a */
        public void mo18911a(SnsAuthErrorInfo snsAuthErrorInfo) {
            SnsAuthActivity.this.runOnUiThread(new b(snsAuthErrorInfo));
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: b */
        public void mo18912b(BaseSnsUserInfo baseSnsUserInfo) {
            SnsAuthActivity.this.runOnUiThread(new a(baseSnsUserInfo));
        }

        @Override // p490pb.InterfaceC20126a
        /* renamed from: c */
        public void mo18913c(String str) {
            SnsAuthActivity.this.runOnUiThread(new c(str));
        }
    }

    /* renamed from: com.alibaba.snsauth.user.ui.SnsAuthActivity$c */
    public class ProgressDialogC4506c extends ProgressDialog {
        public ProgressDialogC4506c(Context context) {
            super(context);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s2 */
    public void m18902s2(BaseSnsUserInfo baseSnsUserInfo) {
        AbstractC3653f.m15846b("SnsAuthActivity", "onGetSnsAuthInfoSuccess snsUserInfo: " + baseSnsUserInfo);
        SnsAuthInfo snsAuthInfo = new SnsAuthInfo();
        snsAuthInfo.from = baseSnsUserInfo.from;
        snsAuthInfo.accessToken = baseSnsUserInfo.accessToken;
        snsAuthInfo.email = baseSnsUserInfo.email;
        snsAuthInfo.userId = baseSnsUserInfo.userId;
        snsAuthInfo.firstName = baseSnsUserInfo.firstName;
        snsAuthInfo.lastName = baseSnsUserInfo.lastName;
        snsAuthInfo.gender = baseSnsUserInfo.gender;
        snsAuthInfo.snsTokenSecret = baseSnsUserInfo.snsTokenSecret;
        if (baseSnsUserInfo instanceof InstagramUserInfo) {
            HashMap map = new HashMap();
            snsAuthInfo.extra = map;
            map.put("facebookId", ((InstagramUserInfo) baseSnsUserInfo).f16258id);
        }
        AbstractC19081a.m61180a(this.f16291E);
        AbstractC19081a.m61181b(this.f16291E);
        m18907p2();
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC3653f.m15846b("SnsAuthActivity", this + " finish");
        super.finish();
    }

    /* renamed from: l2 */
    public final boolean m18903l2() {
        return m18905n2() && m18904m2();
    }

    /* renamed from: m2 */
    public final boolean m18904m2() {
        return C19085e.m61184c().m61185a(this.f16292F);
    }

    /* renamed from: n2 */
    public final boolean m18905n2() {
        return this.f16291E != -1;
    }

    /* renamed from: o2 */
    public final void m18906o2() {
        this.f16290D.snsAuthLogin(this, new C4505b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onActivityResult requestCode: " + i11 + " resultCode: " + i12 + " data: " + intent);
        ISnsUserPlugin iSnsUserPlugin = this.f16290D;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            super.onBackPressed();
        } catch (Exception e11) {
            AbstractC3653f.m15845a("SnsAuthActivity", e11);
        }
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onBackPressed");
        long j11 = this.f16291E;
        AbstractC19081a.m61180a(j11);
        m18907p2();
        AbstractC19081a.m61181b(j11);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onCreate savedInstanceState: " + bundle);
        setContentView(AbstractC19083c.f55562a);
        Intent intent = getIntent();
        this.f16291E = intent.getLongExtra("TransactionId", -1L);
        this.f16292F = intent.getStringExtra("SnsAuthType");
        if (intent.hasExtra("forceShowEnglish")) {
            this.f16293G = intent.getStringExtra("forceShowEnglish");
        }
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onCreate mTransactionId: " + this.f16291E);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onCreate mSnsAuthType: " + this.f16292F);
        this.f16295I = new Handler();
        if (m18903l2()) {
            m18910t2();
            ISnsUserPlugin iSnsUserPluginM61186b = C19085e.m61184c().m61186b(this.f16292F);
            this.f16290D = iSnsUserPluginM61186b;
            if (iSnsUserPluginM61186b == null) {
                throw new UnsupportedUserPluginException("Sns user plugin does not include in project, please check project dependencies");
            }
            if (this.f16292F.equals("instagram")) {
                this.f16290D.initialize(getApplicationContext(), this.f16293G);
            } else {
                this.f16290D.initialize(getApplicationContext());
            }
            this.f16295I.postDelayed(new RunnableC4504a(), 300L);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onDestroy");
        m18907p2();
        ISnsUserPlugin iSnsUserPlugin = this.f16290D;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onDestroy(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 25 || i11 == 24) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 == 25 || i11 == 24) {
            return true;
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onNewIntent intent: " + intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onPause");
        ISnsUserPlugin iSnsUserPlugin = this.f16290D;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onPause(this);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onRestart");
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onResume");
        ISnsUserPlugin iSnsUserPlugin = this.f16290D;
        if (iSnsUserPlugin != null) {
            iSnsUserPlugin.onResume(this);
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onSaveInstanceState outState: " + bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onStart");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onStop");
    }

    /* renamed from: p2 */
    public void m18907p2() {
        try {
            ProgressDialog progressDialog = this.f16294H;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.f16294H = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q2 */
    public final void m18908q2(String str) {
        AbstractC19081a.m61180a(this.f16291E);
        AbstractC19081a.m61181b(this.f16291E);
        m18907p2();
        finish();
    }

    /* renamed from: r2 */
    public final void m18909r2(SnsAuthErrorInfo snsAuthErrorInfo) {
        AbstractC19081a.m61180a(this.f16291E);
        AuthErrorInfo authErrorInfo = new AuthErrorInfo();
        authErrorInfo.err_code = snsAuthErrorInfo.err_code;
        authErrorInfo.err_msg = snsAuthErrorInfo.err_msg;
        authErrorInfo.from = snsAuthErrorInfo.from;
        AbstractC19081a.m61181b(this.f16291E);
        m18907p2();
        finish();
    }

    /* renamed from: t2 */
    public void m18910t2() {
        if (this.f16294H == null) {
            ProgressDialogC4506c progressDialogC4506c = new ProgressDialogC4506c(this);
            this.f16294H = progressDialogC4506c;
            progressDialogC4506c.setCancelable(false);
            this.f16294H.requestWindowFeature(1);
            this.f16294H.setMessage("Loading");
        }
        try {
            this.f16294H.show();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onRestoreInstanceState savedInstanceState: " + bundle + " persistentState: " + persistableBundle);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        AbstractC3653f.m15846b("SnsAuthActivity", this + " onSaveInstanceState outState: " + bundle + " outPersistentState: " + persistableBundle);
    }
}
