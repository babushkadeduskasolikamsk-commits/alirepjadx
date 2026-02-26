package com.p125uc.webview.export.internal.update;

import android.content.Context;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.cyclone.update.UpdateService;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.setup.C13199by;
import com.p125uc.webview.export.internal.setup.UCAsyncTask;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13260l;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.uc.webview.export.internal.update.b */
/* loaded from: classes5.dex */
public final class C13241b {

    /* renamed from: a */
    private static AtomicBoolean f39431a = new AtomicBoolean(false);

    /* renamed from: b */
    private static volatile Method f39432b = null;

    /* renamed from: com.uc.webview.export.internal.update.b$a */
    public static class a implements UpdateService.EventCallback {

        /* renamed from: d */
        protected final Context f39433d;

        /* renamed from: e */
        protected final Callable<Boolean> f39434e;

        /* renamed from: f */
        protected final Map<String, ValueCallback> f39435f;

        /* renamed from: g */
        protected volatile boolean f39436g = false;

        /* renamed from: h */
        protected volatile int f39437h = 3;

        public a(Context context, Callable<Boolean> callable, Map<String, ValueCallback> map) {
            this.f39433d = context;
            this.f39434e = callable;
            this.f39435f = map;
        }

        /* renamed from: a */
        public void mo47234a() {
        }

        /* renamed from: b */
        public ValueCallback<Object[]> mo47236b() {
            return null;
        }

        /* renamed from: c */
        public void mo47089c(UpdateService updateService) {
            Log.m47246i("UpdateUtils", "onDownloadException url:" + updateService.getUrl(), updateService.getException());
            mo47091e(updateService);
        }

        /* renamed from: d */
        public void mo47090d(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onSuccess url:" + updateService.getUrl());
            m47232a("success");
        }

        /* renamed from: e */
        public void mo47091e(UpdateService updateService) {
            Log.m47246i("UpdateUtils", "onFailed url:" + updateService.getUrl(), updateService.getException());
            updateService.stopWith(new RunnableC13248i(this, updateService));
        }

        /* renamed from: f */
        public void mo47092f(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onFileExists url:" + updateService.getUrl());
        }

        /* renamed from: g */
        public void mo47093g(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onDeleteDownloadFile url:" + updateService.getUrl());
        }

        /* renamed from: h */
        public void mo47094h(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onProgressChanged url:" + updateService.getUrl() + ", percent:" + updateService.getPercent());
        }

        /* renamed from: i */
        public void mo47237i(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onDownloadBegin url:" + updateService.getUrl());
        }

        /* renamed from: j */
        public void mo47238j(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onDownloadSuccess url:" + updateService.getUrl());
            this.f39436g = updateService.getUrl().toLowerCase().endsWith(".7z");
            mo47239k(updateService);
            mo47240l(updateService);
        }

