package p006a2;

import android.util.Size;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: a2.b */
/* loaded from: classes3.dex */
public class C0066b implements InterfaceC1131y0 {

    /* renamed from: c */
    public final InterfaceC1131y0 f97c;

    /* renamed from: d */
    public final C1034g2 f98d;

    /* renamed from: e */
    public final Map f99e = new HashMap();

    public C0066b(InterfaceC1131y0 interfaceC1131y0, C1034g2 c1034g2) {
        this.f97c = interfaceC1131y0;
        this.f98d = c1034g2;
    }

    /* renamed from: d */
    public static EncoderProfilesProxy.VideoProfileProxy m140d(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, Size size) {
        return EncoderProfilesProxy.VideoProfileProxy.m3932a(videoProfileProxy.mo3936e(), videoProfileProxy.mo3940i(), videoProfileProxy.mo3934c(), videoProfileProxy.mo3937f(), size.getWidth(), size.getHeight(), videoProfileProxy.mo3941j(), videoProfileProxy.mo3933b(), videoProfileProxy.mo3935d(), videoProfileProxy.mo3938g());
    }

    /* renamed from: f */
    private EncoderProfilesProxy m141f(int i11) {
        EncoderProfilesProxy encoderProfilesProxyM142c;
        if (this.f99e.containsKey(Integer.valueOf(i11))) {
            return (EncoderProfilesProxy) this.f99e.get(Integer.valueOf(i11));
        }
        if (this.f97c.mo138a(i11)) {
            EncoderProfilesProxy encoderProfilesProxyMo139b = this.f97c.mo139b(i11);
            Objects.requireNonNull(encoderProfilesProxyMo139b);
            encoderProfilesProxyM142c = encoderProfilesProxyMo139b;
            Size sizeM143e = m143e(i11);
            if (sizeM143e != null) {
                encoderProfilesProxyM142c = m142c(encoderProfilesProxyM142c, sizeM143e);
            }
        } else {
            encoderProfilesProxyM142c = null;
        }
        this.f99e.put(Integer.valueOf(i11), encoderProfilesProxyM142c);
        return encoderProfilesProxyM142c;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return this.f97c.mo138a(i11) && m141f(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        return m141f(i11);
    }

    /* renamed from: c */
    public final EncoderProfilesProxy m142c(EncoderProfilesProxy encoderProfilesProxy, Size size) {
        ArrayList arrayList = new ArrayList();
        Iterator it = encoderProfilesProxy.mo3922b().iterator();
        while (it.hasNext()) {
            arrayList.add(m140d((EncoderProfilesProxy.VideoProfileProxy) it.next(), size));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return EncoderProfilesProxy.AbstractC0995a.m3943e(encoderProfilesProxy.mo3921a(), encoderProfilesProxy.mo3923c(), encoderProfilesProxy.mo3924d(), arrayList);
    }

    /* renamed from: e */
    public final Size m143e(int i11) {
        for (StretchedVideoResolutionQuirk stretchedVideoResolutionQuirk : this.f98d.m4101c(StretchedVideoResolutionQuirk.class)) {
            if (stretchedVideoResolutionQuirk != null) {
                return stretchedVideoResolutionQuirk.m5054d(i11);
            }
        }
        return null;
    }
}
