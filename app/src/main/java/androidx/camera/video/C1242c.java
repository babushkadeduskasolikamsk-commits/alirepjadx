package androidx.camera.video;

import androidx.camera.video.MediaSpec;

/* renamed from: androidx.camera.video.c */
/* loaded from: classes3.dex */
public final class C1242c extends MediaSpec {

    /* renamed from: a */
    public final AbstractC1355y0 f4319a;

    /* renamed from: b */
    public final AudioSpec f4320b;

    /* renamed from: c */
    public final int f4321c;

    /* renamed from: androidx.camera.video.c$b */
    public static final class b extends MediaSpec.AbstractC1229a {

        /* renamed from: a */
        public AbstractC1355y0 f4322a;

        /* renamed from: b */
        public AudioSpec f4323b;

        /* renamed from: c */
        public Integer f4324c;

        @Override // androidx.camera.video.MediaSpec.AbstractC1229a
        /* renamed from: a */
        public MediaSpec mo4833a() {
            String str = "";
            if (this.f4322a == null) {
                str = " videoSpec";
            }
            if (this.f4323b == null) {
                str = str + " audioSpec";
            }
            if (this.f4324c == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new C1242c(this.f4322a, this.f4323b, this.f4324c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.MediaSpec.AbstractC1229a
        /* renamed from: c */
        public AbstractC1355y0 mo4835c() {
            AbstractC1355y0 abstractC1355y0 = this.f4322a;
            if (abstractC1355y0 != null) {
                return abstractC1355y0;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        @Override // androidx.camera.video.MediaSpec.AbstractC1229a
        /* renamed from: d */
        public MediaSpec.AbstractC1229a mo4836d(AudioSpec audioSpec) {
            if (audioSpec == null) {
                throw new NullPointerException("Null audioSpec");
            }
            this.f4323b = audioSpec;
            return this;
        }

        @Override // androidx.camera.video.MediaSpec.AbstractC1229a
        /* renamed from: e */
        public MediaSpec.AbstractC1229a mo4837e(int i11) {
            this.f4324c = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.video.MediaSpec.AbstractC1229a
        /* renamed from: f */
        public MediaSpec.AbstractC1229a mo4838f(AbstractC1355y0 abstractC1355y0) {
            if (abstractC1355y0 == null) {
                throw new NullPointerException("Null videoSpec");
            }
            this.f4322a = abstractC1355y0;
            return this;
        }

        public b() {
        }

        public b(MediaSpec mediaSpec) {
            this.f4322a = mediaSpec.mo4831d();
            this.f4323b = mediaSpec.mo4829b();
            this.f4324c = Integer.valueOf(mediaSpec.mo4830c());
        }
    }

    @Override // androidx.camera.video.MediaSpec
    /* renamed from: b */
    public AudioSpec mo4829b() {
        return this.f4320b;
    }

    @Override // androidx.camera.video.MediaSpec
    /* renamed from: c */
    public int mo4830c() {
        return this.f4321c;
    }

    @Override // androidx.camera.video.MediaSpec
    /* renamed from: d */
    public AbstractC1355y0 mo4831d() {
        return this.f4319a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MediaSpec) {
            MediaSpec mediaSpec = (MediaSpec) obj;
            if (this.f4319a.equals(mediaSpec.mo4831d()) && this.f4320b.equals(mediaSpec.mo4829b()) && this.f4321c == mediaSpec.mo4830c()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.MediaSpec
    /* renamed from: g */
    public MediaSpec.AbstractC1229a mo4832g() {
        return new b(this);
    }

    public int hashCode() {
        return ((((this.f4319a.hashCode() ^ 1000003) * 1000003) ^ this.f4320b.hashCode()) * 1000003) ^ this.f4321c;
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.f4319a + ", audioSpec=" + this.f4320b + ", outputFormat=" + this.f4321c + "}";
    }

    public C1242c(AbstractC1355y0 abstractC1355y0, AudioSpec audioSpec, int i11) {
        this.f4319a = abstractC1355y0;
        this.f4320b = audioSpec;
        this.f4321c = i11;
    }
}
