package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.common.InterfaceC12002j0;

/* renamed from: com.google.firebase.crashlytics.internal.common.c */
/* loaded from: classes5.dex */
public final class C11987c extends InterfaceC12002j0.a {

    /* renamed from: a */
    public final String f36215a;

    /* renamed from: b */
    public final String f36216b;

    /* renamed from: c */
    public final String f36217c;

    public C11987c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f36215a = str;
        this.f36216b = str2;
        this.f36217c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12002j0.a
    /* renamed from: c */
    public String mo43175c() {
        return this.f36215a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12002j0.a
    /* renamed from: d */
    public String mo43176d() {
        return this.f36217c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InterfaceC12002j0.a
    /* renamed from: e */
    public String mo43177e() {
        return this.f36216b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC12002j0.a) {
            InterfaceC12002j0.a aVar = (InterfaceC12002j0.a) obj;
            if (this.f36215a.equals(aVar.mo43175c()) && ((str = this.f36216b) != null ? str.equals(aVar.mo43177e()) : aVar.mo43177e() == null) && ((str2 = this.f36217c) != null ? str2.equals(aVar.mo43176d()) : aVar.mo43176d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f36215a.hashCode() ^ 1000003) * 1000003;
        String str = this.f36216b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f36217c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f36215a + ", firebaseInstallationId=" + this.f36216b + ", firebaseAuthenticationToken=" + this.f36217c + "}";
    }
}
