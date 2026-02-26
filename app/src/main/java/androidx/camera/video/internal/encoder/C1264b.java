package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import p315j$.util.Objects;

/* renamed from: androidx.camera.video.internal.encoder.b */
/* loaded from: classes3.dex */
public class C1264b extends AbstractC1319x0 implements InterfaceC1317w0 {

    /* renamed from: c */
    public final MediaCodecInfo.AudioCapabilities f4431c;

    public C1264b(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.f4533b.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        this.f4431c = audioCapabilities;
    }
}
