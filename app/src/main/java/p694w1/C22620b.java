package p694w1;

import android.util.Rational;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1135z0;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.video.internal.encoder.AbstractC1278f1;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p632u0.InterfaceC21967a;
import p766y1.AbstractC23099c;

/* renamed from: w1.b */
/* loaded from: classes3.dex */
public class C22620b implements InterfaceC1131y0 {

    /* renamed from: c */
    public final InterfaceC1131y0 f67244c;

    /* renamed from: d */
    public final InterfaceC21967a f67245d;

    /* renamed from: e */
    public final Map f67246e = new HashMap();

    public C22620b(InterfaceC1131y0 interfaceC1131y0, InterfaceC21967a interfaceC21967a) {
        this.f67244c = interfaceC1131y0;
        this.f67245d = interfaceC21967a;
    }

    /* renamed from: d */
    public static int m72016d(int i11) {
        if (i11 == 0 || i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i11);
    }

    /* renamed from: e */
    public static String m72017e(int i11) {
        return AbstractC1135z0.m4482c(i11);
    }

    /* renamed from: f */
    public static int m72018f(int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return 2;
        }
        if (i11 == 2) {
            return 4096;
        }
        if (i11 == 3) {
            return 8192;
        }
        if (i11 == 4) {
            return -1;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i11);
    }

    /* renamed from: g */
    public static EncoderProfilesProxy.VideoProfileProxy m72019g(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, int i11, int i12) {
        if (videoProfileProxy == null) {
            return null;
        }
        int iMo3936e = videoProfileProxy.mo3936e();
        String strMo3940i = videoProfileProxy.mo3940i();
        int iMo3941j = videoProfileProxy.mo3941j();
        if (i11 != videoProfileProxy.mo3938g()) {
            iMo3936e = m72016d(i11);
            strMo3940i = m72017e(iMo3936e);
            iMo3941j = m72018f(i11);
        }
        return EncoderProfilesProxy.VideoProfileProxy.m3932a(iMo3936e, strMo3940i, m72022j(videoProfileProxy.mo3934c(), i12, videoProfileProxy.mo3933b()), videoProfileProxy.mo3937f(), videoProfileProxy.mo3942k(), videoProfileProxy.mo3939h(), iMo3941j, i12, videoProfileProxy.mo3935d(), i11);
    }

    /* renamed from: h */
    private EncoderProfilesProxy m72020h(int i11) {
        if (this.f67246e.containsKey(Integer.valueOf(i11))) {
            return (EncoderProfilesProxy) this.f67246e.get(Integer.valueOf(i11));
        }
        if (!this.f67244c.mo138a(i11)) {
            return null;
        }
        EncoderProfilesProxy encoderProfilesProxyM72024c = m72024c(this.f67244c.mo139b(i11), 1, 10);
        this.f67246e.put(Integer.valueOf(i11), encoderProfilesProxyM72024c);
        return encoderProfilesProxyM72024c;
    }

    /* renamed from: i */
    public static EncoderProfilesProxy.VideoProfileProxy m72021i(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, int i11) {
        return EncoderProfilesProxy.VideoProfileProxy.m3932a(videoProfileProxy.mo3936e(), videoProfileProxy.mo3940i(), i11, videoProfileProxy.mo3937f(), videoProfileProxy.mo3942k(), videoProfileProxy.mo3939h(), videoProfileProxy.mo3941j(), videoProfileProxy.mo3933b(), videoProfileProxy.mo3935d(), videoProfileProxy.mo3938g());
    }

    /* renamed from: j */
    public static int m72022j(int i11, int i12, int i13) {
        if (i12 == i13) {
            return i11;
        }
        int iDoubleValue = (int) (i11 * new Rational(i12, i13).doubleValue());
        if (AbstractC0967c1.m3811f("BackupHdrProfileEncoderProfilesProvider")) {
            AbstractC0967c1.m3806a("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(iDoubleValue)));
        }
        return iDoubleValue;
    }

    /* renamed from: k */
    public static EncoderProfilesProxy.VideoProfileProxy m72023k(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, InterfaceC21967a interfaceC21967a) {
        if (videoProfileProxy == null) {
            return null;
        }
        AbstractC1278f1 abstractC1278f1M73077f = AbstractC23099c.m73077f(videoProfileProxy);
        InterfaceC1287i1 interfaceC1287i1 = (InterfaceC1287i1) interfaceC21967a.apply(abstractC1278f1M73077f);
        if (interfaceC1287i1 == null || !interfaceC1287i1.mo151e(videoProfileProxy.mo3942k(), videoProfileProxy.mo3939h())) {
            return null;
        }
        int iMo5151e = abstractC1278f1M73077f.mo5151e();
        int iIntValue = ((Integer) interfaceC1287i1.mo153g().clamp(Integer.valueOf(iMo5151e))).intValue();
        return iIntValue == iMo5151e ? videoProfileProxy : m72021i(videoProfileProxy, iIntValue);
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return this.f67244c.mo138a(i11) && m72020h(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        return m72020h(i11);
    }

    /* renamed from: c */
    public final EncoderProfilesProxy m72024c(EncoderProfilesProxy encoderProfilesProxy, int i11, int i12) {
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxy;
        if (encoderProfilesProxy == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(encoderProfilesProxy.mo3922b());
        Iterator it = encoderProfilesProxy.mo3922b().iterator();
        while (true) {
            if (!it.hasNext()) {
                videoProfileProxy = null;
                break;
            }
            videoProfileProxy = (EncoderProfilesProxy.VideoProfileProxy) it.next();
            if (videoProfileProxy.mo3938g() == 0) {
                break;
            }
        }
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxyM72023k = m72023k(m72019g(videoProfileProxy, i11, i12), this.f67245d);
        if (videoProfileProxyM72023k != null) {
            arrayList.add(videoProfileProxyM72023k);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return EncoderProfilesProxy.AbstractC0995a.m3943e(encoderProfilesProxy.mo3921a(), encoderProfilesProxy.mo3923c(), encoderProfilesProxy.mo3924d(), arrayList);
    }
}
