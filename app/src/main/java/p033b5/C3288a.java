package p033b5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: b5.a */
/* loaded from: classes3.dex */
public class C3288a implements Comparable {

    /* renamed from: a */
    public final byte[] f11694a;

    /* renamed from: b */
    public int f11695b;

    /* renamed from: c */
    public int f11696c;

    public C3288a(byte[] bArr, int i11) {
        bArr = bArr == null ? new byte[i11] : bArr;
        this.f11694a = bArr;
        this.f11695b = bArr.length;
        this.f11696c = i11;
    }

    /* renamed from: b */
    public static C3288a m14930b(int i11) {
        return new C3288a(null, i11);
    }

    /* renamed from: k */
    public static C3288a m14931k(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m14932l(bArr, bArr.length);
    }

    /* renamed from: l */
    public static C3288a m14932l(byte[] bArr, int i11) {
        if (bArr == null || i11 < 0 || i11 > bArr.length) {
            return null;
        }
        return new C3288a(bArr, i11);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C3288a c3288a) {
        int i11 = this.f11695b;
        int i12 = c3288a.f11695b;
        if (i11 != i12) {
            return i11 - i12;
        }
        if (this.f11694a == null) {
            return -1;
        }
        if (c3288a.f11694a == null) {
            return 1;
        }
        return hashCode() - c3288a.hashCode();
    }

    /* renamed from: c */
    public byte[] m14934c() {
        return this.f11694a;
    }

    /* renamed from: e */
    public int m14935e() {
        return this.f11696c;
    }

    /* renamed from: i */
    public int m14936i(InputStream inputStream) throws IOException {
        int i11 = inputStream.read(this.f11694a, 0, this.f11695b);
        this.f11696c = i11 != -1 ? i11 : 0;
        return i11;
    }

    /* renamed from: j */
    public void m14937j() {
        if (this.f11695b == 0) {
            return;
        }
        C3289b.m14939a().m14940b(this);
    }

    /* renamed from: m */
    public void m14938m(OutputStream outputStream) throws IOException {
        outputStream.write(this.f11694a, 0, this.f11696c);
    }
}
