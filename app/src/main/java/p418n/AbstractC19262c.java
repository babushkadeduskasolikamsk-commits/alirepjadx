package p418n;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import p235g0.AbstractC14671l;

/* renamed from: n.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19262c {

    /* renamed from: a */
    public static String f56413a;

    /* renamed from: a */
    public static void m61832a(File file, ArrayList arrayList) {
        if (!file.isDirectory()) {
            arrayList.add(file.getAbsolutePath());
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            m61832a(file2, arrayList);
        }
    }

    /* renamed from: b */
    public static ArrayList m61833b(File file) {
        AbstractC14671l.m51727i("WVFileUtils", file.getPath());
        ArrayList arrayList = new ArrayList();
        m61832a(file, arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static Uri m61834c(Context context, File file) {
        if (file != null && context != null) {
            try {
                if (context.getApplicationInfo().targetSdkVersion < 24 || Build.VERSION.SDK_INT < 24) {
                    return Uri.fromFile(file);
                }
                String str = f56413a;
                if (TextUtils.isEmpty(str)) {
                    str = context.getPackageName() + ".interactProvider";
                }
                return FileProvider.getUriForFile(context, str, file);
            } catch (Throwable th2) {
                AbstractC14671l.m51739u("WVUtils", "Failed to get file uri:" + th2.getMessage());
            }
        }
        return null;
    }
}
