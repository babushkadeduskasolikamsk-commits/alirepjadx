package com.aliexpress.service.app;

import android.app.Application;
import android.app.Dialog;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class BaseActivity extends BaseCompatActivity {

    /* renamed from: D */
    public boolean f25141D = false;

    /* renamed from: E */
    public boolean f25142E = false;

    /* renamed from: F */
    public boolean f25143F = false;

    /* renamed from: G */
    public ArrayList f25144G;

    @Override // androidx.appcompat.app.AppCompatActivity
    /* renamed from: e2 */
    public void mo1344e2(Toolbar toolbar) {
        try {
            super.mo1344e2(toolbar);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h2 */
    public final void m30684h2() {
        ArrayList arrayList = this.f25144G;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Dialog dialog = (Dialog) this.f25144G.get(i11);
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
            this.f25144G.clear();
        }
    }

    /* renamed from: i2 */
    public final BaseApplication m30685i2() {
        Application application = getApplication();
        if (application instanceof BaseApplication) {
            return (BaseApplication) application;
        }
        return null;
    }

    @Override // android.app.Activity
    public boolean isFinishing() {
        return super.isFinishing() || m30686j2();
    }

    /* renamed from: j2 */
    public final boolean m30686j2() {
        return this.f25143F;
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m30684h2();
        this.f25143F = true;
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f25141D = false;
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f25141D = true;
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f25142E = true;
    }

    @Override // com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f25141D = false;
        this.f25142E = false;
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        BaseApplication baseApplicationM30685i2 = m30685i2();
        if (baseApplicationM30685i2 != null) {
            baseApplicationM30685i2.m30697k(this);
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        BaseApplication baseApplicationM30685i2 = m30685i2();
        if (baseApplicationM30685i2 != null) {
            baseApplicationM30685i2.m30698l(this);
        }
    }
}
