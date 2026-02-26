package coil.disk;

import android.os.StatFs;
import java.io.Closeable;
import java.io.File;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import okio.AbstractC19801k;
import okio.C19778c0;

/* renamed from: coil.disk.a */
/* loaded from: classes3.dex */
public interface InterfaceC3761a {

    /* renamed from: coil.disk.a$a */
    public static final class a {

        /* renamed from: a */
        public C19778c0 f12828a;

        /* renamed from: f */
        public long f12833f;

        /* renamed from: b */
        public AbstractC19801k f12829b = AbstractC19801k.f58517b;

        /* renamed from: c */
        public double f12830c = 0.02d;

        /* renamed from: d */
        public long f12831d = 10485760;

        /* renamed from: e */
        public long f12832e = 262144000;

        /* renamed from: g */
        public AbstractC18385i0 f12834g = C18527z0.m59437b();

        /* renamed from: a */
        public final InterfaceC3761a m16235a() {
            long jCoerceIn;
            C19778c0 c19778c0 = this.f12828a;
            if (c19778c0 == null) {
                throw new IllegalStateException("directory == null");
            }
            if (this.f12830c > 0.0d) {
                try {
                    StatFs statFs = new StatFs(c19778c0.toFile().getAbsolutePath());
                    jCoerceIn = RangesKt.coerceIn((long) (this.f12830c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f12831d, this.f12832e);
                } catch (Exception unused) {
                    jCoerceIn = this.f12831d;
                }
            } else {
                jCoerceIn = this.f12833f;
            }
            return new C3763c(jCoerceIn, c19778c0, this.f12829b, this.f12834g);
        }

        /* renamed from: b */
        public final a m16236b(File file) {
            return m16237c(C19778c0.a.m63769d(C19778c0.f58428b, file, false, 1, null));
        }

        /* renamed from: c */
        public final a m16237c(C19778c0 c19778c0) {
            this.f12828a = c19778c0;
            return this;
        }
    }

    /* renamed from: coil.disk.a$b */
    public interface b {
        void abort();

        C19778c0 getData();

        /* renamed from: p */
        C19778c0 mo16238p();

        /* renamed from: q */
        c mo16239q();
    }

    /* renamed from: coil.disk.a$c */
    public interface c extends Closeable {
        C19778c0 getData();

        /* renamed from: p */
        C19778c0 mo16240p();

        /* renamed from: v1 */
        b mo16241v1();
    }

    /* renamed from: a */
    b mo16234a(String str);

    c get(String str);

    AbstractC19801k getFileSystem();
}
