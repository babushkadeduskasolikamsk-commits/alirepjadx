package androidx.core.util;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.SyncFailedException;

/* renamed from: androidx.core.util.a */
/* loaded from: classes3.dex */
public class C1606a {

    /* renamed from: a */
    public final File f6272a;

    /* renamed from: b */
    public final File f6273b;

    /* renamed from: c */
    public final File f6274c;

    public C1606a(File file) {
        this.f6272a = file;
        this.f6273b = new File(file.getPath() + ".new");
        this.f6274c = new File(file.getPath() + ".bak");
    }

    /* renamed from: e */
    public static void m7143e(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    /* renamed from: g */
    public static boolean m7144g(FileOutputStream fileOutputStream) throws SyncFailedException {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m7145a(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream == null) {
            return;
        }
        if (!m7144g(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e11) {
            Log.e("AtomicFile", "Failed to close file output stream", e11);
        }
        if (this.f6273b.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + this.f6273b);
    }

    /* renamed from: b */
    public void m7146b(FileOutputStream fileOutputStream) throws IOException {
        if (fileOutputStream == null) {
            return;
        }
        if (!m7144g(fileOutputStream)) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e11) {
            Log.e("AtomicFile", "Failed to close file output stream", e11);
        }
        m7143e(this.f6273b, this.f6272a);
    }

    /* renamed from: c */
    public FileInputStream m7147c() {
        if (this.f6274c.exists()) {
            m7143e(this.f6274c, this.f6272a);
        }
        if (this.f6273b.exists() && this.f6272a.exists() && !this.f6273b.delete()) {
            Log.e("AtomicFile", "Failed to delete outdated new file " + this.f6273b);
        }
        return new FileInputStream(this.f6272a);
    }

    /* renamed from: d */
    public byte[] m7148d() throws IOException {
        FileInputStream fileInputStreamM7147c = m7147c();
        try {
            byte[] bArr = new byte[fileInputStreamM7147c.available()];
            int i11 = 0;
            while (true) {
                int i12 = fileInputStreamM7147c.read(bArr, i11, bArr.length - i11);
                if (i12 <= 0) {
                    return bArr;
                }
                i11 += i12;
                int iAvailable = fileInputStreamM7147c.available();
                if (iAvailable > bArr.length - i11) {
                    byte[] bArr2 = new byte[iAvailable + i11];
                    System.arraycopy(bArr, 0, bArr2, 0, i11);
                    bArr = bArr2;
                }
            }
        } finally {
            fileInputStreamM7147c.close();
        }
    }

    /* renamed from: f */
    public FileOutputStream m7149f() throws IOException {
        if (this.f6274c.exists()) {
            m7143e(this.f6274c, this.f6272a);
        }
        try {
            return new FileOutputStream(this.f6273b);
        } catch (FileNotFoundException unused) {
            if (!this.f6273b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f6273b);
            }
            try {
                return new FileOutputStream(this.f6273b);
            } catch (FileNotFoundException e11) {
                throw new IOException("Failed to create new file " + this.f6273b, e11);
            }
        }
    }
}
