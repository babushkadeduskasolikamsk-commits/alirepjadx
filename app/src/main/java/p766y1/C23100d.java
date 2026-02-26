package p766y1;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.internal.encoder.AbstractC1278f1;
import androidx.core.util.InterfaceC1615j;
import p315j$.util.Objects;
import p801z1.AbstractC23296b;

/* renamed from: y1.d */
/* loaded from: classes3.dex */
public class C23100d implements InterfaceC1615j {

    /* renamed from: g */
    public static final Size f68482g = new Size(1280, 720);

    /* renamed from: h */
    public static final Range f68483h = new Range(1, 60);

    /* renamed from: a */
    public final String f68484a;

    /* renamed from: b */
    public final Timebase f68485b;

    /* renamed from: c */
    public final AbstractC1355y0 f68486c;

    /* renamed from: d */
    public final Size f68487d;

    /* renamed from: e */
    public final DynamicRange f68488e;

    /* renamed from: f */
    public final Range f68489f;

    public C23100d(String str, Timebase timebase, AbstractC1355y0 abstractC1355y0, Size size, DynamicRange dynamicRange, Range range) {
        this.f68484a = str;
        this.f68485b = timebase;
        this.f68486c = abstractC1355y0;
        this.f68487d = size;
        this.f68488e = dynamicRange;
        this.f68489f = range;
    }

    @Override // androidx.core.util.InterfaceC1615j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1278f1 get() {
        int iM73079b = m73079b();
        AbstractC0967c1.m3806a("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rate: " + iM73079b + "fps");
        Range rangeMo4970c = this.f68486c.mo4970c();
        AbstractC0967c1.m3806a("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int iM3520a = this.f68488e.m3520a();
        int width = this.f68487d.getWidth();
        Size size = f68482g;
        int iM73076e = AbstractC23099c.m73076e(14000000, iM3520a, 8, iM73079b, 30, width, size.getWidth(), this.f68487d.getHeight(), size.getHeight(), rangeMo4970c);
        int iM73684a = AbstractC23296b.m73684a(this.f68484a, this.f68488e);
        return AbstractC1278f1.m5177d().mo5165h(this.f68484a).mo5164g(this.f68485b).mo5167j(this.f68487d).mo5159b(iM73076e).mo5162e(iM73079b).mo5166i(iM73684a).mo5161d(AbstractC23099c.m73073b(this.f68484a, iM73684a)).mo5158a();
    }

    /* renamed from: b */
    public final int m73079b() {
        Range range = this.f68489f;
        Range range2 = SurfaceRequest.f3384p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) f68483h.clamp((Integer) this.f68489f.getUpper())).intValue() : 30;
        AbstractC0967c1.m3806a("VidEncCfgDefaultRslvr", String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", Integer.valueOf(iIntValue), Objects.equals(this.f68489f, range2) ? this.f68489f : "<UNSPECIFIED>"));
        return iIntValue;
    }
}
