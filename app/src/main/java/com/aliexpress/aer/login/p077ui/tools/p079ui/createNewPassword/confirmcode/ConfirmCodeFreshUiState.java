package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;

/* loaded from: classes4.dex */
public final class ConfirmCodeFreshUiState {

    /* renamed from: a */
    public final ScreenState f21820a;

    /* renamed from: b */
    public final boolean f21821b;

    /* renamed from: c */
    public final boolean f21822c;

    /* renamed from: d */
    public final AbstractC6819u f21823d;

    /* renamed from: e */
    public final int f21824e;

    /* renamed from: f */
    public final VerificationChannel f21825f;

    /* renamed from: g */
    public final List f21826g;

    /* renamed from: h */
    public final long f21827h;

    /* renamed from: i */
    public final AbstractC6876a f21828i;

    /* renamed from: j */
    public final Function1 f21829j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshUiState$a */
    public static abstract class AbstractC6876a {

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshUiState$a$a */
        public static final class a extends AbstractC6876a {

            /* renamed from: a */
            public final String f21830a;

            public a(String str) {
                super(null);
                this.f21830a = str;
            }

            /* renamed from: a */
            public final String m26396a() {
                return this.f21830a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21830a, ((a) obj).f21830a);
            }

            public int hashCode() {
                String str = this.f21830a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f21830a + ")";
            }
        }

