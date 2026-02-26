package androidx.camera.core.impl;

import androidx.camera.core.impl.EncoderProfilesProxy;

/* renamed from: androidx.camera.core.impl.e */
/* loaded from: classes3.dex */
public final class C1023e extends EncoderProfilesProxy.AudioProfileProxy {

    /* renamed from: a */
    public final int f3652a;

    /* renamed from: b */
    public final String f3653b;

    /* renamed from: c */
    public final int f3654c;

    /* renamed from: d */
    public final int f3655d;

    /* renamed from: e */
    public final int f3656e;

    /* renamed from: f */
    public final int f3657f;

    public C1023e(int i11, String str, int i12, int i13, int i14, int i15) {
        this.f3652a = i11;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f3653b = str;
        this.f3654c = i12;
        this.f3655d = i13;
        this.f3656e = i14;
        this.f3657f = i15;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: b */
    public int mo3926b() {
        return this.f3654c;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: c */
    public int mo3927c() {
        return this.f3656e;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: d */
    public int mo3928d() {
        return this.f3652a;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: e */
    public String mo3929e() {
        return this.f3653b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncoderProfilesProxy.AudioProfileProxy) {
            EncoderProfilesProxy.AudioProfileProxy audioProfileProxy = (EncoderProfilesProxy.AudioProfileProxy) obj;
            if (this.f3652a == audioProfileProxy.mo3928d() && this.f3653b.equals(audioProfileProxy.mo3929e()) && this.f3654c == audioProfileProxy.mo3926b() && this.f3655d == audioProfileProxy.mo3931g() && this.f3656e == audioProfileProxy.mo3927c() && this.f3657f == audioProfileProxy.mo3930f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: f */
    public int mo3930f() {
        return this.f3657f;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.AudioProfileProxy
    /* renamed from: g */
    public int mo3931g() {
        return this.f3655d;
    }

    public int hashCode() {
        return ((((((((((this.f3652a ^ 1000003) * 1000003) ^ this.f3653b.hashCode()) * 1000003) ^ this.f3654c) * 1000003) ^ this.f3655d) * 1000003) ^ this.f3656e) * 1000003) ^ this.f3657f;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.f3652a + ", mediaType=" + this.f3653b + ", bitrate=" + this.f3654c + ", sampleRate=" + this.f3655d + ", channels=" + this.f3656e + ", profile=" + this.f3657f + "}";
    }
}
