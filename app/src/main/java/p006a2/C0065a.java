package p006a2;

import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1131y0;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p632u0.InterfaceC21967a;

/* renamed from: a2.a */
/* loaded from: classes3.dex */
public class C0065a implements InterfaceC1131y0 {

    /* renamed from: c */
    public final InterfaceC1131y0 f95c;

    /* renamed from: d */
    public Map f96d;

    public C0065a(InterfaceC1131y0 interfaceC1131y0, C1034g2 c1034g2, InterfaceC1012b0 interfaceC1012b0, InterfaceC21967a interfaceC21967a) {
        this.f95c = interfaceC1131y0;
        List listM4101c = c1034g2.m4101c(ExtraSupportedQualityQuirk.class);
        if (listM4101c.isEmpty()) {
            return;
        }
        AbstractC1614i.m7170i(listM4101c.size() == 1);
        Map mapM5018d = ((ExtraSupportedQualityQuirk) listM4101c.get(0)).m5018d(interfaceC1012b0, interfaceC1131y0, interfaceC21967a);
        if (mapM5018d != null) {
            this.f96d = new HashMap(mapM5018d);
        }
    }

    /* renamed from: c */
    private EncoderProfilesProxy m137c(int i11) {
        Map map = this.f96d;
        return (map == null || !map.containsKey(Integer.valueOf(i11))) ? this.f95c.mo139b(i11) : (EncoderProfilesProxy) this.f96d.get(Integer.valueOf(i11));
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: a */
    public boolean mo138a(int i11) {
        return m137c(i11) != null;
    }

    @Override // androidx.camera.core.impl.InterfaceC1131y0
    /* renamed from: b */
    public EncoderProfilesProxy mo139b(int i11) {
        return m137c(i11);
    }
}
