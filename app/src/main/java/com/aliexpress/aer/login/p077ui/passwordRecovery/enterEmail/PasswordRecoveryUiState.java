package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import androidx.paging.AbstractC2394o;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class PasswordRecoveryUiState {

    /* renamed from: a */
    public final ScreenState f21117a;

    /* renamed from: b */
    public final boolean f21118b;

    /* renamed from: c */
    public final String f21119c;

    /* renamed from: d */
    public final String f21120d;

    /* renamed from: e */
    public final List f21121e;

    /* renamed from: f */
    public final AbstractC3707a f21122f;

    /* renamed from: g */
    public final AbstractC6475a f21123g;

    /* renamed from: h */
    public final C5674c0 f21124h;

    /* renamed from: i */
    public final Function1 f21125i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState$a */
    public static abstract class AbstractC6475a {

        /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState$a$a */
        public static final class a extends AbstractC6475a {

            /* renamed from: a */
            public final String f21126a;

            public a(String str) {
                super(null);
                this.f21126a = str;
            }

            /* renamed from: a */
            public final String m25337a() {
                return this.f21126a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21126a, ((a) obj).f21126a);
            }

            public int hashCode() {
                String str = this.f21126a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21126a + ")";
            }
        }

        public /* synthetic */ AbstractC6475a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6475a() {
        }
    }

    public PasswordRecoveryUiState(ScreenState screenState, boolean z11, String str, String str2, List list, AbstractC3707a abstractC3707a, AbstractC6475a abstractC6475a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f21117a = screenState;
        this.f21118b = z11;
        this.f21119c = str;
        this.f21120d = str2;
        this.f21121e = list;
        this.f21122f = abstractC3707a;
        this.f21123g = abstractC6475a;
        this.f21124h = c5674c0;
        this.f21125i = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ PasswordRecoveryUiState m25326b(PasswordRecoveryUiState passwordRecoveryUiState, ScreenState screenState, boolean z11, String str, String str2, List list, AbstractC3707a abstractC3707a, AbstractC6475a abstractC6475a, C5674c0 c5674c0, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = passwordRecoveryUiState.f21117a;
        }
        if ((i11 & 2) != 0) {
            z11 = passwordRecoveryUiState.f21118b;
        }
        if ((i11 & 4) != 0) {
            str = passwordRecoveryUiState.f21119c;
        }
        if ((i11 & 8) != 0) {
            str2 = passwordRecoveryUiState.f21120d;
        }
        if ((i11 & 16) != 0) {
            list = passwordRecoveryUiState.f21121e;
        }
        if ((i11 & 32) != 0) {
            abstractC3707a = passwordRecoveryUiState.f21122f;
        }
        if ((i11 & 64) != 0) {
            abstractC6475a = passwordRecoveryUiState.f21123g;
        }
        if ((i11 & 128) != 0) {
            c5674c0 = passwordRecoveryUiState.f21124h;
        }
        if ((i11 & 256) != 0) {
            function1 = passwordRecoveryUiState.f21125i;
        }
        C5674c0 c5674c02 = c5674c0;
        Function1 function12 = function1;
        AbstractC3707a abstractC3707a2 = abstractC3707a;
        AbstractC6475a abstractC6475a2 = abstractC6475a;
        List list2 = list;
        String str3 = str;
        return passwordRecoveryUiState.m25327a(screenState, z11, str3, str2, list2, abstractC3707a2, abstractC6475a2, c5674c02, function12);
    }

    /* renamed from: a */
    public final PasswordRecoveryUiState m25327a(ScreenState screenState, boolean z11, String str, String str2, List list, AbstractC3707a abstractC3707a, AbstractC6475a abstractC6475a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new PasswordRecoveryUiState(screenState, z11, str, str2, list, abstractC3707a, abstractC6475a, c5674c0, function1);
    }

    /* renamed from: c */
    public final Function1 m25328c() {
        return this.f21125i;
    }

    /* renamed from: d */
    public final String m25329d() {
        return this.f21119c;
    }

    /* renamed from: e */
    public final String m25330e() {
        return this.f21120d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordRecoveryUiState)) {
            return false;
        }
        PasswordRecoveryUiState passwordRecoveryUiState = (PasswordRecoveryUiState) obj;
        return this.f21117a == passwordRecoveryUiState.f21117a && this.f21118b == passwordRecoveryUiState.f21118b && Intrinsics.areEqual(this.f21119c, passwordRecoveryUiState.f21119c) && Intrinsics.areEqual(this.f21120d, passwordRecoveryUiState.f21120d) && Intrinsics.areEqual(this.f21121e, passwordRecoveryUiState.f21121e) && Intrinsics.areEqual(this.f21122f, passwordRecoveryUiState.f21122f) && Intrinsics.areEqual(this.f21123g, passwordRecoveryUiState.f21123g) && Intrinsics.areEqual(this.f21124h, passwordRecoveryUiState.f21124h) && Intrinsics.areEqual(this.f21125i, passwordRecoveryUiState.f21125i);
    }

    /* renamed from: f */
    public final List m25331f() {
        return this.f21121e;
    }

    /* renamed from: g */
    public final AbstractC3707a m25332g() {
        return this.f21122f;
    }

    /* renamed from: h */
    public final C5674c0 m25333h() {
        return this.f21124h;
    }

    public int hashCode() {
        int iHashCode = ((this.f21117a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21118b)) * 31;
        String str = this.f21119c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f21120d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f21121e;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        AbstractC3707a abstractC3707a = this.f21122f;
        int iHashCode5 = (iHashCode4 + (abstractC3707a == null ? 0 : abstractC3707a.hashCode())) * 31;
        AbstractC6475a abstractC6475a = this.f21123g;
        int iHashCode6 = (iHashCode5 + (abstractC6475a == null ? 0 : abstractC6475a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f21124h;
        int iHashCode7 = (iHashCode6 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        Function1 function1 = this.f21125i;
        return iHashCode7 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final ScreenState m25334i() {
        return this.f21117a;
    }

    /* renamed from: j */
    public final AbstractC6475a m25335j() {
        return this.f21123g;
    }

    /* renamed from: k */
    public final boolean m25336k() {
        return this.f21118b;
    }

    public String toString() {
        return "PasswordRecoveryUiState(screenState=" + this.f21117a + ", isLoading=" + this.f21118b + ", completeEmail=" + this.f21119c + ", email=" + this.f21120d + ", emailDomainSuggestions=" + this.f21121e + ", inputError=" + this.f21122f + ", toastError=" + this.f21123g + ", layout=" + this.f21124h + ", command=" + this.f21125i + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PasswordRecoveryUiState(com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState.ScreenState r2, boolean r3, java.lang.String r4, java.lang.String r5, java.util.List r6, cl.AbstractC3707a r7, com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState.AbstractC6475a r8, com.aliexpress.aer.login.data.repositories.C5674c0 r9, kotlin.jvm.functions.Function1 r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState$ScreenState r2 = com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState.ScreenState.LOADING
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lb
            r3 = 0
        Lb:
            r12 = r11 & 4
            r0 = 0
            if (r12 == 0) goto L11
            r4 = r0
        L11:
            r12 = r11 & 8
            if (r12 == 0) goto L16
            r5 = r0
        L16:
            r12 = r11 & 16
            if (r12 == 0) goto L1e
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L1e:
            r12 = r11 & 32
            if (r12 == 0) goto L23
            r7 = r0
        L23:
            r12 = r11 & 64
            if (r12 == 0) goto L28
            r8 = r0
        L28:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L2d
            r9 = r0
        L2d:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L3c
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
            goto L46
        L3c:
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
        L46:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState.<init>(com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState$ScreenState, boolean, java.lang.String, java.lang.String, java.util.List, cl.a, com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryUiState$a, com.aliexpress.aer.login.data.repositories.c0, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
