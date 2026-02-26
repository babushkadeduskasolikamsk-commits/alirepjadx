package com.p125uc.sandboxExport;

import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import com.p125uc.sandboxExport.IChildProcessSetup;
import com.p125uc.sandboxExport.helper.C13072b;
import com.p125uc.sandboxExport.helper.C13073c;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.UByte;

@Api
/* loaded from: classes5.dex */
public class SandboxedProcessService extends Service {

    /* renamed from: a */
    static final /* synthetic */ boolean f38748a = true;

    /* renamed from: d */
    private boolean f38751d;

    /* renamed from: f */
    private Constructor<?> f38753f;

    /* renamed from: g */
    private Method f38754g;

    /* renamed from: h */
    private Method f38755h;

    /* renamed from: i */
    private Method f38756i;

    /* renamed from: j */
    private IBinder f38757j;

    /* renamed from: k */
    private Object f38758k;

    /* renamed from: l */
    private Intent f38759l;

    /* renamed from: n */
    private String f38761n;

    /* renamed from: o */
    private int f38762o;

    /* renamed from: b */
    private final String f38749b = "SandboxedProcessService";

    /* renamed from: c */
    private String f38750c = "SandboxedProcessService";

    /* renamed from: e */
    private boolean f38752e = false;

    /* renamed from: m */
    private final IChildProcessSetup.Stub f38760m = new BinderC13077i(this);

