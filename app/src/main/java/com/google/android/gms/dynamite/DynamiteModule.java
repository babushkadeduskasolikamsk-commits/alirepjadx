package com.google.android.gms.dynamite;

import a00.C0015e;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.DynamiteApi;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import n00.AbstractC19281o;
import r00.C20584f;
import r00.C20585g;
import r00.C20586h;
import r00.C20587i;

/* loaded from: classes.dex */
public final class DynamiteModule {

    /* renamed from: h */
    public static Boolean f28386h = null;

    /* renamed from: i */
    public static String f28387i = null;

    /* renamed from: j */
    public static boolean f28388j = false;

    /* renamed from: k */
    public static int f28389k = -1;

    /* renamed from: l */
    public static Boolean f28390l;

    /* renamed from: q */
    public static C20586h f28395q;

    /* renamed from: r */
    public static C20587i f28396r;

    /* renamed from: a */
    public final Context f28397a;

    /* renamed from: m */
    public static final ThreadLocal f28391m = new ThreadLocal();

    /* renamed from: n */
    public static final ThreadLocal f28392n = new C20584f();

    /* renamed from: o */
    public static final InterfaceC8935a.a f28393o = new C8936a();

    /* renamed from: b */
    public static final InterfaceC8935a f28380b = new C8937b();

    /* renamed from: c */
    public static final InterfaceC8935a f28381c = new C8938c();

    /* renamed from: d */
    public static final InterfaceC8935a f28382d = new C8939d();

    /* renamed from: e */
    public static final InterfaceC8935a f28383e = new C8940e();

    /* renamed from: f */
    public static final InterfaceC8935a f28384f = new C8941f();

    /* renamed from: g */
    public static final InterfaceC8935a f28385g = new C8942g();

    /* renamed from: p */
    public static final InterfaceC8935a f28394p = new C8943h();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @NonNull
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, Throwable th2, byte[] bArr) {
            super(str, th2);
        }

        public /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    public interface InterfaceC8935a {

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a */
        public interface a {
            /* renamed from: a */
            int mo34219a(Context context, String str, boolean z11);

            /* renamed from: b */
            int mo34220b(Context context, String str);
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$b */
        public static class b {

            /* renamed from: a */
            public int f28398a = 0;

            /* renamed from: b */
            public int f28399b = 0;

            /* renamed from: c */
            public int f28400c = 0;
        }

        /* renamed from: a */
        b mo34218a(Context context, String str, a aVar);
    }

    public DynamiteModule(Context context) {
        AbstractC13910m.m49335l(context);
        this.f28397a = context;
    }

    /* renamed from: a */
    public static int m34207a(Context context, String str) throws NoSuchFieldException, ClassNotFoundException {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC13904k.m49313a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb3.append("Module descriptor id '");
            sb3.append(strValueOf);
            sb3.append("' didn't match expected id '");
            sb3.append(str);
            sb3.append("'");
            Log.e("DynamiteModule", sb3.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(String.valueOf(str).length() + 45);
            return 0;
        } catch (Exception e11) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e11.getMessage())));
            return 0;
        }
    }

    /* renamed from: b */
    public static int m34208b(Context context, String str) {
        return m34210e(context, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #2 {all -> 0x0094, blocks: (B:7:0x004a, B:11:0x008d, B:18:0x0099, B:22:0x00a0, B:35:0x00be, B:112:0x01f8, B:113:0x0203, B:116:0x0206, B:117:0x0207, B:118:0x020f, B:119:0x0210, B:121:0x0227, B:123:0x0235, B:133:0x0255, B:134:0x025d, B:135:0x025e, B:136:0x027d, B:137:0x027e, B:138:0x02ca), top: B:154:0x004a, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.dynamite.DynamiteModule m34209d(android.content.Context r24, com.google.android.gms.dynamite.DynamiteModule.InterfaceC8935a r25, java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m34209d(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$a, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0168 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #1 {all -> 0x00e1, blocks: (B:3:0x0002, B:64:0x00d6, B:66:0x00dc, B:74:0x00fb, B:102:0x015d, B:107:0x0168, B:123:0x01a4, B:124:0x01a7, B:118:0x019b, B:72:0x00e7, B:126:0x01a9, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00d3, B:21:0x0049, B:45:0x00a1, B:48:0x00a4, B:55:0x00bc, B:63:0x00d5, B:61:0x00c2), top: B:132:0x0002, inners: #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0 A[Catch: all -> 0x0036, TryCatch #8 {, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b9, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:31:0x005d, B:33:0x0065, B:36:0x006c, B:43:0x0098, B:44:0x00a0, B:39:0x0073, B:41:0x0079, B:42:0x008a, B:47:0x00a3, B:50:0x00a6, B:51:0x00b0, B:17:0x003e), top: B:137:0x0026, inners: #10 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m34210e(android.content.Context r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m34210e(android.content.Context, java.lang.String, boolean):int");
    }

    /* renamed from: f */
    public static boolean m34211f(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f28390l)) {
            return true;
        }
        boolean z11 = false;
        if (f28390l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != AbstractC19281o.m61938g() ? 0 : 268435456);
            if (C0015e.m31h().mo13j(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z11 = true;
            }
            f28390l = Boolean.valueOf(z11);
            if (z11 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR) == 0) {
                f28388j = true;
            }
        }
        if (!z11) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z11;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:328), block:B:92:0x0147 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m34212g(android.content.Context r14, java.lang.String r15, boolean r16, boolean r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m34212g(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    /* renamed from: h */
    public static boolean m34213h(Cursor cursor) {
        C20585g c20585g = (C20585g) f28391m.get();
        if (c20585g == null || c20585g.f60639a != null) {
            return false;
        }
        c20585g.f60639a = cursor;
        return true;
    }

    /* renamed from: i */
    public static DynamiteModule m34214i(Context context, String str) {
        "Selected local version of ".concat(String.valueOf(str));
        return new DynamiteModule(context);
    }

    /* renamed from: j */
    public static void m34215j(ClassLoader classLoader) throws LoadingException {
        C20587i c20587i;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                c20587i = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                c20587i = iInterfaceQueryLocalInterface instanceof C20587i ? (C20587i) iInterfaceQueryLocalInterface : new C20587i(iBinder);
            }
            f28396r = c20587i;
        } catch (ClassNotFoundException e11) {
            e = e11;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (IllegalAccessException e12) {
            e = e12;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InstantiationException e13) {
            e = e13;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (NoSuchMethodException e14) {
            e = e14;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InvocationTargetException e15) {
            e = e15;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    /* renamed from: k */
    public static C20586h m34216k(Context context) {
        C20586h c20586h;
        synchronized (DynamiteModule.class) {
            C20586h c20586h2 = f28395q;
            if (c20586h2 != null) {
                return c20586h2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c20586h = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c20586h = iInterfaceQueryLocalInterface instanceof C20586h ? (C20586h) iInterfaceQueryLocalInterface : new C20586h(iBinder);
                }
                if (c20586h != null) {
                    f28395q = c20586h;
                    return c20586h;
                }
            } catch (Exception e11) {
                String message = e11.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 45);
                sb2.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb2.append(message);
                Log.e("DynamiteModule", sb2.toString());
            }
            return null;
        }
    }

    /* renamed from: c */
    public IBinder m34217c(String str) throws LoadingException {
        try {
            return (IBinder) this.f28397a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e11) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e11, null);
        }
    }
}
