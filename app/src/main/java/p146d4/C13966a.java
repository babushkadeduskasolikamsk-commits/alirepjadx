package p146d4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d4.a */
/* loaded from: classes.dex */
public final class C13966a {

    /* renamed from: e */
    public static final a f41443e = new a(null);

    /* renamed from: f */
    public static final Map f41444f = new HashMap();

    /* renamed from: a */
    public final boolean f41445a;

    /* renamed from: b */
    public final File f41446b;

    /* renamed from: c */
    public final Lock f41447c;

    /* renamed from: d */
    public FileChannel f41448d;

    /* renamed from: d4.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final Lock m49468b(String str) {
            Lock lock;
            synchronized (C13966a.f41444f) {
                try {
                    Map map = C13966a.f41444f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lock;
        }

        public a() {
        }
    }

    public C13966a(String name, File file, boolean z11) {
        File file2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.f41445a = z11;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f41446b = file2;
        this.f41447c = f41443e.m49468b(name);
    }

    /* renamed from: c */
    public static /* synthetic */ void m49464c(C13966a c13966a, boolean z11, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            z11 = c13966a.f41445a;
        }
        c13966a.m49465b(z11);
    }

    /* renamed from: b */
    public final void m49465b(boolean z11) throws IOException {
        this.f41447c.lock();
        if (z11) {
            try {
                File file = this.f41446b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f41446b).getChannel();
                channel.lock();
                this.f41448d = channel;
            } catch (IOException unused) {
                this.f41448d = null;
            }
        }
    }

    /* renamed from: d */
    public final void m49466d() throws IOException {
        try {
            FileChannel fileChannel = this.f41448d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f41447c.unlock();
    }
}
