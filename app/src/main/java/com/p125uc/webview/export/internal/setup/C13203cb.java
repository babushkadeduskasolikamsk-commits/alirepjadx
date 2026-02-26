package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.cyclone.UCHashMap;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.cyclone.update.UpdateService;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.update.C13241b;
import java.io.File;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.cb */
/* loaded from: classes5.dex */
final class C13203cb extends C13241b.a {

    /* renamed from: a */
    final /* synthetic */ File f39309a;

    /* renamed from: b */
    final /* synthetic */ C13191bq f39310b;

    /* renamed from: c */
    final /* synthetic */ C13199by f39311c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13203cb(C13199by c13199by, Context context, Callable callable, File file, C13191bq c13191bq) {
        super(context, callable, null);
        this.f39311c = c13199by;
        this.f39309a = file;
        this.f39310b = c13191bq;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:9:0x000f, B:14:0x0028, B:16:0x002c, B:17:0x0030), top: B:25:0x0001 }] */
    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo47087a(com.p125uc.webview.export.cyclone.update.UpdateService r5) {
        /*
            r4 = this;
            r0 = 0
            com.uc.webview.export.internal.setup.UCMRunningInfo r1 = com.p125uc.webview.export.internal.setup.UCSetupTask.getTotalLoadedUCM()     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L24
            com.uc.webview.export.internal.setup.bt r1 = r1.ucmPackageInfo     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L24
            java.lang.String r1 = r1.dataDir     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L24
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L26
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L26
            java.lang.String r1 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L26
            java.io.File r3 = r4.f39309a     // Catch: java.lang.Throwable -> L26
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Throwable -> L26
            boolean r1 = r1.startsWith(r3)     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L28
        L24:
            r2 = r0
            goto L28
        L26:
            r1 = move-exception
            goto L35
        L28:
            java.io.File r1 = r4.f39309a     // Catch: java.lang.Throwable -> L26
            if (r2 != 0) goto L30
            java.io.File r2 = r5.getExtractDir()     // Catch: java.lang.Throwable -> L26
        L30:
            r3 = 1
            com.p125uc.webview.export.cyclone.UCCyclone.recursiveDelete(r1, r3, r2)     // Catch: java.lang.Throwable -> L26
            goto L38
        L35:
            r1.printStackTrace()
        L38:
            super.mo47087a(r5)     // Catch: java.lang.Throwable -> L48
            com.uc.webview.export.internal.setup.by r5 = r4.f39311c     // Catch: java.lang.Throwable -> L48
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "sdk_ucm_wifi"
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L48
            r5.callbackStat(r1)     // Catch: java.lang.Throwable -> L48
            return
        L48:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r5 = r5.getMessage()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13203cb.mo47087a(com.uc.webview.export.cyclone.update.UpdateService):void");
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: b */
    public final void mo47088b(UpdateService updateService) {
        synchronized (this.f39311c) {
            C13199by.m47083a(this.f39311c);
        }
        super.mo47088b(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: c */
    public final void mo47089c(UpdateService updateService) {
        synchronized (this.f39311c) {
            C13199by.m47083a(this.f39311c);
        }
        try {
            if (this.f39311c.getExtraException() == null) {
                Throwable exception = updateService.getException();
                String simpleName = "";
                String message = "";
                String strValueOf = "";
                UCKnownException uCKnownException = exception instanceof UCKnownException ? (UCKnownException) exception : new UCKnownException(exception);
                String str = "" + uCKnownException.errCode();
                try {
                    message = uCKnownException.getRootCause().getMessage();
                } catch (Throwable unused) {
                }
                try {
                    strValueOf = String.valueOf(Integer.parseInt(message.substring(message.indexOf("httpcode:") + 9)));
                } catch (Throwable unused2) {
                }
                try {
                    simpleName = uCKnownException.getRootCause().getClass().getSimpleName();
                } catch (Throwable unused3) {
                }
                this.f39311c.callbackStat(new Pair<>(IWaStat.SETUP_TASK_UPDATE, new UCHashMap().set("cnt", "1").set("code", strValueOf).set("err", str).set("cls", simpleName).set("msg", message)));
            }
            if (updateService.getException() != null) {
                this.f39311c.setExtraException(new UCSetupException(updateService.getException()));
            }
            ValueCallback<CALLBACK_TYPE> callback = this.f39311c.getCallback(UCCore.EVENT_DOWNLOAD_EXCEPTION);
            if (callback != 0) {
                callback.onReceiveValue(this.f39311c);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.mo47089c(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: d */
    public final void mo47090d(UpdateService updateService) {
        super.mo47090d(updateService);
        this.f39310b.m47074a(0, null);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: e */
    public final void mo47091e(UpdateService updateService) {
        synchronized (this.f39311c) {
            C13199by.m47085b(this.f39311c);
        }
        Throwable exception = updateService.getException();
        super.mo47091e(updateService);
        this.f39310b.m47074a(3, exception);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: f */
    public final void mo47092f(UpdateService updateService) {
        super.mo47092f(updateService);
        this.f39310b.m47074a(4, null);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: g */
    public final void mo47093g(UpdateService updateService) {
        super.mo47093g(updateService);
        File downloadFile = updateService.getDownloadFile();
        if (downloadFile != null) {
            this.f39311c.f39299a = downloadFile.getAbsolutePath();
        }
        ValueCallback<CALLBACK_TYPE> callback = this.f39311c.getCallback(UCCore.EVENT_DOWNLOAD_FILE_DELETE);
        if (callback != 0) {
            callback.onReceiveValue(this.f39311c);
        }
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: h */
    public final void mo47094h(UpdateService updateService) {
        super.mo47094h(updateService);
        this.f39311c.mPercent = updateService.getPercent();
        ValueCallback<CALLBACK_TYPE> callback = this.f39311c.getCallback(UCCore.EVENT_UPDATE_PROGRESS);
        if (callback != 0) {
            callback.onReceiveValue(this.f39311c);
        }
    }
}
