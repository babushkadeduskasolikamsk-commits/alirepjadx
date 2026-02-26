package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.models.SMSLoginPhoneResult;
import com.aliexpress.aer.login.data.repositories.InterfaceC5709x;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RequestCodeUseCase {

    /* renamed from: a */
    public final InterfaceC5709x f19694a;

    /* renamed from: com.aliexpress.aer.login.domain.RequestCodeUseCase$a */
    public static abstract class AbstractC5722a {

        /* renamed from: com.aliexpress.aer.login.domain.RequestCodeUseCase$a$a */
        public static final class a extends AbstractC5722a {

            /* renamed from: a */
            public final String f19695a;

            public a(String str) {
                super(null);
                this.f19695a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f19695a, ((a) obj).f19695a);
            }

            public int hashCode() {
                String str = this.f19695a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "BusinessException(message=" + this.f19695a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.RequestCodeUseCase$a$b */
        public static final class b extends AbstractC5722a {

            /* renamed from: a */
            public static final b f19696a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1542437430;
            }

            public String toString() {
                return "NoResultError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.RequestCodeUseCase$a$c */
        public static final class c extends AbstractC5722a {

            /* renamed from: a */
            public static final c f19697a = new c();

            public c() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -893127087;
            }

            public String toString() {
                return "ServerError";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.RequestCodeUseCase$a$d */
        public static final class d extends AbstractC5722a {

            /* renamed from: a */
            public final SMSLoginPhoneResult f19698a;

            /* renamed from: b */
            public final List f19699b;

            /* renamed from: c */
            public final int f19700c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(SMSLoginPhoneResult result, List resendVerificationChannels, int i11) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(resendVerificationChannels, "resendVerificationChannels");
                this.f19698a = result;
                this.f19699b = resendVerificationChannels;
                this.f19700c = i11;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.f19698a, dVar.f19698a) && Intrinsics.areEqual(this.f19699b, dVar.f19699b) && this.f19700c == dVar.f19700c;
            }

            public int hashCode() {
                return (((this.f19698a.hashCode() * 31) + this.f19699b.hashCode()) * 31) + this.f19700c;
            }

            public String toString() {
                return "Success(result=" + this.f19698a + ", resendVerificationChannels=" + this.f19699b + ", resendCodeIntervalSec=" + this.f19700c + ")";
            }
        }

        public /* synthetic */ AbstractC5722a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5722a() {
        }
    }

    public RequestCodeUseCase(InterfaceC5709x loginRepository) {
        Intrinsics.checkNotNullParameter(loginRepository, "loginRepository");
        this.f19694a = loginRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23150a(java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.aliexpress.aer.login.domain.RequestCodeUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r12
            com.aliexpress.aer.login.domain.RequestCodeUseCase$execute$1 r0 = (com.aliexpress.aer.login.domain.RequestCodeUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.aliexpress.aer.login.domain.RequestCodeUseCase$execute$1 r0 = new com.aliexpress.aer.login.domain.RequestCodeUseCase$execute$1
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 1
            if (r1 == 0) goto L37
            if (r1 != r7) goto L2f
            java.lang.Object r9 = r6.L$0
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r9 = (com.aliexpress.aer.login.tools.dto.LoginVerificationChannel) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4d
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r5 = com.aliexpress.aer.login.tools.dto.LoginVerificationChannel.CALL
            com.aliexpress.aer.login.data.repositories.x r1 = r8.f19694a
            r6.L$0 = r5
            r6.label = r7
            r2 = r9
            r3 = r10
            r4 = r11
            java.lang.Object r12 = r1.mo22853a(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L4c
            return r0
        L4c:
            r9 = r5
        L4d:
            com.aliexpress.aer.login.data.repositories.x$a r12 = (com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a) r12
            boolean r10 = r12 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.d
            if (r10 == 0) goto L8c
            com.aliexpress.aer.login.data.repositories.x$a$d r12 = (com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.d) r12
            com.aliexpress.aer.login.data.models.SMSLoginPhoneResult r10 = r12.m23014a()
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r10 = r10.getChannel()
            if (r9 == r10) goto L70
            com.aliexpress.aer.login.data.models.SMSLoginPhoneResult r9 = r12.m23014a()
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r9 = r9.getChannel()
            if (r9 != 0) goto L6b
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r9 = com.aliexpress.aer.login.tools.dto.LoginVerificationChannel.SMS
        L6b:
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r9)
            goto L80
        L70:
            r9 = 2
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel[] r9 = new com.aliexpress.aer.login.tools.dto.LoginVerificationChannel[r9]
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r10 = com.aliexpress.aer.login.tools.dto.LoginVerificationChannel.SMS
            r11 = 0
            r9[r11] = r10
            com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r10 = com.aliexpress.aer.login.tools.dto.LoginVerificationChannel.CALL
            r9[r7] = r10
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r9)
        L80:
            com.aliexpress.aer.login.domain.RequestCodeUseCase$a$d r10 = new com.aliexpress.aer.login.domain.RequestCodeUseCase$a$d
            com.aliexpress.aer.login.data.models.SMSLoginPhoneResult r11 = r12.m23014a()
            r12 = 30
            r10.<init>(r11, r9, r12)
            return r10
        L8c:
            boolean r9 = r12 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.C23604a
            if (r9 == 0) goto L9c
            com.aliexpress.aer.login.domain.RequestCodeUseCase$a$a r9 = new com.aliexpress.aer.login.domain.RequestCodeUseCase$a$a
            com.aliexpress.aer.login.data.repositories.x$a$a r12 = (com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.C23604a) r12
            java.lang.String r10 = r12.m23013a()
            r9.<init>(r10)
            return r9
        L9c:
            boolean r9 = r12 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.c
            if (r9 == 0) goto La3
            com.aliexpress.aer.login.domain.RequestCodeUseCase$a$c r9 = com.aliexpress.aer.login.domain.RequestCodeUseCase.AbstractC5722a.c.f19697a
            return r9
        La3:
            com.aliexpress.aer.login.data.repositories.x$a$b r9 = com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.b.f19512a
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r9)
            if (r9 == 0) goto Lae
            com.aliexpress.aer.login.domain.RequestCodeUseCase$a$b r9 = com.aliexpress.aer.login.domain.RequestCodeUseCase.AbstractC5722a.b.f19696a
            return r9
        Lae:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.RequestCodeUseCase.m23150a(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
