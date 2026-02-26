package androidx.camera.core.impl;

import androidx.camera.core.impl.EncoderProfilesProxy;
import java.util.List;

/* renamed from: androidx.camera.core.impl.f */
/* loaded from: classes3.dex */
public final class C1027f extends EncoderProfilesProxy.AbstractC0995a {

    /* renamed from: a */
    public final int f3673a;

    /* renamed from: b */
    public final int f3674b;

    /* renamed from: c */
    public final List f3675c;

    /* renamed from: d */
    public final List f3676d;

    public C1027f(int i11, int i12, List list, List list2) {
        this.f3673a = i11;
        this.f3674b = i12;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f3675c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f3676d = list2;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: a */
    public int mo3921a() {
        return this.f3673a;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: b */
    public List mo3922b() {
        return this.f3676d;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: c */
    public int mo3923c() {
        return this.f3674b;
    }

    @Override // androidx.camera.core.impl.EncoderProfilesProxy
    /* renamed from: d */
    public List mo3924d() {
        return this.f3675c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncoderProfilesProxy.AbstractC0995a) {
            EncoderProfilesProxy.AbstractC0995a abstractC0995a = (EncoderProfilesProxy.AbstractC0995a) obj;
            if (this.f3673a == abstractC0995a.mo3921a() && this.f3674b == abstractC0995a.mo3923c() && this.f3675c.equals(abstractC0995a.mo3924d()) && this.f3676d.equals(abstractC0995a.mo3922b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f3673a ^ 1000003) * 1000003) ^ this.f3674b) * 1000003) ^ this.f3675c.hashCode()) * 1000003) ^ this.f3676d.hashCode();
    }

    public String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f3673a + ", recommendedFileFormat=" + this.f3674b + ", audioProfiles=" + this.f3675c + ", videoProfiles=" + this.f3676d + "}";
    }
}
