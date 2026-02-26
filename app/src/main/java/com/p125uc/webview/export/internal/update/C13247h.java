package com.p125uc.webview.export.internal.update;

import android.content.Context;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.update.UpdateService;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.update.C13241b;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.update.h */
/* loaded from: classes5.dex */
final class C13247h extends C13241b.a {

    /* renamed from: a */
    final /* synthetic */ File f39449a;

    /* renamed from: b */
    final /* synthetic */ ValueCallback f39450b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13247h(Context context, Callable callable, Map map, File file, ValueCallback valueCallback) {
        super(context, callable, map);
        this.f39449a = file;
        this.f39450b = valueCallback;
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: a */
    public final void mo47235a(UpdateService updateService, Throwable th2) {
        SDKFactory.m46924a((Long) 1024L);
        if (th2 != null) {
            SDKFactory.f38992p.put(IWaStat.VIDEO_ERROR_CODE_UPDATE_CHECK_REQUEST, Integer.valueOf(th2.getClass().getName().hashCode()));
        } else {
            SDKFactory.m46924a((Long) 2048L);
        }
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: b */
    public final void mo47088b(UpdateService updateService) {
        Throwable exception = updateService.getException();
        if (exception != null) {
            SDKFactory.f38992p.put(IWaStat.VIDEO_ERROR_CODE_DOWNLOAD, Integer.valueOf(exception.getClass().getName().hashCode()));
        }
        super.mo47088b(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: d */
    public final void mo47090d(UpdateService updateService) throws IOException {
        C13241b.a.m47233a(IWaStat.VIDEO_DOWNLOAD_SUCCESS, (String) null);
        C13240a.m47218a(this.f39433d);
        super.mo47090d(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: f */
    public final void mo47092f(UpdateService updateService) throws InterruptedException {
        super.mo47092f(updateService);
        try {
            Thread.sleep(10000L);
            File extractDir = updateService.getExtractDir();
            if (C13240a.m47221a(extractDir)) {
                UCCyclone.recursiveDelete(this.f39449a, true, extractDir);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: i */
    public final void mo47237i(UpdateService updateService) {
        C13241b.a.m47233a(IWaStat.VIDEO_DOWNLOAD, (String) null);
        SDKFactory.m46924a((Long) 32768L);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: j */
    public final void mo47238j(UpdateService updateService) {
        SDKFactory.m46924a((Long) 65536L);
        super.mo47238j(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: k */
    public final void mo47239k(UpdateService updateService) {
        SDKFactory.m46924a((Long) 4096L);
        super.mo47239k(updateService);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: l */
    public final void mo47240l(UpdateService updateService) {
        C13241b.a.m47233a(IWaStat.VIDEO_UNZIP, (String) null);
        SDKFactory.m46924a((Long) 8192L);
        try {
            super.mo47240l(updateService);
            C13241b.a.m47233a(IWaStat.VIDEO_UNZIP_SUCCESS, (String) null);
        } catch (Throwable th2) {
            SDKFactory.f38992p.put(IWaStat.VIDEO_ERROR_CODE_UNZIP, Integer.valueOf(th2.getClass().getName().hashCode()));
            throw th2;
        }
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: a */
    public final void mo47234a() {
        SDKFactory.m46924a((Long) 16384L);
    }

    @Override // com.p125uc.webview.export.internal.update.C13241b.a
    /* renamed from: b */
    public final ValueCallback<Object[]> mo47236b() {
        return this.f39450b;
    }
}
