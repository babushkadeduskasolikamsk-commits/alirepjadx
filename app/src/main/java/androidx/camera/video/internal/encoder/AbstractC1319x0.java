package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import p315j$.util.Objects;

/* renamed from: androidx.camera.video.internal.encoder.x0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1319x0 implements InterfaceC1317w0 {

    /* renamed from: a */
    public final MediaCodecInfo f4532a;

    /* renamed from: b */
    public final MediaCodecInfo.CodecCapabilities f4533b;

    public AbstractC1319x0(MediaCodecInfo mediaCodecInfo, String str) throws InvalidConfigException {
        this.f4532a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.f4533b = capabilitiesForType;
        } catch (RuntimeException e11) {
            throw new InvalidConfigException("Unable to get CodecCapabilities for mime: " + str, e11);
        }
    }
}
