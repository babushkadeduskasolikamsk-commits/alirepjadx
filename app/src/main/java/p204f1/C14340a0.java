package p204f1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.C1107f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import p315j$.util.Objects;
import p379l1.C18830c;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.a0 */
/* loaded from: classes3.dex */
public class C14340a0 implements InterfaceC19333x {

    /* renamed from: f1.a0$a */
    public static abstract class a {
        /* renamed from: c */
        public static a m50587c(AbstractC19334y abstractC19334y, ImageCapture.C0941g c0941g) {
            return new C14348d(abstractC19334y, c0941g);
        }

        /* renamed from: a */
        public abstract ImageCapture.C0941g mo50588a();

        /* renamed from: b */
        public abstract AbstractC19334y mo50589b();
    }

    /* renamed from: b */
    public static Uri m50572b(File file, File file2) throws ImageCaptureException {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new ImageCaptureException(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    /* renamed from: c */
    public static Uri m50573c(File file, ImageCapture.C0941g c0941g) throws Throwable {
        ContentResolver contentResolverM3648a = c0941g.m3648a();
        Objects.requireNonNull(contentResolverM3648a);
        ContentValues contentValues = c0941g.m3649b() != null ? new ContentValues(c0941g.m3649b()) : new ContentValues();
        m50582l(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverM3648a.insert(c0941g.m3653f(), contentValues);
                try {
                    if (uriInsert == null) {
                        throw new ImageCaptureException(1, "Failed to insert a MediaStore URI.", null);
                    }
                    m50575e(file, uriInsert, contentResolverM3648a);
                    m50584n(uriInsert, contentResolverM3648a, 0);
                    return uriInsert;
                } catch (IOException e11) {
                    e = e11;
                    uri = uriInsert;
                    throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e12) {
                    e = e12;
                    uri = uriInsert;
                    throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (Throwable th2) {
                    th = th2;
                    uri = uriInsert;
                    if (uri != null) {
                        m50584n(uri, contentResolverM3648a, 0);
                    }
                    throw th;
                }
            } catch (IOException e13) {
                e = e13;
            } catch (SecurityException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: d */
    public static void m50574d(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: e */
    public static void m50575e(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                m50574d(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th2) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public static File m50576f(ImageCapture.C0941g c0941g) throws ImageCaptureException {
        try {
            File fileM3650c = c0941g.m3650c();
            if (fileM3650c == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileM3650c.getParent(), "CameraX" + UUID.randomUUID().toString() + m50577g(fileM3650c));
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to create temp file.", e11);
        }
    }

    /* renamed from: g */
    public static String m50577g(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    /* renamed from: h */
    public static boolean m50578h(ImageCapture.C0941g c0941g) {
        return c0941g.m3650c() != null;
    }

    /* renamed from: i */
    public static boolean m50579i(ImageCapture.C0941g c0941g) {
        return (c0941g.m3653f() == null || c0941g.m3648a() == null || c0941g.m3649b() == null) ? false : true;
    }

    /* renamed from: j */
    public static boolean m50580j(ImageCapture.C0941g c0941g) {
        return c0941g.m3652e() != null;
    }

    /* renamed from: k */
    public static Uri m50581k(File file, ImageCapture.C0941g c0941g) {
        Uri uriM50572b = null;
        try {
            try {
                if (m50579i(c0941g)) {
                    uriM50572b = m50573c(file, c0941g);
                } else if (m50580j(c0941g)) {
                    OutputStream outputStreamM3652e = c0941g.m3652e();
                    Objects.requireNonNull(outputStreamM3652e);
                    m50574d(file, outputStreamM3652e);
                } else if (m50578h(c0941g)) {
                    File fileM3650c = c0941g.m3650c();
                    Objects.requireNonNull(fileM3650c);
                    uriM50572b = m50572b(file, fileM3650c);
                }
                file.delete();
                return uriM50572b;
            } catch (IOException unused) {
                throw new ImageCaptureException(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th2) {
            file.delete();
            throw th2;
        }
    }

    /* renamed from: l */
    public static void m50582l(ContentValues contentValues, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i11));
        }
    }

    /* renamed from: m */
    public static void m50583m(File file, C1107f c1107f, ImageCapture.C0941g c0941g, int i11) throws Throwable {
        try {
            C1107f c1107fM4348h = C1107f.m4348h(file);
            c1107f.m4356g(c1107fM4348h);
            if (c1107fM4348h.m4363s() == 0 && i11 != 0) {
                c1107fM4348h.m4370z(i11);
            }
            ImageCapture.C0938d c0938dM3651d = c0941g.m3651d();
            if (c0938dM3651d.m3640b()) {
                c1107fM4348h.m4357l();
            }
            if (c0938dM3651d.m3642d()) {
                c1107fM4348h.m4358m();
            }
            if (c0938dM3651d.m3639a() != null) {
                c1107fM4348h.m4355b(c0938dM3651d.m3639a());
            }
            c1107fM4348h.m4353A();
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to update Exif data", e11);
        }
    }

    /* renamed from: n */
    public static void m50584n(Uri uri, ContentResolver contentResolver, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            m50582l(contentValues, i11);
            contentResolver.update(uri, contentValues, null, null);
        }
    }

    /* renamed from: o */
    public static void m50585o(File file, byte[] bArr) throws ImageCaptureException, IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new C18830c().m60529b(bArr));
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to write to temp file", e11);
        }
    }

    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImageCapture.C0942h apply(a aVar) throws Throwable {
        AbstractC19334y abstractC19334yMo50589b = aVar.mo50589b();
        ImageCapture.C0941g c0941gMo50588a = aVar.mo50588a();
        File fileM50576f = m50576f(c0941gMo50588a);
        m50585o(fileM50576f, (byte[]) abstractC19334yMo50589b.mo61961c());
        C1107f c1107fMo61962d = abstractC19334yMo50589b.mo61962d();
        Objects.requireNonNull(c1107fMo61962d);
        m50583m(fileM50576f, c1107fMo61962d, c0941gMo50588a, abstractC19334yMo50589b.mo61964f());
        return new ImageCapture.C0942h(m50581k(fileM50576f, c0941gMo50588a));
    }
}
