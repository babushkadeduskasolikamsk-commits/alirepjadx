package p005a1;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.AbstractC1614i;
import p315j$.util.Objects;

/* renamed from: a1.m */
/* loaded from: classes3.dex */
public class C0053m extends C0052l {

    /* renamed from: a1.m$a */
    public static final class a {

        /* renamed from: a */
        public final OutputConfiguration f79a;

        /* renamed from: b */
        public String f80b;

        /* renamed from: c */
        public long f81c = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f79a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f79a, aVar.f79a) && this.f81c == aVar.f81c && Objects.equals(this.f80b, aVar.f80b);
        }

        public int hashCode() {
            int iHashCode = this.f79a.hashCode() ^ 31;
            int i11 = (iHashCode << 5) - iHashCode;
            String str = this.f80b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return AbstractC0051k.m126a(this.f81c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public C0053m(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    /* renamed from: k */
    public static C0053m m129k(OutputConfiguration outputConfiguration) {
        return new C0053m(new a(outputConfiguration));
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: b */
    public void mo119b(Surface surface) {
        ((OutputConfiguration) mo125h()).addSurface(surface);
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: c */
    public void mo120c(long j11) {
        ((a) this.f84a).f81c = j11;
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: d */
    public void mo121d(String str) {
        ((a) this.f84a).f80b = str;
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: e */
    public String mo122e() {
        return ((a) this.f84a).f80b;
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: f */
    public void mo123f() {
        ((OutputConfiguration) mo125h()).enableSurfaceSharing();
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: h */
    public Object mo125h() {
        AbstractC1614i.m7162a(this.f84a instanceof a);
        return ((a) this.f84a).f79a;
    }

    @Override // p005a1.C0052l, p005a1.C0056p
    /* renamed from: i */
    public final boolean mo128i() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    public C0053m(Object obj) {
        super(obj);
    }
}
