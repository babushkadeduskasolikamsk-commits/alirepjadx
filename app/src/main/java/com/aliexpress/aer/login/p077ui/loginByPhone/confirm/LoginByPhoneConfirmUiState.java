package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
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
public final class LoginByPhoneConfirmUiState {

    /* renamed from: a */
    public final ScreenState f20794a;

    /* renamed from: b */
    public final boolean f20795b;

    /* renamed from: c */
    public final int f20796c;

    /* renamed from: d */
    public final AbstractC6289a f20797d;

    /* renamed from: e */
    public final VerificationChannel f20798e;

    /* renamed from: f */
    public final List f20799f;

    /* renamed from: g */
    public final long f20800g;

    /* renamed from: h */
    public final AbstractC6284a f20801h;

    /* renamed from: i */
    public final TranslationProvider f20802i;

    /* renamed from: j */
    public final Function1 f20803j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmUiState$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "IN_PROCESS", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ScreenState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenState[] $VALUES;
        public static final ScreenState LOADING = new ScreenState("LOADING", 0);
        public static final ScreenState SUCCESS = new ScreenState("SUCCESS", 1);
        public static final ScreenState ERROR = new ScreenState("ERROR", 2);
        public static final ScreenState IN_PROCESS = new ScreenState("IN_PROCESS", 3);

        private static final /* synthetic */ ScreenState[] $values() {
            return new ScreenState[]{LOADING, SUCCESS, ERROR, IN_PROCESS};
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

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmUiState$a */
    public static abstract class AbstractC6284a {

        /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmUiState$a$a */
        public static final class a extends AbstractC6284a {

            /* renamed from: a */
            public final String f20804a;

            public a(String str) {
                super(null);
                this.f20804a = str;
            }

            /* renamed from: a */
            public final String m24812a() {
                return this.f20804a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f20804a, ((a) obj).f20804a);
            }

            public int hashCode() {
                String str = this.f20804a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "FromServer(message=" + this.f20804a + ")";
            }
        }

        public /* synthetic */ AbstractC6284a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6284a() {
        }
    }

    public LoginByPhoneConfirmUiState(ScreenState screenState, boolean z11, int i11, AbstractC6289a codeInputState, VerificationChannel currentVerificationChannel, List resendCodeChannels, long j11, AbstractC6284a abstractC6284a, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(codeInputState, "codeInputState");
        Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
        Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
        this.f20794a = screenState;
        this.f20795b = z11;
        this.f20796c = i11;
        this.f20797d = codeInputState;
        this.f20798e = currentVerificationChannel;
        this.f20799f = resendCodeChannels;
        this.f20800g = j11;
        this.f20801h = abstractC6284a;
        this.f20802i = translationProvider;
        this.f20803j = function1;
    }

