package p236g1;

import android.media.CamcorderProfile;
import androidx.camera.core.impl.AbstractC1135z0;
import androidx.camera.core.impl.EncoderProfilesProxy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: g1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC14678d {
    /* renamed from: a */
    public static EncoderProfilesProxy m51769a(CamcorderProfile camcorderProfile) {
        return EncoderProfilesProxy.AbstractC0995a.m3943e(camcorderProfile.duration, camcorderProfile.fileFormat, m51770b(camcorderProfile), m51771c(camcorderProfile));
    }

    /* renamed from: b */
    public static List m51770b(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i11 = camcorderProfile.audioCodec;
        arrayList.add(EncoderProfilesProxy.AudioProfileProxy.m3925a(i11, AbstractC1135z0.m4480a(i11), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, AbstractC1135z0.m4481b(camcorderProfile.audioCodec)));
        return arrayList;
    }

    /* renamed from: c */
    public static List m51771c(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i11 = camcorderProfile.videoCodec;
        arrayList.add(EncoderProfilesProxy.VideoProfileProxy.m3932a(i11, AbstractC1135z0.m4482c(i11), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }
}
