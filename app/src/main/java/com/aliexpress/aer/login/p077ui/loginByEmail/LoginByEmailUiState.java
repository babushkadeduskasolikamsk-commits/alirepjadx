package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.paging.AbstractC2394o;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.tools.LoginMethod;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LoginByEmailUiState {

    /* renamed from: a */
    public final ScreenState f19987a;

    /* renamed from: b */
    public final boolean f19988b;

    /* renamed from: c */
    public final boolean f19989c;

    /* renamed from: d */
    public final AbstractC3707a f19990d;

    /* renamed from: e */
    public final AbstractC5861b f19991e;

    /* renamed from: f */
    public final C5860a f19992f;

    /* renamed from: g */
    public final C5674c0 f19993g;

    /* renamed from: h */
    public final TranslationProvider f19994h;

    /* renamed from: i */
    public final Function1 f19995i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByEmail/LoginByEmailUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$b */
    public static abstract class AbstractC5861b {

        /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$b$a */
        public static final class a extends AbstractC5861b {

            /* renamed from: a */
            public final String f19999a;

            public a(String str) {
                super(null);
                this.f19999a = str;
            }

            /* renamed from: a */
            public final String m23583a() {
                return this.f19999a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f19999a, ((a) obj).f19999a);
            }

            public int hashCode() {
                String str = this.f19999a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f19999a + ")";
            }
        }

        public /* synthetic */ AbstractC5861b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC5861b() {
        }
    }

    public LoginByEmailUiState(ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5861b abstractC5861b, C5860a c5860a, C5674c0 c5674c0, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f19987a = screenState;
        this.f19988b = z11;
        this.f19989c = z12;
        this.f19990d = abstractC3707a;
        this.f19991e = abstractC5861b;
        this.f19992f = c5860a;
        this.f19993g = c5674c0;
        this.f19994h = translationProvider;
        this.f19995i = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ LoginByEmailUiState m23569b(LoginByEmailUiState loginByEmailUiState, ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5861b abstractC5861b, C5860a c5860a, C5674c0 c5674c0, TranslationProvider translationProvider, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = loginByEmailUiState.f19987a;
        }
        if ((i11 & 2) != 0) {
            z11 = loginByEmailUiState.f19988b;
        }
        if ((i11 & 4) != 0) {
            z12 = loginByEmailUiState.f19989c;
        }
        if ((i11 & 8) != 0) {
            abstractC3707a = loginByEmailUiState.f19990d;
        }
        if ((i11 & 16) != 0) {
            abstractC5861b = loginByEmailUiState.f19991e;
        }
        if ((i11 & 32) != 0) {
            c5860a = loginByEmailUiState.f19992f;
        }
        if ((i11 & 64) != 0) {
            c5674c0 = loginByEmailUiState.f19993g;
        }
        if ((i11 & 128) != 0) {
            translationProvider = loginByEmailUiState.f19994h;
        }
        if ((i11 & 256) != 0) {
            function1 = loginByEmailUiState.f19995i;
        }
        TranslationProvider translationProvider2 = translationProvider;
        Function1 function12 = function1;
        C5860a c5860a2 = c5860a;
        C5674c0 c5674c02 = c5674c0;
        AbstractC5861b abstractC5861b2 = abstractC5861b;
        boolean z13 = z12;
        return loginByEmailUiState.m23570a(screenState, z11, z13, abstractC3707a, abstractC5861b2, c5860a2, c5674c02, translationProvider2, function12);
    }

    /* renamed from: a */
    public final LoginByEmailUiState m23570a(ScreenState screenState, boolean z11, boolean z12, AbstractC3707a abstractC3707a, AbstractC5861b abstractC5861b, C5860a c5860a, C5674c0 c5674c0, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new LoginByEmailUiState(screenState, z11, z12, abstractC3707a, abstractC5861b, c5860a, c5674c0, translationProvider, function1);
    }

    /* renamed from: c */
    public final Function1 m23571c() {
        return this.f19995i;
    }

    /* renamed from: d */
    public final AbstractC3707a m23572d() {
        return this.f19990d;
    }

    /* renamed from: e */
    public final C5674c0 m23573e() {
        return this.f19993g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginByEmailUiState)) {
            return false;
        }
        LoginByEmailUiState loginByEmailUiState = (LoginByEmailUiState) obj;
        return this.f19987a == loginByEmailUiState.f19987a && this.f19988b == loginByEmailUiState.f19988b && this.f19989c == loginByEmailUiState.f19989c && Intrinsics.areEqual(this.f19990d, loginByEmailUiState.f19990d) && Intrinsics.areEqual(this.f19991e, loginByEmailUiState.f19991e) && Intrinsics.areEqual(this.f19992f, loginByEmailUiState.f19992f) && Intrinsics.areEqual(this.f19993g, loginByEmailUiState.f19993g) && Intrinsics.areEqual(this.f19994h, loginByEmailUiState.f19994h) && Intrinsics.areEqual(this.f19995i, loginByEmailUiState.f19995i);
    }

    /* renamed from: f */
    public final C5860a m23574f() {
        return this.f19992f;
    }

    /* renamed from: g */
    public final boolean m23575g() {
        return this.f19989c;
    }

    /* renamed from: h */
    public final ScreenState m23576h() {
        return this.f19987a;
    }

    public int hashCode() {
        int iHashCode = ((((this.f19987a.hashCode() * 31) + AbstractC2394o.m11299a(this.f19988b)) * 31) + AbstractC2394o.m11299a(this.f19989c)) * 31;
        AbstractC3707a abstractC3707a = this.f19990d;
        int iHashCode2 = (iHashCode + (abstractC3707a == null ? 0 : abstractC3707a.hashCode())) * 31;
        AbstractC5861b abstractC5861b = this.f19991e;
        int iHashCode3 = (iHashCode2 + (abstractC5861b == null ? 0 : abstractC5861b.hashCode())) * 31;
        C5860a c5860a = this.f19992f;
        int iHashCode4 = (iHashCode3 + (c5860a == null ? 0 : c5860a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f19993g;
        int iHashCode5 = (iHashCode4 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        TranslationProvider translationProvider = this.f19994h;
        int iHashCode6 = (iHashCode5 + (translationProvider == null ? 0 : translationProvider.hashCode())) * 31;
        Function1 function1 = this.f19995i;
        return iHashCode6 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final AbstractC5861b m23577i() {
        return this.f19991e;
    }

    /* renamed from: j */
    public final TranslationProvider m23578j() {
        return this.f19994h;
    }

    /* renamed from: k */
    public final boolean m23579k() {
        return this.f19988b;
    }

    public String toString() {
        return "LoginByEmailUiState(screenState=" + this.f19987a + ", isLoading=" + this.f19988b + ", onBack=" + this.f19989c + ", inputError=" + this.f19990d + ", toastError=" + this.f19991e + ", loginBySocial=" + this.f19992f + ", layout=" + this.f19993g + ", translations=" + this.f19994h + ", command=" + this.f19995i + ")";
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$a */
    public static final class C5860a {

        /* renamed from: a */
        public final LoginMethod.Social f19996a;

        /* renamed from: b */
        public final String f19997b;

        /* renamed from: c */
        public final boolean f19998c;

        public C5860a(LoginMethod.Social social, String str, boolean z11) {
            this.f19996a = social;
            this.f19997b = str;
            this.f19998c = z11;
        }

        /* renamed from: a */
        public final String m23580a() {
            return this.f19997b;
        }

        /* renamed from: b */
        public final LoginMethod.Social m23581b() {
            return this.f19996a;
        }

        /* renamed from: c */
        public final boolean m23582c() {
            return this.f19998c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5860a)) {
                return false;
            }
            C5860a c5860a = (C5860a) obj;
            return Intrinsics.areEqual(this.f19996a, c5860a.f19996a) && Intrinsics.areEqual(this.f19997b, c5860a.f19997b) && this.f19998c == c5860a.f19998c;
        }

        public int hashCode() {
            LoginMethod.Social social = this.f19996a;
            int iHashCode = (social == null ? 0 : social.hashCode()) * 31;
            String str = this.f19997b;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.f19998c);
        }

        public String toString() {
            return "LoginBySocial(method=" + this.f19996a + ", flowSessionId=" + this.f19997b + ", isBind=" + this.f19998c + ")";
        }

        public /* synthetic */ C5860a(LoginMethod.Social social, String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(social, str, (i11 & 4) != 0 ? false : z11);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LoginByEmailUiState(com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState.ScreenState r2, boolean r3, boolean r4, cl.AbstractC3707a r5, com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState.AbstractC5861b r6, com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState.C5860a r7, com.aliexpress.aer.login.data.repositories.C5674c0 r8, com.aliexpress.aer.login.p077ui.TranslationProvider r9, kotlin.jvm.functions.Function1 r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$ScreenState r2 = com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState.ScreenState.SUCCESS
        L6:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto Lc
            r3 = 0
        Lc:
            r12 = r11 & 4
            if (r12 == 0) goto L11
            r4 = 0
        L11:
            r12 = r11 & 8
            r0 = 0
            if (r12 == 0) goto L17
            r5 = r0
        L17:
            r12 = r11 & 16
            if (r12 == 0) goto L1c
            r6 = r0
        L1c:
            r12 = r11 & 32
            if (r12 == 0) goto L21
            r7 = r0
        L21:
            r12 = r11 & 64
            if (r12 == 0) goto L26
            r8 = r0
        L26:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L2b
            r9 = r0
        L2b:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L3a
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L44
        L3a:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L44:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState.<init>(com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$ScreenState, boolean, boolean, cl.a, com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$b, com.aliexpress.aer.login.ui.loginByEmail.LoginByEmailUiState$a, com.aliexpress.aer.login.data.repositories.c0, com.aliexpress.aer.login.ui.TranslationProvider, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
