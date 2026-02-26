package com.p125uc.webview.export.internal.p127uc;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.p125uc.webview.export.internal.AbstractC13114a;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.utility.C13255g;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.uc.b */
/* loaded from: classes5.dex */
public final class C13230b extends AbstractC13114a {

    /* renamed from: f */
    static Runnable f39389f = new RunnableC13231c();

    /* renamed from: g */
    private static C13255g f39390g;

    /* renamed from: com.uc.webview.export.internal.uc.b$a */
    public class a implements C13255g.a {

        /* renamed from: b */
        private Context f39392b;

        public a(Context context) {
            this.f39392b = context.getApplicationContext();
        }

        @Override // com.p125uc.webview.export.internal.utility.C13255g.a
        /* renamed from: a */
        public final void mo47160a() {
            UCMobileWebKit uCMobileWebKit;
            Log.m47241d("WebViewDetector", "onScreenOn: onScreenOn");
            C13255g unused = C13230b.f39390g;
            if (C13255g.m47297a(this.f39392b) || (uCMobileWebKit = SDKFactory.f38980d) == null) {
                return;
            }
            uCMobileWebKit.onScreenUnLock();
            SDKFactory.f38980d.onResume();
            Log.m47241d("WebViewDetector", "onScreenOn: onScreenUnLock");
        }

        @Override // com.p125uc.webview.export.internal.utility.C13255g.a
        /* renamed from: b */
        public final void mo47161b() {
            Log.m47241d("WebViewDetector", "onScreenOff: onScreenOff");
            UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
            if (uCMobileWebKit != null) {
                uCMobileWebKit.onScreenLock();
                SDKFactory.f38980d.onPause();
                Log.m47241d("WebViewDetector", "onScreenOff: onScreenLock");
            }
        }

        @Override // com.p125uc.webview.export.internal.utility.C13255g.a
        /* renamed from: c */
        public final void mo47162c() {
            Log.m47241d("WebViewDetector", "onUserPresent: onUserPresent");
            UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
            if (uCMobileWebKit != null) {
                uCMobileWebKit.onScreenUnLock();
                SDKFactory.f38980d.onResume();
                Log.m47241d("WebViewDetector", "onUserPresent: onScreenUnLock");
            }
        }
    }

    public C13230b(Context context) {
        if (SDKFactory.f38982f || f39390g != null) {
            return;
        }
        C13255g c13255g = new C13255g(context);
        f39390g = c13255g;
        c13255g.f39482b = new a(context);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        c13255g.f39481a.registerReceiver(c13255g, intentFilter);
        if (C13255g.m47298a((PowerManager) c13255g.f39481a.getSystemService("power"))) {
            C13255g.a aVar = c13255g.f39482b;
            if (aVar != null) {
                aVar.mo47160a();
                return;
            }
            return;
        }
        C13255g.a aVar2 = c13255g.f39482b;
        if (aVar2 != null) {
            aVar2.mo47161b();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m47158c() {
        AbstractC13114a.f39009d = 0;
        return 0;
    }

    @Override // com.p125uc.webview.export.internal.AbstractC13114a
    /* renamed from: a */
    public final void mo46963a(int i11, int i12) {
        UCMobileWebKit uCMobileWebKit;
        if (AbstractC13114a.f39007b == i11 && AbstractC13114a.f39008c == i12) {
            return;
        }
        if (!SDKFactory.f38982f && (uCMobileWebKit = SDKFactory.f38980d) != null) {
            uCMobileWebKit.onWindowSizeChanged();
        }
        AbstractC13114a.f39007b = i11;
        AbstractC13114a.f39008c = i12;
    }

    @Override // com.p125uc.webview.export.internal.AbstractC13114a
    /* renamed from: b */
    public final void mo46965b(IWebView iWebView) {
        AbstractC13114a.f39006a.remove(iWebView);
        if (AbstractC13114a.f39006a.isEmpty()) {
            if (IWaStat.WaStat.getPrintLogEnable()) {
                Log.m47241d("SDKWaStat", "WebViewDetector:destroy");
            }
            IWaStat.WaStat.saveData(true);
        }
    }

    @Override // com.p125uc.webview.export.internal.AbstractC13114a
    /* renamed from: a */
    public final void mo46964a(IWebView iWebView, int i11) {
        UCMobileWebKit uCMobileWebKit;
        Log.m47241d("WebViewDetector", "onWindowVisibilityChanged: " + i11);
        iWebView.notifyForegroundChanged(i11 == 0);
        if (i11 == 0) {
            if (AbstractC13114a.f39009d != 1) {
                if (!SDKFactory.f38982f && (uCMobileWebKit = SDKFactory.f38980d) != null) {
                    uCMobileWebKit.onResume();
                }
                Log.m47241d("WebViewDetector", "WebViewDetector:onResume");
                AbstractC13114a.f39009d = 1;
                return;
            }
            return;
        }
        if (AbstractC13114a.f39009d == 1) {
            AbstractC13114a.f39010e.removeCallbacks(f39389f);
            AbstractC13114a.f39010e.post(f39389f);
        }
    }
}
