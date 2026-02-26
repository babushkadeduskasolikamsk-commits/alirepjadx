package p204f1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC1182s0;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.AbstractC1614i;
import java.nio.ByteBuffer;
import p315j$.util.Objects;
import p420n1.AbstractC19334y;

/* renamed from: f1.t0 */
/* loaded from: classes3.dex */
public final class C14383t0 implements InterfaceC1197x0 {

    /* renamed from: a */
    public final Object f42550a;

    /* renamed from: b */
    public final int f42551b;

    /* renamed from: c */
    public final int f42552c;

    /* renamed from: d */
    public final Rect f42553d;

    /* renamed from: e */
    public InterfaceC1197x0.a[] f42554e;

    /* renamed from: f */
    public final InterfaceC1182s0 f42555f;

    /* renamed from: f1.t0$a */
    public class a implements InterfaceC1197x0.a {

        /* renamed from: a */
        public final /* synthetic */ int f42556a;

        /* renamed from: b */
        public final /* synthetic */ int f42557b;

        /* renamed from: c */
        public final /* synthetic */ ByteBuffer f42558c;

        public a(int i11, int i12, ByteBuffer byteBuffer) {
            this.f42556a = i11;
            this.f42557b = i12;
            this.f42558c = byteBuffer;
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: f */
        public ByteBuffer mo3786f() {
            return this.f42558c;
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: g */
        public int mo3787g() {
            return this.f42556a;
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: h */
        public int mo3788h() {
            return this.f42557b;
        }
    }

    /* renamed from: f1.t0$b */
    public class b implements InterfaceC1182s0 {

        /* renamed from: a */
        public final /* synthetic */ long f42559a;

        /* renamed from: b */
        public final /* synthetic */ int f42560b;

        /* renamed from: c */
        public final /* synthetic */ Matrix f42561c;

        public b(long j11, int i11, Matrix matrix) {
            this.f42559a = j11;
            this.f42560b = i11;
            this.f42561c = matrix;
        }

        @Override // androidx.camera.core.InterfaceC1182s0
        /* renamed from: a */
        public void mo3791a(ExifData.C1092b c1092b) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // androidx.camera.core.InterfaceC1182s0
        /* renamed from: b */
        public C1082s2 mo3792b() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // androidx.camera.core.InterfaceC1182s0
        /* renamed from: c */
        public int mo3793c() {
            return this.f42560b;
        }

        @Override // androidx.camera.core.InterfaceC1182s0
        public long getTimestamp() {
            return this.f42559a;
        }
    }

    public C14383t0(AbstractC19334y abstractC19334y) {
        this((Bitmap) abstractC19334y.mo61961c(), abstractC19334y.mo61960b(), abstractC19334y.mo61964f(), abstractC19334y.mo61965g(), abstractC19334y.mo61959a().getTimestamp());
    }

    /* renamed from: b */
    public static InterfaceC1182s0 m50707b(long j11, int i11, Matrix matrix) {
        return new b(j11, i11, matrix);
    }

    /* renamed from: c */
    public static InterfaceC1197x0.a m50708c(ByteBuffer byteBuffer, int i11, int i12) {
        return new a(i11, i12, byteBuffer);
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: A1 */
    public InterfaceC1182s0 mo3780A1() {
        InterfaceC1182s0 interfaceC1182s0;
        synchronized (this.f42550a) {
            m50709a();
            interfaceC1182s0 = this.f42555f;
        }
        return interfaceC1182s0;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: J1 */
    public Image mo3781J1() {
        synchronized (this.f42550a) {
            m50709a();
        }
        return null;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: N0 */
    public InterfaceC1197x0.a[] mo3782N0() {
        InterfaceC1197x0.a[] aVarArr;
        synchronized (this.f42550a) {
            m50709a();
            InterfaceC1197x0.a[] aVarArr2 = this.f42554e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    /* renamed from: a */
    public final void m50709a() {
        synchronized (this.f42550a) {
            AbstractC1614i.m7171j(this.f42554e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.InterfaceC1197x0, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f42550a) {
            m50709a();
            this.f42554e = null;
        }
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    public int getFormat() {
        synchronized (this.f42550a) {
            m50709a();
        }
        return 1;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: p0 */
    public void mo3783p0(Rect rect) {
        synchronized (this.f42550a) {
            try {
                m50709a();
                if (rect != null) {
                    this.f42553d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: q */
    public int mo3784q() {
        int i11;
        synchronized (this.f42550a) {
            m50709a();
            i11 = this.f42552c;
        }
        return i11;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: r */
    public int mo3785r() {
        int i11;
        synchronized (this.f42550a) {
            m50709a();
            i11 = this.f42551b;
        }
        return i11;
    }

    public C14383t0(Bitmap bitmap, Rect rect, int i11, Matrix matrix, long j11) {
        this(ImageUtil.m4570e(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i11, matrix, j11);
    }

    public C14383t0(ByteBuffer byteBuffer, int i11, int i12, int i13, Rect rect, int i14, Matrix matrix, long j11) {
        this.f42550a = new Object();
        this.f42551b = i12;
        this.f42552c = i13;
        this.f42553d = rect;
        this.f42555f = m50707b(j11, i14, matrix);
        byteBuffer.rewind();
        this.f42554e = new InterfaceC1197x0.a[]{m50708c(byteBuffer, i12 * i11, i11)};
    }
}
