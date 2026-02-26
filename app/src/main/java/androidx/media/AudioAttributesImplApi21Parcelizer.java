package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo
/* loaded from: classes3.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f7911a = (AudioAttributes) versionedParcel.m13414r(audioAttributesImplApi21.f7911a, 1);
        audioAttributesImplApi21.f7912b = versionedParcel.m13412p(audioAttributesImplApi21.f7912b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.m13420x(false, false);
        versionedParcel.m13390H(audioAttributesImplApi21.f7911a, 1);
        versionedParcel.m13388F(audioAttributesImplApi21.f7912b, 2);
    }
}
