package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;

/* renamed from: com.google.android.datatransport.cct.internal.d */
/* loaded from: classes.dex */
public final class C8878d extends NetworkConnectionInfo {

    /* renamed from: a */
    public final NetworkConnectionInfo.NetworkType f27710a;

    /* renamed from: b */
    public final NetworkConnectionInfo.MobileSubtype f27711b;

    /* renamed from: com.google.android.datatransport.cct.internal.d$b */
    public static final class b extends NetworkConnectionInfo.AbstractC8874a {

        /* renamed from: a */
        public NetworkConnectionInfo.NetworkType f27712a;

        /* renamed from: b */
        public NetworkConnectionInfo.MobileSubtype f27713b;

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.AbstractC8874a
        /* renamed from: a */
        public NetworkConnectionInfo mo33579a() {
            return new C8878d(this.f27712a, this.f27713b);
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.AbstractC8874a
        /* renamed from: b */
        public NetworkConnectionInfo.AbstractC8874a mo33580b(NetworkConnectionInfo.MobileSubtype mobileSubtype) {
            this.f27713b = mobileSubtype;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.AbstractC8874a
        /* renamed from: c */
        public NetworkConnectionInfo.AbstractC8874a mo33581c(NetworkConnectionInfo.NetworkType networkType) {
            this.f27712a = networkType;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    /* renamed from: b */
    public NetworkConnectionInfo.MobileSubtype mo33577b() {
        return this.f27711b;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    /* renamed from: c */
    public NetworkConnectionInfo.NetworkType mo33578c() {
        return this.f27710a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NetworkConnectionInfo) {
            NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
            NetworkConnectionInfo.NetworkType networkType = this.f27710a;
            if (networkType != null ? networkType.equals(networkConnectionInfo.mo33578c()) : networkConnectionInfo.mo33578c() == null) {
                NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f27711b;
                if (mobileSubtype != null ? mobileSubtype.equals(networkConnectionInfo.mo33577b()) : networkConnectionInfo.mo33577b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType networkType = this.f27710a;
        int iHashCode = ((networkType == null ? 0 : networkType.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f27711b;
        return iHashCode ^ (mobileSubtype != null ? mobileSubtype.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f27710a + ", mobileSubtype=" + this.f27711b + "}";
    }

    public C8878d(NetworkConnectionInfo.NetworkType networkType, NetworkConnectionInfo.MobileSubtype mobileSubtype) {
        this.f27710a = networkType;
        this.f27711b = mobileSubtype;
    }
}
