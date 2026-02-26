package com.aliexpress.aer.login.p077ui.registration;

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
public final class RegistrationByPhoneUiState {

    /* renamed from: a */
    public final ScreenState f21230a;

    /* renamed from: b */
    public final boolean f21231b;

    /* renamed from: c */
    public final AbstractC3707a f21232c;

    /* renamed from: d */
    public final AbstractC6545a f21233d;

    /* renamed from: e */
    public final C5674c0 f21234e;

    /* renamed from: f */
    public final List f21235f;

    /* renamed from: g */
    public final List f21236g;

    /* renamed from: h */
    public final Function1 f21237h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$a */
    public static abstract class AbstractC6545a {

        /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$a$a */
        public static final class a extends AbstractC6545a {

            /* renamed from: a */
            public final String f21238a;

            public a(String str) {
                super(null);
                this.f21238a = str;
            }

            /* renamed from: a */
            public final String m25534a() {
                return this.f21238a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21238a, ((a) obj).f21238a);
            }

            public int hashCode() {
                String str = this.f21238a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21238a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$a$b */
        public static final class b extends AbstractC6545a {

            /* renamed from: a */
            public static final b f21239a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1756758112;
            }

            public String toString() {
                return "NoNetwork";
            }
        }

        public /* synthetic */ AbstractC6545a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6545a() {
        }
    }

    public RegistrationByPhoneUiState(ScreenState screenState, boolean z11, AbstractC3707a abstractC3707a, AbstractC6545a abstractC6545a, C5674c0 c5674c0, List list, List list2, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f21230a = screenState;
        this.f21231b = z11;
        this.f21232c = abstractC3707a;
        this.f21233d = abstractC6545a;
        this.f21234e = c5674c0;
        this.f21235f = list;
        this.f21236g = list2;
        this.f21237h = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ RegistrationByPhoneUiState m25524b(RegistrationByPhoneUiState registrationByPhoneUiState, ScreenState screenState, boolean z11, AbstractC3707a abstractC3707a, AbstractC6545a abstractC6545a, C5674c0 c5674c0, List list, List list2, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = registrationByPhoneUiState.f21230a;
        }
        if ((i11 & 2) != 0) {
            z11 = registrationByPhoneUiState.f21231b;
        }
        if ((i11 & 4) != 0) {
            abstractC3707a = registrationByPhoneUiState.f21232c;
        }
        if ((i11 & 8) != 0) {
            abstractC6545a = registrationByPhoneUiState.f21233d;
        }
        if ((i11 & 16) != 0) {
            c5674c0 = registrationByPhoneUiState.f21234e;
        }
        if ((i11 & 32) != 0) {
            list = registrationByPhoneUiState.f21235f;
        }
        if ((i11 & 64) != 0) {
            list2 = registrationByPhoneUiState.f21236g;
        }
        if ((i11 & 128) != 0) {
            function1 = registrationByPhoneUiState.f21237h;
        }
        List list3 = list2;
        Function1 function12 = function1;
        C5674c0 c5674c02 = c5674c0;
        List list4 = list;
        return registrationByPhoneUiState.m25525a(screenState, z11, abstractC3707a, abstractC6545a, c5674c02, list4, list3, function12);
    }

    /* renamed from: a */
    public final RegistrationByPhoneUiState m25525a(ScreenState screenState, boolean z11, AbstractC3707a abstractC3707a, AbstractC6545a abstractC6545a, C5674c0 c5674c0, List list, List list2, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new RegistrationByPhoneUiState(screenState, z11, abstractC3707a, abstractC6545a, c5674c0, list, list2, function1);
    }

    /* renamed from: c */
    public final Function1 m25526c() {
        return this.f21237h;
    }

    /* renamed from: d */
    public final AbstractC3707a m25527d() {
        return this.f21232c;
    }

    /* renamed from: e */
    public final C5674c0 m25528e() {
        return this.f21234e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationByPhoneUiState)) {
            return false;
        }
        RegistrationByPhoneUiState registrationByPhoneUiState = (RegistrationByPhoneUiState) obj;
        return this.f21230a == registrationByPhoneUiState.f21230a && this.f21231b == registrationByPhoneUiState.f21231b && Intrinsics.areEqual(this.f21232c, registrationByPhoneUiState.f21232c) && Intrinsics.areEqual(this.f21233d, registrationByPhoneUiState.f21233d) && Intrinsics.areEqual(this.f21234e, registrationByPhoneUiState.f21234e) && Intrinsics.areEqual(this.f21235f, registrationByPhoneUiState.f21235f) && Intrinsics.areEqual(this.f21236g, registrationByPhoneUiState.f21236g) && Intrinsics.areEqual(this.f21237h, registrationByPhoneUiState.f21237h);
    }

    /* renamed from: f */
    public final List m25529f() {
        return this.f21235f;
    }

    /* renamed from: g */
    public final ScreenState m25530g() {
        return this.f21230a;
    }

    /* renamed from: h */
    public final List m25531h() {
        return this.f21236g;
    }

    public int hashCode() {
        int iHashCode = ((this.f21230a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21231b)) * 31;
        AbstractC3707a abstractC3707a = this.f21232c;
        int iHashCode2 = (iHashCode + (abstractC3707a == null ? 0 : abstractC3707a.hashCode())) * 31;
        AbstractC6545a abstractC6545a = this.f21233d;
        int iHashCode3 = (iHashCode2 + (abstractC6545a == null ? 0 : abstractC6545a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f21234e;
        int iHashCode4 = (iHashCode3 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        List list = this.f21235f;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f21236g;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Function1 function1 = this.f21237h;
        return iHashCode6 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final AbstractC6545a m25532i() {
        return this.f21233d;
    }

    /* renamed from: j */
    public final boolean m25533j() {
        return this.f21231b;
    }

    public String toString() {
        return "RegistrationByPhoneUiState(screenState=" + this.f21230a + ", isLoading=" + this.f21231b + ", inputError=" + this.f21232c + ", toastError=" + this.f21233d + ", layout=" + this.f21234e + ", phoneMasks=" + this.f21235f + ", snsList=" + this.f21236g + ", command=" + this.f21237h + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ RegistrationByPhoneUiState(com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState.ScreenState r2, boolean r3, cl.AbstractC3707a r4, com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneUiState.AbstractC6545a r5, com.aliexpress.aer.login.data.repositories.C5674c0 r6, java.util.List r7, java.util.List r8, kotlin.jvm.functions.Function1 r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L6
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$ScreenState r2 = com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState.ScreenState.LOADING
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lb
            r3 = 0
        Lb:
            r11 = r10 & 4
            r0 = 0
            if (r11 == 0) goto L11
            r4 = r0
        L11:
            r11 = r10 & 8
            if (r11 == 0) goto L16
            r5 = r0
        L16:
            r11 = r10 & 16
            if (r11 == 0) goto L1b
            r6 = r0
        L1b:
            r11 = r10 & 32
            if (r11 == 0) goto L20
            r7 = r0
        L20:
            r11 = r10 & 64
            if (r11 == 0) goto L25
            r8 = r0
        L25:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L33
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3c
        L33:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3c:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneUiState.<init>(com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$ScreenState, boolean, cl.a, com.aliexpress.aer.login.ui.registration.RegistrationByPhoneUiState$a, com.aliexpress.aer.login.data.repositories.c0, java.util.List, java.util.List, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
