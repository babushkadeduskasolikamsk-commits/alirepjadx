package p236g1;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.EncoderProfilesProxy;

/* renamed from: g1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14675a {
    /* renamed from: a */
    public static EncoderProfilesProxy m51761a(CamcorderProfile camcorderProfile) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            AbstractC0967c1.m3817l("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i11 + "instead. CamcorderProfile is deprecated on API 31.");
        }
        return AbstractC14678d.m51769a(camcorderProfile);
    }

    /* renamed from: b */
    public static EncoderProfilesProxy m51762b(EncoderProfiles encoderProfiles) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            return AbstractC14677c.m51766a(encoderProfiles);
        }
        if (i11 >= 31) {
            return AbstractC14676b.m51763a(encoderProfiles);
        }
        throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i11 + ". Version 31 or higher required.");
    }
}
