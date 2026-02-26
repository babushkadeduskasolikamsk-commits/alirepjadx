package androidx.camera.core.impl;

import androidx.camera.core.impl.EncoderProfilesProxy;

/* renamed from: androidx.camera.core.impl.g */
/* loaded from: classes3.dex */
public final class C1031g extends EncoderProfilesProxy.VideoProfileProxy {

    /* renamed from: a */
    public final int f3694a;

    /* renamed from: b */
    public final String f3695b;

    /* renamed from: c */
    public final int f3696c;

    /* renamed from: d */
    public final int f3697d;

    /* renamed from: e */
    public final int f3698e;

    /* renamed from: f */
    public final int f3699f;

    /* renamed from: g */
    public final int f3700g;

    /* renamed from: h */
    public final int f3701h;

    /* renamed from: i */
    public final int f3702i;

    /* renamed from: j */
    public final int f3703j;

    public C1031g(int i11, String str, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.f3694a = i11;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f3695b = str;
        this.f3696c = i12;
        this.f3697d = i13;
        this.f3698e = i14;
        this.f3699f = i15;
        this.f3700g = i16;
        this.f3701h = i17;
        this.f3702i = i18;
        this.f3703j = i19;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: b */
    public int mo3933b() {
        return this.f3701h;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: c */
    public int mo3934c() {
        return this.f3696c;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: d */
    public int mo3935d() {
        return this.f3702i;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: e */
    public int mo3936e() {
        return this.f3694a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncoderProfilesProxy.VideoProfileProxy) {
            EncoderProfilesProxy.VideoProfileProxy videoProfileProxy = (EncoderProfilesProxy.VideoProfileProxy) obj;
            if (this.f3694a == videoProfileProxy.mo3936e() && this.f3695b.equals(videoProfileProxy.mo3940i()) && this.f3696c == videoProfileProxy.mo3934c() && this.f3697d == videoProfileProxy.mo3937f() && this.f3698e == videoProfileProxy.mo3942k() && this.f3699f == videoProfileProxy.mo3939h() && this.f3700g == videoProfileProxy.mo3941j() && this.f3701h == videoProfileProxy.mo3933b() && this.f3702i == videoProfileProxy.mo3935d() && this.f3703j == videoProfileProxy.mo3938g()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: f */
    public int mo3937f() {
        return this.f3697d;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: g */
    public int mo3938g() {
        return this.f3703j;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: h */
    public int mo3939h() {
        return this.f3699f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f3694a ^ 1000003) * 1000003) ^ this.f3695b.hashCode()) * 1000003) ^ this.f3696c) * 1000003) ^ this.f3697d) * 1000003) ^ this.f3698e) * 1000003) ^ this.f3699f) * 1000003) ^ this.f3700g) * 1000003) ^ this.f3701h) * 1000003) ^ this.f3702i) * 1000003) ^ this.f3703j;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: i */
    public String mo3940i() {
        return this.f3695b;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: j */
    public int mo3941j() {
        return this.f3700g;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy.VideoProfileProxy
    /* renamed from: k */
    public int mo3942k() {
        return this.f3698e;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.f3694a + ", mediaType=" + this.f3695b + ", bitrate=" + this.f3696c + ", frameRate=" + this.f3697d + ", width=" + this.f3698e + ", height=" + this.f3699f + ", profile=" + this.f3700g + ", bitDepth=" + this.f3701h + ", chromaSubsampling=" + this.f3702i + ", hdrFormat=" + this.f3703j + "}";
    }
}
