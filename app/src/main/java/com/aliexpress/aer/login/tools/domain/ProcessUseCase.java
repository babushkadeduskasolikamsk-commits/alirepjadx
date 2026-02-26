package com.aliexpress.aer.login.tools.domain;

import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ProcessUseCase {

    /* renamed from: a */
    public final InterfaceC5762g f19821a;

    /* renamed from: b */
    public final InterfaceC5767l f19822b;

    /* renamed from: com.aliexpress.aer.login.tools.domain.ProcessUseCase$a */
    public static abstract class AbstractC5771a {

        /* renamed from: com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$a */
        public static final class a extends AbstractC5771a {

            /* renamed from: a */
            public static final a f19823a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 1578779804;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$b */
        public static final class b extends AbstractC5771a {

            /* renamed from: a */
            public static final b f19824a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 798184213;
            }

            public String toString() {
                return "Success";
            }
        }

        /* renamed from: com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$c */
        public static final class c extends AbstractC5771a {

            /* renamed from: a */
            public final String f19825a;

            /* renamed from: b */
            public final VerificationResendCodeData f19826b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String phone, VerificationResendCodeData data) {
                super(null);
                Intrinsics.checkNotNullParameter(phone, "phone");
                Intrinsics.checkNotNullParameter(data, "data");
                this.f19825a = phone;
                this.f19826b = data;
            }

            /* renamed from: a */
            public final VerificationResendCodeData m23268a() {
                return this.f19826b;
            }

            /* renamed from: b */
            public final String m23269b() {
                return this.f19825a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f19825a, cVar.f19825a) && Intrinsics.areEqual(this.f19826b, cVar.f19826b);
            }

            public int hashCode() {
                return (this.f19825a.hashCode() * 31) + this.f19826b.hashCode();
            }

            public String toString() {
                return "VerificationByPhone(phone=" + this.f19825a + ", data=" + this.f19826b + ")";
            }
        }

        public /* synthetic */ AbstractC5771a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5771a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.tools.domain.ProcessUseCase$b */
    public /* synthetic */ class C5772b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19827a;

        static {
            int[] iArr = new int[ProcessStateResponse.Result.ActionType.values().length];
            try {
                iArr[ProcessStateResponse.Result.ActionType.IDENTITY_VERIFICATION_BY_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f19827a = iArr;
        }
    }

    public ProcessUseCase(InterfaceC5762g processRepository, InterfaceC5767l verificationByPhoneInitRepository) {
        Intrinsics.checkNotNullParameter(processRepository, "processRepository");
        Intrinsics.checkNotNullParameter(verificationByPhoneInitRepository, "verificationByPhoneInitRepository");
        this.f19821a = processRepository;
        this.f19822b = verificationByPhoneInitRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23266a(kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.domain.ProcessUseCase.m23266a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23267b(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.tools.domain.ProcessUseCase$rollback$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.tools.domain.ProcessUseCase$rollback$1 r0 = (com.aliexpress.aer.login.tools.domain.ProcessUseCase$rollback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.domain.ProcessUseCase$rollback$1 r0 = new com.aliexpress.aer.login.tools.domain.ProcessUseCase$rollback$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.login.tools.utils.b r7 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r2 = r7.m23357b()
            r4 = 0
            java.lang.Boolean r2 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23363c(r2, r4, r3, r4)
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 != 0) goto L7f
            j$.util.concurrent.ConcurrentHashMap r2 = r7.m23360e()
            java.lang.String r2 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r2, r4, r3, r4)
            if (r2 == 0) goto L7f
            int r2 = r2.length()
            if (r2 != 0) goto L5b
            goto L7f
        L5b:
            com.aliexpress.aer.login.tools.data.repositories.g r2 = r6.f19821a
            com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody r5 = new com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody
            j$.util.concurrent.ConcurrentHashMap r7 = r7.m23360e()
            java.lang.String r7 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r7, r4, r3, r4)
            r5.<init>(r7)
            r0.label = r3
            java.lang.Object r7 = r2.mo23228b(r5, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            com.aliexpress.aer.login.tools.data.repositories.g$a r7 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a) r7
            boolean r7 = r7 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g.a.c
            if (r7 == 0) goto L7c
            com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$b r7 = com.aliexpress.aer.login.tools.domain.ProcessUseCase.AbstractC5771a.b.f19824a
            return r7
        L7c:
            com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$a r7 = com.aliexpress.aer.login.tools.domain.ProcessUseCase.AbstractC5771a.a.f19823a
            return r7
        L7f:
            com.aliexpress.aer.login.tools.domain.ProcessUseCase$a$b r7 = com.aliexpress.aer.login.tools.domain.ProcessUseCase.AbstractC5771a.b.f19824a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.domain.ProcessUseCase.m23267b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
