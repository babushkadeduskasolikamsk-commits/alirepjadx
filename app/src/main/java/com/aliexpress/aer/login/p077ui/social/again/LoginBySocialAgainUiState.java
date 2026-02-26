package com.aliexpress.aer.login.p077ui.social.again;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.tools.LoginMethod;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LoginBySocialAgainUiState {

    /* renamed from: a */
    public final ScreenState f21502a;

    /* renamed from: b */
    public final boolean f21503b;

    /* renamed from: c */
    public final C6712a f21504c;

    /* renamed from: d */
    public final AbstractC6713b f21505d;

    /* renamed from: e */
    public final C5674c0 f21506e;

    /* renamed from: f */
    public final Function1 f21507f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$a */
    public static final class C6712a {

        /* renamed from: a */
        public final LoginMethod.Social f21508a;

        /* renamed from: b */
        public final String f21509b;

        public C6712a(LoginMethod.Social method, String str) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f21508a = method;
            this.f21509b = str;
        }

        /* renamed from: a */
        public final String m25916a() {
            return this.f21509b;
        }

        /* renamed from: b */
        public final LoginMethod.Social m25917b() {
            return this.f21508a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6712a)) {
                return false;
            }
            C6712a c6712a = (C6712a) obj;
            return Intrinsics.areEqual(this.f21508a, c6712a.f21508a) && Intrinsics.areEqual(this.f21509b, c6712a.f21509b);
        }

        public int hashCode() {
            int iHashCode = this.f21508a.hashCode() * 31;
            String str = this.f21509b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "LoginBySocial(method=" + this.f21508a + ", flowSessionId=" + this.f21509b + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$b */
    public static abstract class AbstractC6713b {

        /* renamed from: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$b$a */
        public static final class a extends AbstractC6713b {

            /* renamed from: a */
            public final String f21510a;

            public a(String str) {
                super(null);
                this.f21510a = str;
            }

            /* renamed from: a */
            public final String m25918a() {
                return this.f21510a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21510a, ((a) obj).f21510a);
            }

            public int hashCode() {
                String str = this.f21510a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21510a + ")";
            }
        }

        public /* synthetic */ AbstractC6713b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6713b() {
        }
    }

    public LoginBySocialAgainUiState(ScreenState screenState, boolean z11, C6712a c6712a, AbstractC6713b abstractC6713b, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f21502a = screenState;
        this.f21503b = z11;
        this.f21504c = c6712a;
        this.f21505d = abstractC6713b;
        this.f21506e = c5674c0;
        this.f21507f = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ LoginBySocialAgainUiState m25908b(LoginBySocialAgainUiState loginBySocialAgainUiState, ScreenState screenState, boolean z11, C6712a c6712a, AbstractC6713b abstractC6713b, C5674c0 c5674c0, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = loginBySocialAgainUiState.f21502a;
        }
        if ((i11 & 2) != 0) {
            z11 = loginBySocialAgainUiState.f21503b;
        }
        if ((i11 & 4) != 0) {
            c6712a = loginBySocialAgainUiState.f21504c;
        }
        if ((i11 & 8) != 0) {
            abstractC6713b = loginBySocialAgainUiState.f21505d;
        }
        if ((i11 & 16) != 0) {
            c5674c0 = loginBySocialAgainUiState.f21506e;
        }
        if ((i11 & 32) != 0) {
            function1 = loginBySocialAgainUiState.f21507f;
        }
        C5674c0 c5674c02 = c5674c0;
        Function1 function12 = function1;
        return loginBySocialAgainUiState.m25909a(screenState, z11, c6712a, abstractC6713b, c5674c02, function12);
    }

    /* renamed from: a */
    public final LoginBySocialAgainUiState m25909a(ScreenState screenState, boolean z11, C6712a c6712a, AbstractC6713b abstractC6713b, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new LoginBySocialAgainUiState(screenState, z11, c6712a, abstractC6713b, c5674c0, function1);
    }

    /* renamed from: c */
    public final Function1 m25910c() {
        return this.f21507f;
    }

    /* renamed from: d */
    public final C5674c0 m25911d() {
        return this.f21506e;
    }

    /* renamed from: e */
    public final C6712a m25912e() {
        return this.f21504c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginBySocialAgainUiState)) {
            return false;
        }
        LoginBySocialAgainUiState loginBySocialAgainUiState = (LoginBySocialAgainUiState) obj;
        return this.f21502a == loginBySocialAgainUiState.f21502a && this.f21503b == loginBySocialAgainUiState.f21503b && Intrinsics.areEqual(this.f21504c, loginBySocialAgainUiState.f21504c) && Intrinsics.areEqual(this.f21505d, loginBySocialAgainUiState.f21505d) && Intrinsics.areEqual(this.f21506e, loginBySocialAgainUiState.f21506e) && Intrinsics.areEqual(this.f21507f, loginBySocialAgainUiState.f21507f);
    }

    /* renamed from: f */
    public final ScreenState m25913f() {
        return this.f21502a;
    }

    /* renamed from: g */
    public final AbstractC6713b m25914g() {
        return this.f21505d;
    }

    /* renamed from: h */
    public final boolean m25915h() {
        return this.f21503b;
    }

    public int hashCode() {
        int iHashCode = ((this.f21502a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21503b)) * 31;
        C6712a c6712a = this.f21504c;
        int iHashCode2 = (iHashCode + (c6712a == null ? 0 : c6712a.hashCode())) * 31;
        AbstractC6713b abstractC6713b = this.f21505d;
        int iHashCode3 = (iHashCode2 + (abstractC6713b == null ? 0 : abstractC6713b.hashCode())) * 31;
        C5674c0 c5674c0 = this.f21506e;
        int iHashCode4 = (iHashCode3 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        Function1 function1 = this.f21507f;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "LoginBySocialAgainUiState(screenState=" + this.f21502a + ", isLoading=" + this.f21503b + ", loginBySocial=" + this.f21504c + ", toastError=" + this.f21505d + ", layout=" + this.f21506e + ", command=" + this.f21507f + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LoginBySocialAgainUiState(com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState.ScreenState r2, boolean r3, com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainUiState.C6712a r4, com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainUiState.AbstractC6713b r5, com.aliexpress.aer.login.data.repositories.C5674c0 r6, kotlin.jvm.functions.Function1 r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L6
            com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$ScreenState r2 = com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState.ScreenState.LOADING
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lb
            r3 = 0
        Lb:
            r9 = r8 & 4
            r0 = 0
            if (r9 == 0) goto L11
            r4 = r0
        L11:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            r5 = r0
        L16:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainUiState.<init>(com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$ScreenState, boolean, com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$a, com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainUiState$b, com.aliexpress.aer.login.data.repositories.c0, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
