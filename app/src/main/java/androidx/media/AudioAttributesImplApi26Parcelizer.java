package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo
/* loaded from: classes3.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f7911a = (AudioAttributes) versionedParcel.m13414r(audioAttributesImplApi26.f7911a, 1);
        audioAttributesImplApi26.f7912b = versionedParcel.m13412p(audioAttributesImplApi26.f7912b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.m13420x(false, false);
        versionedParcel.m13390H(audioAttributesImplApi26.f7911a, 1);
        versionedParcel.m13388F(audioAttributesImplApi26.f7912b, 2);
    }
}
