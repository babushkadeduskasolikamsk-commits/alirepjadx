package com.aliexpress.aer.login.domain;

import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5693m;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class RegisterPhoneUseCase {

    /* renamed from: a */
    public final InterfaceC5693m f19677a;

    /* renamed from: b */
    public final InterfaceC5698o0 f19678b;

    /* renamed from: c */
    public final C5786a f19679c;

    /* renamed from: d */
    public final ExecuteOnAuthSuccess f19680d;

    /* renamed from: e */
    public final ProcessUseCase f19681e;

    /* renamed from: f */
    public final SetupAuthorizedUserAdultInfoUseCase f19682f;

    /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a */
    public static abstract class AbstractC5721a {

        /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a */
        public static abstract class a extends AbstractC5721a {

            /* renamed from: a */
            public final String f19683a;

            /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23627a extends a {

                /* renamed from: b */
                public final String f19684b;

                /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a$a, reason: collision with other inner class name */
                public static final class C23628a extends AbstractC23627a {

                    /* renamed from: c */
                    public final String f19685c;

                    public C23628a(String str) {
                        super(str, null);
                        this.f19685c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                    /* renamed from: a */
                    public String mo23147a() {
                        return this.f19685c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C23628a) && Intrinsics.areEqual(this.f19685c, ((C23628a) obj).f19685c);
                    }

                    public int hashCode() {
                        String str = this.f19685c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "AccountNotFound(message=" + this.f19685c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a$b */
                public static final class b extends AbstractC23627a {

                    /* renamed from: c */
                    public final String f19686c;

                    public b(String str) {
                        super(str, null);
                        this.f19686c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                    /* renamed from: a */
                    public String mo23147a() {
                        return this.f19686c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof b) && Intrinsics.areEqual(this.f19686c, ((b) obj).f19686c);
                    }

                    public int hashCode() {
                        String str = this.f19686c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "FlowStateExpired(message=" + this.f19686c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a$c */
                public static final class c extends AbstractC23627a {

                    /* renamed from: c */
                    public final String f19687c;

                    public c(String str) {
                        super(str, null);
                        this.f19687c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                    /* renamed from: a */
                    public String mo23147a() {
                        return this.f19687c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof c) && Intrinsics.areEqual(this.f19687c, ((c) obj).f19687c);
                    }

                    public int hashCode() {
                        String str = this.f19687c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "InvalidAccount(message=" + this.f19687c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a$d */
                public static final class d extends AbstractC23627a {

                    /* renamed from: c */
                    public final String f19688c;

                    public d(String str) {
                        super(str, null);
                        this.f19688c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                    /* renamed from: a */
                    public String mo23147a() {
                        return this.f19688c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof d) && Intrinsics.areEqual(this.f19688c, ((d) obj).f19688c);
                    }

                    public int hashCode() {
                        String str = this.f19688c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneNotVerified(message=" + this.f19688c + ")";
                    }
                }

                /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$a$e */
                public static final class e extends AbstractC23627a {

                    /* renamed from: c */
                    public final String f19689c;

                    public e(String str) {
                        super(str, null);
                        this.f19689c = str;
                    }

                    @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                    /* renamed from: a */
                    public String mo23147a() {
                        return this.f19689c;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof e) && Intrinsics.areEqual(this.f19689c, ((e) obj).f19689c);
                    }

                    public int hashCode() {
                        String str = this.f19689c;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "PhoneOccupied(message=" + this.f19689c + ")";
                    }
                }

                public /* synthetic */ AbstractC23627a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23627a(String str) {
                    super(str, null);
                    this.f19684b = str;
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: b */
                public final String f19690b;

                public b(String str) {
                    super(str, null);
                    this.f19690b = str;
                }

                @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                /* renamed from: a */
                public String mo23147a() {
                    return this.f19690b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof b) && Intrinsics.areEqual(this.f19690b, ((b) obj).f19690b);
                }

                public int hashCode() {
                    String str = this.f19690b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Server(message=" + this.f19690b + ")";
                }
            }

            /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$a$c */
            public static final class c extends a {

                /* renamed from: b */
                public final String f19691b;

                public c(String str) {
                    super(str, null);
                    this.f19691b = str;
                }

                @Override // com.aliexpress.aer.login.domain.RegisterPhoneUseCase.AbstractC5721a.a
                /* renamed from: a */
                public String mo23147a() {
                    return this.f19691b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.areEqual(this.f19691b, ((c) obj).f19691b);
                }

                public int hashCode() {
                    String str = this.f19691b;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Undefined(message=" + this.f19691b + ")";
                }

                public /* synthetic */ c(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i11 & 1) != 0 ? null : str);
                }
            }

            public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: a */
            public abstract String mo23147a();

            public a(String str) {
                super(null);
                this.f19683a = str;
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$b */
        public static final class b extends AbstractC5721a {

            /* renamed from: a */
            public final Function1 f19692a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Function1 navigationCommand) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationCommand, "navigationCommand");
                this.f19692a = navigationCommand;
            }

            /* renamed from: a */
            public final Function1 m23148a() {
                return this.f19692a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f19692a, ((b) obj).f19692a);
            }

            public int hashCode() {
                return this.f19692a.hashCode();
            }

            public String toString() {
                return "Navigation(navigationCommand=" + this.f19692a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.domain.RegisterPhoneUseCase$a$c */
        public static final class c extends AbstractC5721a {

            /* renamed from: a */
            public final SafeAuthLoginInfo f19693a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SafeAuthLoginInfo loginInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
                this.f19693a = loginInfo;
            }

            /* renamed from: a */
            public final SafeAuthLoginInfo m23149a() {
                return this.f19693a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f19693a, ((c) obj).f19693a);
            }

            public int hashCode() {
                return this.f19693a.hashCode();
            }

            public String toString() {
                return "Success(loginInfo=" + this.f19693a + ")";
            }
        }

        public /* synthetic */ AbstractC5721a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5721a() {
        }
    }

    public RegisterPhoneUseCase(InterfaceC5693m entryByPhoneRegisterRepository, InterfaceC5698o0 userAuthInfoRepository, C5786a saveLocalUserDataUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase) {
        Intrinsics.checkNotNullParameter(entryByPhoneRegisterRepository, "entryByPhoneRegisterRepository");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        this.f19677a = entryByPhoneRegisterRepository;
        this.f19678b = userAuthInfoRepository;
        this.f19679c = saveLocalUserDataUseCase;
        this.f19680d = executeOnAuthSuccess;
        this.f19681e = processUseCase;
        this.f19682f = setupAuthorizedUserAdultInfoUseCase;
    }

    /* renamed from: d */
    public static final Unit m23144d(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r9 == r1) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23145c(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.RegisterPhoneUseCase.m23145c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23146e(com.aliexpress.aer.login.data.repositories.InterfaceC5693m.a.b r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.RegisterPhoneUseCase.m23146e(com.aliexpress.aer.login.data.repositories.m$a$b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
