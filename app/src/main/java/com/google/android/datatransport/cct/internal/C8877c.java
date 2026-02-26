package com.google.android.datatransport.cct.internal;

import az.AbstractC3119m;
import com.google.android.datatransport.cct.internal.ComplianceData;

/* renamed from: com.google.android.datatransport.cct.internal.c */
/* loaded from: classes3.dex */
public final class C8877c extends ComplianceData {

    /* renamed from: a */
    public final AbstractC3119m f27706a;

    /* renamed from: b */
    public final ComplianceData.ProductIdOrigin f27707b;

    /* renamed from: com.google.android.datatransport.cct.internal.c$b */
    public static final class b extends ComplianceData.AbstractC8873a {

        /* renamed from: a */
        public AbstractC3119m f27708a;

        /* renamed from: b */
        public ComplianceData.ProductIdOrigin f27709b;

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.AbstractC8873a
        /* renamed from: a */
        public ComplianceData mo33573a() {
            return new C8877c(this.f27708a, this.f27709b);
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.AbstractC8873a
        /* renamed from: b */
        public ComplianceData.AbstractC8873a mo33574b(AbstractC3119m abstractC3119m) {
            this.f27708a = abstractC3119m;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.AbstractC8873a
        /* renamed from: c */
        public ComplianceData.AbstractC8873a mo33575c(ComplianceData.ProductIdOrigin productIdOrigin) {
            this.f27709b = productIdOrigin;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    /* renamed from: b */
    public AbstractC3119m mo33571b() {
        return this.f27706a;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    /* renamed from: c */
    public ComplianceData.ProductIdOrigin mo33572c() {
        return this.f27707b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComplianceData) {
            ComplianceData complianceData = (ComplianceData) obj;
            AbstractC3119m abstractC3119m = this.f27706a;
            if (abstractC3119m != null ? abstractC3119m.equals(complianceData.mo33571b()) : complianceData.mo33571b() == null) {
                ComplianceData.ProductIdOrigin productIdOrigin = this.f27707b;
                if (productIdOrigin != null ? productIdOrigin.equals(complianceData.mo33572c()) : complianceData.mo33572c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC3119m abstractC3119m = this.f27706a;
        int iHashCode = ((abstractC3119m == null ? 0 : abstractC3119m.hashCode()) ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin productIdOrigin = this.f27707b;
        return iHashCode ^ (productIdOrigin != null ? productIdOrigin.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f27706a + ", productIdOrigin=" + this.f27707b + "}";
    }

    public C8877c(AbstractC3119m abstractC3119m, ComplianceData.ProductIdOrigin productIdOrigin) {
        this.f27706a = abstractC3119m;
        this.f27707b = productIdOrigin;
    }
}
