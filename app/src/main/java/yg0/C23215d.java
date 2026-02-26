package yg0;

import android.content.Context;
import hh0.AbstractC15131a;
import java.io.File;
import java.io.RandomAccessFile;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: yg0.d */
/* loaded from: classes6.dex */
public final class C23215d {

    /* renamed from: a */
    public int f69172a;

    public C23215d(Context context) {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        int i11 = 0;
        this.f69172a = 0;
        try {
            File file = new File(AbstractC21229m.m68285o(context), "VERIFY_INSTALLATION_FLAGS");
            if (file.exists()) {
                try {
                    randomAccessFile = new RandomAccessFile(file, "r");
                } catch (Throwable th3) {
                    th2 = th3;
                    randomAccessFile = null;
                }
                try {
                    int i12 = randomAccessFile.readInt();
                    randomAccessFile.close();
                    i11 = i12;
                } catch (Throwable th4) {
                    th2 = th4;
                    if (randomAccessFile == null) {
                        throw th2;
                    }
                    randomAccessFile.close();
                    throw th2;
                }
            }
        } catch (Throwable th5) {
            AbstractC21222f.m68250c("InstallationFlags", "failed to read installation flags file", new RuntimeException(th5));
        }
        this.f69172a = i11;
    }

    /* renamed from: a */
    public final void m73554a(Context context, boolean z11) {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        if (z11 != m73555b()) {
            if (z11) {
                this.f69172a |= 1;
            } else {
                this.f69172a &= -2;
            }
            AbstractC15131a.m52855d("InstallationFlags", "no encryption option set to value %s", Boolean.valueOf(z11));
            try {
                try {
                    randomAccessFile = new RandomAccessFile(new File(AbstractC21229m.m68285o(context), "VERIFY_INSTALLATION_FLAGS"), "rw");
                } catch (Throwable th3) {
                    th2 = th3;
                    randomAccessFile = null;
                }
                try {
                    randomAccessFile.writeInt(this.f69172a);
                    randomAccessFile.close();
                } catch (Throwable th4) {
                    th2 = th4;
                    if (randomAccessFile == null) {
                        throw th2;
                    }
                    randomAccessFile.close();
                    throw th2;
                }
            } catch (Throwable th5) {
                AbstractC21222f.m68250c("InstallationFlags", "failed to save installation flags file", new RuntimeException(th5));
            }
        }
    }

    /* renamed from: b */
    public final boolean m73555b() {
        return (this.f69172a & 1) == 1;
    }
}
