package androidx.camera.video.internal.encoder;

import android.util.Size;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.AbstractC1278f1;

/* renamed from: androidx.camera.video.internal.encoder.c */
/* loaded from: classes3.dex */
public final class C1267c extends AbstractC1278f1 {

    /* renamed from: a */
    public final String f4434a;

    /* renamed from: b */
    public final int f4435b;

    /* renamed from: c */
    public final Timebase f4436c;

    /* renamed from: d */
    public final Size f4437d;

    /* renamed from: e */
    public final int f4438e;

    /* renamed from: f */
    public final AbstractC1281g1 f4439f;

    /* renamed from: g */
    public final int f4440g;

    /* renamed from: h */
    public final int f4441h;

    /* renamed from: i */
    public final int f4442i;

    /* renamed from: androidx.camera.video.internal.encoder.c$b */
    public static final class b extends AbstractC1278f1.a {

        /* renamed from: a */
        public String f4443a;

        /* renamed from: b */
        public Integer f4444b;

        /* renamed from: c */
        public Timebase f4445c;

        /* renamed from: d */
        public Size f4446d;

        /* renamed from: e */
        public Integer f4447e;

        /* renamed from: f */
        public AbstractC1281g1 f4448f;

        /* renamed from: g */
        public Integer f4449g;

        /* renamed from: h */
        public Integer f4450h;

        /* renamed from: i */
        public Integer f4451i;

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: a */
        public AbstractC1278f1 mo5158a() {
            String str = "";
            if (this.f4443a == null) {
                str = " mimeType";
            }
            if (this.f4444b == null) {
                str = str + " profile";
            }
            if (this.f4445c == null) {
                str = str + " inputTimebase";
            }
            if (this.f4446d == null) {
                str = str + " resolution";
            }
            if (this.f4447e == null) {
                str = str + " colorFormat";
            }
            if (this.f4448f == null) {
                str = str + " dataSpace";
            }
            if (this.f4449g == null) {
                str = str + " frameRate";
            }
            if (this.f4450h == null) {
                str = str + " IFrameInterval";
            }
            if (this.f4451i == null) {
                str = str + " bitrate";
            }
            if (str.isEmpty()) {
                return new C1267c(this.f4443a, this.f4444b.intValue(), this.f4445c, this.f4446d, this.f4447e.intValue(), this.f4448f, this.f4449g.intValue(), this.f4450h.intValue(), this.f4451i.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: b */
        public AbstractC1278f1.a mo5159b(int i11) {
            this.f4451i = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: c */
        public AbstractC1278f1.a mo5160c(int i11) {
            this.f4447e = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: d */
        public AbstractC1278f1.a mo5161d(AbstractC1281g1 abstractC1281g1) {
            if (abstractC1281g1 == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.f4448f = abstractC1281g1;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: e */
        public AbstractC1278f1.a mo5162e(int i11) {
            this.f4449g = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: f */
        public AbstractC1278f1.a mo5163f(int i11) {
            this.f4450h = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: g */
        public AbstractC1278f1.a mo5164g(Timebase timebase) {
            if (timebase == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f4445c = timebase;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: h */
        public AbstractC1278f1.a mo5165h(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f4443a = str;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: i */
        public AbstractC1278f1.a mo5166i(int i11) {
            this.f4444b = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.AbstractC1278f1.a
        /* renamed from: j */
        public AbstractC1278f1.a mo5167j(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f4446d = size;
            return this;
        }
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1, androidx.camera.video.internal.encoder.InterfaceC1291k
    /* renamed from: b */
    public String mo5149b() {
        return this.f4434a;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1, androidx.camera.video.internal.encoder.InterfaceC1291k
    /* renamed from: c */
    public Timebase mo5150c() {
        return this.f4436c;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: e */
    public int mo5151e() {
        return this.f4442i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1278f1) {
            AbstractC1278f1 abstractC1278f1 = (AbstractC1278f1) obj;
            if (this.f4434a.equals(abstractC1278f1.mo5149b()) && this.f4435b == abstractC1278f1.mo5156j() && this.f4436c.equals(abstractC1278f1.mo5150c()) && this.f4437d.equals(abstractC1278f1.mo5157k()) && this.f4438e == abstractC1278f1.mo5152f() && this.f4439f.equals(abstractC1278f1.mo5153g()) && this.f4440g == abstractC1278f1.mo5154h() && this.f4441h == abstractC1278f1.mo5155i() && this.f4442i == abstractC1278f1.mo5151e()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: f */
    public int mo5152f() {
        return this.f4438e;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: g */
    public AbstractC1281g1 mo5153g() {
        return this.f4439f;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: h */
    public int mo5154h() {
        return this.f4440g;
    }

    public int hashCode() {
        return ((((((((((((((((this.f4434a.hashCode() ^ 1000003) * 1000003) ^ this.f4435b) * 1000003) ^ this.f4436c.hashCode()) * 1000003) ^ this.f4437d.hashCode()) * 1000003) ^ this.f4438e) * 1000003) ^ this.f4439f.hashCode()) * 1000003) ^ this.f4440g) * 1000003) ^ this.f4441h) * 1000003) ^ this.f4442i;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: i */
    public int mo5155i() {
        return this.f4441h;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: j */
    public int mo5156j() {
        return this.f4435b;
    }

    @Override // androidx.camera.video.internal.encoder.AbstractC1278f1
    /* renamed from: k */
    public Size mo5157k() {
        return this.f4437d;
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f4434a + ", profile=" + this.f4435b + ", inputTimebase=" + this.f4436c + ", resolution=" + this.f4437d + ", colorFormat=" + this.f4438e + ", dataSpace=" + this.f4439f + ", frameRate=" + this.f4440g + ", IFrameInterval=" + this.f4441h + ", bitrate=" + this.f4442i + "}";
    }

    public C1267c(String str, int i11, Timebase timebase, Size size, int i12, AbstractC1281g1 abstractC1281g1, int i13, int i14, int i15) {
        this.f4434a = str;
        this.f4435b = i11;
        this.f4436c = timebase;
        this.f4437d = size;
        this.f4438e = i12;
        this.f4439f = abstractC1281g1;
        this.f4440g = i13;
        this.f4441h = i14;
        this.f4442i = i15;
    }
}
