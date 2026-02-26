package androidx.camera.core.impl;

import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.SessionConfig;
import java.util.List;

/* renamed from: androidx.camera.core.impl.i */
/* loaded from: classes3.dex */
public final class C1039i extends SessionConfig.AbstractC1002f {

    /* renamed from: a */
    public final DeferrableSurface f3710a;

    /* renamed from: b */
    public final List f3711b;

    /* renamed from: c */
    public final String f3712c;

    /* renamed from: d */
    public final int f3713d;

    /* renamed from: e */
    public final int f3714e;

    /* renamed from: f */
    public final DynamicRange f3715f;

    /* renamed from: androidx.camera.core.impl.i$b */
    public static final class b extends SessionConfig.AbstractC1002f.a {

        /* renamed from: a */
        public DeferrableSurface f3716a;

        /* renamed from: b */
        public List f3717b;

        /* renamed from: c */
        public String f3718c;

        /* renamed from: d */
        public Integer f3719d;

        /* renamed from: e */
        public Integer f3720e;

        /* renamed from: f */
        public DynamicRange f3721f;

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: a */
        public SessionConfig.AbstractC1002f mo4014a() {
            String str = "";
            if (this.f3716a == null) {
                str = " surface";
            }
            if (this.f3717b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f3719d == null) {
                str = str + " mirrorMode";
            }
            if (this.f3720e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f3721f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new C1039i(this.f3716a, this.f3717b, this.f3718c, this.f3719d.intValue(), this.f3720e.intValue(), this.f3721f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: b */
        public SessionConfig.AbstractC1002f.a mo4015b(DynamicRange dynamicRange) {
            if (dynamicRange == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f3721f = dynamicRange;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: c */
        public SessionConfig.AbstractC1002f.a mo4016c(int i11) {
            this.f3719d = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: d */
        public SessionConfig.AbstractC1002f.a mo4017d(String str) {
            this.f3718c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: e */
        public SessionConfig.AbstractC1002f.a mo4018e(List list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f3717b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f.a
        /* renamed from: f */
        public SessionConfig.AbstractC1002f.a mo4019f(int i11) {
            this.f3720e = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: g */
        public SessionConfig.AbstractC1002f.a m4110g(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f3716a = deferrableSurface;
            return this;
        }
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: b */
    public DynamicRange mo4008b() {
        return this.f3715f;
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: c */
    public int mo4009c() {
        return this.f3713d;
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: d */
    public String mo4010d() {
        return this.f3712c;
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: e */
    public List mo4011e() {
        return this.f3711b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SessionConfig.AbstractC1002f) {
            SessionConfig.AbstractC1002f abstractC1002f = (SessionConfig.AbstractC1002f) obj;
            if (this.f3710a.equals(abstractC1002f.mo4012f()) && this.f3711b.equals(abstractC1002f.mo4011e()) && ((str = this.f3712c) != null ? str.equals(abstractC1002f.mo4010d()) : abstractC1002f.mo4010d() == null) && this.f3713d == abstractC1002f.mo4009c() && this.f3714e == abstractC1002f.mo4013g() && this.f3715f.equals(abstractC1002f.mo4008b())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: f */
    public DeferrableSurface mo4012f() {
        return this.f3710a;
    }

    @Override // androidx.camera.core.impl.SessionConfig.AbstractC1002f
    /* renamed from: g */
    public int mo4013g() {
        return this.f3714e;
    }

    public int hashCode() {
        int iHashCode = (((this.f3710a.hashCode() ^ 1000003) * 1000003) ^ this.f3711b.hashCode()) * 1000003;
        String str = this.f3712c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f3713d) * 1000003) ^ this.f3714e) * 1000003) ^ this.f3715f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f3710a + ", sharedSurfaces=" + this.f3711b + ", physicalCameraId=" + this.f3712c + ", mirrorMode=" + this.f3713d + ", surfaceGroupId=" + this.f3714e + ", dynamicRange=" + this.f3715f + "}";
    }

    public C1039i(DeferrableSurface deferrableSurface, List list, String str, int i11, int i12, DynamicRange dynamicRange) {
        this.f3710a = deferrableSurface;
        this.f3711b = list;
        this.f3712c = str;
        this.f3713d = i11;
        this.f3714e = i12;
        this.f3715f = dynamicRange;
    }
}
