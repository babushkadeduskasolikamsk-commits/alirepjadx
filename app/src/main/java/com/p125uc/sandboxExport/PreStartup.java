package com.p125uc.sandboxExport;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import com.p125uc.sandboxExport.InterfaceC13070h;
import com.p125uc.sandboxExport.helper.C13071a;
import com.p125uc.sandboxExport.helper.C13073c;
import com.p125uc.sandboxExport.helper.C13076f;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.Executor;

@Api
/* loaded from: classes5.dex */
public class PreStartup implements InterfaceC13070h {

    /* renamed from: a */
    private static C13061c f38727a;

    /* renamed from: b */
    private static C13060b[] f38728b;

    /* renamed from: c */
    private static ServiceConnectionC13059a[] f38729c;

    /* renamed from: d */
    private static boolean f38730d;

    /* renamed from: com.uc.sandboxExport.PreStartup$a */
    public static class ServiceConnectionC13059a implements ServiceConnection {

        /* renamed from: k */
        private static Handler f38731k;

        /* renamed from: a */
        Context f38732a;

        /* renamed from: b */
        C13062d f38733b;

        /* renamed from: c */
        Handler f38734c;

        /* renamed from: d */
        boolean f38735d;

        /* renamed from: f */
        ComponentName f38737f;

        /* renamed from: g */
        IBinder f38738g;

        /* renamed from: h */
        ServiceConnection f38739h;

        /* renamed from: i */
        final String f38740i;

        /* renamed from: e */
        int f38736e = 0;

        /* renamed from: j */
        final Executor f38741j = new ExecutorC13063a(this);

        public ServiceConnectionC13059a(Context context, C13062d c13062d) {
            this.f38740i = "sandbox.PreStartup." + InterfaceC13070h.a.m46827a(c13062d.f38746a);
            this.f38732a = context;
            this.f38733b = c13062d;
            this.f38734c = PreStartup.m46804a(c13062d.f38746a);
        }

