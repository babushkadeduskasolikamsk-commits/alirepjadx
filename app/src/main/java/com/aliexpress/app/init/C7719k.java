package com.aliexpress.app.init;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: com.aliexpress.app.init.k */
/* loaded from: classes.dex */
public class C7719k implements Nav.InterfaceC8169f {

    /* renamed from: com.aliexpress.app.init.k$a */
    /* loaded from: classes4.dex */
    public class a implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Runnable f23793a;

        public a(Runnable runnable) {
            this.f23793a = runnable;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            this.f23793a.run();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m29171b(Intent intent) {
        try {
            String dataString = intent.getDataString();
            if (dataString != null && dataString.startsWith(WVUtils.URL_SEPARATOR)) {
                dataString = "https:" + dataString;
            }
            if (dataString != null) {
                dataString = dataString.trim();
            }
            intent.setData(Uri.parse(dataString));
            intent.putExtra("navPreMark", "fromApp");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8169f
    /* renamed from: a */
    public boolean mo29152a(Context context, final Intent intent) {
        Runnable runnable = new Runnable() { // from class: com.aliexpress.app.init.j
            @Override // java.lang.Runnable
            public final void run() {
                C7719k.m29171b(intent);
            }
        };
        try {
            String dataString = intent.getDataString();
            if (dataString == null || !dataString.contains("_login=true") || C7039f.f22165a.mo26839a() || !(context instanceof Activity)) {
                runnable.run();
            } else {
                AbstractC22815a.m72456b((Activity) context, new a(runnable));
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }
}
