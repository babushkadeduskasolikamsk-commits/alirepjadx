package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetCainiaoAddressUseCase {

    /* renamed from: a */
    public final InterfaceC5386f f18547a;

    /* renamed from: b */
    public final InterfaceC5385e f18548b;

    /* renamed from: com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a */
    public interface InterfaceC5379a {

        /* renamed from: com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$a */
        public static final class a implements InterfaceC5379a {

            /* renamed from: a */
            public static final a f18549a = new a();
        }

        /* renamed from: com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$b */
        public static final class b implements InterfaceC5379a {

            /* renamed from: a */
            public final CainiaoAddress f18550a;

            public b(CainiaoAddress data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f18550a = data;
            }

            /* renamed from: a */
            public final CainiaoAddress m21792a() {
                return this.f18550a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f18550a, ((b) obj).f18550a);
            }

            public int hashCode() {
                return this.f18550a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f18550a + ")";
            }
        }
    }

    public GetCainiaoAddressUseCase(InterfaceC5386f getByPostalCodeRepository, InterfaceC5385e getByGpsRepository) {
        Intrinsics.checkNotNullParameter(getByPostalCodeRepository, "getByPostalCodeRepository");
        Intrinsics.checkNotNullParameter(getByGpsRepository, "getByGpsRepository");
        this.f18547a = getByPostalCodeRepository;
        this.f18548b = getByGpsRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r12 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (r12 != r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21791a(java.lang.String r9, java.lang.String r10, com.aliexpress.aer.delivery.address.domain.model.Location r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r12
            com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$execute$1 r0 = (com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$execute$1 r0 = new com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$execute$1
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L43
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r12)
            goto L89
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r7.L$1
            r11 = r9
            com.aliexpress.aer.delivery.address.domain.model.Location r11 = (com.aliexpress.aer.delivery.address.domain.model.Location) r11
            java.lang.Object r9 = r7.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5e
        L43:
            kotlin.ResultKt.throwOnFailure(r12)
            if (r10 == 0) goto L70
            int r12 = r10.length()
            if (r12 != 0) goto L4f
            goto L70
        L4f:
            com.aliexpress.aer.delivery.address.domain.f r12 = r8.f18547a
            r7.L$0 = r9
            r7.L$1 = r11
            r7.label = r3
            java.lang.Object r12 = r12.mo21741a(r9, r10, r7)
            if (r12 != r0) goto L5e
            goto L88
        L5e:
            com.aliexpress.aer.delivery.address.domain.f$a r12 = (com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a) r12
            boolean r10 = r12 instanceof com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.b
            if (r10 == 0) goto L70
            com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$b r9 = new com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$b
            com.aliexpress.aer.delivery.address.domain.f$a$b r12 = (com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.b) r12
            com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress r10 = r12.m21805a()
            r9.<init>(r10)
            return r9
        L70:
            com.aliexpress.aer.delivery.address.domain.e r1 = r8.f18548b
            double r3 = r11.getLongitude()
            double r5 = r11.getLatitude()
            r10 = 0
            r7.L$0 = r10
            r7.L$1 = r10
            r7.label = r2
            r2 = r9
            java.lang.Object r12 = r1.mo21740a(r2, r3, r5, r7)
            if (r12 != r0) goto L89
        L88:
            return r0
        L89:
            com.aliexpress.aer.delivery.address.domain.e$a r12 = (com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a) r12
            boolean r9 = r12 instanceof com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.AbstractC23556a
            if (r9 == 0) goto L92
            com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$a r9 = com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase.InterfaceC5379a.a.f18549a
            return r9
        L92:
            boolean r9 = r12 instanceof com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.b
            if (r9 == 0) goto La2
            com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$b r9 = new com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase$a$b
            com.aliexpress.aer.delivery.address.domain.e$a$b r12 = (com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.b) r12
            com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress r10 = r12.m21804a()
            r9.<init>(r10)
            return r9
        La2:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.domain.GetCainiaoAddressUseCase.m21791a(java.lang.String, java.lang.String, com.aliexpress.aer.delivery.address.domain.model.Location, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
