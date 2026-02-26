package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.utils.ExifData;
import androidx.core.util.AbstractC1614i;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.KotlinVersion;

/* renamed from: androidx.camera.core.impl.utils.h */
/* loaded from: classes3.dex */
public final class C1109h extends FilterOutputStream {

    /* renamed from: g */
    public static final byte[] f3913g = "Exif\u0000\u0000".getBytes(C1108g.f3905e);

    /* renamed from: a */
    public final ExifData f3914a;

    /* renamed from: b */
    public final byte[] f3915b;

    /* renamed from: c */
    public final ByteBuffer f3916c;

    /* renamed from: d */
    public int f3917d;

    /* renamed from: e */
    public int f3918e;

    /* renamed from: f */
    public int f3919f;

    /* renamed from: androidx.camera.core.impl.utils.h$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m4390a(short s11) {
            return (s11 < -64 || s11 > -49 || s11 == -60 || s11 == -56 || s11 == -52) ? false : true;
        }
    }

    public C1109h(OutputStream outputStream, ExifData exifData) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f3915b = new byte[1];
        this.f3916c = ByteBuffer.allocate(4);
        this.f3917d = 0;
        this.f3914a = exifData;
    }

    /* renamed from: a */
    public final int m4388a(int i11, byte[] bArr, int i12, int i13) {
        int iMin = Math.min(i13, i11 - this.f3916c.position());
        this.f3916c.put(bArr, i12, iMin);
        return iMin;
    }

    /* renamed from: b */
    public final void m4389b(C1095b c1095b) throws IOException {
        C1110i[][] c1110iArr = ExifData.f3838i;
        int[] iArr = new int[c1110iArr.length];
        int[] iArr2 = new int[c1110iArr.length];
        for (C1110i c1110i : ExifData.f3836g) {
            for (int i11 = 0; i11 < ExifData.f3838i.length; i11++) {
                this.f3914a.m4284c(i11).remove(c1110i.f3921b);
            }
        }
        if (!this.f3914a.m4284c(1).isEmpty()) {
            this.f3914a.m4284c(0).put(ExifData.f3836g[1].f3921b, C1108g.m4383f(0L, this.f3914a.m4285d()));
        }
        if (!this.f3914a.m4284c(2).isEmpty()) {
            this.f3914a.m4284c(0).put(ExifData.f3836g[2].f3921b, C1108g.m4383f(0L, this.f3914a.m4285d()));
        }
        if (!this.f3914a.m4284c(3).isEmpty()) {
            this.f3914a.m4284c(1).put(ExifData.f3836g[3].f3921b, C1108g.m4383f(0L, this.f3914a.m4285d()));
        }
        for (int i12 = 0; i12 < ExifData.f3838i.length; i12++) {
            Iterator it = this.f3914a.m4284c(i12).entrySet().iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int iM4387j = ((C1108g) ((Map.Entry) it.next()).getValue()).m4387j();
                if (iM4387j > 4) {
                    i13 += iM4387j;
                }
            }
            iArr2[i12] = iArr2[i12] + i13;
        }
        int size = 8;
        for (int i14 = 0; i14 < ExifData.f3838i.length; i14++) {
            if (!this.f3914a.m4284c(i14).isEmpty()) {
                iArr[i14] = size;
                size += (this.f3914a.m4284c(i14).size() * 12) + 6 + iArr2[i14];
            }
        }
        int i15 = size + 8;
        if (!this.f3914a.m4284c(1).isEmpty()) {
            this.f3914a.m4284c(0).put(ExifData.f3836g[1].f3921b, C1108g.m4383f(iArr[1], this.f3914a.m4285d()));
        }
        if (!this.f3914a.m4284c(2).isEmpty()) {
            this.f3914a.m4284c(0).put(ExifData.f3836g[2].f3921b, C1108g.m4383f(iArr[2], this.f3914a.m4285d()));
        }
        if (!this.f3914a.m4284c(3).isEmpty()) {
            this.f3914a.m4284c(1).put(ExifData.f3836g[3].f3921b, C1108g.m4383f(iArr[3], this.f3914a.m4285d()));
        }
        c1095b.m4319h(i15);
        c1095b.write(f3913g);
        c1095b.m4317e(this.f3914a.m4285d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c1095b.m4314a(this.f3914a.m4285d());
        c1095b.m4319h(42);
        c1095b.m4318g(8L);
        for (int i16 = 0; i16 < ExifData.f3838i.length; i16++) {
            if (!this.f3914a.m4284c(i16).isEmpty()) {
                c1095b.m4319h(this.f3914a.m4284c(i16).size());
                int size2 = iArr[i16] + 2 + (this.f3914a.m4284c(i16).size() * 12) + 4;
                for (Map.Entry entry : this.f3914a.m4284c(i16).entrySet()) {
                    int i17 = ((C1110i) AbstractC1614i.m7169h((C1110i) ((HashMap) ExifData.C1092b.f3846f.get(i16)).get(entry.getKey()), "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).f3920a;
                    C1108g c1108g = (C1108g) entry.getValue();
                    int iM4387j2 = c1108g.m4387j();
                    c1095b.m4319h(i17);
                    c1095b.m4319h(c1108g.f3909a);
                    c1095b.m4316c(c1108g.f3910b);
                    if (iM4387j2 > 4) {
                        c1095b.m4318g(size2);
                        size2 += iM4387j2;
                    } else {
                        c1095b.write(c1108g.f3912d);
                        if (iM4387j2 < 4) {
                            while (iM4387j2 < 4) {
                                c1095b.m4315b(0);
                                iM4387j2++;
                            }
                        }
                    }
                }
                c1095b.m4318g(0L);
                Iterator it2 = this.f3914a.m4284c(i16).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((C1108g) ((Map.Entry) it2.next()).getValue()).f3912d;
                    if (bArr.length > 4) {
                        c1095b.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        c1095b.m4314a(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.C1109h.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f3915b;
        bArr[0] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
