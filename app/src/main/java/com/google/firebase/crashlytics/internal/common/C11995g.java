package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.google.firebase.crashlytics.internal.common.g */
/* loaded from: classes5.dex */
public class C11995g implements InterfaceC12006l0 {

    /* renamed from: a */
    public final byte[] f36244a;

    /* renamed from: b */
    public final String f36245b;

    /* renamed from: c */
    public final String f36246c;

    public C11995g(String str, String str2, byte[] bArr) {
        this.f36245b = str;
        this.f36246c = str2;
        this.f36244a = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: a */
    public CrashlyticsReport.FilesPayload.File mo43207a() throws IOException {
        byte[] bArrM43210d = m43210d();
        if (bArrM43210d == null) {
            return null;
        }
        return CrashlyticsReport.FilesPayload.File.builder().setContents(bArrM43210d).setFilename(this.f36245b).build();
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: b */
    public String mo43208b() {
        return this.f36246c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12006l0
    /* renamed from: c */
    public InputStream mo43209c() {
        if (m43211e()) {
            return null;
        }
        return new ByteArrayInputStream(this.f36244a);
    }

    /* renamed from: d */
    public final byte[] m43210d() throws IOException {
        if (m43211e()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f36244a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public final boolean m43211e() {
        byte[] bArr = this.f36244a;
        return bArr == null || bArr.length == 0;
    }
}
