package p168dv;

import android.util.Log;
import com.p125uc.webview.export.extension.UCExtension;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.UByte;

/* renamed from: dv.c */
/* loaded from: classes4.dex */
public class C14087c {

    /* renamed from: b */
    public ByteBuffer f41647b;

    /* renamed from: c */
    public C14086b f41648c;

    /* renamed from: a */
    public final byte[] f41646a = new byte[256];

    /* renamed from: d */
    public int f41649d = 0;

    /* renamed from: a */
    public void m49775a() {
        this.f41647b = null;
        this.f41648c = null;
    }

    /* renamed from: b */
    public final boolean m49776b() {
        return this.f41648c.f41634b != 0;
    }

    /* renamed from: c */
    public C14086b m49777c() {
        if (this.f41647b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m49776b()) {
            return this.f41648c;
        }
        m49785k();
        if (!m49776b()) {
            m49782h();
            C14086b c14086b = this.f41648c;
            if (c14086b.f41635c < 0) {
                c14086b.f41634b = 1;
            }
        }
        return this.f41648c;
    }

    /* renamed from: d */
    public final int m49778d() {
        try {
            return this.f41647b.get() & UByte.MAX_VALUE;
        } catch (Exception unused) {
            this.f41648c.f41634b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    public final void m49779e() {
        this.f41648c.f41636d.f41622a = m49788n();
        this.f41648c.f41636d.f41623b = m49788n();
        this.f41648c.f41636d.f41624c = m49788n();
        this.f41648c.f41636d.f41625d = m49788n();
        int iM49778d = m49778d();
        boolean z11 = (iM49778d & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM49778d & 7) + 1);
        C14085a c14085a = this.f41648c.f41636d;
        c14085a.f41626e = (iM49778d & 64) != 0;
        if (z11) {
            c14085a.f41632k = m49781g(iPow);
        } else {
            c14085a.f41632k = null;
        }
        this.f41648c.f41636d.f41631j = this.f41647b.position();
        m49792r();
        if (m49776b()) {
            return;
        }
        C14086b c14086b = this.f41648c;
        c14086b.f41635c++;
        c14086b.f41637e.add(c14086b.f41636d);
    }

    /* renamed from: f */
    public final void m49780f() {
        int iM49778d = m49778d();
        this.f41649d = iM49778d;
        if (iM49778d <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f41649d;
                if (i11 >= i12) {
                    return;
                }
                int i13 = i12 - i11;
                this.f41647b.get(this.f41646a, i11, i13);
                i11 += i13;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f41648c.f41634b = 1;
                return;
            }
        }
    }

    /* renamed from: g */
    public final int[] m49781g(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f41647b.get(bArr);
            iArr = new int[256];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = bArr[i13] & UByte.MAX_VALUE;
                int i15 = i13 + 2;
                int i16 = bArr[i13 + 1] & UByte.MAX_VALUE;
                i13 += 3;
                int i17 = i12 + 1;
                iArr[i12] = (i16 << 8) | (i14 << 16) | UCExtension.EXTEND_INPUT_TYPE_MASK | (bArr[i15] & UByte.MAX_VALUE);
                i12 = i17;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f41648c.f41634b = 1;
            return iArr;
        }
    }

    /* renamed from: h */
    public final void m49782h() {
        m49783i(Integer.MAX_VALUE);
    }

    /* renamed from: i */
    public final void m49783i(int i11) {
        boolean z11 = false;
        while (!z11 && !m49776b() && this.f41648c.f41635c <= i11) {
            int iM49778d = m49778d();
            if (iM49778d == 33) {
                int iM49778d2 = m49778d();
                if (iM49778d2 == 1) {
                    m49791q();
                } else if (iM49778d2 == 249) {
                    this.f41648c.f41636d = new C14085a();
                    m49784j();
                } else if (iM49778d2 == 254) {
                    m49791q();
                } else if (iM49778d2 != 255) {
                    m49791q();
                } else {
                    m49780f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i12 = 0; i12 < 11; i12++) {
                        sb2.append((char) this.f41646a[i12]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m49787m();
                    } else {
                        m49791q();
                    }
                }
            } else if (iM49778d == 44) {
                C14086b c14086b = this.f41648c;
                if (c14086b.f41636d == null) {
                    c14086b.f41636d = new C14085a();
                }
                m49779e();
            } else if (iM49778d != 59) {
                this.f41648c.f41634b = 1;
            } else {
                z11 = true;
            }
        }
    }

    /* renamed from: j */
    public final void m49784j() {
        m49778d();
        int iM49778d = m49778d();
        C14085a c14085a = this.f41648c.f41636d;
        int i11 = (iM49778d & 28) >> 2;
        c14085a.f41628g = i11;
        if (i11 == 0) {
            c14085a.f41628g = 1;
        }
        c14085a.f41627f = (iM49778d & 1) != 0;
        int iM49788n = m49788n();
        if (iM49788n < 2) {
            iM49788n = 10;
        }
        C14085a c14085a2 = this.f41648c.f41636d;
        c14085a2.f41630i = iM49788n * 10;
        c14085a2.f41629h = m49778d();
        m49778d();
    }

    /* renamed from: k */
    public final void m49785k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 6; i11++) {
            sb2.append((char) m49778d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f41648c.f41634b = 1;
            return;
        }
        m49786l();
        if (!this.f41648c.f41640h || m49776b()) {
            return;
        }
        C14086b c14086b = this.f41648c;
        c14086b.f41633a = m49781g(c14086b.f41641i);
        C14086b c14086b2 = this.f41648c;
        c14086b2.f41644l = c14086b2.f41633a[c14086b2.f41642j];
    }

    /* renamed from: l */
    public final void m49786l() {
        this.f41648c.f41638f = m49788n();
        this.f41648c.f41639g = m49788n();
        int iM49778d = m49778d();
        C14086b c14086b = this.f41648c;
        c14086b.f41640h = (iM49778d & 128) != 0;
        c14086b.f41641i = (int) Math.pow(2.0d, (iM49778d & 7) + 1);
        this.f41648c.f41642j = m49778d();
        this.f41648c.f41643k = m49778d();
    }

    /* renamed from: m */
    public final void m49787m() {
        do {
            m49780f();
            byte[] bArr = this.f41646a;
            if (bArr[0] == 1) {
                this.f41648c.f41645m = ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE);
            }
            if (this.f41649d <= 0) {
                return;
            }
        } while (!m49776b());
    }

    /* renamed from: n */
    public final int m49788n() {
        return this.f41647b.getShort();
    }

    /* renamed from: o */
    public final void m49789o() {
        this.f41647b = null;
        Arrays.fill(this.f41646a, (byte) 0);
        this.f41648c = new C14086b();
        this.f41649d = 0;
    }

    /* renamed from: p */
    public C14087c m49790p(ByteBuffer byteBuffer) {
        m49789o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f41647b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f41647b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: q */
    public final void m49791q() {
        int iM49778d;
        do {
            iM49778d = m49778d();
            this.f41647b.position(Math.min(this.f41647b.position() + iM49778d, this.f41647b.limit()));
        } while (iM49778d > 0);
    }

    /* renamed from: r */
    public final void m49792r() {
        m49778d();
        m49791q();
    }
}
