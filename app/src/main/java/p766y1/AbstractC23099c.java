package p766y1;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.MediaSpec;
import androidx.camera.video.internal.encoder.AbstractC1278f1;
import androidx.camera.video.internal.encoder.AbstractC1281g1;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;
import p694w1.AbstractC22624f;
import p766y1.AbstractC23102f;
import p801z1.AbstractC23296b;

/* renamed from: y1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC23099c {

    /* renamed from: a */
    public static final Map f68480a;

    /* renamed from: b */
    public static final Timebase f68481b;

    static {
        HashMap map = new HashMap();
        f68480a = map;
        f68481b = Timebase.UPTIME;
        HashMap map2 = new HashMap();
        AbstractC1281g1 abstractC1281g1 = AbstractC1281g1.f4473a;
        map2.put(1, abstractC1281g1);
        AbstractC1281g1 abstractC1281g12 = AbstractC1281g1.f4475c;
        map2.put(2, abstractC1281g12);
        AbstractC1281g1 abstractC1281g13 = AbstractC1281g1.f4476d;
        map2.put(4096, abstractC1281g13);
        map2.put(8192, abstractC1281g13);
        HashMap map3 = new HashMap();
        map3.put(1, abstractC1281g1);
        map3.put(2, abstractC1281g12);
        map3.put(4096, abstractC1281g13);
        map3.put(8192, abstractC1281g13);
        HashMap map4 = new HashMap();
        map4.put(1, abstractC1281g1);
        map4.put(4, abstractC1281g12);
        map4.put(4096, abstractC1281g13);
        map4.put(16384, abstractC1281g13);
        map4.put(2, abstractC1281g1);
        map4.put(8, abstractC1281g12);
        map4.put(8192, abstractC1281g13);
        map4.put(32768, abstractC1281g13);
        HashMap map5 = new HashMap();
        map5.put(256, abstractC1281g12);
        map5.put(512, AbstractC1281g1.f4474b);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    /* renamed from: a */
    public static String m73072a(DynamicRange dynamicRange) {
        int iM3521b = dynamicRange.m3521b();
        if (iM3521b == 1) {
            return "video/avc";
        }
        if (iM3521b == 3 || iM3521b == 4 || iM3521b == 5) {
            return "video/hevc";
        }
        if (iM3521b == 6) {
            return "video/dolby-vision";
        }
        throw new UnsupportedOperationException("Unsupported dynamic range: " + dynamicRange + "\nNo supported default mime type available.");
    }

    /* renamed from: b */
    public static AbstractC1281g1 m73073b(String str, int i11) {
        AbstractC1281g1 abstractC1281g1;
        Map map = (Map) f68480a.get(str);
        if (map != null && (abstractC1281g1 = (AbstractC1281g1) map.get(Integer.valueOf(i11))) != null) {
            return abstractC1281g1;
        }
        AbstractC0967c1.m3817l("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i11)));
        return AbstractC1281g1.f4473a;
    }

    /* renamed from: c */
    public static AbstractC1278f1 m73074c(AbstractC23102f abstractC23102f, Timebase timebase, AbstractC1355y0 abstractC1355y0, Size size, DynamicRange dynamicRange, Range range) {
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxyMo73066d = abstractC23102f.mo73066d();
        return (AbstractC1278f1) (videoProfileProxyMo73066d != null ? new C23101e(abstractC23102f.mo73064a(), timebase, abstractC1355y0, size, videoProfileProxyMo73066d, dynamicRange, range) : new C23100d(abstractC23102f.mo73064a(), timebase, abstractC1355y0, size, dynamicRange, range)).get();
    }

    /* renamed from: d */
    public static AbstractC23102f m73075d(MediaSpec mediaSpec, DynamicRange dynamicRange, AbstractC22624f abstractC22624f) {
        AbstractC1614i.m7171j(dynamicRange.m3523e(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + dynamicRange + "]");
        String strM4828f = MediaSpec.m4828f(mediaSpec.mo4830c());
        if (abstractC22624f != null) {
            Set setM73686c = AbstractC23296b.m73686c(dynamicRange);
            Set setM73685b = AbstractC23296b.m73685b(dynamicRange);
            for (EncoderProfilesProxy.VideoProfileProxy videoProfileProxy : abstractC22624f.mo3922b()) {
                if (setM73686c.contains(Integer.valueOf(videoProfileProxy.mo3938g())) && setM73685b.contains(Integer.valueOf(videoProfileProxy.mo3933b()))) {
                    String strMo3940i = videoProfileProxy.mo3940i();
                    if (Objects.equals(strM4828f, strMo3940i)) {
                        AbstractC0967c1.m3806a("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + strM4828f + "]");
                    } else if (mediaSpec.mo4830c() == -1) {
                        AbstractC0967c1.m3806a("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + strM4828f + ", dynamic range: " + dynamicRange + "]");
                    }
                    strM4828f = strMo3940i;
                    break;
                }
            }
            videoProfileProxy = null;
        } else {
            videoProfileProxy = null;
        }
        if (videoProfileProxy == null) {
            if (mediaSpec.mo4830c() == -1) {
                strM4828f = m73072a(dynamicRange);
            }
            if (abstractC22624f == null) {
                AbstractC0967c1.m3806a("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strM4828f + ", dynamic range: " + dynamicRange + "]");
            } else {
                AbstractC0967c1.m3806a("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strM4828f + ", dynamic range: " + dynamicRange + "]");
            }
        }
        AbstractC23102f.a aVarM73082c = AbstractC23102f.m73082c(strM4828f);
        if (videoProfileProxy != null) {
            aVarM73082c.mo73069c(videoProfileProxy);
        }
        return aVarM73082c.mo73068b();
    }

    /* renamed from: e */
    public static int m73076e(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Range range) {
        char c11;
        String string;
        int iDoubleValue = (int) (i11 * new Rational(i12, i13).doubleValue() * new Rational(i14, i15).doubleValue() * new Rational(i16, i17).doubleValue() * new Rational(i18, i19).doubleValue());
        if (AbstractC0967c1.m3811f("VideoConfigUtil")) {
            c11 = 1;
            string = String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(iDoubleValue));
        } else {
            c11 = 1;
            string = "";
        }
        if (!AbstractC1355y0.f4625b.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            int iIntValue = num.intValue();
            if (AbstractC0967c1.m3811f("VideoConfigUtil")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                Object[] objArr = new Object[2];
                objArr[0] = range;
                objArr[c11] = num;
                sb2.append(String.format("\nClamped to range %s -> %dbps", objArr));
                string = sb2.toString();
            }
            iDoubleValue = iIntValue;
        }
        AbstractC0967c1.m3806a("VideoConfigUtil", string);
        return iDoubleValue;
    }

    /* renamed from: f */
    public static AbstractC1278f1 m73077f(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy) {
        return AbstractC1278f1.m5177d().mo5165h(videoProfileProxy.mo3940i()).mo5166i(videoProfileProxy.mo3941j()).mo5167j(new Size(videoProfileProxy.mo3942k(), videoProfileProxy.mo3939h())).mo5162e(videoProfileProxy.mo3937f()).mo5159b(videoProfileProxy.mo3934c()).mo5164g(f68481b).mo5158a();
    }
}
