package zg0;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: zg0.c */
/* loaded from: classes6.dex */
public final class C23410c implements Closeable {

    /* renamed from: a */
    public final FileInputStream f69783a;

    /* renamed from: b */
    public final Charset f69784b;

    /* renamed from: c */
    public byte[] f69785c;

    /* renamed from: d */
    public int f69786d;

    /* renamed from: e */
    public int f69787e;

    /* renamed from: zg0.c$a */
    public class a extends ByteArrayOutputStream {
        public a(int i11) {
            super(i11);
        }

        @Override // java.io.ByteArrayOutputStream
        public final String toString() {
            int i11 = ((ByteArrayOutputStream) this).count;
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (((ByteArrayOutputStream) this).buf[i12] == 13) {
                    i11 = i12;
                }
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i11, C23410c.this.f69784b.name());
            } catch (UnsupportedEncodingException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    public C23410c(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (!charset.equals(AbstractC23411d.f69789a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f69783a = fileInputStream;
        this.f69784b = charset;
        this.f69785c = new byte[8192];
    }

    /* renamed from: b */
    public final boolean m74119b() {
        return this.f69787e == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m74120c() {
        /*
            r8 = this;
            java.io.FileInputStream r0 = r8.f69783a
            monitor-enter(r0)
            byte[] r1 = r8.f69785c     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto La5
            int r2 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
            int r3 = r8.f69787e     // Catch: java.lang.Throwable -> L1d
            r4 = -1
            r5 = 0
            if (r2 < r3) goto L26
            java.io.FileInputStream r2 = r8.f69783a     // Catch: java.lang.Throwable -> L1d
            int r3 = r1.length     // Catch: java.lang.Throwable -> L1d
            int r1 = r2.read(r1, r5, r3)     // Catch: java.lang.Throwable -> L1d
            if (r1 == r4) goto L20
            r8.f69786d = r5     // Catch: java.lang.Throwable -> L1d
            r8.f69787e = r1     // Catch: java.lang.Throwable -> L1d
            goto L26
        L1d:
            r1 = move-exception
            goto Lad
        L20:
            java.io.EOFException r1 = new java.io.EOFException     // Catch: java.lang.Throwable -> L1d
            r1.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r1     // Catch: java.lang.Throwable -> L1d
        L26:
            int r1 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
        L28:
            int r2 = r8.f69787e     // Catch: java.lang.Throwable -> L1d
            r3 = 10
            if (r1 == r2) goto L57
            byte[] r2 = r8.f69785c     // Catch: java.lang.Throwable -> L1d
            r6 = r2[r1]     // Catch: java.lang.Throwable -> L1d
            if (r6 != r3) goto L54
            int r3 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
            if (r1 == r3) goto L41
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L1d
            r6 = 13
            if (r5 != r6) goto L41
            goto L42
        L41:
            r4 = r1
        L42:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L1d
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r8.f69784b     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L1d
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L1d
            int r1 = r1 + 1
            r8.f69786d = r1     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r5
        L54:
            int r1 = r1 + 1
            goto L28
        L57:
            zg0.c$a r1 = new zg0.c$a     // Catch: java.lang.Throwable -> L1d
            int r2 = r8.f69787e     // Catch: java.lang.Throwable -> L1d
            int r6 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
            int r2 = r2 - r6
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1d
        L63:
            byte[] r2 = r8.f69785c     // Catch: java.lang.Throwable -> L1d
            int r6 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
            int r7 = r8.f69787e     // Catch: java.lang.Throwable -> L1d
            int r7 = r7 - r6
            r1.write(r2, r6, r7)     // Catch: java.lang.Throwable -> L1d
            r8.f69787e = r4     // Catch: java.lang.Throwable -> L1d
            java.io.FileInputStream r2 = r8.f69783a     // Catch: java.lang.Throwable -> L1d
            byte[] r6 = r8.f69785c     // Catch: java.lang.Throwable -> L1d
            int r7 = r6.length     // Catch: java.lang.Throwable -> L1d
            int r2 = r2.read(r6, r5, r7)     // Catch: java.lang.Throwable -> L1d
            if (r2 == r4) goto L9f
            r8.f69786d = r5     // Catch: java.lang.Throwable -> L1d
            r8.f69787e = r2     // Catch: java.lang.Throwable -> L1d
            r2 = 0
        L7f:
            int r6 = r8.f69787e     // Catch: java.lang.Throwable -> L1d
            if (r2 == r6) goto L63
            byte[] r6 = r8.f69785c     // Catch: java.lang.Throwable -> L1d
            r7 = r6[r2]     // Catch: java.lang.Throwable -> L1d
            if (r7 != r3) goto L9c
            int r3 = r8.f69786d     // Catch: java.lang.Throwable -> L1d
            if (r2 == r3) goto L92
            int r4 = r2 - r3
            r1.write(r6, r3, r4)     // Catch: java.lang.Throwable -> L1d
        L92:
            int r2 = r2 + 1
            r8.f69786d = r2     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r1
        L9c:
            int r2 = r2 + 1
            goto L7f
        L9f:
            java.io.EOFException r1 = new java.io.EOFException     // Catch: java.lang.Throwable -> L1d
            r1.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r1     // Catch: java.lang.Throwable -> L1d
        La5:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1d
            throw r1     // Catch: java.lang.Throwable -> L1d
        Lad:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zg0.C23410c.m74120c():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f69783a) {
            try {
                if (this.f69785c != null) {
                    this.f69785c = null;
                    this.f69783a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
