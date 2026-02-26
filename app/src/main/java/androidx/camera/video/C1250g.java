package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.AbstractC1355y0;

/* renamed from: androidx.camera.video.g */
/* loaded from: classes3.dex */
public final class C1250g extends AbstractC1355y0 {

    /* renamed from: d */
    public final C1330m f4339d;

    /* renamed from: e */
    public final Range f4340e;

    /* renamed from: f */
    public final Range f4341f;

    /* renamed from: g */
    public final int f4342g;

    /* renamed from: androidx.camera.video.g$b */
    public static final class b extends AbstractC1355y0.a {

        /* renamed from: a */
        public C1330m f4343a;

        /* renamed from: b */
        public Range f4344b;

        /* renamed from: c */
        public Range f4345c;

        /* renamed from: d */
        public Integer f4346d;

        @Override // androidx.camera.video.AbstractC1355y0.a
        /* renamed from: a */
        public AbstractC1355y0 mo4974a() {
            String str = "";
            if (this.f4343a == null) {
                str = " qualitySelector";
            }
            if (this.f4344b == null) {
                str = str + " frameRate";
            }
            if (this.f4345c == null) {
                str = str + " bitrate";
            }
            if (this.f4346d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new C1250g(this.f4343a, this.f4344b, this.f4345c, this.f4346d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.AbstractC1355y0.a
        /* renamed from: b */
        public AbstractC1355y0.a mo4975b(int i11) {
            this.f4346d = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.AbstractC1355y0.a
        /* renamed from: c */
        public AbstractC1355y0.a mo4976c(Range range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f4345c = range;
            return this;
        }

        @Override // androidx.camera.video.AbstractC1355y0.a
        /* renamed from: d */
        public AbstractC1355y0.a mo4977d(Range range) {
            if (range == null) {
                throw new NullPointerException("Null frameRate");
            }
            this.f4344b = range;
            return this;
        }

        @Override // androidx.camera.video.AbstractC1355y0.a
        /* renamed from: e */
        public AbstractC1355y0.a mo4978e(C1330m c1330m) {
            if (c1330m == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.f4343a = c1330m;
            return this;
        }

        public b() {
        }

        public b(AbstractC1355y0 abstractC1355y0) {
            this.f4343a = abstractC1355y0.mo4972e();
            this.f4344b = abstractC1355y0.mo4971d();
            this.f4345c = abstractC1355y0.mo4970c();
            this.f4346d = Integer.valueOf(abstractC1355y0.mo4969b());
        }
    }

    @Override // androidx.camera.video.AbstractC1355y0
    /* renamed from: b */
    public int mo4969b() {
        return this.f4342g;
    }

    @Override // androidx.camera.video.AbstractC1355y0
    /* renamed from: c */
    public Range mo4970c() {
        return this.f4341f;
    }

    @Override // androidx.camera.video.AbstractC1355y0
    /* renamed from: d */
    public Range mo4971d() {
        return this.f4340e;
    }

    @Override // androidx.camera.video.AbstractC1355y0
    /* renamed from: e */
    public C1330m mo4972e() {
        return this.f4339d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1355y0) {
            AbstractC1355y0 abstractC1355y0 = (AbstractC1355y0) obj;
            if (this.f4339d.equals(abstractC1355y0.mo4972e()) && this.f4340e.equals(abstractC1355y0.mo4971d()) && this.f4341f.equals(abstractC1355y0.mo4970c()) && this.f4342g == abstractC1355y0.mo4969b()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.AbstractC1355y0
    /* renamed from: f */
    public AbstractC1355y0.a mo4973f() {
        return new b(this);
    }

    public int hashCode() {
        return ((((((this.f4339d.hashCode() ^ 1000003) * 1000003) ^ this.f4340e.hashCode()) * 1000003) ^ this.f4341f.hashCode()) * 1000003) ^ this.f4342g;
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f4339d + ", frameRate=" + this.f4340e + ", bitrate=" + this.f4341f + ", aspectRatio=" + this.f4342g + "}";
    }

    public C1250g(C1330m c1330m, Range range, Range range2, int i11) {
        this.f4339d = c1330m;
        this.f4340e = range;
        this.f4341f = range2;
        this.f4342g = i11;
    }
}
