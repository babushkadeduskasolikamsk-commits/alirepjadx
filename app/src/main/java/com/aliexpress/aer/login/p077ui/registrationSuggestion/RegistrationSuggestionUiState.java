package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class RegistrationSuggestionUiState {

    /* renamed from: a */
    public final ScreenState f21355a;

    /* renamed from: b */
    public final boolean f21356b;

    /* renamed from: c */
    public final AbstractC6633a f21357c;

    /* renamed from: d */
    public final C5674c0 f21358d;

    /* renamed from: e */
    public final Function1 f21359e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$a */
    public static abstract class AbstractC6633a {

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$a$a */
        public static final class a extends AbstractC6633a {

            /* renamed from: a */
            public final String f21360a;

            public a(String str) {
                super(null);
                this.f21360a = str;
            }

            /* renamed from: a */
            public final String m25712a() {
                return this.f21360a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21360a, ((a) obj).f21360a);
            }

            public int hashCode() {
                String str = this.f21360a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21360a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$a$b */
        public static final class b extends AbstractC6633a {

            /* renamed from: a */
            public static final b f21361a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 67482553;
            }

            public String toString() {
                return "NoNetwork";
            }
        }

        public /* synthetic */ AbstractC6633a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6633a() {
        }
    }

    public RegistrationSuggestionUiState(ScreenState screenState, boolean z11, AbstractC6633a abstractC6633a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.f21355a = screenState;
        this.f21356b = z11;
        this.f21357c = abstractC6633a;
        this.f21358d = c5674c0;
        this.f21359e = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ RegistrationSuggestionUiState m25705b(RegistrationSuggestionUiState registrationSuggestionUiState, ScreenState screenState, boolean z11, AbstractC6633a abstractC6633a, C5674c0 c5674c0, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = registrationSuggestionUiState.f21355a;
        }
        if ((i11 & 2) != 0) {
            z11 = registrationSuggestionUiState.f21356b;
        }
        if ((i11 & 4) != 0) {
            abstractC6633a = registrationSuggestionUiState.f21357c;
        }
        if ((i11 & 8) != 0) {
            c5674c0 = registrationSuggestionUiState.f21358d;
        }
        if ((i11 & 16) != 0) {
            function1 = registrationSuggestionUiState.f21359e;
        }
        Function1 function12 = function1;
        AbstractC6633a abstractC6633a2 = abstractC6633a;
        return registrationSuggestionUiState.m25706a(screenState, z11, abstractC6633a2, c5674c0, function12);
    }

    /* renamed from: a */
    public final RegistrationSuggestionUiState m25706a(ScreenState screenState, boolean z11, AbstractC6633a abstractC6633a, C5674c0 c5674c0, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new RegistrationSuggestionUiState(screenState, z11, abstractC6633a, c5674c0, function1);
    }

    /* renamed from: c */
    public final Function1 m25707c() {
        return this.f21359e;
    }

    /* renamed from: d */
    public final C5674c0 m25708d() {
        return this.f21358d;
    }

    /* renamed from: e */
    public final ScreenState m25709e() {
        return this.f21355a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationSuggestionUiState)) {
            return false;
        }
        RegistrationSuggestionUiState registrationSuggestionUiState = (RegistrationSuggestionUiState) obj;
        return this.f21355a == registrationSuggestionUiState.f21355a && this.f21356b == registrationSuggestionUiState.f21356b && Intrinsics.areEqual(this.f21357c, registrationSuggestionUiState.f21357c) && Intrinsics.areEqual(this.f21358d, registrationSuggestionUiState.f21358d) && Intrinsics.areEqual(this.f21359e, registrationSuggestionUiState.f21359e);
    }

    /* renamed from: f */
    public final AbstractC6633a m25710f() {
        return this.f21357c;
    }

    /* renamed from: g */
    public final boolean m25711g() {
        return this.f21356b;
    }

    public int hashCode() {
        int iHashCode = ((this.f21355a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21356b)) * 31;
        AbstractC6633a abstractC6633a = this.f21357c;
        int iHashCode2 = (iHashCode + (abstractC6633a == null ? 0 : abstractC6633a.hashCode())) * 31;
        C5674c0 c5674c0 = this.f21358d;
        int iHashCode3 = (iHashCode2 + (c5674c0 == null ? 0 : c5674c0.hashCode())) * 31;
        Function1 function1 = this.f21359e;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "RegistrationSuggestionUiState(screenState=" + this.f21355a + ", isLoading=" + this.f21356b + ", toastError=" + this.f21357c + ", layout=" + this.f21358d + ", command=" + this.f21359e + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ RegistrationSuggestionUiState(com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState.ScreenState r2, boolean r3, com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionUiState.AbstractC6633a r4, com.aliexpress.aer.login.data.repositories.C5674c0 r5, kotlin.jvm.functions.Function1 r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$ScreenState r2 = com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState.ScreenState.LOADING
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = 0
        Lb:
            r8 = r7 & 4
            r0 = 0
            if (r8 == 0) goto L11
            r4 = r0
        L11:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            r5 = r0
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionUiState.<init>(com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$ScreenState, boolean, com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionUiState$a, com.aliexpress.aer.login.data.repositories.c0, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
