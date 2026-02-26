package p694w1;

import androidx.camera.core.impl.EncoderProfilesProxy;
import java.util.List;

/* renamed from: w1.a */
/* loaded from: classes3.dex */
public final class C22619a extends AbstractC22624f {

    /* renamed from: a */
    public final int f67238a;

    /* renamed from: b */
    public final int f67239b;

    /* renamed from: c */
    public final List f67240c;

    /* renamed from: d */
    public final List f67241d;

    /* renamed from: e */
    public final EncoderProfilesProxy.AudioProfileProxy f67242e;

    /* renamed from: f */
    public final EncoderProfilesProxy.VideoProfileProxy f67243f;

    public C22619a(int i11, int i12, List list, List list2, EncoderProfilesProxy.AudioProfileProxy audioProfileProxy, EncoderProfilesProxy.VideoProfileProxy videoProfileProxy) {
        this.f67238a = i11;
        this.f67239b = i12;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f67240c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f67241d = list2;
        this.f67242e = audioProfileProxy;
        if (videoProfileProxy == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f67243f = videoProfileProxy;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: a */
    public int mo3921a() {
        return this.f67238a;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: b */
    public List mo3922b() {
        return this.f67241d;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: c */
    public int mo3923c() {
        return this.f67239b;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: d */
    public List mo3924d() {
        return this.f67240c;
    }

    public boolean equals(Object obj) {
        EncoderProfilesProxy.AudioProfileProxy audioProfileProxy;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC22624f) {
            AbstractC22624f abstractC22624f = (AbstractC22624f) obj;
            if (this.f67238a == abstractC22624f.mo3921a() && this.f67239b == abstractC22624f.mo3923c() && this.f67240c.equals(abstractC22624f.mo3924d()) && this.f67241d.equals(abstractC22624f.mo3922b()) && ((audioProfileProxy = this.f67242e) != null ? audioProfileProxy.equals(abstractC22624f.mo72014g()) : abstractC22624f.mo72014g() == null) && this.f67243f.equals(abstractC22624f.mo72015h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p694w1.AbstractC22624f
    /* renamed from: g */
    public EncoderProfilesProxy.AudioProfileProxy mo72014g() {
        return this.f67242e;
    }

    @Override // p694w1.AbstractC22624f
    /* renamed from: h */
    public EncoderProfilesProxy.VideoProfileProxy mo72015h() {
        return this.f67243f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f67238a ^ 1000003) * 1000003) ^ this.f67239b) * 1000003) ^ this.f67240c.hashCode()) * 1000003) ^ this.f67241d.hashCode()) * 1000003;
        EncoderProfilesProxy.AudioProfileProxy audioProfileProxy = this.f67242e;
        return ((iHashCode ^ (audioProfileProxy == null ? 0 : audioProfileProxy.hashCode())) * 1000003) ^ this.f67243f.hashCode();
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f67238a + ", recommendedFileFormat=" + this.f67239b + ", audioProfiles=" + this.f67240c + ", videoProfiles=" + this.f67241d + ", defaultAudioProfile=" + this.f67242e + ", defaultVideoProfile=" + this.f67243f + "}";
    }
}
