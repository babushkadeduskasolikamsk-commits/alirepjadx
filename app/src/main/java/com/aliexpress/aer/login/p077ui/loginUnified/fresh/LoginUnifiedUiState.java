package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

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
import pk.AbstractC20244o;

/* loaded from: classes4.dex */
public final class LoginUnifiedUiState {

    /* renamed from: a */
    public final ScreenState f20998a;

    /* renamed from: b */
    public final boolean f20999b;

    /* renamed from: c */
    public final AbstractC20244o f21000c;

    /* renamed from: d */
    public final List f21001d;

    /* renamed from: e */
    public final AbstractC3707a f21002e;

    /* renamed from: f */
    public final AbstractC6387a f21003f;

    /* renamed from: g */
    public final C5674c0 f21004g;

    /* renamed from: h */
    public final List f21005h;

    /* renamed from: i */
    public final List f21006i;

    /* renamed from: j */
    public final Function1 f21007j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$a */
    public static abstract class AbstractC6387a {

        /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$a$a */
        public static final class a extends AbstractC6387a {

            /* renamed from: a */
            public final String f21008a;

            public a(String str) {
                super(null);
                this.f21008a = str;
            }

            /* renamed from: a */
            public final String m25195a() {
                return this.f21008a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21008a, ((a) obj).f21008a);
            }

            public int hashCode() {
                String str = this.f21008a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21008a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$a$b */
        public static final class b extends AbstractC6387a {

            /* renamed from: a */
            public static final b f21009a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 901903097;
            }

            public String toString() {
                return "NoNetwork";
            }
        }

        public /* synthetic */ AbstractC6387a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6387a() {
        }
    }

    public LoginUnifiedUiState(ScreenState screenState, boolean z11, AbstractC20244o abstractC20244o, List list, AbstractC3707a abstractC3707a, AbstractC6387a abstractC6387a, C5674c0 c5674c0, List list2, List list3, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f20998a = screenState;
        this.f20999b = z11;
        this.f21000c = abstractC20244o;
        this.f21001d = list;
        this.f21002e = abstractC3707a;
        this.f21003f = abstractC6387a;
        this.f21004g = c5674c0;
        this.f21005h = list2;
        this.f21006i = list3;
        this.f21007j = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ LoginUnifiedUiState m25183b(LoginUnifiedUiState loginUnifiedUiState, ScreenState screenState, boolean z11, AbstractC20244o abstractC20244o, List list, AbstractC3707a abstractC3707a, AbstractC6387a abstractC6387a, C5674c0 c5674c0, List list2, List list3, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = loginUnifiedUiState.f20998a;
        }
        if ((i11 & 2) != 0) {
            z11 = loginUnifiedUiState.f20999b;
        }
        if ((i11 & 4) != 0) {
            abstractC20244o = loginUnifiedUiState.f21000c;
        }
        if ((i11 & 8) != 0) {
            list = loginUnifiedUiState.f21001d;
        }
        if ((i11 & 16) != 0) {
            abstractC3707a = loginUnifiedUiState.f21002e;
        }
        if ((i11 & 32) != 0) {
            abstractC6387a = loginUnifiedUiState.f21003f;
        }
        if ((i11 & 64) != 0) {
            c5674c0 = loginUnifiedUiState.f21004g;
        }
        if ((i11 & 128) != 0) {
            list2 = loginUnifiedUiState.f21005h;
        }
        if ((i11 & 256) != 0) {
            list3 = loginUnifiedUiState.f21006i;
        }
        if ((i11 & 512) != 0) {
            function1 = loginUnifiedUiState.f21007j;
        }
        List list4 = list3;
        Function1 function12 = function1;
        C5674c0 c5674c02 = c5674c0;
        List list5 = list2;
        AbstractC3707a abstractC3707a2 = abstractC3707a;
        AbstractC6387a abstractC6387a2 = abstractC6387a;
        return loginUnifiedUiState.m25184a(screenState, z11, abstractC20244o, list, abstractC3707a2, abstractC6387a2, c5674c02, list5, list4, function12);
    }

    /* renamed from: a */
    public final LoginUnifiedUiState m25184a(ScreenState screenState, boolean z11, AbstractC20244o abstractC20244o, List list, AbstractC3707a abstractC3707a, AbstractC6387a abstractC6387a, C5674c0 c5674c0, List list2, List list3, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new LoginUnifiedUiState(screenState, z11, abstractC20244o, list, abstractC3707a, abstractC6387a, c5674c0, list2, list3, function1);
    }

    /* renamed from: c */
    public final Function1 m25185c() {
        return this.f21007j;
    }

    /* renamed from: d */
    public final AbstractC20244o m25186d() {
        return this.f21000c;
    }

