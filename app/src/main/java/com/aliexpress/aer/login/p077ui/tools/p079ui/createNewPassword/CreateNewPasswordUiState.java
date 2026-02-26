package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import androidx.paging.AbstractC2394o;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class CreateNewPasswordUiState {

    /* renamed from: a */
    public final ScreenState f21757a;

    /* renamed from: b */
    public final boolean f21758b;

    /* renamed from: c */
    public final boolean f21759c;

    /* renamed from: d */
    public final boolean f21760d;

    /* renamed from: e */
    public final AbstractC6857a f21761e;

    /* renamed from: f */
    public final List f21762f;

    /* renamed from: g */
    public final Function1 f21763g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState$a */
    public static abstract class AbstractC6857a {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState$a$a */
        public static final class a extends AbstractC6857a {

            /* renamed from: a */
            public final String f21764a;

            public a(String str) {
                super(null);
                this.f21764a = str;
            }

            /* renamed from: a */
            public final String m26286a() {
                return this.f21764a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21764a, ((a) obj).f21764a);
            }

            public int hashCode() {
                String str = this.f21764a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21764a + ")";
            }
        }

        public /* synthetic */ AbstractC6857a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6857a() {
        }
    }

    public CreateNewPasswordUiState(ScreenState screenState, boolean z11, boolean z12, boolean z13, AbstractC6857a abstractC6857a, List passwordValidationResult, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(passwordValidationResult, "passwordValidationResult");
        this.f21757a = screenState;
        this.f21758b = z11;
        this.f21759c = z12;
        this.f21760d = z13;
        this.f21761e = abstractC6857a;
        this.f21762f = passwordValidationResult;
        this.f21763g = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ CreateNewPasswordUiState m26277b(CreateNewPasswordUiState createNewPasswordUiState, ScreenState screenState, boolean z11, boolean z12, boolean z13, AbstractC6857a abstractC6857a, List list, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenState = createNewPasswordUiState.f21757a;
        }
        if ((i11 & 2) != 0) {
            z11 = createNewPasswordUiState.f21758b;
        }
        if ((i11 & 4) != 0) {
            z12 = createNewPasswordUiState.f21759c;
        }
        if ((i11 & 8) != 0) {
            z13 = createNewPasswordUiState.f21760d;
        }
        if ((i11 & 16) != 0) {
            abstractC6857a = createNewPasswordUiState.f21761e;
        }
        if ((i11 & 32) != 0) {
            list = createNewPasswordUiState.f21762f;
        }
        if ((i11 & 64) != 0) {
            function1 = createNewPasswordUiState.f21763g;
        }
        List list2 = list;
        Function1 function12 = function1;
        AbstractC6857a abstractC6857a2 = abstractC6857a;
        boolean z14 = z12;
        return createNewPasswordUiState.m26278a(screenState, z11, z14, z13, abstractC6857a2, list2, function12);
    }

    /* renamed from: a */
    public final CreateNewPasswordUiState m26278a(ScreenState screenState, boolean z11, boolean z12, boolean z13, AbstractC6857a abstractC6857a, List passwordValidationResult, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(passwordValidationResult, "passwordValidationResult");
        return new CreateNewPasswordUiState(screenState, z11, z12, z13, abstractC6857a, passwordValidationResult, function1);
    }

    /* renamed from: c */
    public final Function1 m26279c() {
        return this.f21763g;
    }

    /* renamed from: d */
    public final List m26280d() {
        return this.f21762f;
    }

    /* renamed from: e */
    public final ScreenState m26281e() {
        return this.f21757a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateNewPasswordUiState)) {
            return false;
        }
        CreateNewPasswordUiState createNewPasswordUiState = (CreateNewPasswordUiState) obj;
        return this.f21757a == createNewPasswordUiState.f21757a && this.f21758b == createNewPasswordUiState.f21758b && this.f21759c == createNewPasswordUiState.f21759c && this.f21760d == createNewPasswordUiState.f21760d && Intrinsics.areEqual(this.f21761e, createNewPasswordUiState.f21761e) && Intrinsics.areEqual(this.f21762f, createNewPasswordUiState.f21762f) && Intrinsics.areEqual(this.f21763g, createNewPasswordUiState.f21763g);
    }

    /* renamed from: f */
    public final AbstractC6857a m26282f() {
        return this.f21761e;
    }

    /* renamed from: g */
    public final boolean m26283g() {
        return this.f21759c;
    }

    /* renamed from: h */
    public final boolean m26284h() {
        return this.f21758b;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f21757a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21758b)) * 31) + AbstractC2394o.m11299a(this.f21759c)) * 31) + AbstractC2394o.m11299a(this.f21760d)) * 31;
        AbstractC6857a abstractC6857a = this.f21761e;
        int iHashCode2 = (((iHashCode + (abstractC6857a == null ? 0 : abstractC6857a.hashCode())) * 31) + this.f21762f.hashCode()) * 31;
        Function1 function1 = this.f21763g;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m26285i() {
        return this.f21760d;
    }

    public String toString() {
        return "CreateNewPasswordUiState(screenState=" + this.f21757a + ", isLoading=" + this.f21758b + ", isButtonEnabled=" + this.f21759c + ", isPasswordDoNotMatchErrorVisible=" + this.f21760d + ", toastError=" + this.f21761e + ", passwordValidationResult=" + this.f21762f + ", command=" + this.f21763g + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ CreateNewPasswordUiState(com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState.ScreenState r2, boolean r3, boolean r4, boolean r5, com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordUiState.AbstractC6857a r6, java.util.List r7, kotlin.jvm.functions.Function1 r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState$ScreenState r2 = com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState.ScreenState.SUCCESS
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
            if (r10 == 0) goto L16
            r5 = 0
        L16:
            r10 = r9 & 16
            r0 = 0
            if (r10 == 0) goto L1c
            r6 = r0
        L1c:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L24:
            r9 = r9 & 64
            if (r9 == 0) goto L31
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L39
        L31:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L39:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordUiState.<init>(com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState$ScreenState, boolean, boolean, boolean, com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordUiState$a, java.util.List, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