        /* renamed from: k */
        public void mo47239k(UpdateService updateService) {
            if (this.f39436g) {
                return;
            }
            File downloadFile = updateService.getDownloadFile();
            if (downloadFile != null) {
                String absolutePath = downloadFile.getAbsolutePath();
                Context context = this.f39433d;
                if (C13260l.m47332a(absolutePath, context, context, mo47236b(), null)) {
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder("doVerify failed, url:");
            sb2.append(updateService.getUrl());
            sb2.append(", file:");
            sb2.append(downloadFile);
            Log.m47245i("UpdateUtils", sb2.toString() != null ? downloadFile.getAbsolutePath() : "null");
            m47233a(IWaStat.UCM_FAILED_VERIFY, (String) null);
            throw new RuntimeException("Donwload file verify failed");
        }

        /* renamed from: l */
        public void mo47240l(UpdateService updateService) throws UCKnownException {
            File extractDir = updateService.getExtractDir();
            if (extractDir == null) {
                throw new RuntimeException("Extract dir is null");
            }
            UCCyclone.expectCreateDirFile(extractDir);
            UCCyclone.decompressIfNeeded(this.f39433d, this.f39436g, updateService.getUrl(), updateService.getDownloadTotalSize(), updateService.getDownloadLastModified(), updateService.getDownloadFile(), extractDir, (FilenameFilter) null, false, UCCyclone.DecFileOrign.Update);
            StringBuilder sb2 = new StringBuilder();
            UCCyclone.listAllFiles(sb2, extractDir);
            Log.m47245i("UpdateUtils", "doExtract finished extractDir:" + extractDir.getAbsolutePath() + sb2.toString());
        }

        @Override // com.uc.webview.export.cyclone.update.UpdateService.EventCallback
        public Object onCalled(int i11, UpdateService updateService, Object[] objArr) {
            switch (i11) {
                case 1:
                    Log.m47246i((String) objArr[0], (String) objArr[1], objArr.length >= 3 ? (Throwable) objArr[2] : null);
                    return null;
                case 2:
                    m47233a((String) objArr[0], objArr.length >= 2 ? (String) objArr[1] : null);
                    return null;
                case 3:
                    mo47090d(updateService);
                    return null;
                case 4:
                    mo47091e(updateService);
                    return null;
                case 5:
                    mo47088b(updateService);
                    return null;
                case 6:
                    Log.m47245i("UpdateUtils", "onRecovered url:" + updateService.getUrl());
                    return null;
                case 7:
                    mo47094h(updateService);
                    return null;
                case 8:
                    mo47087a(updateService);
                    return null;
                case 9:
                    mo47092f(updateService);
                    return null;
                case 10:
                    mo47237i(updateService);
                    return null;
                case 11:
                    mo47238j(updateService);
                    return null;
                case 12:
                    mo47089c(updateService);
                    return null;
                case 13:
                    mo47093g(updateService);
                    return null;
                case 14:
                    mo47235a(updateService, objArr != null ? (Throwable) objArr[0] : null);
                    return null;
                case 15:
                    mo47234a();
                    return null;
                default:
                    Log.m47243e("UpdateUtils", "onCalled invalid eventId:" + i11);
                    return null;
            }
        }

        /* renamed from: a */
        public static void m47233a(String str, String str2) {
            if (C13264p.m47395a(str2)) {
                IWaStat.WaStat.stat(str);
            } else {
                IWaStat.WaStat.stat(str, str2);
            }
        }

        /* renamed from: b */
        public void mo47088b(UpdateService updateService) {
            Log.m47246i("UpdateUtils", "onException url:" + updateService.getUrl(), updateService.getException());
            m47232a(UCCore.EVENT_EXCEPTION);
            int i11 = this.f39437h;
            this.f39437h = i11 - 1;
            if (i11 > 0) {
                updateService.setup(UpdateService.OPTION_DELAY_START_MILLIS, 60000L).start();
            }
        }

        /* renamed from: a */
        public void mo47087a(UpdateService updateService) {
            Log.m47245i("UpdateUtils", "onCheck url:" + updateService.getUrl());
            try {
                Callable<Boolean> callable = this.f39434e;
                if (callable != null && !callable.call().booleanValue()) {
                    throw new RuntimeException("Update should be in wifi network.");
                }
            } catch (Throwable th2) {
                throw new RuntimeException(th2);
            }
        }

        /* renamed from: a */
        public void mo47235a(UpdateService updateService, Throwable th2) {
            Log.m47245i("UpdateUtils", "onDownloadInfoChecked url:" + updateService.getUrl());
        }

        /* renamed from: a */
        private void m47232a(String str) {
            C13241b.m47227a(this.f39435f, str, null);
        }
    }

    /* renamed from: a */
    public static final File m47224a(Context context) throws UCSetupException {
        String str = (String) C13257i.m47307a().m47308a(UCCore.OPTION_UC_PLAYER_ROOT);
        return !C13264p.m47395a(str) ? new File(str) : C13264p.m47376a(context, "ucplayer");
    }

    /* renamed from: b */
    public static final File m47228b(Context context) throws UCSetupException {
        return C13264p.m47376a(context, "updates");
    }

    /* renamed from: b */
    private static Method m47229b() {
        if (f39432b == null) {
            try {
                Class<?> cls = Class.forName("com.uc.webview.export.cyclone.update.UpdateServiceImpl");
                try {
                    f39432b = cls.getMethod("create", null);
                } catch (Throwable unused) {
                    f39432b = cls.getDeclaredMethod("create", null);
                }
                f39432b.setAccessible(true);
            } catch (Throwable unused2) {
                Log.m47243e("UpdateUtils", "UpdateService disabled");
            }
        }
        return f39432b;
    }

    /* renamed from: a */
    public static void m47226a(Context context, String str, Callable<Boolean> callable, Map<String, ValueCallback> map, Map<String, Object> map2) throws UCSetupException {
        C13262n.m47370b(new RunnableC13242c(context, str, callable, map, map2));
    }

    /* renamed from: a */
    public static void m47225a(Context context, String str, Callable<Boolean> callable, Map<String, ValueCallback> map) throws UCSetupException {
        if (!C13264p.m47416d(context)) {
            Log.m47243e("UpdateUtils", "ignore updateUCPlayer in process " + C13264p.m47411c(context));
        } else {
            if (f39431a.getAndSet(true)) {
                Log.m47245i("UpdateUtils", "want to updateUCPlayer again - " + str);
                return;
            }
            C13262n.m47370b(new RunnableC13243d(context, str, callable, map));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m47231b(Context context, String str, Callable callable, Map map, Map map2) throws UCSetupException {
        Log.m47241d("UpdateUtils", "doUpdateUCCore url:" + str);
        UCAsyncTask uCAsyncTask = new UCAsyncTask((Integer) 0);
        C13199by c13199by = new C13199by();
        AbstractC13213l abstractC13213l = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) c13199by.setup(UCCore.OPTION_CONTEXT, (Object) context.getApplicationContext())).setParent(uCAsyncTask)).setup(UCCore.OPTION_UCM_ZIP_DIR, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) null);
        Boolean bool = Boolean.TRUE;
        ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) abstractC13213l.setup(UCCore.OPTION_USE_SDK_SETUP, (Object) bool)).setup(UCCore.OPTION_CHECK_MULTI_CORE, (Object) bool)).onEvent(UCCore.EVENT_DOWNLOAD_EXCEPTION, (ValueCallback) new C13245f(map))).onEvent(UCCore.EVENT_UPDATE_PROGRESS, (ValueCallback) new C13244e(map));
        if (callable != null) {
            c13199by.setup(UCCore.OPTION_DOWNLOAD_CHECKER, (Object) callable);
        }
        if (!C13264p.m47395a(str)) {
            c13199by.setup(UCCore.OPTION_UCM_UPD_URL, (Object) str);
        }
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                c13199by.setup((String) entry.getKey(), entry.getValue());
            }
        }
        c13199by.start(2000L);
        uCAsyncTask.start();
    }

    /* renamed from: a */
    public static UpdateService m47223a() {
        Method methodM47229b = m47229b();
        if (methodM47229b == null) {
            return null;
        }
        try {
            return (UpdateService) methodM47229b.invoke(null, null);
        } catch (Throwable th2) {
            Log.m47244e("UpdateUtils", "createService failed", th2);
            return null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m47227a(Map map, String str, Object obj) {
        ValueCallback valueCallback;
        if (map == null || (valueCallback = (ValueCallback) map.get(str)) == null) {
            return;
        }
        try {
            valueCallback.onReceiveValue(obj);
        } catch (Throwable th2) {
            Log.m47244e("UpdateUtils", "callback failed", th2);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m47230b(Context context, String str, Callable callable, Map map) throws UCSetupException {
        SDKFactory.m46930b((Long) 1024L);
        SDKFactory.m46930b((Long) 2048L);
        SDKFactory.m46930b((Long) 4096L);
        SDKFactory.m46930b((Long) 8192L);
        SDKFactory.m46930b((Long) 16384L);
        SDKFactory.m46930b((Long) 32768L);
        SDKFactory.m46930b((Long) 65536L);
        SDKFactory.f38992p.remove(IWaStat.VIDEO_ERROR_CODE_UPDATE_CHECK_REQUEST);
        SDKFactory.f38992p.remove(IWaStat.VIDEO_ERROR_CODE_DOWNLOAD);
        SDKFactory.f38992p.remove(IWaStat.VIDEO_ERROR_CODE_VERIFY);
        SDKFactory.f38992p.remove(IWaStat.VIDEO_ERROR_CODE_UNZIP);
        UpdateService updateServiceM47223a = m47223a();
        if (updateServiceM47223a != null) {
            C13246g c13246g = new C13246g();
            File fileM47224a = m47224a(context);
            updateServiceM47223a.setup(UpdateService.OPTION_CONTEXT, context.getApplicationContext()).setup("url", str).setup(UpdateService.OPTION_ROOT_DIR, fileM47224a).setup(UpdateService.OPTION_CHECK_FILE, "libu3player.so").setup(UpdateService.OPTION_CHECK_LAST_MODIFIED, Boolean.valueOf(C13257i.m47307a().m47310b(UCCore.OPTION_EXACT_LAST_MODIFIED_CHECK))).setup(UpdateService.OPTION_CONNECT_TIME_OUT, Integer.valueOf(C13264p.m47408c())).setup(UpdateService.OPTION_READ_TIME_OUT, Integer.valueOf(C13264p.m47413d())).setCallback(new C13247h(context, callable, map, fileM47224a, c13246g)).start();
            return;
        }
        throw new RuntimeException("No UpdateService");
    }
}
