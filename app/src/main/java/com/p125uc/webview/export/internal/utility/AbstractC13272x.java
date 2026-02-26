package com.p125uc.webview.export.internal.utility;

import com.p125uc.webview.export.cyclone.UCCyclone;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: com.uc.webview.export.internal.utility.x */
/* loaded from: classes5.dex */
abstract class AbstractC13272x {
    /* renamed from: a */
    public static void m47432a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* renamed from: a */
    public static long m47431a(ByteBuffer byteBuffer, int i11) {
        return byteBuffer.getInt(i11) & 4294967295L;
    }

    /* renamed from: a */
    public static boolean m47433a(String str) throws Exception {
        int iIndexOf;
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        int i11 = 0;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    UCCyclone.close(zipInputStream);
                    return false;
                }
                int i12 = i11 + 1;
                if (i11 <= 1024) {
                    String name = nextEntry.getName();
                    if (!name.contains("../")) {
                        if (name.contains("META-INF") && name.endsWith(".SF")) {
                            byte[] bArr = new byte[16384];
                            StringBuilder sb2 = new StringBuilder();
                            int i13 = 0;
                            while (true) {
                                int i14 = zipInputStream.read(bArr, 0, 16384);
                                if (i14 == -1) {
                                    if (sb2.toString().indexOf("X-Android-APK-Signed") < 0 || (r1.indexOf(Integer.toString(2), r2 + 20) - r2) - 20 < 0 || iIndexOf >= 5) {
                                        UCCyclone.close(zipInputStream);
                                        return false;
                                    }
                                    UCCyclone.close(zipInputStream);
                                    return true;
                                }
                                i13 += i14;
                                if (i13 <= 4194304) {
                                    sb2.append(new String(bArr, 0, i14));
                                } else {
                                    throw new IOException("Zip contents is too big.");
                                }
                            }
                        } else {
                            i11 = i12;
                        }
                    } else {
                        throw new IOException("unsecurity zipfile!");
                    }
                } else {
                    throw new IOException("Too many files in zip");
                }
            } catch (Throwable th2) {
                UCCyclone.close(zipInputStream);
                throw th2;
            }
        }
    }
}
