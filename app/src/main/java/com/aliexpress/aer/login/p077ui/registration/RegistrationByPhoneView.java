package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public interface RegistrationByPhoneView extends InterfaceC5310h {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ScreenContentState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenContentState[] $VALUES;
        public static final ScreenContentState LOADING = new ScreenContentState("LOADING", 0);
        public static final ScreenContentState SUCCESS = new ScreenContentState("SUCCESS", 1);
        public static final ScreenContentState ERROR = new ScreenContentState("ERROR", 2);

        private static final /* synthetic */ ScreenContentState[] $values() {
            return new ScreenContentState[]{LOADING, SUCCESS, ERROR};
        }

        static {
            ScreenContentState[] screenContentStateArr$values = $values();
            $VALUES = screenContentStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(screenContentStateArr$values);
        }

        private ScreenContentState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ScreenContentState> getEntries() {
            return $ENTRIES;
        }

        public static ScreenContentState valueOf(String str) {
            return (ScreenContentState) Enum.valueOf(ScreenContentState.class, str);
        }

        public static ScreenContentState[] values() {
            return (ScreenContentState[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneView$a */
    public static abstract class AbstractC6546a {

        /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneView$a$a */
        public static final class a extends AbstractC6546a {

            /* renamed from: a */
            public final String f21240a;

            public a(String str) {
                super(null);
                this.f21240a = str;
            }

            /* renamed from: a */
            public final String m25535a() {
                return this.f21240a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21240a, ((a) obj).f21240a);
            }

            public int hashCode() {
                String str = this.f21240a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "Undefined(message=" + this.f21240a + ")";
            }
        }

        public /* synthetic */ AbstractC6546a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC6546a() {
        }
    }

    /* renamed from: A */
    Function0 mo25424A();

    /* renamed from: G1 */
    void mo25425G1(ScreenContentState screenContentState);

    /* renamed from: a */
    Function1 mo25429a();

    /* renamed from: d */
    Function1 mo25430d();

    /* renamed from: h */
    ScreenContentState mo25431h();

    /* renamed from: i */
    Function1 mo25432i();

    /* renamed from: l */
    Function1 mo25433l();

    /* renamed from: t */
    boolean mo25434t();

    /* renamed from: x */
    Function1 mo25435x();

    /* renamed from: z */
    void mo25436z(boolean z11);
}
