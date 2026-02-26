package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import android.util.Range;
import androidx.camera.core.AbstractC0967c1;
import p006a2.C0068d;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;
import p801z1.AbstractC23295a;

/* renamed from: androidx.camera.video.internal.encoder.k1 */
/* loaded from: classes3.dex */
public class C1293k1 extends AbstractC1319x0 implements InterfaceC1287i1 {

    /* renamed from: d */
    public static final InterfaceC21967a f4484d = new InterfaceC21967a() { // from class: androidx.camera.video.internal.encoder.j1
        @Override // p632u0.InterfaceC21967a
        public final Object apply(Object obj) {
            return C1293k1.m5186k((AbstractC1278f1) obj);
        }
    };

    /* renamed from: c */
    public final MediaCodecInfo.VideoCapabilities f4485c;

    public C1293k1(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.f4533b.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.f4485c = videoCapabilities;
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC1287i1 m5186k(AbstractC1278f1 abstractC1278f1) {
        try {
            return C0068d.m146l(m5187l(abstractC1278f1), null);
        } catch (InvalidConfigException e11) {
            AbstractC0967c1.m3818m("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e11);
            return null;
        }
    }

    /* renamed from: l */
    public static C1293k1 m5187l(AbstractC1278f1 abstractC1278f1) {
        return new C1293k1(AbstractC23295a.m73683c(abstractC1278f1), abstractC1278f1.mo5149b());
    }

    /* renamed from: m */
    public static IllegalArgumentException m5188m(Throwable th2) {
        return th2 instanceof IllegalArgumentException ? (IllegalArgumentException) th2 : new IllegalArgumentException(th2);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: a */
    public boolean mo147a() {
        return true;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: b */
    public Range mo148b(int i11) {
        try {
            return this.f4485c.getSupportedWidthsFor(i11);
        } catch (Throwable th2) {
            throw m5188m(th2);
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: c */
    public int mo149c() {
        return this.f4485c.getHeightAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: d */
    public boolean mo150d(int i11, int i12) {
        return this.f4485c.isSizeSupported(i11, i12);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: e */
    public /* synthetic */ boolean mo151e(int i11, int i12) {
        return AbstractC1284h1.m5184a(this, i11, i12);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: f */
    public int mo152f() {
        return this.f4485c.getWidthAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: g */
    public Range mo153g() {
        return this.f4485c.getBitrateRange();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: h */
    public Range mo154h(int i11) {
        try {
            return this.f4485c.getSupportedHeightsFor(i11);
        } catch (Throwable th2) {
            throw m5188m(th2);
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: i */
    public Range mo155i() {
        return this.f4485c.getSupportedWidths();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: j */
    public Range mo156j() {
        return this.f4485c.getSupportedHeights();
    }
}