        public /* synthetic */ AbstractC6876a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6876a() {
        }
    }

    public ConfirmCodeFreshUiState(ScreenState screenState, boolean z11, boolean z12, AbstractC6819u codeInputState, int i11, VerificationChannel currentVerificationChannel, List resendCodeChannels, long j11, AbstractC6876a abstractC6876a, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(codeInputState, "codeInputState");
        Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
        Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
        this.f21820a = screenState;
        this.f21821b = z11;
        this.f21822c = z12;
        this.f21823d = codeInputState;
        this.f21824e = i11;
        this.f21825f = currentVerificationChannel;
        this.f21826g = resendCodeChannels;
        this.f21827h = j11;
        this.f21828i = abstractC6876a;
        this.f21829j = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ ConfirmCodeFreshUiState m26384b(ConfirmCodeFreshUiState confirmCodeFreshUiState, ScreenState screenState, boolean z11, boolean z12, AbstractC6819u abstractC6819u, int i11, VerificationChannel verificationChannel, List list, long j11, AbstractC6876a abstractC6876a, Function1 function1, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            screenState = confirmCodeFreshUiState.f21820a;
        }
        if ((i12 & 2) != 0) {
            z11 = confirmCodeFreshUiState.f21821b;
        }
        if ((i12 & 4) != 0) {
            z12 = confirmCodeFreshUiState.f21822c;
        }
        if ((i12 & 8) != 0) {
            abstractC6819u = confirmCodeFreshUiState.f21823d;
        }
        if ((i12 & 16) != 0) {
            i11 = confirmCodeFreshUiState.f21824e;
        }
        if ((i12 & 32) != 0) {
            verificationChannel = confirmCodeFreshUiState.f21825f;
        }
        if ((i12 & 64) != 0) {
            list = confirmCodeFreshUiState.f21826g;
        }
        if ((i12 & 128) != 0) {
            j11 = confirmCodeFreshUiState.f21827h;
        }
        if ((i12 & 256) != 0) {
            abstractC6876a = confirmCodeFreshUiState.f21828i;
        }
        if ((i12 & 512) != 0) {
            function1 = confirmCodeFreshUiState.f21829j;
        }
        long j12 = j11;
        VerificationChannel verificationChannel2 = verificationChannel;
        List list2 = list;
        AbstractC6819u abstractC6819u2 = abstractC6819u;
        int i13 = i11;
        boolean z13 = z12;
        return confirmCodeFreshUiState.m26385a(screenState, z11, z13, abstractC6819u2, i13, verificationChannel2, list2, j12, abstractC6876a, function1);
    }

    /* renamed from: a */
    public final ConfirmCodeFreshUiState m26385a(ScreenState screenState, boolean z11, boolean z12, AbstractC6819u codeInputState, int i11, VerificationChannel currentVerificationChannel, List resendCodeChannels, long j11, AbstractC6876a abstractC6876a, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(codeInputState, "codeInputState");
        Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
        Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
        return new ConfirmCodeFreshUiState(screenState, z11, z12, codeInputState, i11, currentVerificationChannel, resendCodeChannels, j11, abstractC6876a, function1);
    }

    /* renamed from: c */
    public final AbstractC6819u m26386c() {
        return this.f21823d;
    }

    /* renamed from: d */
    public final int m26387d() {
        return this.f21824e;
    }

    /* renamed from: e */
    public final Function1 m26388e() {
        return this.f21829j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfirmCodeFreshUiState)) {
            return false;
        }
        ConfirmCodeFreshUiState confirmCodeFreshUiState = (ConfirmCodeFreshUiState) obj;
        return this.f21820a == confirmCodeFreshUiState.f21820a && this.f21821b == confirmCodeFreshUiState.f21821b && this.f21822c == confirmCodeFreshUiState.f21822c && Intrinsics.areEqual(this.f21823d, confirmCodeFreshUiState.f21823d) && this.f21824e == confirmCodeFreshUiState.f21824e && this.f21825f == confirmCodeFreshUiState.f21825f && Intrinsics.areEqual(this.f21826g, confirmCodeFreshUiState.f21826g) && this.f21827h == confirmCodeFreshUiState.f21827h && Intrinsics.areEqual(this.f21828i, confirmCodeFreshUiState.f21828i) && Intrinsics.areEqual(this.f21829j, confirmCodeFreshUiState.f21829j);
    }

    /* renamed from: f */
    public final VerificationChannel m26389f() {
        return this.f21825f;
    }

    /* renamed from: g */
    public final boolean m26390g() {
        return this.f21822c;
    }

    /* renamed from: h */
    public final List m26391h() {
        return this.f21826g;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.f21820a.hashCode() * 31) + AbstractC2394o.m11299a(this.f21821b)) * 31) + AbstractC2394o.m11299a(this.f21822c)) * 31) + this.f21823d.hashCode()) * 31) + this.f21824e) * 31) + this.f21825f.hashCode()) * 31) + this.f21826g.hashCode()) * 31) + AbstractC0051k.m126a(this.f21827h)) * 31;
        AbstractC6876a abstractC6876a = this.f21828i;
        int iHashCode2 = (iHashCode + (abstractC6876a == null ? 0 : abstractC6876a.hashCode())) * 31;
        Function1 function1 = this.f21829j;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final long m26392i() {
        return this.f21827h;
    }

    /* renamed from: j */
    public final ScreenState m26393j() {
        return this.f21820a;
    }

    /* renamed from: k */
    public final AbstractC6876a m26394k() {
        return this.f21828i;
    }

    /* renamed from: l */
    public final boolean m26395l() {
        return this.f21821b;
    }

    public String toString() {
        return "ConfirmCodeFreshUiState(screenState=" + this.f21820a + ", isLoading=" + this.f21821b + ", onBack=" + this.f21822c + ", codeInputState=" + this.f21823d + ", codeLength=" + this.f21824e + ", currentVerificationChannel=" + this.f21825f + ", resendCodeChannels=" + this.f21826g + ", resendCodeDelayInMillis=" + this.f21827h + ", toastError=" + this.f21828i + ", command=" + this.f21829j + ")";
    }

    public /* synthetic */ ConfirmCodeFreshUiState(ScreenState screenState, boolean z11, boolean z12, AbstractC6819u abstractC6819u, int i11, VerificationChannel verificationChannel, List list, long j11, AbstractC6876a abstractC6876a, Function1 function1, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? ScreenState.SUCCESS : screenState, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? false : z12, (i12 & 8) != 0 ? AbstractC6819u.a.f21670a : abstractC6819u, (i12 & 16) != 0 ? 6 : i11, (i12 & 32) != 0 ? VerificationChannel.CALL : verificationChannel, (i12 & 64) != 0 ? CollectionsKt.emptyList() : list, (i12 & 128) != 0 ? 0L : j11, (i12 & 256) != 0 ? null : abstractC6876a, (i12 & 512) != 0 ? null : function1);
    }
}
