package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import android.util.Size;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.C1267c;

/* renamed from: androidx.camera.video.internal.encoder.f1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1278f1 implements InterfaceC1291k {

    /* renamed from: androidx.camera.video.internal.encoder.f1$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC1278f1 mo5158a();

        /* renamed from: b */
        public abstract a mo5159b(int i11);

        /* renamed from: c */
        public abstract a mo5160c(int i11);

        /* renamed from: d */
        public abstract a mo5161d(AbstractC1281g1 abstractC1281g1);

        /* renamed from: e */
        public abstract a mo5162e(int i11);

        /* renamed from: f */
        public abstract a mo5163f(int i11);

        /* renamed from: g */
        public abstract a mo5164g(Timebase timebase);

        /* renamed from: h */
        public abstract a mo5165h(String str);

        /* renamed from: i */
        public abstract a mo5166i(int i11);

        /* renamed from: j */
        public abstract a mo5167j(Size size);
    }

    /* renamed from: d */
    public static a m5177d() {
        return new C1267c.b().mo5166i(-1).mo5163f(1).mo5160c(2130708361).mo5161d(AbstractC1281g1.f4473a);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1291k
    /* renamed from: a */
    public MediaFormat mo5178a() {
        Size sizeMo5157k = mo5157k();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(mo5149b(), sizeMo5157k.getWidth(), sizeMo5157k.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", mo5152f());
        mediaFormatCreateVideoFormat.setInteger("bitrate", mo5151e());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", mo5154h());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", mo5155i());
        if (mo5156j() != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", mo5156j());
        }
        AbstractC1281g1 abstractC1281g1Mo5153g = mo5153g();
        if (abstractC1281g1Mo5153g.mo5169c() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", abstractC1281g1Mo5153g.mo5169c());
        }
        if (abstractC1281g1Mo5153g.mo5170d() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", abstractC1281g1Mo5153g.mo5170d());
        }
        if (abstractC1281g1Mo5153g.mo5168b() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", abstractC1281g1Mo5153g.mo5168b());
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1291k
    /* renamed from: b */
    public abstract String mo5149b();

    @Override // androidx.camera.video.internal.encoder.InterfaceC1291k
    /* renamed from: c */
    public abstract Timebase mo5150c();

    /* renamed from: e */
    public abstract int mo5151e();

    /* renamed from: f */
    public abstract int mo5152f();

    /* renamed from: g */
    public abstract AbstractC1281g1 mo5153g();

    /* renamed from: h */
    public abstract int mo5154h();

    /* renamed from: i */
    public abstract int mo5155i();

    /* renamed from: j */
    public abstract int mo5156j();

    /* renamed from: k */
    public abstract Size mo5157k();
}
