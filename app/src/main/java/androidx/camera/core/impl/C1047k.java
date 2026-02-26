package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1070p2;

/* renamed from: androidx.camera.core.impl.k */
/* loaded from: classes3.dex */
public final class C1047k extends AbstractC1070p2 {

    /* renamed from: b */
    public final Size f3733b;

    /* renamed from: c */
    public final DynamicRange f3734c;

    /* renamed from: d */
    public final Range f3735d;

    /* renamed from: e */
    public final Config f3736e;

    /* renamed from: f */
    public final boolean f3737f;

    /* renamed from: androidx.camera.core.impl.k$b */
    public static final class b extends AbstractC1070p2.a {

        /* renamed from: a */
        public Size f3738a;

        /* renamed from: b */
        public DynamicRange f3739b;

        /* renamed from: c */
        public Range f3740c;

        /* renamed from: d */
        public Config f3741d;

        /* renamed from: e */
        public Boolean f3742e;

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: a */
        public AbstractC1070p2 mo4152a() {
            String str = "";
            if (this.f3738a == null) {
                str = " resolution";
            }
            if (this.f3739b == null) {
                str = str + " dynamicRange";
            }
            if (this.f3740c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f3742e == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new C1047k(this.f3738a, this.f3739b, this.f3740c, this.f3741d, this.f3742e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: b */
        public AbstractC1070p2.a mo4153b(DynamicRange dynamicRange) {
            if (dynamicRange == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f3739b = dynamicRange;
            return this;
        }

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: c */
        public AbstractC1070p2.a mo4154c(Range range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f3740c = range;
            return this;
        }

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: d */
        public AbstractC1070p2.a mo4155d(Config config) {
            this.f3741d = config;
            return this;
        }

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: e */
        public AbstractC1070p2.a mo4156e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f3738a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.AbstractC1070p2.a
        /* renamed from: f */
        public AbstractC1070p2.a mo4157f(boolean z11) {
            this.f3742e = Boolean.valueOf(z11);
            return this;
        }

        public b() {
        }

        public b(AbstractC1070p2 abstractC1070p2) {
            this.f3738a = abstractC1070p2.mo4149e();
            this.f3739b = abstractC1070p2.mo4146b();
            this.f3740c = abstractC1070p2.mo4147c();
            this.f3741d = abstractC1070p2.mo4148d();
            this.f3742e = Boolean.valueOf(abstractC1070p2.mo4150f());
        }
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: b */
    public DynamicRange mo4146b() {
        return this.f3734c;
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: c */
    public Range mo4147c() {
        return this.f3735d;
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: d */
    public Config mo4148d() {
        return this.f3736e;
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: e */
    public Size mo4149e() {
        return this.f3733b;
    }

    public boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1070p2) {
            AbstractC1070p2 abstractC1070p2 = (AbstractC1070p2) obj;
            if (this.f3733b.equals(abstractC1070p2.mo4149e()) && this.f3734c.equals(abstractC1070p2.mo4146b()) && this.f3735d.equals(abstractC1070p2.mo4147c()) && ((config = this.f3736e) != null ? config.equals(abstractC1070p2.mo4148d()) : abstractC1070p2.mo4148d() == null) && this.f3737f == abstractC1070p2.mo4150f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: f */
    public boolean mo4150f() {
        return this.f3737f;
    }

    @Override // androidx.camera.core.impl.AbstractC1070p2
    /* renamed from: g */
    public AbstractC1070p2.a mo4151g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f3733b.hashCode() ^ 1000003) * 1000003) ^ this.f3734c.hashCode()) * 1000003) ^ this.f3735d.hashCode()) * 1000003;
        Config config = this.f3736e;
        return ((iHashCode ^ (config == null ? 0 : config.hashCode())) * 1000003) ^ (this.f3737f ? 1231 : 1237);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f3733b + ", dynamicRange=" + this.f3734c + ", expectedFrameRateRange=" + this.f3735d + ", implementationOptions=" + this.f3736e + ", zslDisabled=" + this.f3737f + "}";
    }

    public C1047k(Size size, DynamicRange dynamicRange, Range range, Config config, boolean z11) {
        this.f3733b = size;
        this.f3734c = dynamicRange;
        this.f3735d = range;
        this.f3736e = config;
        this.f3737f = z11;
    }
}
