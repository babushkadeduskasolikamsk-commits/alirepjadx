package s20;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: s20.k */
/* loaded from: classes5.dex */
public final class C21395k implements InterfaceC21397m {

    /* renamed from: a */
    public final /* synthetic */ Set f63366a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC21405u f63367b;

    /* renamed from: c */
    public final /* synthetic */ ZipFile f63368c;

    public C21395k(C21399o c21399o, Set set, AbstractC21405u abstractC21405u, ZipFile zipFile) {
        this.f63366a = set;
        this.f63367b = abstractC21405u;
        this.f63368c = zipFile;
    }

    @Override // s20.InterfaceC21397m
    /* renamed from: a */
    public final void mo68709a(C21398n c21398n, File file, boolean z11) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.f63366a.add(file);
        if (z11) {
            return;
        }
        String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.f63367b.mo68682b(), c21398n.f63369a, this.f63367b.mo68681a().getAbsolutePath(), c21398n.f63370b.getName(), file.getAbsolutePath());
        ZipFile zipFile = this.f63368c;
        ZipEntry zipEntry = c21398n.f63370b;
        byte[] bArr = new byte[4096];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                C21390f.m68685m(file);
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
            } finally {
            }
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }
}