        /* renamed from: a */
        private static String m46806a(int i11) {
            if (i11 == 0) {
                return "IDLE";
            }
            if (i11 == 1) {
                return "BIND";
            }
            if (i11 == 2) {
                return "BINDING";
            }
            if (i11 == 3) {
                return "BIND_FAILED";
            }
            if (i11 == 4) {
                return "CONNECTED";
            }
            if (i11 == 5) {
                return "DIS_CONNECTED";
            }
            return "UnknownState_" + i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m46811c() {
            if (this.f38735d) {
                C13073c.m46836a(this.f38740i, "unbindService %s", this.f38737f);
                this.f38732a.unbindService(this);
                this.f38735d = false;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C13073c.m46833a(4, this.f38740i, "onServiceConnected", null);
            this.f38734c.post(new RunnableC13067e(this, iBinder));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C13073c.m46833a(4, this.f38740i, "onServiceDisconnected", null);
            this.f38734c.post(new RunnableC13068f(this));
        }

        public final String toString() {
            return "[" + this.f38733b + AVFSCacheConstants.COMMA_SEP + m46806a(this.f38736e) + AVFSCacheConstants.COMMA_SEP + m46813a() + "]";
        }

        /* renamed from: b */
        private void m46809b(int i11) {
            C13073c.m46836a(this.f38740i, "state changed: %s -> %s", m46806a(this.f38736e), m46806a(i11));
            this.f38736e = i11;
        }

        /* renamed from: b */
        public final void m46814b() {
            if (Looper.myLooper() != this.f38734c.getLooper()) {
                this.f38734c.post(new RunnableC13065c(this));
            } else {
                m46811c();
            }
        }

        /* renamed from: c */
        public static /* synthetic */ void m46812c(ServiceConnectionC13059a serviceConnectionC13059a) {
            C13073c.m46833a(4, serviceConnectionC13059a.f38740i, "onServiceDisconnectedOnLauncherThread", null);
            serviceConnectionC13059a.m46809b(5);
            ServiceConnection serviceConnection = serviceConnectionC13059a.f38739h;
            if (serviceConnection != null) {
                serviceConnection.onServiceDisconnected(serviceConnectionC13059a.f38737f);
            }
            serviceConnectionC13059a.m46814b();
        }

        /* renamed from: a */
        public final boolean m46813a() {
            int i11 = this.f38736e;
            return (i11 == 3 || i11 == 5) ? false : true;
        }

        /* renamed from: a */
        public static /* synthetic */ void m46807a(ServiceConnectionC13059a serviceConnectionC13059a) {
            if (serviceConnectionC13059a.f38736e != 0) {
                C13073c.m46833a(5, serviceConnectionC13059a.f38740i, "call ChildServiceConnection.start() again!", null);
                return;
            }
            serviceConnectionC13059a.f38737f = new ComponentName(serviceConnectionC13059a.f38732a.getPackageName(), serviceConnectionC13059a.f38733b.f38747b);
            Intent intent = new Intent();
            intent.setComponent(serviceConnectionC13059a.f38737f);
            serviceConnectionC13059a.m46809b(1);
            C13073c.m46836a(serviceConnectionC13059a.f38740i, "bindService %s...", serviceConnectionC13059a.f38737f);
            Context context = serviceConnectionC13059a.f38732a;
            Handler handler = serviceConnectionC13059a.f38734c;
            if (Build.VERSION.SDK_INT >= 24) {
                if (f38731k == null) {
                    HandlerThread handlerThread = new HandlerThread("U4SvcBindHandler");
                    handlerThread.start();
                    f38731k = new Handler(handlerThread.getLooper());
                }
                handler = f38731k;
            }
            boolean zM46828a = C13071a.m46828a(context, intent, serviceConnectionC13059a, handler);
            serviceConnectionC13059a.f38735d = zM46828a;
            if (zM46828a) {
                serviceConnectionC13059a.m46809b(2);
            } else {
                serviceConnectionC13059a.m46809b(3);
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m46808a(ServiceConnectionC13059a serviceConnectionC13059a, IBinder iBinder) {
            C13073c.m46833a(4, serviceConnectionC13059a.f38740i, "onServiceConnectedOnLauncherThread", null);
            serviceConnectionC13059a.f38738g = iBinder;
            serviceConnectionC13059a.m46809b(4);
            ServiceConnection serviceConnection = serviceConnectionC13059a.f38739h;
            if (serviceConnection != null) {
                serviceConnection.onServiceConnected(serviceConnectionC13059a.f38737f, serviceConnectionC13059a.f38738g);
            }
        }
    }

    /* renamed from: com.uc.sandboxExport.PreStartup$b */
    public static class C13060b {

        /* renamed from: a */
        final Object f38742a;

        /* renamed from: b */
        final HandlerThread f38743b;

        /* renamed from: c */
        final Handler f38744c;

        public C13060b(String str) {
            Object obj = new Object();
            this.f38742a = obj;
            HandlerThreadC13069g handlerThreadC13069g = new HandlerThreadC13069g(this, str);
            this.f38743b = handlerThreadC13069g;
            handlerThreadC13069g.start();
            if (handlerThreadC13069g.getLooper() == null) {
                try {
                    synchronized (obj) {
                        try {
                            if (handlerThreadC13069g.getLooper() == null) {
                                obj.wait(10000L);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    C13073c.m46835a("sandbox.PreStartup", "mThread.getLooper() failed", th2);
                }
            }
            this.f38744c = new Handler(this.f38743b.getLooper());
        }
    }

    /* renamed from: com.uc.sandboxExport.PreStartup$c */
    public static class C13061c {

        /* renamed from: a */
        boolean f38745a = C13076f.m46845a("ESUDLT");

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b8, code lost:
        
            com.p125uc.sandboxExport.helper.C13073c.m46837b("sandbox.PreStartup", "No. %d svc cls name is empty", java.lang.Integer.valueOf(r7));
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d6, code lost:
        
            com.p125uc.sandboxExport.helper.C13073c.m46837b("sandbox.PreStartup", "No. %d proc id is empty", java.lang.Integer.valueOf(r7));
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.p125uc.sandboxExport.PreStartup.C13062d[] m46815a() {
            /*
                Method dump skipped, instructions count: 243
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p125uc.sandboxExport.PreStartup.C13061c.m46815a():com.uc.sandboxExport.PreStartup$d[]");
        }
    }

    /* renamed from: com.uc.sandboxExport.PreStartup$d */
    public static class C13062d {

        /* renamed from: a */
        int f38746a;

        /* renamed from: b */
        String f38747b;

        public C13062d(int i11, String str) {
            this.f38746a = i11;
            this.f38747b = str;
        }

        public final String toString() {
            return "[" + InterfaceC13070h.a.m46827a(this.f38746a) + AVFSCacheConstants.COMMA_SEP + this.f38747b + "]";
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Handler m46804a(int i11) {
        C13060b c13060bM46805b = m46805b(i11);
        if (c13060bM46805b == null) {
            return null;
        }
        return c13060bM46805b.f38744c;
    }

    /* renamed from: b */
    private static C13060b m46805b(int i11) {
        C13060b[] c13060bArr = f38728b;
        if (c13060bArr == null) {
            return null;
        }
        boolean z11 = f38727a.f38745a;
        if (!z11) {
            i11 = 0;
        }
        if (c13060bArr[i11] == null) {
            c13060bArr[i11] = new C13060b(z11 ? i11 == 0 ? "U4_RNProcLauncherThread" : i11 == 1 ? "U4_RIProcLauncherThread" : "U4_GProcLauncherThread" : "U4_ProLauncherThread");
        }
        return f38728b[i11];
    }

    public static int bind(int i11, ServiceConnection serviceConnection) {
        ServiceConnectionC13059a serviceConnectionC13059a;
        int i12;
        synchronized (PreStartup.class) {
            try {
                ServiceConnectionC13059a[] serviceConnectionC13059aArr = f38729c;
                if (serviceConnectionC13059aArr == null || i11 < 0 || i11 >= serviceConnectionC13059aArr.length || (serviceConnectionC13059a = serviceConnectionC13059aArr[i11]) == null || !serviceConnectionC13059a.m46813a()) {
                    return -1;
                }
                if (Looper.myLooper() != serviceConnectionC13059a.f38734c.getLooper()) {
                    throw new RuntimeException("bindService must be called in the launcher thread");
                }
                C13073c.m46833a(4, serviceConnectionC13059a.f38740i, "bindService " + serviceConnectionC13059a.f38737f, null);
                serviceConnectionC13059a.f38739h = serviceConnection;
                int i13 = serviceConnectionC13059a.f38736e;
                if (i13 == 3) {
                    i12 = 0;
                } else {
                    if (i13 == 4) {
                        serviceConnectionC13059a.f38734c.post(new RunnableC13066d(serviceConnectionC13059a));
                    }
                    i12 = 1;
                }
                return i12;
            } finally {
            }
        }
    }

    public static boolean connectionValid(int i11) {
        synchronized (PreStartup.class) {
            try {
                f38730d = true;
                ServiceConnectionC13059a[] serviceConnectionC13059aArr = f38729c;
                if (serviceConnectionC13059aArr != null && i11 >= 0 && i11 < serviceConnectionC13059aArr.length) {
                    ServiceConnectionC13059a serviceConnectionC13059a = serviceConnectionC13059aArr[i11];
                    if (serviceConnectionC13059a != null) {
                        C13073c.m46836a("sandbox.PreStartup", "check connection: %s", serviceConnectionC13059a.toString());
                        return serviceConnectionC13059a.m46813a();
                    }
                    Object[] objArr = {Integer.valueOf(i11)};
                    String strM46831a = C13073c.m46831a("Can't find connection for proc id %d", objArr);
                    Throwable thM46832a = C13073c.m46832a(objArr);
                    if (thM46832a != null) {
                        C13073c.m46833a(5, "sandbox.PreStartup", strM46831a, thM46832a);
                    } else {
                        C13073c.m46833a(5, "sandbox.PreStartup", strM46831a, null);
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static HandlerThread getLauncherHandlerThread(int i11) {
        HandlerThread handlerThread;
        synchronized (PreStartup.class) {
            f38730d = true;
            C13060b c13060bM46805b = m46805b(i11);
            handlerThread = c13060bM46805b == null ? null : c13060bM46805b.f38743b;
        }
        return handlerThread;
    }

    public static void setContext(Context context) {
        C13076f.m46843a(context);
    }

    public static void setEnable(boolean z11) {
        if (C13076f.m46841a() == null) {
            return;
        }
        C13076f.m46844a("enable", z11);
    }

    public static void startup() {
        startup(C13076f.m46841a());
    }

    public static void unbind(int i11) {
        ServiceConnectionC13059a serviceConnectionC13059a;
        synchronized (PreStartup.class) {
            try {
                ServiceConnectionC13059a[] serviceConnectionC13059aArr = f38729c;
                if (serviceConnectionC13059aArr != null && i11 >= 0 && i11 < serviceConnectionC13059aArr.length && (serviceConnectionC13059a = serviceConnectionC13059aArr[i11]) != null) {
                    serviceConnectionC13059a.m46814b();
                    f38729c[i11] = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void updateSetting(int i11, int[] iArr, String[] strArr, boolean z11) {
        if (C13076f.m46841a() == null) {
            return;
        }
        setEnable(i11 > 0);
        synchronized (PreStartup.class) {
            try {
                C13076f.m46844a("ESUDLT", z11);
                if (i11 <= 0) {
                    C13076f.m46847b("proc_ids", "");
                    C13076f.m46847b("svc_names", "");
                    C13073c.m46833a(4, "sandbox.PreStartup", "updateSetting: disable", null);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i12 = 0; i12 < i11; i12++) {
                        sb2.append(iArr[i12]);
                        sb2.append(',');
                    }
                    sb2.setLength(sb2.length() - 1);
                    String string = sb2.toString();
                    C13076f.m46847b("proc_ids", string);
                    sb2.setLength(0);
                    for (int i13 = 0; i13 < i11; i13++) {
                        sb2.append(strArr[i13]);
                        sb2.append(',');
                    }
                    sb2.setLength(sb2.length() - 1);
                    String string2 = sb2.toString();
                    C13076f.m46847b("svc_names", string2);
                    C13073c.m46836a("sandbox.PreStartup", "updateSetting: [%s][%s]", string, string2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void updateSettingAndStopUnwantedService(int i11, int[] iArr, String[] strArr, boolean z11) {
        if (C13076f.m46841a() == null) {
            return;
        }
        updateSetting(i11, iArr, strArr, z11);
        if (C13076f.m46841a() != null) {
            synchronized (PreStartup.class) {
                int i12 = 0;
                try {
                    if (i11 <= 0) {
                        if (f38729c != null) {
                            while (true) {
                                ServiceConnectionC13059a[] serviceConnectionC13059aArr = f38729c;
                                if (i12 >= serviceConnectionC13059aArr.length) {
                                    break;
                                }
                                ServiceConnectionC13059a serviceConnectionC13059a = serviceConnectionC13059aArr[i12];
                                if (serviceConnectionC13059a != null) {
                                    serviceConnectionC13059a.m46814b();
                                    f38729c[i12] = null;
                                }
                                i12++;
                            }
                            f38729c = null;
                        }
                    } else if (f38729c != null) {
                        int i13 = 0;
                        while (true) {
                            ServiceConnectionC13059a[] serviceConnectionC13059aArr2 = f38729c;
                            if (i13 >= serviceConnectionC13059aArr2.length) {
                                break;
                            }
                            ServiceConnectionC13059a serviceConnectionC13059a2 = serviceConnectionC13059aArr2[i13];
                            if (serviceConnectionC13059a2 != null) {
                                int length = iArr.length;
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= length) {
                                        C13073c.m46836a(serviceConnectionC13059a2.f38740i, "no need anymore - %s", serviceConnectionC13059a2.f38733b);
                                        serviceConnectionC13059a2.m46814b();
                                        f38729c[i13] = null;
                                        break;
                                    } else if (iArr[i14] == serviceConnectionC13059a2.f38733b.f38746a) {
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                            i13++;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void startup(Context context) {
        String strM46846b;
        if (context == null || (strM46846b = C13076f.m46846b(context)) == null || strM46846b.length() == 0 || strM46846b.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return;
        }
        synchronized (PreStartup.class) {
            try {
                Context applicationContext = null;
                if (f38730d) {
                    C13073c.m46833a(5, "sandbox.PreStartup", "U4 core is running, ignore startup", null);
                } else if (f38727a == null) {
                    C13076f.m46843a(context);
                    try {
                        applicationContext = context.getApplicationContext();
                    } catch (Throwable unused) {
                    }
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f38727a = new C13061c();
                    C13062d[] c13062dArrM46815a = C13061c.m46815a();
                    if (c13062dArrM46815a != null) {
                        f38728b = new C13060b[3];
                        f38729c = new ServiceConnectionC13059a[3];
                        for (C13062d c13062d : c13062dArrM46815a) {
                            if (c13062d != null) {
                                ServiceConnectionC13059a serviceConnectionC13059a = new ServiceConnectionC13059a(context, c13062d);
                                f38729c[c13062d.f38746a] = serviceConnectionC13059a;
                                serviceConnectionC13059a.f38734c.post(new RunnableC13064b(serviceConnectionC13059a));
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
