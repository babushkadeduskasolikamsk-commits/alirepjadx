package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.google.firebase.crashlytics.internal.common.m0 */
/* loaded from: classes5.dex */
public abstract class AbstractC12008m0 {
    /* renamed from: a */
    public static void m43251a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i11 = inputStream.read(bArr);
                    if (i11 <= 0) {
                        gZIPOutputStream2.finish();
                        CommonUtils.m43122g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i11);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = gZIPOutputStream2;
                    CommonUtils.m43122g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public static void m43252b(File file, List list) throws IOException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC12006l0 interfaceC12006l0 = (InterfaceC12006l0) it.next();
            InputStream inputStreamMo43209c = null;
            try {
                inputStreamMo43209c = interfaceC12006l0.mo43209c();
                if (inputStreamMo43209c != null) {
                    m43251a(inputStreamMo43209c, new File(file, interfaceC12006l0.mo43208b()));
                }
            } catch (IOException unused) {
            } catch (Throwable th2) {
                CommonUtils.m43122g(null);
                throw th2;
            }
            CommonUtils.m43122g(inputStreamMo43209c);
        }
    }
}
