package com.p125uc.webview.export.internal.update;

import android.content.Context;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.update.d */
/* loaded from: classes5.dex */
final class RunnableC13243d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f39443a;

    /* renamed from: b */
    final /* synthetic */ String f39444b;

    /* renamed from: c */
    final /* synthetic */ Callable f39445c;

    /* renamed from: d */
    final /* synthetic */ Map f39446d;

    public RunnableC13243d(Context context, String str, Callable callable, Map map) {
        this.f39443a = context;
        this.f39444b = str;
        this.f39445c = callable;
        this.f39446d = map;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        while (!SDKFactory.m46931b()) {
            try {
                Thread.sleep(200L);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (SDKFactory.m46933c((Long) 1L).booleanValue()) {
            Log.m47245i("UpdateUtils", "force system webview, don't download uc player");
            return;
        }
        if (SDKFactory.m46933c((Long) 524288L).booleanValue()) {
            Log.m47245i("UpdateUtils", "use ucmobile apollo, don't download uc player");
            return;
        }
        if (!C13257i.m47307a().m47310b(UCCore.OPTION_USE_UC_PLAYER)) {
            Log.m47245i("UpdateUtils", "sUseUCPlayer is false, don't download uc player");
            return;
        }
        try {
            C13241b.m47230b(this.f39443a, this.f39444b, this.f39445c, this.f39446d);
        } catch (Throwable th2) {
            Log.m47246i("UpdateUtils", "updateUCPlayer failed", th2);
        }
    }
}
