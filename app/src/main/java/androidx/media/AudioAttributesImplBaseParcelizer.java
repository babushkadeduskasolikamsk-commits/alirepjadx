package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo
/* loaded from: classes3.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f7913a = versionedParcel.m13412p(audioAttributesImplBase.f7913a, 1);
        audioAttributesImplBase.f7914b = versionedParcel.m13412p(audioAttributesImplBase.f7914b, 2);
        audioAttributesImplBase.f7915c = versionedParcel.m13412p(audioAttributesImplBase.f7915c, 3);
        audioAttributesImplBase.f7916d = versionedParcel.m13412p(audioAttributesImplBase.f7916d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.m13420x(false, false);
        versionedParcel.m13388F(audioAttributesImplBase.f7913a, 1);
        versionedParcel.m13388F(audioAttributesImplBase.f7914b, 2);
        versionedParcel.m13388F(audioAttributesImplBase.f7915c, 3);
        versionedParcel.m13388F(audioAttributesImplBase.f7916d, 4);
    }
}
