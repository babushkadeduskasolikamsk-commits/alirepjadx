package com.p125uc.webview.export.internal.update;

import android.content.Context;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.update.c */
/* loaded from: classes5.dex */
final class RunnableC13242c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f39438a;

    /* renamed from: b */
    final /* synthetic */ String f39439b;

    /* renamed from: c */
    final /* synthetic */ Callable f39440c;

    /* renamed from: d */
    final /* synthetic */ Map f39441d;

    /* renamed from: e */
    final /* synthetic */ Map f39442e;

    public RunnableC13242c(Context context, String str, Callable callable, Map map, Map map2) {
        this.f39438a = context;
        this.f39439b = str;
        this.f39440c = callable;
        this.f39441d = map;
        this.f39442e = map2;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        int i11 = 10;
        while (true) {
            if (!SDKFactory.m46931b() && !SDKFactory.f38986j) {
                int i12 = i11 - 1;
                if (i11 <= 0) {
                    i11 = i12;
                    break;
                }
                try {
                    Thread.sleep(200L);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                i11 = i12;
            } else {
                break;
            }
        }
        if (i11 <= 0) {
            throw new UCSetupException("Waiting timeout for UCCore initialization finish!");
        }
        try {
            C13241b.m47231b(this.f39438a, this.f39439b, this.f39440c, this.f39441d, this.f39442e);
        } catch (Throwable th2) {
            Log.m47244e("UpdateUtils", "updateUCCore failed", th2);
        }
    }
}