    /* renamed from: b */
    public static /* synthetic */ LoginByPhoneConfirmUiState m24801b(LoginByPhoneConfirmUiState loginByPhoneConfirmUiState, ScreenState screenState, boolean z11, int i11, AbstractC6289a abstractC6289a, VerificationChannel verificationChannel, List list, long j11, AbstractC6284a abstractC6284a, TranslationProvider translationProvider, Function1 function1, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            screenState = loginByPhoneConfirmUiState.f20794a;
        }
        if ((i12 & 2) != 0) {
            z11 = loginByPhoneConfirmUiState.f20795b;
        }
        if ((i12 & 4) != 0) {
            i11 = loginByPhoneConfirmUiState.f20796c;
        }
        if ((i12 & 8) != 0) {
            abstractC6289a = loginByPhoneConfirmUiState.f20797d;
        }
        if ((i12 & 16) != 0) {
            verificationChannel = loginByPhoneConfirmUiState.f20798e;
        }
        if ((i12 & 32) != 0) {
            list = loginByPhoneConfirmUiState.f20799f;
        }
        if ((i12 & 64) != 0) {
            j11 = loginByPhoneConfirmUiState.f20800g;
        }
        if ((i12 & 128) != 0) {
            abstractC6284a = loginByPhoneConfirmUiState.f20801h;
        }
        if ((i12 & 256) != 0) {
            translationProvider = loginByPhoneConfirmUiState.f20802i;
        }
        if ((i12 & 512) != 0) {
            function1 = loginByPhoneConfirmUiState.f20803j;
        }
        Function1 function12 = function1;
        AbstractC6284a abstractC6284a2 = abstractC6284a;
        long j12 = j11;
        VerificationChannel verificationChannel2 = verificationChannel;
        List list2 = list;
        int i13 = i11;
        AbstractC6289a abstractC6289a2 = abstractC6289a;
        return loginByPhoneConfirmUiState.m24802a(screenState, z11, i13, abstractC6289a2, verificationChannel2, list2, j12, abstractC6284a2, translationProvider, function12);
    }

    /* renamed from: a */
    public final LoginByPhoneConfirmUiState m24802a(ScreenState screenState, boolean z11, int i11, AbstractC6289a codeInputState, VerificationChannel currentVerificationChannel, List resendCodeChannels, long j11, AbstractC6284a abstractC6284a, TranslationProvider translationProvider, Function1 function1) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(codeInputState, "codeInputState");
        Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
        Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
        return new LoginByPhoneConfirmUiState(screenState, z11, i11, codeInputState, currentVerificationChannel, resendCodeChannels, j11, abstractC6284a, translationProvider, function1);
    }

    /* renamed from: c */
    public final AbstractC6289a m24803c() {
        return this.f20797d;
    }

    /* renamed from: d */
    public final int m24804d() {
        return this.f20796c;
    }

    /* renamed from: e */
    public final Function1 m24805e() {
        return this.f20803j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginByPhoneConfirmUiState)) {
            return false;
        }
        LoginByPhoneConfirmUiState loginByPhoneConfirmUiState = (LoginByPhoneConfirmUiState) obj;
        return this.f20794a == loginByPhoneConfirmUiState.f20794a && this.f20795b == loginByPhoneConfirmUiState.f20795b && this.f20796c == loginByPhoneConfirmUiState.f20796c && Intrinsics.areEqual(this.f20797d, loginByPhoneConfirmUiState.f20797d) && this.f20798e == loginByPhoneConfirmUiState.f20798e && Intrinsics.areEqual(this.f20799f, loginByPhoneConfirmUiState.f20799f) && this.f20800g == loginByPhoneConfirmUiState.f20800g && Intrinsics.areEqual(this.f20801h, loginByPhoneConfirmUiState.f20801h) && Intrinsics.areEqual(this.f20802i, loginByPhoneConfirmUiState.f20802i) && Intrinsics.areEqual(this.f20803j, loginByPhoneConfirmUiState.f20803j);
    }

    /* renamed from: f */
    public final VerificationChannel m24806f() {
        return this.f20798e;
    }

    /* renamed from: g */
    public final List m24807g() {
        return this.f20799f;
    }

    /* renamed from: h */
    public final long m24808h() {
        return this.f20800g;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f20794a.hashCode() * 31) + AbstractC2394o.m11299a(this.f20795b)) * 31) + this.f20796c) * 31) + this.f20797d.hashCode()) * 31) + this.f20798e.hashCode()) * 31) + this.f20799f.hashCode()) * 31) + AbstractC0051k.m126a(this.f20800g)) * 31;
        AbstractC6284a abstractC6284a = this.f20801h;
        int iHashCode2 = (iHashCode + (abstractC6284a == null ? 0 : abstractC6284a.hashCode())) * 31;
        TranslationProvider translationProvider = this.f20802i;
        int iHashCode3 = (iHashCode2 + (translationProvider == null ? 0 : translationProvider.hashCode())) * 31;
        Function1 function1 = this.f20803j;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    /* renamed from: i */
    public final ScreenState m24809i() {
        return this.f20794a;
    }

    /* renamed from: j */
    public final AbstractC6284a m24810j() {
        return this.f20801h;
    }

    /* renamed from: k */
    public final boolean m24811k() {
        return this.f20795b;
    }

    public String toString() {
        return "LoginByPhoneConfirmUiState(screenState=" + this.f20794a + ", isLoading=" + this.f20795b + ", codeLength=" + this.f20796c + ", codeInputState=" + this.f20797d + ", currentVerificationChannel=" + this.f20798e + ", resendCodeChannels=" + this.f20799f + ", resendCodeDelayInMillis=" + this.f20800g + ", toastError=" + this.f20801h + ", translations=" + this.f20802i + ", command=" + this.f20803j + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LoginByPhoneConfirmUiState(ScreenState screenState, boolean z11, int i11, AbstractC6289a abstractC6289a, VerificationChannel verificationChannel, List list, long j11, AbstractC6284a abstractC6284a, TranslationProvider translationProvider, Function1 function1, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        Function1 function12;
        TranslationProvider translationProvider2;
        AbstractC6284a abstractC6284a2;
        screenState = (i12 & 1) != 0 ? ScreenState.LOADING : screenState;
        z11 = (i12 & 2) != 0 ? false : z11;
        i11 = (i12 & 4) != 0 ? 6 : i11;
        abstractC6289a = (i12 & 8) != 0 ? AbstractC6289a.a.f20834a : abstractC6289a;
        verificationChannel = (i12 & 16) != 0 ? VerificationChannel.CALL : verificationChannel;
        list = (i12 & 32) != 0 ? CollectionsKt.emptyList() : list;
        j11 = (i12 & 64) != 0 ? 0L : j11;
        abstractC6284a = (i12 & 128) != 0 ? null : abstractC6284a;
        translationProvider = (i12 & 256) != 0 ? null : translationProvider;
        if ((i12 & 512) != 0) {
            function12 = null;
            abstractC6284a2 = abstractC6284a;
            translationProvider2 = translationProvider;
        } else {
            function12 = function1;
            translationProvider2 = translationProvider;
            abstractC6284a2 = abstractC6284a;
        }
        this(screenState, z11, i11, abstractC6289a, verificationChannel, list, j11, abstractC6284a2, translationProvider2, function12);
    }
}
