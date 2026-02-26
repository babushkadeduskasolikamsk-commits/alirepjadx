package p326j9;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p315j$.util.Objects;

/* renamed from: j9.n */
/* loaded from: classes4.dex */
public abstract class AbstractC17464n {

    /* renamed from: a */
    public static File f50514a;

    /* renamed from: b */
    public static FileChannel f50515b;

    /* renamed from: c */
    public static FileLock f50516c;

    /* renamed from: a */
    public static synchronized boolean m57070a(Context context) {
        FileLock fileLockTryLock;
        if (context == null) {
            return true;
        }
        try {
            if (f50514a == null) {
                f50514a = new File(context.getFilesDir() + File.separator + "Analytics.Lock");
            }
            boolean zExists = f50514a.exists();
            if (!zExists) {
                try {
                    zExists = f50514a.createNewFile();
                } catch (IOException unused) {
                }
            }
            if (!zExists) {
                return true;
            }
            if (f50515b == null) {
                try {
                    f50515b = new RandomAccessFile(f50514a, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                fileLockTryLock = f50515b.tryLock();
                if (fileLockTryLock != null) {
                    f50516c = fileLockTryLock;
                    return true;
                }
            } catch (Throwable unused3) {
                fileLockTryLock = null;
            }
            Objects.toString(fileLockTryLock);
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static synchronized void m57071b() {
        try {
            FileLock fileLock = f50516c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    f50516c = null;
                    throw th2;
                }
                f50516c = null;
            }
            FileChannel fileChannel = f50515b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th3) {
                    f50515b = null;
                    throw th3;
                }
                f50515b = null;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
