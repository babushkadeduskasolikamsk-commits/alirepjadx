package a00;

import android.util.Log;

/* renamed from: a00.g0 */
/* loaded from: classes5.dex */
public class C0020g0 {

    /* renamed from: e */
    public static final C0020g0 f32e = new C0020g0(true, 3, 1, null, null, -1);

    /* renamed from: a */
    public final boolean f33a;

    /* renamed from: b */
    public final String f34b;

    /* renamed from: c */
    public final Throwable f35c;

    /* renamed from: d */
    public final int f36d;

    public C0020g0(boolean z11, int i11, int i12, String str, Throwable th2, long j11) {
        this.f33a = z11;
        this.f36d = i11;
        this.f34b = str;
        this.f35c = th2;
    }

    /* renamed from: b */
    public static C0020g0 m60b() {
        return f32e;
    }

    /* renamed from: c */
    public static C0020g0 m61c(String str) {
        return new C0020g0(false, 1, 5, str, null, -1L);
    }

    /* renamed from: d */
    public static C0020g0 m62d(String str, Throwable th2) {
        return new C0020g0(false, 1, 5, str, th2, -1L);
    }

    /* renamed from: f */
    public static C0020g0 m63f(int i11, long j11) {
        return new C0020g0(true, i11, 1, null, null, j11);
    }

    /* renamed from: g */
    public static C0020g0 m64g(int i11, int i12, String str, Throwable th2) {
        return new C0020g0(false, i11, i12, str, th2, -1L);
    }

    /* renamed from: a */
    public String mo45a() {
        return this.f34b;
    }

    /* renamed from: e */
    public final void m65e() {
        if (this.f33a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f35c != null) {
            mo45a();
        } else {
            mo45a();
        }
    }

    public /* synthetic */ C0020g0(boolean z11, int i11, int i12, String str, Throwable th2, long j11, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
