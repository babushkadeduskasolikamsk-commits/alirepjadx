package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;

/* renamed from: androidx.profileinstaller.a */
/* loaded from: classes3.dex */
public abstract class AbstractC2533a {

    /* renamed from: androidx.profileinstaller.a$a */
    public static class a {
        /* renamed from: a */
        public static File m11592a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* renamed from: androidx.profileinstaller.a$b */
    public static class b {
        /* renamed from: a */
        public static File m11593a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    /* renamed from: a */
    public static boolean m11590a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z11 = true;
        for (File file2 : fileArrListFiles) {
            z11 = m11590a(file2) && z11;
        }
        return z11;
    }

    /* renamed from: b */
    public static void m11591b(Context context, ProfileInstallReceiver.C2524a c2524a) {
        int i11 = Build.VERSION.SDK_INT;
        if (m11590a(i11 >= 24 ? b.m11593a(context) : i11 >= 23 ? a.m11592a(context) : context.getCacheDir())) {
            c2524a.mo11561a(14, null);
        } else {
            c2524a.mo11561a(15, null);
        }
    }
}
