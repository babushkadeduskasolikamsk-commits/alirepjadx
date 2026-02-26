package p766y1;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.internal.encoder.AbstractC1278f1;
import androidx.core.util.InterfaceC1615j;
import p315j$.util.Objects;

/* renamed from: y1.e */
/* loaded from: classes3.dex */
public class C23101e implements InterfaceC1615j {

    /* renamed from: a */
    public final String f68490a;

    /* renamed from: b */
    public final Timebase f68491b;

    /* renamed from: c */
    public final AbstractC1355y0 f68492c;

    /* renamed from: d */
    public final Size f68493d;

    /* renamed from: e */
    public final EncoderProfilesProxy.VideoProfileProxy f68494e;

    /* renamed from: f */
    public final DynamicRange f68495f;

    /* renamed from: g */
    public final Range f68496g;

    public C23101e(String str, Timebase timebase, AbstractC1355y0 abstractC1355y0, Size size, EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, DynamicRange dynamicRange, Range range) {
        this.f68490a = str;
        this.f68491b = timebase;
        this.f68492c = abstractC1355y0;
        this.f68493d = size;
        this.f68494e = videoProfileProxy;
        this.f68495f = dynamicRange;
        this.f68496g = range;
    }

    /* renamed from: b */
    private int m73080b() {
        int iMo3937f = this.f68494e.mo3937f();
        Range range = this.f68496g;
        Range range2 = SurfaceRequest.f3384p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) this.f68496g.clamp(Integer.valueOf(iMo3937f))).intValue() : iMo3937f;
        AbstractC0967c1.m3806a("VidEncVdPrflRslvr", String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", Integer.valueOf(iIntValue), Integer.valueOf(iMo3937f), Objects.equals(this.f68496g, range2) ? this.f68496g : "<UNSPECIFIED>"));
        return iIntValue;
    }

    @Override // androidx.core.util.InterfaceC1615j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1278f1 get() {
        int iM73080b = m73080b();
        AbstractC0967c1.m3806a("VidEncVdPrflRslvr", "Resolved VIDEO frame rate: " + iM73080b + "fps");
        Range rangeMo4970c = this.f68492c.mo4970c();
        AbstractC0967c1.m3806a("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iM73076e = AbstractC23099c.m73076e(this.f68494e.mo3934c(), this.f68495f.m3520a(), this.f68494e.mo3933b(), iM73080b, this.f68494e.mo3937f(), this.f68493d.getWidth(), this.f68494e.mo3942k(), this.f68493d.getHeight(), this.f68494e.mo3939h(), rangeMo4970c);
        int iMo3941j = this.f68494e.mo3941j();
        return AbstractC1278f1.m5177d().mo5165h(this.f68490a).mo5164g(this.f68491b).mo5167j(this.f68493d).mo5159b(iM73076e).mo5162e(iM73080b).mo5166i(iMo3941j).mo5161d(AbstractC23099c.m73073b(this.f68490a, iMo3941j)).mo5158a();
    }
}
