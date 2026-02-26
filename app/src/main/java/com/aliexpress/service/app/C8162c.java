package com.aliexpress.service.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* renamed from: com.aliexpress.service.app.c */
/* loaded from: classes4.dex */
public class C8162c extends C8161b {

    /* renamed from: t0 */
    public BaseApplication f25156t0;

    /* renamed from: u0 */
    public Handler f25157u0 = new Handler(Looper.getMainLooper());

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30705s(this);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30706t(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30707u(this, bundle);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30708v(this);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30709w(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        super.mo9538M3(view, bundle);
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30710x(this, view, bundle);
        }
    }

    /* renamed from: M4 */
    public final void m30722M4(Runnable runnable) {
        this.f25157u0.post(runnable);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: k3 */
    public void mo9598k3(Activity activity) {
        super.mo9598k3(activity);
        Application application = activity.getApplication();
        if (application instanceof BaseApplication) {
            this.f25156t0 = (BaseApplication) application;
        }
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30701o(this, activity);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30702p(this, bundle);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() throws Exception {
        super.mo9624t3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30703q(this);
        }
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: w3 */
    public void mo9632w3() {
        super.mo9632w3();
        BaseApplication baseApplication = this.f25156t0;
        if (baseApplication != null) {
            baseApplication.m30704r(this);
        }
    }
}
