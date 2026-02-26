package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.google.firebase.crashlytics.internal.common.g0 */
/* loaded from: classes5.dex */
public class C11996g0 implements InterfaceC12006l0 {

    /* renamed from: a */
    public final File f36247a;

    /* renamed from: b */
    public final String f36248b;

    /* renamed from: c */
    public final String f36249c;

    public C11996g0(String str, String str2, File file) {
        this.f36248b = str;
        this.f36249c = str2;
        this.f36247a = file;
    }

    /* renamed from: d */
    private byte[] m43212d() throws IOException {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamMo43209c = mo43209c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamMo43209c == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamMo43209c != null) {
                            inputStreamMo43209c.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i11 = inputStreamMo43209c.read(bArr);
                            if (i11 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamMo43209c.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i11);
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: a */
    public CrashlyticsReport.FilesPayload.File mo43207a() throws IOException {
        byte[] bArrM43212d = m43212d();
        if (bArrM43212d != null) {
            return CrashlyticsReport.FilesPayload.File.builder().setContents(bArrM43212d).setFilename(this.f36248b).build();
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: b */
    public String mo43208b() {
        return this.f36249c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: c */
    public InputStream mo43209c() {
        if (this.f36247a.exists() && this.f36247a.isFile()) {
            try {
                return new FileInputStream(this.f36247a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