    /* renamed from: e */
    public final List m25187e() {
        return this.f21001d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginUnifiedUiState)) {
            return false;
        }
        LoginUnifiedUiState loginUnifiedUiState = (LoginUnifiedUiState) obj;
        return this.f20998a == loginUnifiedUiState.f20998a && this.f20999b == loginUnifiedUiState.f20999b && Intrinsics.areEqual(this.f21000c, loginUnifiedUiState.f21000c) && Intrinsics.areEqual(this.f21001d, loginUnifiedUiState.f21001d) && Intrinsics.areEqual(this.f21002e, loginUnifiedUiState.f21002e) && Intrinsics.areEqual(this.f21003f, loginUnifiedUiState.f21003f) && Intrinsics.areEqual(this.f21004g, loginUnifiedUiState.f21004g) && Intrinsics.areEqual(this.f21005h, loginUnifiedUiState.f21005h) && Intrinsics.areEqual(this.f21006i, loginUnifiedUiState.f21006i) && Intrinsics.areEqual(this.f21007j, loginUnifiedUiState.f21007j);
    }

    /* renamed from: f */
    public final AbstractC3707a m25188f() {
        return this.f21002e;
    }

    /* renamed from: g */
    public final C5674c0 m25189g() {
        return this.f21004g;
    }

    /* renamed from: h */
    public final List m25190h() {
        return this.f21005h;
    }

    public int hashCode() {
        int iHashCode = ((this.f20998a.hashCode() * 31) + AbstractC2394o.m11299a(this.f20999b)) * 31;
        AbstractC20244o abstractC20244o = this.f21000c;
        int iHashCode2 = (iHashCode + (abstractC20244o == null ? 0 : abstractC20244o.hashCode())) * 31;
        List list = this.f21001d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        AbstractC3707a abstractC3707a = this.f21002e;
        int iHashCode4 = (iHashCode3 + (abstractC3707a == null ? 0 : abstractC3707a.hashCode())) * 31;
        AbstractC6387a abstractC6387a = this.f21003f;
        int iHashCode5 = (iHashCode4 + (abstractC6387a == null ? 0 : abstractC6387a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f21004g;
        int iHashCode6 = (iHashCode5 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        List list2 = this.f21005h;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f21006i;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Function1 function1 = this.f21007j;
        return iHashCode8 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final ScreenState m25191i() {
        return this.f20998a;
    }

    /* renamed from: j */
    public final List m25192j() {
        return this.f21006i;
    }

    /* renamed from: k */
    public final AbstractC6387a m25193k() {
        return this.f21003f;
    }

    /* renamed from: l */
    public final boolean m25194l() {
        return this.f20999b;
    }

    public String toString() {
        return "LoginUnifiedUiState(screenState=" + this.f20998a + ", isLoading=" + this.f20999b + ", credentialInputType=" + this.f21000c + ", emailDomainSuggestions=" + this.f21001d + ", inputError=" + this.f21002e + ", toastError=" + this.f21003f + ", layout=" + this.f21004g + ", phoneMasks=" + this.f21005h + ", snsList=" + this.f21006i + ", command=" + this.f21007j + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LoginUnifiedUiState(com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState.ScreenState r2, boolean r3, pk.AbstractC20244o r4, java.util.List r5, cl.AbstractC3707a r6, com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState.AbstractC6387a r7, com.aliexpress.aer.login.data.repositories.C5674c0 r8, java.util.List r9, java.util.List r10, kotlin.jvm.functions.Function1 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r1 = this;
            r13 = r12 & 1
            if (r13 == 0) goto L6
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$ScreenState r2 = com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState.ScreenState.LOADING
        L6:
            r13 = r12 & 2
            if (r13 == 0) goto Lb
            r3 = 0
        Lb:
            r13 = r12 & 4
            r0 = 0
            if (r13 == 0) goto L11
            r4 = r0
        L11:
            r13 = r12 & 8
            if (r13 == 0) goto L19
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L19:
            r13 = r12 & 16
            if (r13 == 0) goto L1e
            r6 = r0
        L1e:
            r13 = r12 & 32
            if (r13 == 0) goto L23
            r7 = r0
        L23:
            r13 = r12 & 64
            if (r13 == 0) goto L28
            r8 = r0
        L28:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L2d
            r9 = r0
        L2d:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L32
            r10 = r0
        L32:
            r12 = r12 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L42
            r13 = r0
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L4d
        L42:
            r13 = r11
            r12 = r10
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L4d:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState.<init>(com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$ScreenState, boolean, pk.o, java.util.List, cl.a, com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedUiState$a, com.aliexpress.aer.login.data.repositories.c0, java.util.List, java.util.List, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
