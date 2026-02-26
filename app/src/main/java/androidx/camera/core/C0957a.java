package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1082s2;
import java.nio.ByteBuffer;

/* renamed from: androidx.camera.core.a */
/* loaded from: classes3.dex */
public final class C0957a implements InterfaceC1197x0 {

    /* renamed from: a */
    public final Image f3436a;

    /* renamed from: b */
    public final a[] f3437b;

    /* renamed from: c */
    public final InterfaceC1182s0 f3438c;

    /* renamed from: androidx.camera.core.a$a */
    public static final class a implements InterfaceC1197x0.a {

        /* renamed from: a */
        public final Image.Plane f3439a;

        public a(Image.Plane plane) {
            this.f3439a = plane;
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: f */
        public ByteBuffer mo3786f() {
            return this.f3439a.getBuffer();
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: g */
        public int mo3787g() {
            return this.f3439a.getRowStride();
        }

        @Override // androidx.camera.core.InterfaceC1197x0.a
        /* renamed from: h */
        public int mo3788h() {
            return this.f3439a.getPixelStride();
        }
    }

    public C0957a(Image image) {
        this.f3436a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f3437b = new a[planes.length];
            for (int i11 = 0; i11 < planes.length; i11++) {
                this.f3437b[i11] = new a(planes[i11]);
            }
        } else {
            this.f3437b = new a[0];
        }
        this.f3438c = AbstractC0959a1.m3790d(C1082s2.m4267b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: A1 */
    public InterfaceC1182s0 mo3780A1() {
        return this.f3438c;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: J1 */
    public Image mo3781J1() {
        return this.f3436a;
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: N0 */
    public InterfaceC1197x0.a[] mo3782N0() {
        return this.f3437b;
    }

    @Override // androidx.camera.core.InterfaceC1197x0, java.lang.AutoCloseable
    public void close() {
        this.f3436a.close();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    public int getFormat() {
        return this.f3436a.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: p0 */
    public void mo3783p0(Rect rect) {
        this.f3436a.setCropRect(rect);
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: q */
    public int mo3784q() {
        return this.f3436a.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC1197x0
    /* renamed from: r */
    public int mo3785r() {
        return this.f3436a.getWidth();
    }
}
