package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.paging.AbstractC2394o;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LoginEnterPasswordUiState {

    /* renamed from: a */
    public final ScreenState f20047a;

    /* renamed from: b */
    public final boolean f20048b;

    /* renamed from: c */
    public final boolean f20049c;

    /* renamed from: d */
    public final AbstractC3707a f20050d;

    /* renamed from: e */
    public final AbstractC5878a f20051e;

    /* renamed from: f */
    public final C5674c0 f20052f;

    /* renamed from: g */
    public final Function1 f20053g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ScreenState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenState[] $VALUES;
        public static final ScreenState LOADING = new ScreenState("LOADING", 0);
        public static final ScreenState SUCCESS = new ScreenState("SUCCESS", 1);
        public static final ScreenState ERROR = new ScreenState("ERROR", 2);

        private static final /* synthetic */ ScreenState[] $values() {
            return new ScreenState[]{LOADING, SUCCESS, ERROR};
        }

        static {
            ScreenState[] screenStateArr$values = $values();
            $VALUES = screenStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(screenStateArr$values);
        }

        private ScreenState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ScreenState> getEntries() {
            return $ENTRIES;
        }

        public static ScreenState valueOf(String str) {
            return (ScreenState) Enum.valueOf(ScreenState.class, str);
        }

        public static ScreenState[] values() {
            return (ScreenState[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$a */
    public static abstract class AbstractC5878a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$a$a */
        public static final class a extends AbstractC5878a {

            /* renamed from: a */
            public final String f20054a;

            public a(String str) {
                super(null);
                this.f20054a = str;
            }

            /* renamed from: a */
            public final String m23701a() {
                return this.f20054a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20054a, ((a) obj).f20054a);
            }

            public int hashCode() {
                String str = this.f20054a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f20054a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$a$b */
        public static final class b extends AbstractC5878a {

            /* renamed from: a */
            public static final b f20055a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 71613735;
            }

            public String toString() {
                return "NoNetwork";
            }
        }

        public /* synthetic */ AbstractC5878a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5878a() {
        }
    }

    public LoginEnterPasswordUiState(ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5878a abstractC5878a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f20047a = screenState;
        this.f20048b = z11;
        this.f20049c = z12;
        this.f20050d = abstractC3707a;
        this.f20051e = abstractC5878a;
        this.f20052f = c5674c0;
        this.f20053g = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ LoginEnterPasswordUiState m23692b(LoginEnterPasswordUiState loginEnterPasswordUiState, ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5878a abstractC5878a, C5674c0 c5674c0, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = loginEnterPasswordUiState.f20047a;
        }
        if ((i11 & 2) != 0) {
            z11 = loginEnterPasswordUiState.f20048b;
        }
        if ((i11 & 4) != 0) {
            z12 = loginEnterPasswordUiState.f20049c;
        }
        if ((i11 & 8) != 0) {
            abstractC3707a = loginEnterPasswordUiState.f20050d;
        }
        if ((i11 & 16) != 0) {
            abstractC5878a = loginEnterPasswordUiState.f20051e;
        }
        if ((i11 & 32) != 0) {
            c5674c0 = loginEnterPasswordUiState.f20052f;
        }
        if ((i11 & 64) != 0) {
            function1 = loginEnterPasswordUiState.f20053g;
        }
        C5674c0 c5674c02 = c5674c0;
        Function1 function12 = function1;
        AbstractC5878a abstractC5878a2 = abstractC5878a;
        boolean z13 = z12;
        return loginEnterPasswordUiState.m23693a(screenState, z11, z13, abstractC3707a, abstractC5878a2, c5674c02, function12);
    }

    /* renamed from: a */
    public final LoginEnterPasswordUiState m23693a(ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5878a abstractC5878a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new LoginEnterPasswordUiState(screenState, z11, z12, abstractC3707a, abstractC5878a, c5674c0, function1);
    }

    /* renamed from: c */
    public final Function1 m23694c() {
        return this.f20053g;
    }

    /* renamed from: d */
    public final AbstractC3707a m23695d() {
        return this.f20050d;
    }

    /* renamed from: e */
    public final C5674c0 m23696e() {
        return this.f20052f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginEnterPasswordUiState)) {
            return false;
        }
        LoginEnterPasswordUiState loginEnterPasswordUiState = (LoginEnterPasswordUiState) obj;
        return this.f20047a == loginEnterPasswordUiState.f20047a && this.f20048b == loginEnterPasswordUiState.f20048b && this.f20049c == loginEnterPasswordUiState.f20049c && Intrinsics.areEqual(this.f20050d, loginEnterPasswordUiState.f20050d) && Intrinsics.areEqual(this.f20051e, loginEnterPasswordUiState.f20051e) && Intrinsics.areEqual(this.f20052f, loginEnterPasswordUiState.f20052f) && Intrinsics.areEqual(this.f20053g, loginEnterPasswordUiState.f20053g);
    }

    /* renamed from: f */
    public final boolean m23697f() {
        return this.f20049c;
    }

    /* renamed from: g */
    public final ScreenState m23698g() {
        return this.f20047a;
    }

    /* renamed from: h */
    public final AbstractC5878a m23699h() {
        return this.f20051e;
    }

    public int hashCode() {
        int iHashCode = ((((this.f20047a.hashCode() * 31) + AbstractC2394o.m11299a(this.f20048b)) * 31) + AbstractC2394o.m11299a(this.f20049c)) * 31;
        AbstractC3707a abstractC3707a = this.f20050d;
        int iHashCode2 = (iHashCode + (abstractC3707a == null ? 0 : abstractC3707a.hashCode())) * 31;
        AbstractC5878a abstractC5878a = this.f20051e;
        int iHashCode3 = (iHashCode2 + (abstractC5878a == null ? 0 : abstractC5878a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f20052f;
        int iHashCode4 = (iHashCode3 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        Function1 function1 = this.f20053g;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m23700i() {
        return this.f20048b;
    }

    public String toString() {
        return "LoginEnterPasswordUiState(screenState=" + this.f20047a + ", isLoading=" + this.f20048b + ", onBack=" + this.f20049c + ", inputError=" + this.f20050d + ", toastError=" + this.f20051e + ", layout=" + this.f20052f + ", command=" + this.f20053g + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LoginEnterPasswordUiState(com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState.ScreenState r2, boolean r3, boolean r4, cl.AbstractC3707a r5, com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState.AbstractC5878a r6, com.aliexpress.aer.login.data.repositories.C5674c0 r7, kotlin.jvm.functions.Function1 r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$ScreenState r2 = com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState.ScreenState.LOADING
        L6:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto Lc
            r3 = 0
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L11
            r4 = 0
        L11:
            r10 = r9 & 8
            r0 = 0
            if (r10 == 0) goto L17
            r5 = r0
        L17:
            r10 = r9 & 16
            if (r10 == 0) goto L1c
            r6 = r0
        L1c:
            r10 = r9 & 32
            if (r10 == 0) goto L21
            r7 = r0
        L21:
            r9 = r9 & 64
            if (r9 == 0) goto L2e
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L36
        L2e:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L36:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState.<init>(com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$ScreenState, boolean, boolean, cl.a, com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordUiState$a, com.aliexpress.aer.login.data.repositories.c0, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
