package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;

/* renamed from: androidx.camera.core.x0 */
/* loaded from: classes3.dex */
public interface InterfaceC1197x0 extends AutoCloseable {

    /* renamed from: androidx.camera.core.x0$a */
    public interface a {
        /* renamed from: f */
        ByteBuffer mo3786f();

        /* renamed from: g */
        int mo3787g();

        /* renamed from: h */
        int mo3788h();
    }

    /* renamed from: A1 */
    InterfaceC1182s0 mo3780A1();

    /* renamed from: J1 */
    Image mo3781J1();

    /* renamed from: N0 */
    a[] mo3782N0();

    @Override // java.lang.AutoCloseable
    void close();

    int getFormat();

    /* renamed from: p0 */
    void mo3783p0(Rect rect);

    /* renamed from: q */
    int mo3784q();

    /* renamed from: r */
    int mo3785r();
}
