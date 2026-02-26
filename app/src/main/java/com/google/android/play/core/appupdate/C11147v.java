package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* renamed from: com.google.android.play.core.appupdate.v */
/* loaded from: classes5.dex */
public final class C11147v {

    /* renamed from: a */
    public final Context f34817a;

    public C11147v(Context context) {
        this.f34817a = context;
    }

    /* renamed from: b */
    public static long m40418b(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jM40418b = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jM40418b += m40418b(file2);
            }
        }
        return jM40418b;
    }

    /* renamed from: a */
    public final long m40419a() {
        return m40418b(new File(this.f34817a.getFilesDir(), "assetpacks"));
    }
}
