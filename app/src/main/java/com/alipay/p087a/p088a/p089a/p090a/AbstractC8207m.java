package com.alipay.p087a.p088a.p089a.p090a;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;

/* renamed from: com.alipay.a.a.a.a.m */
/* loaded from: classes4.dex */
public abstract class AbstractC8207m {
    /* renamed from: a */
    public static void m30929a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                Log.e("IOUtil", "", e11);
            }
        }
    }
}
