package p766y1;

import androidx.camera.core.impl.EncoderProfilesProxy;
import p766y1.AbstractC23102f;

/* renamed from: y1.a */
/* loaded from: classes3.dex */
public final class C23097a extends AbstractC23102f {

    /* renamed from: a */
    public final String f68474a;

    /* renamed from: b */
    public final int f68475b;

    /* renamed from: c */
    public final EncoderProfilesProxy.VideoProfileProxy f68476c;

    /* renamed from: y1.a$b */
    public static final class b extends AbstractC23102f.a {

        /* renamed from: a */
        public String f68477a;

        /* renamed from: b */
        public Integer f68478b;

        /* renamed from: c */
        public EncoderProfilesProxy.VideoProfileProxy f68479c;

        @Override // p766y1.AbstractC23102f.a
        /* renamed from: b */
        public AbstractC23102f mo73068b() {
            String str = "";
            if (this.f68477a == null) {
                str = " mimeType";
            }
            if (this.f68478b == null) {
                str = str + " profile";
            }
            if (str.isEmpty()) {
                return new C23097a(this.f68477a, this.f68478b.intValue(), this.f68479c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p766y1.AbstractC23102f.a
        /* renamed from: c */
        public AbstractC23102f.a mo73069c(EncoderProfilesProxy.VideoProfileProxy videoProfileProxy) {
            this.f68479c = videoProfileProxy;
            return this;
        }

        /* renamed from: d */
        public AbstractC23102f.a m73070d(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f68477a = str;
            return this;
        }

        @Override // p766y1.AbstractC23098b.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC23102f.a mo73067a(int i11) {
            this.f68478b = Integer.valueOf(i11);
            return this;
        }
    }

    @Override // p766y1.AbstractC23098b
    /* renamed from: a */
    public String mo73064a() {
        return this.f68474a;
    }

    @Override // p766y1.AbstractC23098b
    /* renamed from: b */
    public int mo73065b() {
        return this.f68475b;
    }

    @Override // p766y1.AbstractC23102f
    /* renamed from: d */
    public EncoderProfilesProxy.VideoProfileProxy mo73066d() {
        return this.f68476c;
    }

    public boolean equals(Object obj) {
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxy;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC23102f) {
            AbstractC23102f abstractC23102f = (AbstractC23102f) obj;
            if (this.f68474a.equals(abstractC23102f.mo73064a()) && this.f68475b == abstractC23102f.mo73065b() && ((videoProfileProxy = this.f68476c) != null ? videoProfileProxy.equals(abstractC23102f.mo73066d()) : abstractC23102f.mo73066d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f68474a.hashCode() ^ 1000003) * 1000003) ^ this.f68475b) * 1000003;
        EncoderProfilesProxy.VideoProfileProxy videoProfileProxy = this.f68476c;
        return iHashCode ^ (videoProfileProxy == null ? 0 : videoProfileProxy.hashCode());
    }

    public String toString() {
        return "VideoMimeInfo{mimeType=" + this.f68474a + ", profile=" + this.f68475b + ", compatibleVideoProfile=" + this.f68476c + "}";
    }

    public C23097a(String str, int i11, EncoderProfilesProxy.VideoProfileProxy videoProfileProxy) {
        this.f68474a = str;
        this.f68475b = i11;
        this.f68476c = videoProfileProxy;
    }
}
