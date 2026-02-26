package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ProfileInstaller {

    /* renamed from: a */
    public static final InterfaceC2527c f8958a = new C2525a();

    /* renamed from: b */
    public static final InterfaceC2527c f8959b = new C2526b();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface DiagnosticCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ResultCode {
    }

    /* renamed from: androidx.profileinstaller.ProfileInstaller$a */
    public class C2525a implements InterfaceC2527c {
        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: a */
        public void mo11561a(int i11, Object obj) {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: b */
        public void mo11562b(int i11, Object obj) {
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileInstaller$b */
    public class C2526b implements InterfaceC2527c {
        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: a */
        public void mo11561a(int i11, Object obj) {
            String str;
            switch (i11) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i11 == 6 || i11 == 7 || i11 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            }
        }

        @Override // androidx.profileinstaller.ProfileInstaller.InterfaceC2527c
        /* renamed from: b */
        public void mo11562b(int i11, Object obj) {
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileInstaller$c */
    /* loaded from: classes3.dex */
    public interface InterfaceC2527c {
        /* renamed from: a */
        void mo11561a(int i11, Object obj);

        /* renamed from: b */
        void mo11562b(int i11, Object obj);
    }

    /* renamed from: b */
    public static boolean m11564b(File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    /* renamed from: c */
    public static void m11565c(Context context, Executor executor, InterfaceC2527c interfaceC2527c) {
        m11564b(context.getFilesDir());
        m11568f(executor, interfaceC2527c, 11, null);
    }

    /* renamed from: d */
    public static boolean m11566d(PackageInfo packageInfo, File file, InterfaceC2527c interfaceC2527c) throws IOException {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j11 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z11 = j11 == packageInfo.lastUpdateTime;
                if (z11) {
                    interfaceC2527c.mo11561a(2, null);
                }
                return z11;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static void m11567e(PackageInfo packageInfo, File file) throws IOException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    public static void m11568f(Executor executor, final InterfaceC2527c interfaceC2527c, final int i11, final Object obj) {
        executor.execute(new Runnable() { // from class: androidx.profileinstaller.f
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC2527c.mo11561a(i11, obj);
            }
        });
    }

    /* renamed from: g */
    public static boolean m11569g(AssetManager assetManager, String str, PackageInfo packageInfo, File file, String str2, Executor executor, InterfaceC2527c interfaceC2527c) throws IOException {
        C2535c c2535c = new C2535c(assetManager, executor, interfaceC2527c, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!c2535c.m11599e()) {
            return false;
        }
        boolean zM11606m = c2535c.m11602h().m11605l().m11606m();
        if (zM11606m) {
            m11567e(packageInfo, file);
        }
        return zM11606m;
    }

    /* renamed from: h */
    public static void m11570h(Context context) throws PackageManager.NameNotFoundException {
        m11571i(context, new ExecutorC2452e(), f8958a);
    }

    /* renamed from: i */
    public static void m11571i(Context context, Executor executor, InterfaceC2527c interfaceC2527c) throws PackageManager.NameNotFoundException {
        m11572j(context, executor, interfaceC2527c, false);
    }

    /* renamed from: j */
    public static void m11572j(Context context, Executor executor, InterfaceC2527c interfaceC2527c, boolean z11) throws PackageManager.NameNotFoundException {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z12 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z11 && m11566d(packageInfo, filesDir, interfaceC2527c)) {
                context.getPackageName();
                ProfileVerifier.m11586c(context, false);
                return;
            }
            context.getPackageName();
            if (m11569g(assets, packageName, packageInfo, filesDir, name, executor, interfaceC2527c) && z11) {
                z12 = true;
            }
            ProfileVerifier.m11586c(context, z12);
        } catch (PackageManager.NameNotFoundException e11) {
            interfaceC2527c.mo11561a(7, e11);
            ProfileVerifier.m11586c(context, false);
        }
    }

    /* renamed from: k */
    public static void m11573k(Context context, Executor executor, InterfaceC2527c interfaceC2527c) throws PackageManager.NameNotFoundException, IOException {
        try {
            m11567e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            m11568f(executor, interfaceC2527c, 10, null);
        } catch (PackageManager.NameNotFoundException e11) {
            m11568f(executor, interfaceC2527c, 7, e11);
        }
    }
}
