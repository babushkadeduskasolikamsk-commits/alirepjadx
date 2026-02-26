package p006a2;

import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.AbstractC1324j;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;
import java.util.Map;

/* renamed from: a2.c */
/* loaded from: classes3.dex */
public class C0067c implements InterfaceC1131y0 {

    /* renamed from: f */
    public static final Map f100f;

    /* renamed from: c */
    public final InterfaceC1131y0 f101c;

    /* renamed from: d */
    public final InterfaceC1012b0 f102d;

    /* renamed from: e */
    public final C1034g2 f103e;

    static {
        HashMap map = new HashMap();
        f100f = map;
        map.put(1, AbstractC1324j.f4544f);
        map.put(8, AbstractC1324j.f4542d);
        map.put(6, AbstractC1324j.f4541c);
        map.put(5, AbstractC1324j.f4540b);
        map.put(4, AbstractC1324j.f4539a);
        map.put(0, AbstractC1324j.f4543e);
    }

    public C0067c(InterfaceC1131y0 interfaceC1131y0, InterfaceC1012b0 interfaceC1012b0, C1034g2 c1034g2) {
        this.f101c = interfaceC1131y0;
        this.f102d = interfaceC1012b0;
        this.f103e = c1034g2;
    }

    /* renamed from: d */
    public static boolean m144d(InterfaceC1018c2 interfaceC1018c2) {
        return (interfaceC1018c2 instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) interfaceC1018c2).mo2927c();
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return this.f101c.mo138a(i11) && m145c(i11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        if (mo138a(i11)) {
            return this.f101c.mo139b(i11);
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m145c(int i11) {
        AbstractC1324j abstractC1324j = (AbstractC1324j) f100f.get(Integer.valueOf(i11));
        if (abstractC1324j == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.f103e.m4101c(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.mo5014b(this.f102d, abstractC1324j) && !m144d(videoQualityQuirk)) {
                return false;
            }
        }
        return true;
    }
}
