package p005a1;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.AbstractC1614i;
import p315j$.util.Objects;

/* renamed from: a1.l */
/* loaded from: classes3.dex */
public class C0052l extends C0056p {

    /* renamed from: a1.l$a */
    public static final class a {

        /* renamed from: a */
        public final OutputConfiguration f75a;

        /* renamed from: b */
        public String f76b;

        /* renamed from: c */
        public boolean f77c;

        /* renamed from: d */
        public long f78d = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f75a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f75a, aVar.f75a) && this.f77c == aVar.f77c && this.f78d == aVar.f78d && Objects.equals(this.f76b, aVar.f76b);
        }

        public int hashCode() {
            int iHashCode = this.f75a.hashCode() ^ 31;
            int i11 = (this.f77c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i12 = (i11 << 5) - i11;
            String str = this.f76b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i12;
            return AbstractC0051k.m126a(this.f78d) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public C0052l(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    /* renamed from: j */
    public static C0052l m127j(OutputConfiguration outputConfiguration) {
        return new C0052l(new a(outputConfiguration));
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: c */
    public void mo120c(long j11) {
        ((a) this.f84a).f78d = j11;
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: d */
    public void mo121d(String str) {
        ((a) this.f84a).f76b = str;
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: e */
    public String mo122e() {
        return ((a) this.f84a).f76b;
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: f */
    public void mo123f() {
        ((a) this.f84a).f77c = true;
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    public Surface getSurface() {
        return ((OutputConfiguration) mo125h()).getSurface();
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: h */
    public Object mo125h() {
        AbstractC1614i.m7162a(this.f84a instanceof a);
        return ((a) this.f84a).f75a;
    }

    @Override // p005a1.C0056p
    /* renamed from: i */
    public boolean mo128i() {
        return ((a) this.f84a).f77c;
    }

    public C0052l(Object obj) {
        super(obj);
    }
}
