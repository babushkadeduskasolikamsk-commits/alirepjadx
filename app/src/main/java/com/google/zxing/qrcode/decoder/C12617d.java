package com.google.zxing.qrcode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;
import kotlin.UByte;
import r50.C20666b;
import r50.C20668d;
import t50.C21768a;
import t50.C21770c;

/* renamed from: com.google.zxing.qrcode.decoder.d */
/* loaded from: classes5.dex */
public final class C12617d {

    /* renamed from: a */
    public final C21770c f37774a = new C21770c(C21768a.f64193l);

    /* renamed from: a */
    public final void m45767a(byte[] bArr, int i11) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & UByte.MAX_VALUE;
        }
        try {
            this.f37774a.m69620a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: b */
    public final C20668d m45768b(C12614a c12614a, Map map) throws ChecksumException, FormatException {
        C12620g c12620gM45753e = c12614a.m45753e();
        ErrorCorrectionLevel errorCorrectionLevelM45774d = c12614a.m45752d().m45774d();
        C12615b[] c12615bArrM45756b = C12615b.m45756b(c12614a.m45751c(), c12620gM45753e, errorCorrectionLevelM45774d);
        int iM45758c = 0;
        for (C12615b c12615b : c12615bArrM45756b) {
            iM45758c += c12615b.m45758c();
        }
        byte[] bArr = new byte[iM45758c];
        int i11 = 0;
        for (C12615b c12615b2 : c12615bArrM45756b) {
            byte[] bArrM45757a = c12615b2.m45757a();
            int iM45758c2 = c12615b2.m45758c();
            m45767a(bArrM45757a, iM45758c2);
            int i12 = 0;
            while (i12 < iM45758c2) {
                bArr[i11] = bArrM45757a[i12];
                i12++;
                i11++;
            }
        }
        return AbstractC12616c.m45759a(bArr, c12620gM45753e, errorCorrectionLevelM45774d, map);
    }

    /* renamed from: c */
    public C20668d m45769c(C20666b c20666b, Map map) throws ChecksumException, FormatException {
        ChecksumException e11;
        C12614a c12614a = new C12614a(c20666b);
        FormatException formatException = null;
        try {
            return m45768b(c12614a, map);
        } catch (ChecksumException e12) {
            e11 = e12;
            try {
                c12614a.m45754f();
                c12614a.m45755g(true);
                c12614a.m45753e();
                c12614a.m45752d();
                c12614a.m45750b();
                C20668d c20668dM45768b = m45768b(c12614a, map);
                c20668dM45768b.m66146i(new C12619f(true));
                return c20668dM45768b;
            } catch (ChecksumException | FormatException unused) {
                if (formatException != null) {
                    throw formatException;
                }
                throw e11;
            }
        } catch (FormatException e13) {
            e11 = null;
            formatException = e13;
            c12614a.m45754f();
            c12614a.m45755g(true);
            c12614a.m45753e();
            c12614a.m45752d();
            c12614a.m45750b();
            C20668d c20668dM45768b2 = m45768b(c12614a, map);
            c20668dM45768b2.m66146i(new C12619f(true));
            return c20668dM45768b2;
        }
    }
}
