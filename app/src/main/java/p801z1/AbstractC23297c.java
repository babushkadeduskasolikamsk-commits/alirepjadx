package p801z1;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.EncoderProfilesProxy;
import p766y1.AbstractC23099c;

/* renamed from: z1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC23297c {
    /* renamed from: a */
    public static EncoderProfilesProxy.VideoProfileProxy m73692a(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, Size size, Range range) {
        return EncoderProfilesProxy.VideoProfileProxy.m3932a(videoProfileProxy.mo3936e(), videoProfileProxy.mo3940i(), AbstractC23099c.m73076e(videoProfileProxy.mo3934c(), videoProfileProxy.mo3933b(), videoProfileProxy.mo3933b(), videoProfileProxy.mo3937f(), videoProfileProxy.mo3937f(), size.getWidth(), videoProfileProxy.mo3942k(), size.getHeight(), videoProfileProxy.mo3939h(), range), videoProfileProxy.mo3937f(), size.getWidth(), size.getHeight(), videoProfileProxy.mo3941j(), videoProfileProxy.mo3933b(), videoProfileProxy.mo3935d(), videoProfileProxy.mo3938g());
    }

    /* renamed from: b */
    public static EncoderProfilesProxy.VideoProfileProxy m73693b(EncoderProfilesProxy encoderProfilesProxy) {
        if (encoderProfilesProxy == null || encoderProfilesProxy.mo3922b().isEmpty()) {
            return null;
        }
        return (EncoderProfilesProxy.VideoProfileProxy) encoderProfilesProxy.mo3922b().get(0);
    }
}
