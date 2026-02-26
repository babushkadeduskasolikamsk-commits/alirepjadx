package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.ProfileInstaller;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import p764y.C23082f;

/* renamed from: androidx.profileinstaller.c */
/* loaded from: classes3.dex */
public class C2535c {

    /* renamed from: a */
    public final AssetManager f8973a;

    /* renamed from: b */
    public final Executor f8974b;

    /* renamed from: c */
    public final ProfileInstaller.InterfaceC2527c f8975c;

    /* renamed from: e */
    public final File f8977e;

    /* renamed from: f */
    public final String f8978f;

    /* renamed from: g */
    public final String f8979g;

    /* renamed from: h */
    public final String f8980h;

    /* renamed from: j */
    public C2536d[] f8982j;

    /* renamed from: k */
    public byte[] f8983k;

    /* renamed from: i */
    public boolean f8981i = false;

    /* renamed from: d */
    public final byte[] f8976d = m11595d();

    public C2535c(AssetManager assetManager, Executor executor, ProfileInstaller.InterfaceC2527c interfaceC2527c, String str, String str2, String str3, File file) {
        this.f8973a = assetManager;
        this.f8974b = executor;
        this.f8975c = interfaceC2527c;
        this.f8978f = str;
        this.f8979g = str2;
        this.f8980h = str3;
        this.f8977e = file;
    }

    /* renamed from: d */
    public static byte[] m11595d() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 24 || i11 > 34) {
            return null;
        }
        switch (i11) {
            case 24:
            case 25:
                return AbstractC2544l.f9007e;
            case 26:
                return AbstractC2544l.f9006d;
            case C16177c9.f47433J /* 27 */:
                return AbstractC2544l.f9005c;
            case 28:
            case C16177c9.f47434K /* 29 */:
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                return AbstractC2544l.f9004b;
            case 31:
            case 32:
            case 33:
            case 34:
                return AbstractC2544l.f9003a;
            default:
                return null;
        }
    }

    /* renamed from: j */
    public static boolean m11596j() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 24 || i11 > 34) {
            return false;
        }
        if (i11 != 24 && i11 != 25) {
            switch (i11) {
                case 31:
                case 32:
                case 33:
                case 34:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final C2535c m11597b(C2536d[] c2536dArr, byte[] bArr) throws IOException {
        InputStream inputStreamM11601g;
        try {
            inputStreamM11601g = m11601g(this.f8973a, this.f8980h);
        } catch (FileNotFoundException e11) {
            this.f8975c.mo11561a(9, e11);
        } catch (IOException e12) {
            this.f8975c.mo11561a(7, e12);
        } catch (IllegalStateException e13) {
            this.f8982j = null;
            this.f8975c.mo11561a(8, e13);
        }
        if (inputStreamM11601g == null) {
            if (inputStreamM11601g != null) {
                inputStreamM11601g.close();
            }
            return null;
        }
        try {
            this.f8982j = AbstractC2543k.m11656q(inputStreamM11601g, AbstractC2543k.m11654o(inputStreamM11601g, AbstractC2543k.f9002b), bArr, c2536dArr);
            inputStreamM11601g.close();
            return this;
        } catch (Throwable th2) {
            try {
                inputStreamM11601g.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public final void m11598c() {
        if (!this.f8981i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* renamed from: e */
    public boolean m11599e() throws IOException {
        if (this.f8976d == null) {
            m11604k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f8977e.exists()) {
            try {
                this.f8977e.createNewFile();
            } catch (IOException unused) {
                m11604k(4, null);
                return false;
            }
        } else if (!this.f8977e.canWrite()) {
            m11604k(4, null);
            return false;
        }
        this.f8981i = true;
        return true;
    }

    /* renamed from: f */
    public final InputStream m11600f(AssetManager assetManager) {
        try {
            return m11601g(assetManager, this.f8979g);
        } catch (FileNotFoundException e11) {
            this.f8975c.mo11561a(6, e11);
            return null;
        } catch (IOException e12) {
            this.f8975c.mo11561a(7, e12);
            return null;
        }
    }

    /* renamed from: g */
    public final InputStream m11601g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e11) {
            String message = e11.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f8975c.mo11562b(5, null);
            }
            return null;
        }
    }

    /* renamed from: h */
    public C2535c m11602h() {
        C2535c c2535cM11597b;
        m11598c();
        if (this.f8976d != null) {
            InputStream inputStreamM11600f = m11600f(this.f8973a);
            if (inputStreamM11600f != null) {
                this.f8982j = m11603i(inputStreamM11600f);
            }
            C2536d[] c2536dArr = this.f8982j;
            if (c2536dArr != null && m11596j() && (c2535cM11597b = m11597b(c2536dArr, this.f8976d)) != null) {
                return c2535cM11597b;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final C2536d[] m11603i(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    C2536d[] c2536dArrM11662w = AbstractC2543k.m11662w(inputStream, AbstractC2543k.m11654o(inputStream, AbstractC2543k.f9001a), this.f8978f);
                    try {
                        inputStream.close();
                        return c2536dArrM11662w;
                    } catch (IOException e11) {
                        this.f8975c.mo11561a(7, e11);
                        return c2536dArrM11662w;
                    }
                } catch (IOException e12) {
                    this.f8975c.mo11561a(7, e12);
                    return null;
                }
            } catch (IllegalStateException e13) {
                this.f8975c.mo11561a(8, e13);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f8975c.mo11561a(7, e14);
            }
        }
    }

    /* renamed from: k */
    public final void m11604k(final int i11, final Object obj) {
        this.f8974b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f8970a.f8975c.mo11561a(i11, obj);
            }
        });
    }

    /* renamed from: l */
    public C2535c m11605l() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        C2536d[] c2536dArr = this.f8982j;
        byte[] bArr = this.f8976d;
        if (c2536dArr != null && bArr != null) {
            m11598c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e11) {
                this.f8975c.mo11561a(7, e11);
            } catch (IllegalStateException e12) {
                this.f8975c.mo11561a(8, e12);
            }
            try {
                AbstractC2543k.m11629E(byteArrayOutputStream, bArr);
                if (!AbstractC2543k.m11626B(byteArrayOutputStream, bArr, c2536dArr)) {
                    this.f8975c.mo11561a(5, null);
                    this.f8982j = null;
                    byteArrayOutputStream.close();
                    return this;
                }
                this.f8983k = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                this.f8982j = null;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        return this;
    }

    /* renamed from: m */
    public boolean m11606m() {
        byte[] bArr = this.f8983k;
        if (bArr == null) {
            return false;
        }
        m11598c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f8977e);
                    try {
                        AbstractC2537e.m11618l(byteArrayInputStream, fileOutputStream);
                        m11604k(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e11) {
                m11604k(6, e11);
                return false;
            } catch (IOException e12) {
                m11604k(7, e12);
                return false;
            }
        } finally {
            this.f8983k = null;
            this.f8982j = null;
        }
    }
}
