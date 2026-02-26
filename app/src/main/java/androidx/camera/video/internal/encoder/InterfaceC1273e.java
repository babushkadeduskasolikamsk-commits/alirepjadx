package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* renamed from: androidx.camera.video.internal.encoder.e */
/* loaded from: classes3.dex */
public interface InterfaceC1273e extends AutoCloseable {
    /* renamed from: A0 */
    long mo5173A0();

    /* renamed from: W */
    MediaCodec.BufferInfo mo5174W();

    /* renamed from: b0 */
    boolean mo5175b0();

    @Override // java.lang.AutoCloseable
    void close();

    long size();

    /* renamed from: u0 */
    ByteBuffer mo5176u0();
}
