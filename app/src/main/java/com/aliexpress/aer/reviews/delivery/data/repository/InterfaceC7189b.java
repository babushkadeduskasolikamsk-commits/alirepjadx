package com.aliexpress.aer.reviews.delivery.data.repository;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.reviews.delivery.data.repository.b */
/* loaded from: classes4.dex */
public interface InterfaceC7189b {

    /* renamed from: com.aliexpress.aer.reviews.delivery.data.repository.b$a */
    public static final class a {

        /* renamed from: a */
        public final long f22602a;

        /* renamed from: b */
        public final int f22603b;

        /* renamed from: c */
        public final List f22604c;

        /* renamed from: d */
        public final String f22605d;

        public a(long j11, int i11, List reasonIds, String comment) {
            Intrinsics.checkNotNullParameter(reasonIds, "reasonIds");
            Intrinsics.checkNotNullParameter(comment, "comment");
            this.f22602a = j11;
            this.f22603b = i11;
            this.f22604c = reasonIds;
            this.f22605d = comment;
        }

        /* renamed from: a */
        public final String m27400a() {
            return this.f22605d;
        }

        /* renamed from: b */
        public final int m27401b() {
            return this.f22603b;
        }

        /* renamed from: c */
        public final long m27402c() {
            return this.f22602a;
        }

        /* renamed from: d */
        public final List m27403d() {
            return this.f22604c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22602a == aVar.f22602a && this.f22603b == aVar.f22603b && Intrinsics.areEqual(this.f22604c, aVar.f22604c) && Intrinsics.areEqual(this.f22605d, aVar.f22605d);
        }

        public int hashCode() {
            return (((((AbstractC0051k.m126a(this.f22602a) * 31) + this.f22603b) * 31) + this.f22604c.hashCode()) * 31) + this.f22605d.hashCode();
        }

        public String toString() {
            return "DeliveryReviewData(orderId=" + this.f22602a + ", grade=" + this.f22603b + ", reasonIds=" + this.f22604c + ", comment=" + this.f22605d + ")";
        }
    }

    /* renamed from: a */
    Object mo27398a(a aVar, Continuation continuation);
}
