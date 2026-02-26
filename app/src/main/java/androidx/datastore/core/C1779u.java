package androidx.datastore.core;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.u */
/* loaded from: classes.dex */
public final class C1779u {

    /* renamed from: b */
    public static final a f6603b = new a(null);

    /* renamed from: c */
    public static final NativeSharedCounter f6604c = new NativeSharedCounter();

    /* renamed from: a */
    public final long f6605a;

    /* renamed from: androidx.datastore.core.u$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C1779u m8041a(Function0 produceFile) throws Throwable {
            ParcelFileDescriptor parcelFileDescriptorOpen;
            Intrinsics.checkNotNullParameter(produceFile, "produceFile");
            try {
                parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) produceFile.invoke(), 939524096);
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptorOpen = null;
            }
            try {
                C1779u c1779uM8042b = m8042b(parcelFileDescriptorOpen);
                if (parcelFileDescriptorOpen != null) {
                    parcelFileDescriptorOpen.close();
                }
                return c1779uM8042b;
            } catch (Throwable th3) {
                th = th3;
                if (parcelFileDescriptorOpen != null) {
                    parcelFileDescriptorOpen.close();
                }
                throw th;
            }
        }

        /* renamed from: b */
        public final C1779u m8042b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            int fd2 = parcelFileDescriptor.getFd();
            if (m8043c().nativeTruncateFile(fd2) != 0) {
                throw new IOException("Failed to truncate counter file");
            }
            long jNativeCreateSharedCounter = m8043c().nativeCreateSharedCounter(fd2);
            if (jNativeCreateSharedCounter >= 0) {
                return new C1779u(jNativeCreateSharedCounter, null);
            }
            throw new IOException("Failed to mmap counter file");
        }

        /* renamed from: c */
        public final NativeSharedCounter m8043c() {
            return C1779u.f6604c;
        }

        /* renamed from: d */
        public final void m8044d() {
            System.loadLibrary("datastore_shared_counter");
        }

        public a() {
        }
    }

    public /* synthetic */ C1779u(long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11);
    }

    /* renamed from: b */
    public final int m8039b() {
        return f6604c.nativeGetCounterValue(this.f6605a);
    }

    /* renamed from: c */
    public final int m8040c() {
        return f6604c.nativeIncrementAndGetCounterValue(this.f6605a);
    }

    public C1779u(long j11) {
        this.f6605a = j11;
    }
}
