package androidx.fragment.app;

import java.io.Writer;

/* renamed from: androidx.fragment.app.t0 */
/* loaded from: classes3.dex */
public final class C2087t0 extends Writer {

    /* renamed from: a */
    public final String f7601a;

    /* renamed from: b */
    public StringBuilder f7602b = new StringBuilder(128);

    public C2087t0(String str) {
        this.f7601a = str;
    }

    /* renamed from: a */
    public final void m10105a() {
        if (this.f7602b.length() > 0) {
            this.f7602b.toString();
            StringBuilder sb2 = this.f7602b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m10105a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m10105a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            char c11 = cArr[i11 + i13];
            if (c11 == '\n') {
                m10105a();
            } else {
                this.f7602b.append(c11);
            }
        }
    }
}
