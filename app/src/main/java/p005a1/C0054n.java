package p005a1;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.AbstractC1614i;
import p315j$.util.Objects;

/* renamed from: a1.n */
/* loaded from: classes3.dex */
public class C0054n extends C0053m {

    /* renamed from: a1.n$a */
    public static final class a {

        /* renamed from: a */
        public final OutputConfiguration f82a;

        /* renamed from: b */
        public long f83b = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f82a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f82a, aVar.f82a) && this.f83b == aVar.f83b;
        }

        public int hashCode() {
            int iHashCode = this.f82a.hashCode() ^ 31;
            return AbstractC0051k.m126a(this.f83b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    public C0054n(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    /* renamed from: l */
    public static C0054n m130l(OutputConfiguration outputConfiguration) {
        return new C0054n(new a(outputConfiguration));
    }

    @Override // p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: c */
    public void mo120c(long j11) {
        ((a) this.f84a).f83b = j11;
    }

    @Override // p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: d */
    public void mo121d(String str) {
        ((OutputConfiguration) mo125h()).setPhysicalCameraId(str);
    }

    @Override // p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: e */
    public String mo122e() {
        return null;
    }

    @Override // p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: h */
    public Object mo125h() {
        AbstractC1614i.m7162a(this.f84a instanceof a);
        return ((a) this.f84a).f82a;
    }

    public C0054n(Object obj) {
        super(obj);
    }
}
