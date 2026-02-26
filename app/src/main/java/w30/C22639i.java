package w30;

import com.adjust.sdk.Constants;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import t30.C21734g;
import w30.C22638h;

/* renamed from: w30.i */
/* loaded from: classes.dex */
public class C22639i implements InterfaceC22634d {

    /* renamed from: d */
    public static final Charset f67307d = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final File f67308a;

    /* renamed from: b */
    public final int f67309b;

    /* renamed from: c */
    public C22638h f67310c;

    /* renamed from: w30.i$a */
    public class a implements C22638h.d {

        /* renamed from: a */
        public final /* synthetic */ byte[] f67311a;

        /* renamed from: b */
        public final /* synthetic */ int[] f67312b;

        public a(byte[] bArr, int[] iArr) {
            this.f67311a = bArr;
            this.f67312b = iArr;
        }

        @Override // w30.C22638h.d
        /* renamed from: a */
        public void mo72128a(InputStream inputStream, int i11) throws IOException {
            try {
                inputStream.read(this.f67311a, this.f67312b[0], i11);
                int[] iArr = this.f67312b;
                iArr[0] = iArr[0] + i11;
            } finally {
                inputStream.close();
            }
        }
    }

    /* renamed from: w30.i$b */
    public static class b {

        /* renamed from: a */
        public final byte[] f67314a;

        /* renamed from: b */
        public final int f67315b;

        public b(byte[] bArr, int i11) {
            this.f67314a = bArr;
            this.f67315b = i11;
        }
    }

    public C22639i(File file, int i11) {
        this.f67308a = file;
        this.f67309b = i11;
    }

    @Override // w30.InterfaceC22634d
    /* renamed from: a */
    public void mo72065a() throws IOException {
        CommonUtils.m43121f(this.f67310c, "There was a problem closing the Crashlytics log file.");
        this.f67310c = null;
    }

    @Override // w30.InterfaceC22634d
    /* renamed from: b */
    public String mo72066b() {
        byte[] bArrMo72067c = mo72067c();
        if (bArrMo72067c != null) {
            return new String(bArrMo72067c, f67307d);
        }
        return null;
    }

    @Override // w30.InterfaceC22634d
    /* renamed from: c */
    public byte[] mo72067c() {
        b bVarM72130g = m72130g();
        if (bVarM72130g == null) {
            return null;
        }
        int i11 = bVarM72130g.f67315b;
        byte[] bArr = new byte[i11];
        System.arraycopy(bVarM72130g.f67314a, 0, bArr, 0, i11);
        return bArr;
    }

    @Override // w30.InterfaceC22634d
    /* renamed from: d */
    public void mo72068d() throws IOException {
        mo72065a();
        this.f67308a.delete();
    }

    @Override // w30.InterfaceC22634d
    /* renamed from: e */
    public void mo72069e(long j11, String str) {
        m72131h();
        m72129f(j11, str);
    }

    /* renamed from: f */
    public final void m72129f(long j11, String str) {
        if (this.f67310c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i11 = this.f67309b / 4;
            if (str.length() > i11) {
                str = "..." + str.substring(str.length() - i11);
            }
            this.f67310c.m72120g(String.format(Locale.US, "%d %s%n", Long.valueOf(j11), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f67307d));
            while (!this.f67310c.m72126n() && this.f67310c.m72119d0() > this.f67309b) {
                this.f67310c.m72115N();
            }
        } catch (IOException e11) {
            C21734g.m69545f().m69550e("There was a problem writing to the Crashlytics log.", e11);
        }
    }

    /* renamed from: g */
    public final b m72130g() {
        if (!this.f67308a.exists()) {
            return null;
        }
        m72131h();
        C22638h c22638h = this.f67310c;
        if (c22638h == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[c22638h.m72119d0()];
        try {
            this.f67310c.m72125k(new a(bArr, iArr));
        } catch (IOException e11) {
            C21734g.m69545f().m69550e("A problem occurred while reading the Crashlytics log file.", e11);
        }
        return new b(bArr, iArr[0]);
    }

    /* renamed from: h */
    public final void m72131h() {
        if (this.f67310c == null) {
            try {
                this.f67310c = new C22638h(this.f67308a);
            } catch (IOException e11) {
                C21734g.m69545f().m69550e("Could not open log file: " + this.f67308a, e11);
            }
        }
    }
}
