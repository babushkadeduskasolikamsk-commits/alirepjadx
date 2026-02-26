package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.AudioSpec;

/* renamed from: androidx.camera.video.a */
/* loaded from: classes3.dex */
public final class C1238a extends AudioSpec {

    /* renamed from: d */
    public final Range f4303d;

    /* renamed from: e */
    public final int f4304e;

    /* renamed from: f */
    public final int f4305f;

    /* renamed from: g */
    public final Range f4306g;

    /* renamed from: h */
    public final int f4307h;

    /* renamed from: androidx.camera.video.a$b */
    public static final class b extends AudioSpec.AbstractC1228a {

        /* renamed from: a */
        public Range f4308a;

        /* renamed from: b */
        public Integer f4309b;

        /* renamed from: c */
        public Integer f4310c;

        /* renamed from: d */
        public Range f4311d;

        /* renamed from: e */
        public Integer f4312e;

        @Override // androidx.camera.video.AudioSpec.AbstractC1228a
        /* renamed from: a */
        public AudioSpec mo4821a() {
            String str = "";
            if (this.f4308a == null) {
                str = " bitrate";
            }
            if (this.f4309b == null) {
                str = str + " sourceFormat";
            }
            if (this.f4310c == null) {
                str = str + " source";
            }
            if (this.f4311d == null) {
                str = str + " sampleRate";
            }
            if (this.f4312e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new C1238a(this.f4308a, this.f4309b.intValue(), this.f4310c.intValue(), this.f4311d, this.f4312e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.AudioSpec.AbstractC1228a
        /* renamed from: b */
        public AudioSpec.AbstractC1228a mo4822b(Range range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f4308a = range;
            return this;
        }

        @Override // androidx.camera.video.AudioSpec.AbstractC1228a
        /* renamed from: c */
        public AudioSpec.AbstractC1228a mo4823c(int i11) {
            this.f4312e = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.AudioSpec.AbstractC1228a
        /* renamed from: d */
        public AudioSpec.AbstractC1228a mo4824d(Range range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.f4311d = range;
            return this;
        }

        @Override // androidx.camera.video.AudioSpec.AbstractC1228a
        /* renamed from: e */
        public AudioSpec.AbstractC1228a mo4825e(int i11) {
            this.f4310c = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: f */
        public AudioSpec.AbstractC1228a m4950f(int i11) {
            this.f4309b = Integer.valueOf(i11);
            return this;
        }
    }

    @Override // androidx.camera.video.AudioSpec
    /* renamed from: b */
    public Range mo4816b() {
        return this.f4303d;
    }

    @Override // androidx.camera.video.AudioSpec
    /* renamed from: c */
    public int mo4817c() {
        return this.f4307h;
    }

    @Override // androidx.camera.video.AudioSpec
    /* renamed from: d */
    public Range mo4818d() {
        return this.f4306g;
    }

    @Override // androidx.camera.video.AudioSpec
    /* renamed from: e */
    public int mo4819e() {
        return this.f4305f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AudioSpec) {
            AudioSpec audioSpec = (AudioSpec) obj;
            if (this.f4303d.equals(audioSpec.mo4816b()) && this.f4304e == audioSpec.mo4820f() && this.f4305f == audioSpec.mo4819e() && this.f4306g.equals(audioSpec.mo4818d()) && this.f4307h == audioSpec.mo4817c()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.AudioSpec
    /* renamed from: f */
    public int mo4820f() {
        return this.f4304e;
    }

    public int hashCode() {
        return ((((((((this.f4303d.hashCode() ^ 1000003) * 1000003) ^ this.f4304e) * 1000003) ^ this.f4305f) * 1000003) ^ this.f4306g.hashCode()) * 1000003) ^ this.f4307h;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f4303d + ", sourceFormat=" + this.f4304e + ", source=" + this.f4305f + ", sampleRate=" + this.f4306g + ", channelCount=" + this.f4307h + "}";
    }

    public C1238a(Range range, int i11, int i12, Range range2, int i13) {
        this.f4303d = range;
        this.f4304e = i11;
        this.f4305f = i12;
        this.f4306g = range2;
        this.f4307h = i13;
    }
}
