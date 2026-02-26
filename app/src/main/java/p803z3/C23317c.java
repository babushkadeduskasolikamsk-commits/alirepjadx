package p803z3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: z3.c */
/* loaded from: classes3.dex */
public final class C23317c {

    /* renamed from: a */
    public final String f69399a;

    /* renamed from: b */
    public FileChannel f69400b;

    public C23317c(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        this.f69399a = filename + ".lck";
    }

    /* renamed from: a */
    public final void m73774a() throws IOException {
        if (this.f69400b != null) {
            return;
        }
        try {
            File file = new File(this.f69399a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f69400b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = this.f69400b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f69400b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.f69399a + "'.", th2);
        }
    }

    /* renamed from: b */
    public final void m73775b() {
        FileChannel fileChannel = this.f69400b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.f69400b = null;
        }
    }
}
