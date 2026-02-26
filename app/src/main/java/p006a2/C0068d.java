package p006a2;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.encoder.AbstractC1284h1;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import androidx.core.util.AbstractC1614i;
import java.util.HashSet;
import java.util.Set;
import p729x1.AbstractC22873c;

/* renamed from: a2.d */
/* loaded from: classes3.dex */
public class C0068d implements InterfaceC1287i1 {

    /* renamed from: a */
    public final InterfaceC1287i1 f104a;

    /* renamed from: b */
    public final Range f105b;

    /* renamed from: c */
    public final Range f106c;

    /* renamed from: d */
    public final Set f107d;

    public C0068d(InterfaceC1287i1 interfaceC1287i1) {
        HashSet hashSet = new HashSet();
        this.f107d = hashSet;
        this.f104a = interfaceC1287i1;
        int iMo152f = interfaceC1287i1.mo152f();
        this.f105b = Range.create(Integer.valueOf(iMo152f), Integer.valueOf(((int) Math.ceil(4096.0d / iMo152f)) * iMo152f));
        int iMo149c = interfaceC1287i1.mo149c();
        this.f106c = Range.create(Integer.valueOf(iMo149c), Integer.valueOf(((int) Math.ceil(2160.0d / iMo149c)) * iMo149c));
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.m5022d());
    }

    /* renamed from: l */
    public static InterfaceC1287i1 m146l(InterfaceC1287i1 interfaceC1287i1, Size size) {
        if (!(interfaceC1287i1 instanceof C0068d)) {
            if (AbstractC22873c.m72509b(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                interfaceC1287i1 = new C0068d(interfaceC1287i1);
            } else if (size != null && !interfaceC1287i1.mo151e(size.getWidth(), size.getHeight())) {
                AbstractC0967c1.m3817l("VideoEncoderInfoWrapper", String.format("Detected that the device does not support a size %s that should be valid in widths/heights = %s/%s", size, interfaceC1287i1.mo155i(), interfaceC1287i1.mo156j()));
                interfaceC1287i1 = new C0068d(interfaceC1287i1);
            }
        }
        if (size != null && (interfaceC1287i1 instanceof C0068d)) {
            ((C0068d) interfaceC1287i1).m157k(size);
        }
        return interfaceC1287i1;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: a */
    public boolean mo147a() {
        return this.f104a.mo147a();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: b */
    public Range mo148b(int i11) {
        AbstractC1614i.m7163b(this.f106c.contains((Range) Integer.valueOf(i11)) && i11 % this.f104a.mo149c() == 0, "Not supported height: " + i11 + " which is not in " + this.f106c + " or can not be divided by alignment " + this.f104a.mo149c());
        return this.f105b;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: c */
    public int mo149c() {
        return this.f104a.mo149c();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: d */
    public boolean mo150d(int i11, int i12) {
        if (this.f104a.mo150d(i11, i12)) {
            return true;
        }
        for (Size size : this.f107d) {
            if (size.getWidth() == i11 && size.getHeight() == i12) {
                return true;
            }
        }
        return this.f105b.contains((Range) Integer.valueOf(i11)) && this.f106c.contains((Range) Integer.valueOf(i12)) && i11 % this.f104a.mo152f() == 0 && i12 % this.f104a.mo149c() == 0;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: e */
    public /* synthetic */ boolean mo151e(int i11, int i12) {
        return AbstractC1284h1.m5184a(this, i11, i12);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: f */
    public int mo152f() {
        return this.f104a.mo152f();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: g */
    public Range mo153g() {
        return this.f104a.mo153g();
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: h */
    public Range mo154h(int i11) {
        AbstractC1614i.m7163b(this.f105b.contains((Range) Integer.valueOf(i11)) && i11 % this.f104a.mo152f() == 0, "Not supported width: " + i11 + " which is not in " + this.f105b + " or can not be divided by alignment " + this.f104a.mo152f());
        return this.f106c;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: i */
    public Range mo155i() {
        return this.f105b;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1287i1
    /* renamed from: j */
    public Range mo156j() {
        return this.f106c;
    }

    /* renamed from: k */
    public final void m157k(Size size) {
        this.f107d.add(size);
    }
}
