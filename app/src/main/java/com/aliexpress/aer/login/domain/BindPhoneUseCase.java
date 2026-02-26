package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.repositories.InterfaceC5677e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BindPhoneUseCase {

    /* renamed from: a */
    public final InterfaceC5677e f19538a;

    /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a */
    public static abstract class AbstractC5712a {

        /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a */
        public static abstract class a extends AbstractC5712a {

            /* renamed from: a */
            public final String f19539a;

            /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23609a extends a {

                /* renamed from: b */
                public final String f19540b;

                /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$a, reason: collision with other inner class name */
                public static final class C23610a extends AbstractC23609a {

                    /* renamed from: c */
                    public final String f19541c;

                    public C23610a(String str) {
                        super(str, null);
                        this.f19541c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                    /* renamed from: a */
                    public String mo23034a() {
                        return this.f19541c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23610a) && Intrinsics.areEqual(this.f19541c, ((C23610a) obj).f19541c);
                    }

                    public int hashCode() {
                        String str = this.f19541c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AccountNotFound(message=" + this.f19541c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$b */
                public static final class b extends AbstractC23609a {

                    /* renamed from: c */
                    public final String f19542c;

                    public b(String str) {
                        super(str, null);
                        this.f19542c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                    /* renamed from: a */
                    public String mo23034a() {
                        return this.f19542c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19542c, ((b) obj).f19542c);
                    }

                    public int hashCode() {
                        String str = this.f19542c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19542c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$c */
                public static final class c extends AbstractC23609a {

                    /* renamed from: c */
                    public final String f19543c;

                    public c(String str) {
                        super(str, null);
                        this.f19543c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                    /* renamed from: a */
                    public String mo23034a() {
                        return this.f19543c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19543c, ((c) obj).f19543c);
                    }

                    public int hashCode() {
                        String str = this.f19543c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19543c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$d */
                public static final class d extends AbstractC23609a {

                    /* renamed from: c */
                    public final String f19544c;

                    public d(String str) {
                        super(str, null);
                        this.f19544c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                    /* renamed from: a */
                    public String mo23034a() {
                        return this.f19544c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19544c, ((d) obj).f19544c);
                    }

                    public int hashCode() {
                        String str = this.f19544c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneOccupied(message=" + this.f19544c + ")";
                    }
                }

                public /* synthetic */ AbstractC23609a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23609a(String str) {
                    super(str, null);
                    this.f19540b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: b */
                public final String f19545b;

                public b(String str) {
                    super(str, null);
                    this.f19545b = str;
                }

                @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                /* renamed from: a */
                public String mo23034a() {
                    return this.f19545b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19545b, ((b) obj).f19545b);
                }

                public int hashCode() {
                    String str = this.f19545b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19545b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$c */
            public static final class c extends a {

                /* renamed from: b */
                public final String f19546b;

                public c(String str) {
                    super(str, null);
                    this.f19546b = str;
                }

                @Override // com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.a
                /* renamed from: a */
                public String mo23034a() {
                    return this.f19546b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19546b, ((c) obj).f19546b);
                }

                public int hashCode() {
                    String str = this.f19546b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19546b + ")";
                }
            }

            public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public abstract String mo23034a();

            public a(String str) {
                super(null);
                this.f19539a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.BindPhoneUseCase$a$b */
        public static final class b extends AbstractC5712a {

            /* renamed from: a */
            public static final b f19547a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -2058744156;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ AbstractC5712a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5712a() {
        }
    }

    public BindPhoneUseCase(InterfaceC5677e entrySuggestedAccountBindRepository) {
        Intrinsics.checkNotNullParameter(entrySuggestedAccountBindRepository, "entrySuggestedAccountBindRepository");
        this.f19538a = entrySuggestedAccountBindRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23033a(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.domain.BindPhoneUseCase$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.domain.BindPhoneUseCase$execute$1 r0 = (com.aliexpress.aer.login.domain.BindPhoneUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.BindPhoneUseCase$execute$1 r0 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$execute$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.data.repositories.e r6 = r4.f19538a
            r0.label = r3
            java.lang.Object r6 = r6.mo22827a(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.data.repositories.e$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a) r6
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.C23575a
            if (r5 == 0) goto L51
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$a r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$a
            com.aliexpress.aer.login.data.repositories.e$a$a$a$a r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.C23575a) r6
            java.lang.String r6 = r6.m22909a()
            r5.<init>(r6)
            return r5
        L51:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.b
            if (r5 == 0) goto L61
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$b r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$b
            com.aliexpress.aer.login.data.repositories.e$a$a$a$b r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.b) r6
            java.lang.String r6 = r6.m22910a()
            r5.<init>(r6)
            return r5
        L61:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.c
            if (r5 == 0) goto L71
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$c r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$c
            com.aliexpress.aer.login.data.repositories.e$a$a$a$c r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.c) r6
            java.lang.String r6 = r6.m22911a()
            r5.<init>(r6)
            return r5
        L71:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.d
            if (r5 == 0) goto L81
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$d r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$a$d
            com.aliexpress.aer.login.data.repositories.e$a$a$a$d r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.d) r6
            java.lang.String r6 = r6.m22912a()
            r5.<init>(r6)
            return r5
        L81:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.b
            if (r5 == 0) goto L91
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$b r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$b
            com.aliexpress.aer.login.data.repositories.e$a$a$b r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.b) r6
            java.lang.String r6 = r6.m22913a()
            r5.<init>(r6)
            return r5
        L91:
            boolean r5 = r6 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.c
            if (r5 == 0) goto La1
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$c r5 = new com.aliexpress.aer.login.domain.BindPhoneUseCase$a$a$c
            com.aliexpress.aer.login.data.repositories.e$a$a$c r6 = (com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.AbstractC23573a.c) r6
            java.lang.String r6 = r6.m22914a()
            r5.<init>(r6)
            return r5
        La1:
            com.aliexpress.aer.login.data.repositories.e$a$b r5 = com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.b.f19401a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto Lac
            com.aliexpress.aer.login.domain.BindPhoneUseCase$a$b r5 = com.aliexpress.aer.login.domain.BindPhoneUseCase.AbstractC5712a.b.f19547a
            return r5
        Lac:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.BindPhoneUseCase.m23033a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