    public void init(ParcelFileDescriptor parcelFileDescriptor, Parcelable[] parcelableArr, ParcelFileDescriptor parcelFileDescriptor2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method declaredMethod;
        DexFileClassLoader dexFileClassLoader;
        Class<?> cls;
        char c11;
        Object obj;
        Object obj2;
        Method method;
        Method method2;
        DexFile dexFile;
        if (this.f38751d) {
            return;
        }
        this.f38752e = C13072b.m46829a();
        C13073c.m46836a(this.f38750c, "doInit 1/4 - initCrashSdkIfNeeded, crashFD: %s", parcelFileDescriptor2);
        if (!f38748a && parcelFileDescriptor2 == null) {
            throw new AssertionError();
        }
        if (parcelFileDescriptor2 != null) {
            try {
                Class<?> cls2 = Class.forName("com.uc.crashsdk.export.CrashApi");
                Object objInvoke = cls2.getDeclaredMethod("getInstance", null).invoke(null, null);
                if (objInvoke != null) {
                    try {
                        declaredMethod = cls2.getDeclaredMethod("setHostFd", ParcelFileDescriptor.class);
                    } catch (Exception unused) {
                        declaredMethod = cls2.getDeclaredMethod("setIsolatedHostFd", ParcelFileDescriptor.class);
                    }
                    declaredMethod.invoke(objInvoke, parcelFileDescriptor2);
                }
            } catch (Throwable th2) {
                C13073c.m46835a(this.f38750c, "initCrashSdkIfNeeded: init crashsdk failed.", th2);
            }
        }
        C13073c.m46836a(this.f38750c, "doInit 2/4 - initServiceClassIfNeeded, dexFd: %s, libFdInfos: %s", parcelFileDescriptor, String.valueOf(parcelableArr));
        String stringExtra = this.f38759l.getStringExtra("dex.path");
        String stringExtra2 = this.f38759l.getStringExtra("odex.path");
        String stringExtra3 = this.f38759l.getStringExtra("lib.path");
        String stringExtra4 = this.f38759l.getStringExtra("source.dir");
        String stringExtra5 = this.f38759l.getStringExtra("source.dir.prior");
        m46823a(Switches.ENABLE_RENDERER_DEBUG_LOG, false);
        if (stringExtra == null || stringExtra.length() == 0) {
            dexFileClassLoader = null;
        } else {
            try {
                dexFile = (this.f38752e && stringExtra5 != null && new File(stringExtra5).exists()) ? new DexFile(stringExtra5) : null;
            } catch (Throwable unused2) {
                dexFile = null;
            }
            try {
                dexFileClassLoader = new DexFileClassLoader(stringExtra, stringExtra2, stringExtra3, getClass().getClassLoader(), parcelFileDescriptor, dexFile == null ? stringExtra4 : stringExtra5, dexFile);
            } catch (Throwable th3) {
                m46821a("new DexFileClassLoader failed.", th3);
                dexFileClassLoader = null;
            }
            if (parcelFileDescriptor != null && this.f38752e) {
                this.f38759l.putExtra("isolated", true);
            }
        }
        String stringExtra6 = this.f38759l.getStringExtra("info.core.version");
        String stringExtra7 = this.f38759l.getStringExtra("info.sdk.version");
        String strM46818a = m46818a(dexFileClassLoader, "webviewSdkVersion");
        String strM46818a2 = m46818a(dexFileClassLoader, "coreVersion");
        C13073c.m46836a(this.f38750c, "main process version: %s, %s", stringExtra7, stringExtra6);
        C13073c.m46836a(this.f38750c, "this process version: %s, %s", strM46818a, strM46818a2);
        try {
            cls = dexFileClassLoader != null ? Class.forName("org.chromium.content.app.SandboxedProcessService0", false, dexFileClassLoader) : Class.forName("org.chromium.content.app.SandboxedProcessService0");
        } catch (Throwable th4) {
            if (dexFileClassLoader == null) {
                m46821a("Class.forName(org.chromium.content.app.SandboxedProcessService0) failed.", th4);
            } else {
                m46821a("Class.forName(org.chromium.content.app.SandboxedProcessService0, " + dexFileClassLoader + ") failed.", th4);
            }
            cls = null;
        }
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
            this.f38753f = declaredConstructor;
            declaredConstructor.setAccessible(true);
        } catch (Throwable th5) {
            m46821a("initServiceClassIfNeeded: getDeclaredConstructor failed.", th5);
        }
        try {
            Method method3 = cls.getMethod("onDestroy", null);
            this.f38754g = method3;
            method3.setAccessible(true);
        } catch (Throwable th6) {
            m46821a("initServiceClassIfNeeded: getMethod onDestroy failed.", th6);
        }
        try {
            Method declaredMethod2 = cls.getDeclaredMethod("initializeEngine", ParcelFileDescriptor[].class);
            this.f38756i = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (Throwable th7) {
            m46821a("initServiceClassIfNeeded: getDeclaredMethod mInitializeMethod failed.", th7);
        }
        try {
            Method declaredMethod3 = cls.getDeclaredMethod("onBind", Class.forName("android.content.Intent"));
            this.f38755h = declaredMethod3;
            declaredMethod3.setAccessible(true);
        } catch (Throwable th8) {
            m46821a("initServiceClassIfNeeded: getDeclaredMethod onBind failed.", th8);
        }
        Constructor<?> constructor = this.f38753f;
        if (constructor != null) {
            try {
                this.f38758k = constructor.newInstance(null);
            } catch (Exception e11) {
                m46821a("initServiceClassIfNeeded: new SandboxedProcessService failed.", e11);
            }
        }
        C13073c.m46833a(4, this.f38750c, "doInit 3/4 - attachSandboxedProcessService", null);
        try {
            Field declaredField = Service.class.getDeclaredField("mThread");
            declaredField.setAccessible(true);
            Field declaredField2 = Service.class.getDeclaredField("mClassName");
            declaredField2.setAccessible(true);
            Field declaredField3 = Service.class.getDeclaredField("mToken");
            declaredField3.setAccessible(true);
            Field declaredField4 = Service.class.getDeclaredField("mApplication");
            declaredField4.setAccessible(true);
            Field declaredField5 = Service.class.getDeclaredField("mActivityManager");
            declaredField5.setAccessible(true);
            Field declaredField6 = ContextWrapper.class.getDeclaredField("mBase");
            declaredField6.setAccessible(true);
            c11 = 0;
            try {
                Service.class.getDeclaredMethod("attach", Context.class, Class.forName("android.app.ActivityThread"), String.class, IBinder.class, Application.class, Object.class).invoke(this.f38758k, declaredField6.get(this), declaredField.get(this), declaredField2.get(this), declaredField3.get(this), declaredField4.get(this), declaredField5.get(this));
            } catch (Exception e12) {
                e = e12;
                m46821a("attachSandboxedProcessService: attach service failed.", e);
                String str = this.f38750c;
                Object[] objArr = new Object[1];
                objArr[c11] = String.valueOf(parcelableArr);
                C13073c.m46836a(str, "doInit 4/4 - doInitService, libFdInfos: %s", objArr);
                obj = this.f38758k;
                if (obj != null) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[c11] = this.f38759l;
                        this.f38757j = (IBinder) method2.invoke(obj, objArr2);
                    } catch (Exception e13) {
                        m46821a("doInitService: invoke onBind failed.", e13);
                    }
                }
                obj2 = this.f38758k;
                if (obj2 != null) {
                    try {
                        Object[] objArr3 = new Object[1];
                        objArr3[c11] = parcelableArr;
                        method.invoke(obj2, objArr3);
                    } catch (Exception e14) {
                        m46821a("doInitService: invoke initialize failed.", e14);
                    }
                }
                C13073c.m46833a(4, this.f38750c, "doInit done.", null);
                this.f38751d = true;
            }
        } catch (Exception e15) {
            e = e15;
            c11 = 0;
        }
        String str2 = this.f38750c;
        Object[] objArr4 = new Object[1];
        objArr4[c11] = String.valueOf(parcelableArr);
        C13073c.m46836a(str2, "doInit 4/4 - doInitService, libFdInfos: %s", objArr4);
        obj = this.f38758k;
        if (obj != null && (method2 = this.f38755h) != null) {
            Object[] objArr22 = new Object[1];
            objArr22[c11] = this.f38759l;
            this.f38757j = (IBinder) method2.invoke(obj, objArr22);
        }
        obj2 = this.f38758k;
        if (obj2 != null && (method = this.f38756i) != null) {
            Object[] objArr32 = new Object[1];
            objArr32[c11] = parcelableArr;
            method.invoke(obj2, objArr32);
        }
        C13073c.m46833a(4, this.f38750c, "doInit done.", null);
        this.f38751d = true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C13073c.m46833a(4, this.f38750c, "onBind", null);
        this.f38759l = intent;
        stopSelf();
        m46820a();
        return this.f38760m;
    }

    @Override // android.app.Service
    public void onCreate() {
        C13073c.m46833a(4, this.f38750c, "onCreate", null);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C13073c.m46833a(4, this.f38750c, "onDestroy", null);
        super.onDestroy();
        if (this.f38757j != null) {
            Method method = this.f38754g;
            if (method != null) {
                try {
                    method.invoke(this.f38758k, null);
                } catch (Throwable th2) {
                    C13073c.m46835a(this.f38750c, "onDestroy: onDestroy failed.", th2);
                }
            }
            this.f38758k = null;
            this.f38757j = null;
        }
        System.exit(0);
    }

    /* renamed from: a */
    private void m46821a(String str, Throwable th2) {
        m46823a(true, true);
        C13073c.m46835a(this.f38750c, str, th2);
        throw new Error(str, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m46820a() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.sandboxExport.SandboxedProcessService.m46820a():void");
    }

    /* renamed from: a */
    private String m46818a(ClassLoader classLoader, String str) {
        Class<?> cls;
        try {
            if (classLoader == null) {
                cls = Class.forName("org.chromium.base.utils.MiscUtil");
            } else {
                cls = Class.forName("org.chromium.base.utils.MiscUtil", false, classLoader);
            }
            Method method = cls.getMethod(str, null);
            method.setAccessible(true);
            return (String) method.invoke(null, null);
        } catch (Throwable th2) {
            C13073c.m46835a(this.f38750c, "getVersion exception", th2);
            return "";
        }
    }

    /* renamed from: a */
    private void m46823a(boolean z11, boolean z12) {
        String[] stringArrayExtra;
        String stringExtra = this.f38759l.getStringExtra("dex.path");
        String stringExtra2 = this.f38759l.getStringExtra("odex.path");
        String stringExtra3 = this.f38759l.getStringExtra("lib.path");
        String stringExtra4 = this.f38759l.getStringExtra("source.dir");
        String stringExtra5 = this.f38759l.getStringExtra("source.dir.prior");
        C13073c.m46836a(this.f38750c, "core info:\n        dexPath: %s\n       odexPath: %s\n        libPath: %s\n      sourceDir: %s\n sourceDirPrior: %s", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5);
        if (z11) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(stringExtra);
            arrayList.add(stringExtra2);
            arrayList.add(stringExtra4);
            arrayList.add(stringExtra5);
            arrayList.add(stringExtra3);
            if (!TextUtils.isEmpty(stringExtra3) && !stringExtra3.equals(getApplicationInfo().nativeLibraryDir) && (stringArrayExtra = this.f38759l.getStringArrayExtra("info.core.libs")) != null) {
                for (String str : stringArrayExtra) {
                    if (!TextUtils.isEmpty(str)) {
                        if (str.endsWith(".so")) {
                            arrayList.add(new File(stringExtra3, str).getPath());
                        } else {
                            arrayList.add(new File(stringExtra3, "lib" + str + ".so").getPath());
                        }
                    }
                }
            }
            m46822a(arrayList, z12);
        }
    }

    /* renamed from: a */
    private void m46822a(ArrayList<String> arrayList, boolean z11) {
        C13073c.m46833a(4, this.f38750c, "file info:", null);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                C13073c.m46836a(this.f38750c, " %s", next);
                try {
                    File file = new File(next);
                    if (!file.exists()) {
                        C13073c.m46833a(4, this.f38750c, " | not exists", null);
                    } else if (file.isDirectory()) {
                        C13073c.m46833a(4, this.f38750c, " | is directory", null);
                    } else if (!file.isFile()) {
                        C13073c.m46833a(4, this.f38750c, " | is not file", null);
                    } else {
                        C13073c.m46836a(this.f38750c, " | size: %d, last modify time: %s", Long.valueOf(file.length()), m46817a(file.lastModified()));
                        if (z11) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i11 = fileInputStream.read(bArr);
                                if (i11 <= 0) {
                                    break;
                                } else {
                                    messageDigest.update(bArr, 0, i11);
                                }
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            C13073c.m46833a(4, this.f38750c, " |  md5: " + m46819a(bArrDigest), null);
                            fileInputStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    C13073c.m46835a(this.f38750c, " | get info exception", th2);
                }
            }
        }
    }

    /* renamed from: a */
    private static String m46817a(long j11) {
        try {
            return new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j11));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m46819a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            StringBuffer stringBuffer = new StringBuffer(bArr.length);
            for (byte b11 : bArr) {
                stringBuffer.append(Integer.toString((b11 & UByte.MAX_VALUE) + 256, 16).substring(1));
            }
            return stringBuffer.toString();
        }
        return "";
    }
}
