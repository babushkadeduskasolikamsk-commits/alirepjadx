package android.taobao.windvane.extra.p020uc;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.extra.uc.e */
/* loaded from: classes3.dex */
public class C0344e {

    /* renamed from: a */
    public File f898a;

    /* renamed from: b */
    public RandomAccessFile f899b;

    /* renamed from: c */
    public FileChannel f900c;

    /* renamed from: d */
    public FileLock f901d;

    public C0344e(String str) {
        this.f898a = new File(str);
    }

    /* renamed from: a */
    public final void m1038a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                AbstractC14671l.m51723e("ProcessLockUtil", "Failed to close resource", e11, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public void m1039b() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f898a, "rw");
            this.f899b = randomAccessFile;
            if (this.f898a == null) {
                AbstractC14671l.m51722d("ProcessLockUtil", "lock error lockRaf = " + this.f899b + " lockFile = " + this.f898a);
                return;
            }
            this.f900c = randomAccessFile.getChannel();
            AbstractC14671l.m51719a("ProcessLockUtil", "Blocking on lock " + this.f898a.getPath());
            try {
                this.f901d = this.f900c.lock();
                AbstractC14671l.m51719a("ProcessLockUtil", this.f898a.getPath() + " locked");
            } catch (IOException e11) {
                AbstractC14671l.m51723e("ProcessLockUtil", "lock error ", e11, new Object[0]);
            }
        } catch (FileNotFoundException e12) {
            AbstractC14671l.m51723e("ProcessLockUtil", "ProcessLock error", e12, new Object[0]);
        }
    }

    /* renamed from: c */
    public void m1040c() throws IOException {
        FileLock fileLock = this.f901d;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to release lock on ");
                File file = this.f898a;
                sb2.append(file != null ? file.getPath() : "");
                AbstractC14671l.m51722d("ProcessLockUtil", sb2.toString());
            }
        }
        FileChannel fileChannel = this.f900c;
        if (fileChannel != null) {
            m1038a(fileChannel);
        }
        m1038a(this.f899b);
        if (this.f898a != null) {
            AbstractC14671l.m51719a("ProcessLockUtil", this.f898a.getPath() + " unlocked");
        }
    }
}
