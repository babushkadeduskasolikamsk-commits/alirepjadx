package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.UCSetupTask;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.lang.ref.WeakReference;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.setup.aj */
/* loaded from: classes5.dex */
public class C13157aj<RETURN_TYPE extends UCSetupTask<RETURN_TYPE, CALLBACK_TYPE>, CALLBACK_TYPE extends UCSetupTask<RETURN_TYPE, CALLBACK_TYPE>> {

    /* renamed from: d */
    private static String f39170d = "aj";

    /* renamed from: a */
    String f39171a = "";

    /* renamed from: b */
    public final ValueCallback<CALLBACK_TYPE> f39172b = new C13158ak(this);

    /* renamed from: c */
    public final ValueCallback<CALLBACK_TYPE> f39173c = new C13159al(this);

    /* renamed from: e */
    private WeakReference<UCSetupTask> f39174e;

    /* renamed from: f */
    private File f39175f;

    /* renamed from: g */
    private File f39176g;

    /* renamed from: h */
    private File f39177h;

    /* renamed from: com.uc.webview.export.internal.setup.aj$a */
    public static class a {

        /* renamed from: a */
        private static ConcurrentHashMap<String, C13157aj> f39178a = new ConcurrentHashMap<>();

        /* renamed from: a */
        public static /* synthetic */ C13157aj m47041a(Context context, String str) {
            return m47043b(null, context, str);
        }

        /* renamed from: b */
        private static C13157aj m47043b(UCSetupTask uCSetupTask, Context context, String str) {
            C13157aj c13157aj;
            Log.m47241d(C13157aj.f39170d, "create " + str);
            if (C13264p.m47395a(str)) {
                return null;
            }
            synchronized (C13157aj.class) {
                c13157aj = new C13157aj(uCSetupTask, context, str);
                f39178a.put(str, c13157aj);
            }
            return c13157aj;
        }

        /* renamed from: a */
        public static C13157aj m47042a(UCSetupTask uCSetupTask, Context context, String str) {
            if (C13264p.m47395a(str)) {
                return null;
            }
            synchronized (C13157aj.class) {
                try {
                    if (!f39178a.containsKey(str)) {
                        return m47043b(uCSetupTask, context, str);
                    }
                    C13157aj c13157aj = f39178a.get(str);
                    c13157aj.m47040a(uCSetupTask);
                    return c13157aj;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C13157aj(UCSetupTask uCSetupTask, Context context, String str) throws UCSetupException {
        if (this.f39175f == null) {
            m47040a(uCSetupTask);
            File fileM47397b = C13264p.m47397b(C13264p.m47376a(context, Constants.KEY_FLAGS), C13264p.m47418e(str));
            Log.m47241d(f39170d, "<init> flgDirFile.path: " + fileM47397b.getAbsolutePath());
            this.f39175f = new File(fileM47397b, "b36ce8d879e33bc88f717f74617ea05a");
            this.f39176g = new File(fileM47397b, "bd89426940609c9ae14e5ae90827201b");
            this.f39177h = new File(fileM47397b, "51bfcd9dd2f1379936c4fbb3558a6e67");
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m47035d(C13157aj c13157aj) {
        Integer num;
        boolean zExists = c13157aj.f39175f.exists();
        boolean zExists2 = c13157aj.f39177h.exists();
        boolean z11 = true;
        if (c13157aj.f39176g.exists()) {
            if (zExists && zExists2) {
                if (System.currentTimeMillis() - Math.max(c13157aj.f39176g.lastModified(), c13157aj.f39177h.lastModified()) <= 86400000) {
                    c13157aj.f39171a = "2";
                    Boolean bool = (Boolean) c13157aj.f39174e.get().getOption(UCCore.OPTION_MULTI_UNKNOWN_CRASH_DISABLE);
                    if (bool == null || !bool.booleanValue()) {
                        c13157aj.f39174e.get().callback("crash_repeat");
                        return;
                    }
                    return;
                }
                try {
                    c13157aj.f39176g.delete();
                } catch (Throwable unused) {
                }
                try {
                    c13157aj.f39175f.delete();
                } catch (Throwable unused2) {
                }
                z11 = false;
            }
        } else if (!zExists || !zExists2) {
            z11 = false;
        }
        if (zExists && (num = (Integer) c13157aj.f39174e.get().getOption(UCCore.OPTION_VERIFY_POLICY)) != null) {
            c13157aj.f39174e.get().setup(UCCore.OPTION_VERIFY_POLICY, (Object) Integer.valueOf(num.intValue() | 16));
        }
        c13157aj.f39171a = z11 ? "1" : "0";
        c13157aj.f39174e.get().callback(z11 ? "crash_seen" : "crash_none");
    }

    /* renamed from: e */
    public static /* synthetic */ void m47036e(C13157aj c13157aj) {
        try {
            if (!c13157aj.f39175f.exists()) {
                c13157aj.f39175f.createNewFile();
            } else if (!c13157aj.f39177h.exists()) {
                c13157aj.f39177h.createNewFile();
            } else {
                if (c13157aj.f39176g.exists()) {
                    return;
                }
                c13157aj.f39176g.createNewFile();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m47030a(String str) {
        return "ThickSetupTask_" + str;
    }

    /* renamed from: a */
    public static void m47031a(Context context, String[] strArr) {
        for (int i11 = 0; i11 < 2; i11++) {
            a.m47041a(context, strArr[i11]);
        }
    }

    /* renamed from: a */
    public final void m47040a(UCSetupTask uCSetupTask) {
        if (uCSetupTask != null) {
            WeakReference<UCSetupTask> weakReference = this.f39174e;
            if (weakReference == null || weakReference.get() != uCSetupTask) {
                this.f39174e = new WeakReference<>(uCSetupTask);
                Log.m47241d(f39170d, "UCSetupt.class: " + this.f39174e.get().getClass());
            }
        }
    }

    /* renamed from: a */
    public final void m47039a() {
        try {
            this.f39175f.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f39177h.delete();
        } catch (Throwable unused2) {
        }
    }
}
