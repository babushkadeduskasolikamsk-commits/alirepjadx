package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p405m1.AbstractC19013c;
import p632u0.InterfaceC21967a;
import p766y1.AbstractC23099c;
import p801z1.AbstractC23297c;

/* loaded from: classes3.dex */
public class ExtraSupportedQualityQuirk implements InterfaceC1018c2 {
    /* renamed from: f */
    public static Range m5015f(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, InterfaceC21967a interfaceC21967a) {
        InterfaceC1287i1 interfaceC1287i1 = (InterfaceC1287i1) interfaceC21967a.apply(AbstractC23099c.m73077f(videoProfileProxy));
        return interfaceC1287i1 != null ? interfaceC1287i1.mo153g() : AbstractC1355y0.f4625b;
    }

    /* renamed from: g */
    private static boolean m5016g() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m5017h() {
        return m5016g();
    }

    /* renamed from: d */
    public Map m5018d(InterfaceC1012b0 interfaceC1012b0, InterfaceC1131y0 interfaceC1131y0, InterfaceC21967a interfaceC21967a) {
        return m5016g() ? m5019e(interfaceC1012b0, interfaceC1131y0, interfaceC21967a) : Collections.EMPTY_MAP;
    }

    /* renamed from: e */
    public final Map m5019e(InterfaceC1012b0 interfaceC1012b0, InterfaceC1131y0 interfaceC1131y0, InterfaceC21967a interfaceC21967a) {
        EncoderProfilesProxy encoderProfilesProxyMo139b;
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxyM73693b;
        if (!"1".equals(interfaceC1012b0.mo3248c()) || interfaceC1131y0.mo138a(4) || (videoProfileProxyM73693b = AbstractC23297c.m73693b((encoderProfilesProxyMo139b = interfaceC1131y0.mo139b(1)))) == null) {
            return null;
        }
        Range rangeM5015f = m5015f(videoProfileProxyM73693b, interfaceC21967a);
        Size size = AbstractC19013c.f55386d;
        EncoderProfilesProxy.AbstractC0995a abstractC0995aM3943e = EncoderProfilesProxy.AbstractC0995a.m3943e(encoderProfilesProxyMo139b.mo3921a(), encoderProfilesProxyMo139b.mo3923c(), encoderProfilesProxyMo139b.mo3924d(), Collections.singletonList(AbstractC23297c.m73692a(videoProfileProxyM73693b, size, rangeM5015f)));
        HashMap map = new HashMap();
        map.put(4, abstractC0995aM3943e);
        if (AbstractC19013c.m60979c(size) > AbstractC19013c.m60979c(new Size(videoProfileProxyM73693b.mo3942k(), videoProfileProxyM73693b.mo3939h()))) {
            map.put(1, abstractC0995aM3943e);
        }
        return map;
    }
}
