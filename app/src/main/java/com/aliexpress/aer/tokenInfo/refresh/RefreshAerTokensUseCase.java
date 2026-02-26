package com.aliexpress.aer.tokenInfo.refresh;

import com.aliexpress.aer.tokenInfo.memory.AerTokensStorage;
import com.aliexpress.aer.tokenInfo.memory.C7475a;
import com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b;
import com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository;
import com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RefreshAerTokensUseCase {

    /* renamed from: a */
    public final InitAerRefreshTokenRepository f23240a;

    /* renamed from: b */
    public final ConfirmAerRefreshTokenRepository f23241b;

    /* renamed from: c */
    public final InterfaceC7476b f23242c;

    /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a */
    public static abstract class AbstractC7492a {

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a */
        public static abstract class a extends AbstractC7492a {

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23667a extends a {

                /* renamed from: a */
                public final String f23243a;

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$a$a, reason: collision with other inner class name */
                public static final class C23668a extends AbstractC23667a {

                    /* renamed from: b */
                    public final String f23244b;

                    public C23668a(String str) {
                        super(str, null);
                        this.f23244b = str;
                    }

                    /* renamed from: a */
                    public String m28454a() {
                        return this.f23244b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$a$b */
                public static final class b extends AbstractC23667a {

                    /* renamed from: b */
                    public final String f23245b;

                    public b(String str) {
                        super(str, null);
                        this.f23245b = str;
                    }

                    /* renamed from: a */
                    public String m28455a() {
                        return this.f23245b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$a$c */
                public static final class c extends AbstractC23667a {

                    /* renamed from: b */
                    public final String f23246b;

                    public c(String str) {
                        super(str, null);
                        this.f23246b = str;
                    }

                    /* renamed from: a */
                    public String m28456a() {
                        return this.f23246b;
                    }
                }

                public /* synthetic */ AbstractC23667a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23667a(String str) {
                    super(null);
                    this.f23243a = str;
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$b */
            public static final class b extends a {

                /* renamed from: a */
                public static final b f23247a = new b();

                public b() {
                    super(null);
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$c */
            public static final class c extends a {

                /* renamed from: a */
                public static final c f23248a = new c();

                public c() {
                    super(null);
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$d */
            public static final class d extends a {

                /* renamed from: a */
                public static final d f23249a = new d();

                public d() {
                    super(null);
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$e */
            public static final class e extends a {

                /* renamed from: a */
                public static final e f23250a = new e();

                public e() {
                    super(null);
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$b */
        public static final class b extends AbstractC7492a {

            /* renamed from: a */
            public static final b f23251a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC7492a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC7492a() {
        }
    }

    public RefreshAerTokensUseCase(InitAerRefreshTokenRepository initAerRefreshTokenRepository, ConfirmAerRefreshTokenRepository confirmAerRefreshTokenRepository, InterfaceC7476b analytics) {
        Intrinsics.checkNotNullParameter(initAerRefreshTokenRepository, "initAerRefreshTokenRepository");
        Intrinsics.checkNotNullParameter(confirmAerRefreshTokenRepository, "confirmAerRefreshTokenRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f23240a = initAerRefreshTokenRepository;
        this.f23241b = confirmAerRefreshTokenRepository;
        this.f23242c = analytics;
    }

    /* renamed from: c */
    public final Object m28443c(Continuation continuation) {
        C7475a c7475aM28427j = AerTokensStorage.f23228a.m28427j();
        return c7475aM28427j != null ? m28450j(c7475aM28427j, continuation) : AbstractC7492a.a.b.f23247a;
    }

    /* renamed from: d */
    public final void m28444d(String str) {
        if (str == null) {
            str = "UNKNOWN";
        }
        this.f23242c.mo23194f(false, "SERVER_ERROR_" + str);
    }

    /* renamed from: e */
    public final void m28445e(ConfirmAerRefreshTokenRepository.AbstractC7493a abstractC7493a) {
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.C23670a) {
            m28444d(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.C23670a) abstractC7493a).m28459a());
            return;
        }
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.b) {
            m28444d(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.b) abstractC7493a).m28460a());
            return;
        }
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.c) {
            m28444d(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.c) abstractC7493a).m28461a());
            return;
        }
        if (Intrinsics.areEqual(abstractC7493a, ConfirmAerRefreshTokenRepository.AbstractC7493a.a.b.f23256a)) {
            this.f23242c.mo23194f(false, "CONNECTION_ERROR");
        } else if (Intrinsics.areEqual(abstractC7493a, ConfirmAerRefreshTokenRepository.AbstractC7493a.a.c.f23257a)) {
            m28444d(null);
        } else {
            if (!(abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f23242c.mo23194f(true, "SUCCESS");
        }
    }

    /* renamed from: f */
    public final void m28446f(String str) {
        if (str == null) {
            str = "UNKNOWN";
        }
        this.f23242c.mo23191c(false, "SERVER_ERROR_" + str);
    }

    /* renamed from: g */
    public final void m28447g(InitAerRefreshTokenRepository.AbstractC7495a abstractC7495a) {
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.C23672a) {
            m28446f(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.C23672a) abstractC7495a).m28467a());
            return;
        }
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.b) {
            m28446f(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.b) abstractC7495a).m28468a());
            return;
        }
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.c) {
            m28446f(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.c) abstractC7495a).m28469a());
            return;
        }
        if (Intrinsics.areEqual(abstractC7495a, InitAerRefreshTokenRepository.AbstractC7495a.a.b.f23265a)) {
            this.f23242c.mo23191c(false, "CONNECTION_ERROR");
        } else if (Intrinsics.areEqual(abstractC7495a, InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a)) {
            m28446f(null);
        } else {
            if (!(abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f23242c.mo23191c(true, "SUCCESS");
        }
    }

    /* renamed from: h */
    public final Object m28448h(String str, Continuation continuation) {
        return this.f23241b.mo28457a(str, continuation);
    }

    /* renamed from: i */
    public final Object m28449i(String str, Continuation continuation) {
        return this.f23240a.mo28463a(str, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[PHI: r8
  0x007f: PHI (r8v10 java.lang.Object) = (r8v7 java.lang.Object), (r8v1 java.lang.Object) binds: [B:28:0x007c, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28450j(com.aliexpress.aer.tokenInfo.memory.C7475a r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokens$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokens$1 r0 = (com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokens$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokens$1 r0 = new com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokens$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb3
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7f
        L3c:
            java.lang.Object r7 = r0.L$0
            com.aliexpress.aer.tokenInfo.memory.a r7 = (com.aliexpress.aer.tokenInfo.memory.C7475a) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.m28439b()
            if (r8 != 0) goto L6b
            com.aliexpress.aer.tokenInfo.AerTokenData r8 = r7.m28438a()
            java.lang.String r8 = r8.getRefreshToken()
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.m28448h(r8, r0)
            if (r8 != r1) goto L60
            goto Lb2
        L60:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a) r8
            boolean r2 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.b
            if (r2 != 0) goto L6b
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a r7 = r6.m28452l(r8)
            return r7
        L6b:
            com.aliexpress.aer.tokenInfo.AerTokenData r7 = r7.m28438a()
            java.lang.String r7 = r7.getRefreshToken()
            r8 = 0
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r8 = r6.m28449i(r7, r0)
            if (r8 != r1) goto L7f
            goto Lb2
        L7f:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a) r8
            r6.m28447g(r8)
            boolean r7 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.b
            if (r7 != 0) goto L8d
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a r7 = r6.m28453m(r8)
            return r7
        L8d:
            com.aliexpress.aer.tokenInfo.memory.AerTokensStorage r7 = com.aliexpress.aer.tokenInfo.memory.AerTokensStorage.f23228a
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$b r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.b) r8
            com.aliexpress.aer.tokenInfo.AerTokenData r8 = r8.m28470a()
            r2 = 0
            r7.mo28423a(r8, r2)
            com.aliexpress.aer.tokenInfo.memory.a r7 = r7.m28427j()
            if (r7 != 0) goto La2
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$d r7 = com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.AbstractC7492a.a.d.f23249a
            return r7
        La2:
            com.aliexpress.aer.tokenInfo.AerTokenData r7 = r7.m28438a()
            java.lang.String r7 = r7.getRefreshToken()
            r0.label = r3
            java.lang.Object r8 = r6.m28448h(r7, r0)
            if (r8 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a) r8
            r6.m28445e(r8)
            boolean r7 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.b
            if (r7 != 0) goto Lbf
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$b r7 = com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.AbstractC7492a.b.f23251a
            return r7
        Lbf:
            com.aliexpress.aer.tokenInfo.memory.AerTokensStorage r7 = com.aliexpress.aer.tokenInfo.memory.AerTokensStorage.f23228a
            r7.m28428l()
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$b r7 = com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.AbstractC7492a.b.f23251a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.m28450j(com.aliexpress.aer.tokenInfo.memory.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[PHI: r8
  0x007f: PHI (r8v10 java.lang.Object) = (r8v7 java.lang.Object), (r8v1 java.lang.Object) binds: [B:28:0x007c, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28451k(com.aliexpress.aer.tokenInfo.memory.C7475a r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokensOld$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokensOld$1 r0 = (com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokensOld$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokensOld$1 r0 = new com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$refreshTokensOld$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb3
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7f
        L3c:
            java.lang.Object r7 = r0.L$0
            com.aliexpress.aer.tokenInfo.memory.a r7 = (com.aliexpress.aer.tokenInfo.memory.C7475a) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.m28439b()
            if (r8 != 0) goto L6b
            com.aliexpress.aer.tokenInfo.AerTokenData r8 = r7.m28438a()
            java.lang.String r8 = r8.getRefreshToken()
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.m28448h(r8, r0)
            if (r8 != r1) goto L60
            goto Lb2
        L60:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a) r8
            boolean r2 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.b
            if (r2 != 0) goto L6b
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a r7 = r6.m28452l(r8)
            return r7
        L6b:
            com.aliexpress.aer.tokenInfo.AerTokenData r7 = r7.m28438a()
            java.lang.String r7 = r7.getRefreshToken()
            r8 = 0
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r8 = r6.m28449i(r7, r0)
            if (r8 != r1) goto L7f
            goto Lb2
        L7f:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a) r8
            r6.m28447g(r8)
            boolean r7 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.b
            if (r7 != 0) goto L8d
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a r7 = r6.m28453m(r8)
            return r7
        L8d:
            com.aliexpress.aer.tokenInfo.memory.AerTokensStorage r7 = com.aliexpress.aer.tokenInfo.memory.AerTokensStorage.f23228a
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$b r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.b) r8
            com.aliexpress.aer.tokenInfo.AerTokenData r8 = r8.m28470a()
            r2 = 0
            r7.mo28423a(r8, r2)
            com.aliexpress.aer.tokenInfo.memory.a r7 = r7.m28427j()
            if (r7 != 0) goto La2
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$a$b r7 = com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.AbstractC7492a.a.b.f23247a
            return r7
        La2:
            com.aliexpress.aer.tokenInfo.AerTokenData r7 = r7.m28438a()
            java.lang.String r7 = r7.getRefreshToken()
            r0.label = r3
            java.lang.Object r8 = r6.m28448h(r7, r0)
            if (r8 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a) r8
            r6.m28445e(r8)
            boolean r7 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.b
            if (r7 != 0) goto Lc1
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a r7 = r6.m28452l(r8)
            return r7
        Lc1:
            com.aliexpress.aer.tokenInfo.memory.AerTokensStorage r7 = com.aliexpress.aer.tokenInfo.memory.AerTokensStorage.f23228a
            r7.m28428l()
            com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase$a$b r7 = com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.AbstractC7492a.b.f23251a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase.m28451k(com.aliexpress.aer.tokenInfo.memory.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final AbstractC7492a m28452l(ConfirmAerRefreshTokenRepository.AbstractC7493a abstractC7493a) {
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.C23670a) {
            return new AbstractC7492a.a.AbstractC23667a.C23668a(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.C23670a) abstractC7493a).m28459a());
        }
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.b) {
            return new AbstractC7492a.a.AbstractC23667a.b(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.b) abstractC7493a).m28460a());
        }
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.c) {
            return new AbstractC7492a.a.AbstractC23667a.c(((ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.c) abstractC7493a).m28461a());
        }
        if (Intrinsics.areEqual(abstractC7493a, ConfirmAerRefreshTokenRepository.AbstractC7493a.a.b.f23256a)) {
            return AbstractC7492a.a.c.f23248a;
        }
        if (Intrinsics.areEqual(abstractC7493a, ConfirmAerRefreshTokenRepository.AbstractC7493a.a.c.f23257a)) {
            return AbstractC7492a.a.e.f23250a;
        }
        if (abstractC7493a instanceof ConfirmAerRefreshTokenRepository.AbstractC7493a.b) {
            return AbstractC7492a.b.f23251a;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: m */
    public final AbstractC7492a m28453m(InitAerRefreshTokenRepository.AbstractC7495a abstractC7495a) {
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.C23672a) {
            return new AbstractC7492a.a.AbstractC23667a.C23668a(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.C23672a) abstractC7495a).m28467a());
        }
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.b) {
            return new AbstractC7492a.a.AbstractC23667a.b(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.b) abstractC7495a).m28468a());
        }
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.c) {
            return new AbstractC7492a.a.AbstractC23667a.c(((InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.c) abstractC7495a).m28469a());
        }
        if (Intrinsics.areEqual(abstractC7495a, InitAerRefreshTokenRepository.AbstractC7495a.a.b.f23265a)) {
            return AbstractC7492a.a.c.f23248a;
        }
        if (Intrinsics.areEqual(abstractC7495a, InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a)) {
            return AbstractC7492a.a.e.f23250a;
        }
        if (abstractC7495a instanceof InitAerRefreshTokenRepository.AbstractC7495a.b) {
            return AbstractC7492a.b.f23251a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
