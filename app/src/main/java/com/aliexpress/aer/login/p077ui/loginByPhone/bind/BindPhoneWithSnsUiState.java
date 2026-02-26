package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.paging.AbstractC2394o;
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
public final class BindPhoneWithSnsUiState {

    /* renamed from: a */
    public final ScreenState f20630a;

    /* renamed from: b */
    public final boolean f20631b;

    /* renamed from: c */
    public final LoginMethod.Social f20632c;

    /* renamed from: d */
    public final C6171a f20633d;

    /* renamed from: e */
    public final AbstractC6172b f20634e;

    /* renamed from: f */
    public final TranslationProvider f20635f;

    /* renamed from: g */
    public final Function1 f20636g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$a */
    public static final class C6171a {

        /* renamed from: a */
        public final LoginMethod.Social f20637a;

        /* renamed from: b */
        public final String f20638b;

        /* renamed from: c */
        public final String f20639c;

        /* renamed from: d */
        public final String f20640d;

        public C6171a(LoginMethod.Social method, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f20637a = method;
            this.f20638b = str;
            this.f20639c = str2;
            this.f20640d = str3;
        }

        /* renamed from: a */
        public final String m24577a() {
            return this.f20640d;
        }

        /* renamed from: b */
        public final LoginMethod.Social m24578b() {
            return this.f20637a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6171a)) {
                return false;
            }
            C6171a c6171a = (C6171a) obj;
            return Intrinsics.areEqual(this.f20637a, c6171a.f20637a) && Intrinsics.areEqual(this.f20638b, c6171a.f20638b) && Intrinsics.areEqual(this.f20639c, c6171a.f20639c) && Intrinsics.areEqual(this.f20640d, c6171a.f20640d);
        }

        public int hashCode() {
            int iHashCode = this.f20637a.hashCode() * 31;
            String str = this.f20638b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f20639c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20640d;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "LoginBySocial(method=" + this.f20637a + ", inviteCode=" + this.f20638b + ", inviteScene=" + this.f20639c + ", flowSessionId=" + this.f20640d + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$b */
    public static abstract class AbstractC6172b {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$b$a */
        public static final class a extends AbstractC6172b {

            /* renamed from: a */
            public final String f20641a;

            public a(String str) {
                super(null);
                this.f20641a = str;
            }

            /* renamed from: a */
            public final String m24579a() {
                return this.f20641a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20641a, ((a) obj).f20641a);
            }

            public int hashCode() {
                String str = this.f20641a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f20641a + ")";
            }
        }

        public /* synthetic */ AbstractC6172b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6172b() {
        }
    }

    public BindPhoneWithSnsUiState(ScreenState screenState, boolean z11, LoginMethod.Social social, C6171a c6171a, AbstractC6172b abstractC6172b, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f20630a = screenState;
        this.f20631b = z11;
        this.f20632c = social;
        this.f20633d = c6171a;
        this.f20634e = abstractC6172b;
        this.f20635f = translationProvider;
        this.f20636g = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ BindPhoneWithSnsUiState m24568b(BindPhoneWithSnsUiState bindPhoneWithSnsUiState, ScreenState screenState, boolean z11, LoginMethod.Social social, C6171a c6171a, AbstractC6172b abstractC6172b, TranslationProvider translationProvider, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = bindPhoneWithSnsUiState.f20630a;
        }
        if ((i11 & 2) != 0) {
            z11 = bindPhoneWithSnsUiState.f20631b;
        }
        if ((i11 & 4) != 0) {
            social = bindPhoneWithSnsUiState.f20632c;
        }
        if ((i11 & 8) != 0) {
            c6171a = bindPhoneWithSnsUiState.f20633d;
        }
        if ((i11 & 16) != 0) {
            abstractC6172b = bindPhoneWithSnsUiState.f20634e;
        }
        if ((i11 & 32) != 0) {
            translationProvider = bindPhoneWithSnsUiState.f20635f;
        }
        if ((i11 & 64) != 0) {
            function1 = bindPhoneWithSnsUiState.f20636g;
        }
        TranslationProvider translationProvider2 = translationProvider;
        Function1 function12 = function1;
        AbstractC6172b abstractC6172b2 = abstractC6172b;
        LoginMethod.Social social2 = social;
        return bindPhoneWithSnsUiState.m24569a(screenState, z11, social2, c6171a, abstractC6172b2, translationProvider2, function12);
    }

    /* renamed from: a */
    public final BindPhoneWithSnsUiState m24569a(ScreenState screenState, boolean z11, LoginMethod.Social social, C6171a c6171a, AbstractC6172b abstractC6172b, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new BindPhoneWithSnsUiState(screenState, z11, social, c6171a, abstractC6172b, translationProvider, function1);
    }

    /* renamed from: c */
    public final Function1 m24570c() {
        return this.f20636g;
    }

    /* renamed from: d */
    public final C6171a m24571d() {
        return this.f20633d;
    }

    /* renamed from: e */
    public final ScreenState m24572e() {
        return this.f20630a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindPhoneWithSnsUiState)) {
            return false;
        }
        BindPhoneWithSnsUiState bindPhoneWithSnsUiState = (BindPhoneWithSnsUiState) obj;
        return this.f20630a == bindPhoneWithSnsUiState.f20630a && this.f20631b == bindPhoneWithSnsUiState.f20631b && Intrinsics.areEqual(this.f20632c, bindPhoneWithSnsUiState.f20632c) && Intrinsics.areEqual(this.f20633d, bindPhoneWithSnsUiState.f20633d) && Intrinsics.areEqual(this.f20634e, bindPhoneWithSnsUiState.f20634e) && Intrinsics.areEqual(this.f20635f, bindPhoneWithSnsUiState.f20635f) && Intrinsics.areEqual(this.f20636g, bindPhoneWithSnsUiState.f20636g);
    }

    /* renamed from: f */
    public final LoginMethod.Social m24573f() {
        return this.f20632c;
    }

    /* renamed from: g */
    public final AbstractC6172b m24574g() {
        return this.f20634e;
    }

    /* renamed from: h */
    public final TranslationProvider m24575h() {
        return this.f20635f;
    }

    public int hashCode() {
        int iHashCode = ((this.f20630a.hashCode() * 31) + AbstractC2394o.m11299a(this.f20631b)) * 31;
        LoginMethod.Social social = this.f20632c;
        int iHashCode2 = (iHashCode + (social == null ? 0 : social.hashCode())) * 31;
        C6171a c6171a = this.f20633d;
        int iHashCode3 = (iHashCode2 + (c6171a == null ? 0 : c6171a.hashCode())) * 31;
        AbstractC6172b abstractC6172b = this.f20634e;
        int iHashCode4 = (iHashCode3 + (abstractC6172b == null ? 0 : abstractC6172b.hashCode())) * 31;
        TranslationProvider translationProvider = this.f20635f;
        int iHashCode5 = (iHashCode4 + (translationProvider == null ? 0 : translationProvider.hashCode())) * 31;
        Function1 function1 = this.f20636g;
        return iHashCode5 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m24576i() {
        return this.f20631b;
    }

    public String toString() {
        return "BindPhoneWithSnsUiState(screenState=" + this.f20630a + ", isLoading=" + this.f20631b + ", snsMethod=" + this.f20632c + ", loginBySocial=" + this.f20633d + ", toastError=" + this.f20634e + ", translations=" + this.f20635f + ", command=" + this.f20636g + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ BindPhoneWithSnsUiState(com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState.ScreenState r2, boolean r3, com.aliexpress.aer.login.tools.LoginMethod.Social r4, com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState.C6171a r5, com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState.AbstractC6172b r6, com.aliexpress.aer.login.p077ui.TranslationProvider r7, kotlin.jvm.functions.Function1 r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$ScreenState r2 = com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState.ScreenState.LOADING
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = 0
        Lb:
            r10 = r9 & 4
            r0 = 0
            if (r10 == 0) goto L11
            r4 = r0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = r0
        L1b:
            r10 = r9 & 32
            if (r10 == 0) goto L20
            r7 = r0
        L20:
            r9 = r9 & 64
            if (r9 == 0) goto L2d
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L35
        L2d:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L35:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState.<init>(com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$ScreenState, boolean, com.aliexpress.aer.login.tools.LoginMethod$Social, com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$a, com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsUiState$b, com.aliexpress.aer.login.ui.TranslationProvider, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
