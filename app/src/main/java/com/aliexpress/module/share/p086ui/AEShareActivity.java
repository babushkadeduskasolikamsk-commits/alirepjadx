package com.aliexpress.module.share.p086ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import pt.C20286c;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes4.dex */
public class AEShareActivity extends CoreActivity {

    /* renamed from: D */
    public C20286c f24864D;

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            FragmentManager fragmentManagerM9661l1 = m9661l1();
            if (fragmentManagerM9661l1 != null) {
                Fragment fragmentM9792q0 = fragmentManagerM9661l1.m9792q0("ShareFragment");
                if ((fragmentM9792q0 instanceof C20286c) && fragmentM9792q0.m9586g3() && ((C20286c) fragmentM9792q0).f59707V0) {
                    setResult(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                } else {
                    setResult(-20000);
                }
            }
            super.onBackPressed();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24864D = new C20286c();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("SHARE_INTENT", getIntent().getParcelableExtra("SHARE_INTENT"));
        this.f24864D.m9642z4(bundle2);
        this.f24864D.mo75d5(m9661l1(), "ShareFragment");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
    }
}
