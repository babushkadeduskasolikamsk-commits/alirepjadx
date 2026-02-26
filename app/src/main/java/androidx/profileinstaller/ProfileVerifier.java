package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.C1426b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public abstract class ProfileVerifier {

    /* renamed from: a */
    public static final C1426b f8960a = C1426b.m5640w();

    /* renamed from: b */
    public static final Object f8961b = new Object();

    /* renamed from: c */
    public static CompilationStatus f8962c = null;

    public static class CompilationStatus {

        /* renamed from: a */
        public final int f8963a;

        /* renamed from: b */
        public final boolean f8964b;

        /* renamed from: c */
        public final boolean f8965c;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes3.dex */
        public @interface ResultCode {
        }

        public CompilationStatus(int i11, boolean z11, boolean z12) {
            this.f8963a = i11;
            this.f8965c = z12;
            this.f8964b = z11;
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileVerifier$a */
    public static class C2531a {
        /* renamed from: a */
        public static PackageInfo m11587a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileVerifier$b */
    public static class C2532b {

        /* renamed from: a */
        public final int f8966a;

        /* renamed from: b */
        public final int f8967b;

        /* renamed from: c */
        public final long f8968c;

        /* renamed from: d */
        public final long f8969d;

        public C2532b(int i11, int i12, long j11, long j12) {
            this.f8966a = i11;
            this.f8967b = i12;
            this.f8968c = j11;
            this.f8969d = j12;
        }

        /* renamed from: a */
        public static C2532b m11588a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                C2532b c2532b = new C2532b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return c2532b;
            } finally {
            }
        }

        /* renamed from: b */
        public void m11589b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f8966a);
                dataOutputStream.writeInt(this.f8967b);
                dataOutputStream.writeLong(this.f8968c);
                dataOutputStream.writeLong(this.f8969d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof C2532b)) {
                C2532b c2532b = (C2532b) obj;
                if (this.f8967b == c2532b.f8967b && this.f8968c == c2532b.f8968c && this.f8966a == c2532b.f8966a && this.f8969d == c2532b.f8969d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f8967b), Long.valueOf(this.f8968c), Integer.valueOf(this.f8966a), Long.valueOf(this.f8969d));
        }
    }

    /* renamed from: a */
    public static long m11584a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? C2531a.m11587a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static CompilationStatus m11585b(int i11, boolean z11, boolean z12) {
        CompilationStatus compilationStatus = new CompilationStatus(i11, z11, z12);
        f8962c = compilationStatus;
        f8960a.mo5618s(compilationStatus);
        return f8962c;
    }

    /* renamed from: c */
    public static CompilationStatus m11586c(Context context, boolean z11) {
        C2532b c2532bM11588a;
        int i11;
        CompilationStatus compilationStatus;
        if (!z11 && (compilationStatus = f8962c) != null) {
            return compilationStatus;
        }
        synchronized (f8961b) {
            if (!z11) {
                try {
                    CompilationStatus compilationStatus2 = f8962c;
                    if (compilationStatus2 != null) {
                        return compilationStatus2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int i12 = Build.VERSION.SDK_INT;
            int i13 = 0;
            if (i12 >= 28 && i12 != 30) {
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                boolean z12 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z13 = file2.exists() && length2 > 0;
                try {
                    long jM11584a = m11584a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            c2532bM11588a = C2532b.m11588a(file3);
                        } catch (IOException unused) {
                            return m11585b(131072, z12, z13);
                        }
                    } else {
                        c2532bM11588a = null;
                    }
                    if (c2532bM11588a != null && c2532bM11588a.f8968c == jM11584a && (i11 = c2532bM11588a.f8967b) != 2) {
                        i13 = i11;
                    } else if (z12) {
                        i13 = 1;
                    } else if (z13) {
                        i13 = 2;
                    }
                    if (z11 && z13 && i13 != 1) {
                        i13 = 2;
                    }
                    int i14 = (c2532bM11588a == null || c2532bM11588a.f8967b != 2 || i13 != 1 || length >= c2532bM11588a.f8969d) ? i13 : 3;
                    C2532b c2532b = new C2532b(1, i14, jM11584a, length2);
                    if (c2532bM11588a == null || !c2532bM11588a.equals(c2532b)) {
                        try {
                            c2532b.m11589b(file3);
                        } catch (IOException unused2) {
                            i14 = 196608;
                        }
                    }
                    return m11585b(i14, z12, z13);
                } catch (PackageManager.NameNotFoundException unused3) {
                    return m11585b(65536, z12, z13);
                }
            }
            return m11585b(262144, false, false);
        }
    }
}
