package com.google.android.play.core.appupdate;

/* renamed from: com.google.android.play.core.appupdate.z */
/* loaded from: classes5.dex */
public final class C11151z extends AbstractC11129d {

    /* renamed from: a */
    public final int f34822a;

    /* renamed from: b */
    public final boolean f34823b;

    public /* synthetic */ C11151z(int i11, boolean z11, AbstractC11150y abstractC11150y) {
        this.f34822a = i11;
        this.f34823b = z11;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC11129d
    /* renamed from: a */
    public final boolean mo40396a() {
        return this.f34823b;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC11129d
    /* renamed from: b */
    public final int mo40397b() {
        return this.f34822a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC11129d) {
            AbstractC11129d abstractC11129d = (AbstractC11129d) obj;
            if (this.f34822a == abstractC11129d.mo40397b() && this.f34823b == abstractC11129d.mo40396a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f34822a ^ 1000003) * 1000003) ^ (true != this.f34823b ? 1237 : 1231);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f34822a + ", allowAssetPackDeletion=" + this.f34823b + "}";
    }
}
