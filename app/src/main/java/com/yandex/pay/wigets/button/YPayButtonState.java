package com.yandex.pay.wigets.button;

import androidx.paging.AbstractC2394o;
import com.yandex.pay.wigets.button.properties.YPayButtonColorScheme;
import com.yandex.pay.wigets.button.properties.YPayButtonLocale;
import e90.C14196c;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class YPayButtonState {

    /* renamed from: d */
    public static final C13788a f41106d = new C13788a(null);

    /* renamed from: a */
    public ContentState f41107a;

    /* renamed from: b */
    public C14196c f41108b;

    /* renamed from: c */
    public C13789b f41109c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/wigets/button/YPayButtonState$ContentState;", "", "<init>", "(Ljava/lang/String;I)V", "CONTENT", "LOADING", "ERROR", "widget-button_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class ContentState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ContentState[] $VALUES;
        public static final ContentState CONTENT = new ContentState("CONTENT", 0);
        public static final ContentState LOADING = new ContentState("LOADING", 1);
        public static final ContentState ERROR = new ContentState("ERROR", 2);

        private static final /* synthetic */ ContentState[] $values() {
            return new ContentState[]{CONTENT, LOADING, ERROR};
        }

        static {
            ContentState[] contentStateArr$values = $values();
            $VALUES = contentStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(contentStateArr$values);
        }

        private ContentState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ContentState> getEntries() {
            return $ENTRIES;
        }

        public static ContentState valueOf(String str) {
            return (ContentState) Enum.valueOf(ContentState.class, str);
        }

        public static ContentState[] values() {
            return (ContentState[]) $VALUES.clone();
        }
    }

    /* renamed from: com.yandex.pay.wigets.button.YPayButtonState$a */
    public static final class C13788a {
        public /* synthetic */ C13788a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final YPayButtonState m49026a() {
            return new YPayButtonState(ContentState.CONTENT, new C14196c(null, false, null), new C13789b(YPayButtonColorScheme.SYSTEM, 0.0f, true, YPayButtonLocale.SYSTEM));
        }

        public C13788a() {
        }
    }

    /* renamed from: com.yandex.pay.wigets.button.YPayButtonState$b */
    public static final class C13789b {

        /* renamed from: a */
        public final YPayButtonColorScheme f41110a;

        /* renamed from: b */
        public final float f41111b;

        /* renamed from: c */
        public final boolean f41112c;

        /* renamed from: d */
        public final YPayButtonLocale f41113d;

        public C13789b(YPayButtonColorScheme colorScheme, float f11, boolean z11, YPayButtonLocale locale) {
            Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.f41110a = colorScheme;
            this.f41111b = f11;
            this.f41112c = z11;
            this.f41113d = locale;
        }

        /* renamed from: a */
        public final YPayButtonColorScheme m49027a() {
            return this.f41110a;
        }

        /* renamed from: b */
        public final float m49028b() {
            return this.f41111b;
        }

        /* renamed from: c */
        public final boolean m49029c() {
            return this.f41112c;
        }

        /* renamed from: d */
        public final YPayButtonLocale m49030d() {
            return this.f41113d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13789b)) {
                return false;
            }
            C13789b c13789b = (C13789b) obj;
            return this.f41110a == c13789b.f41110a && Float.compare(this.f41111b, c13789b.f41111b) == 0 && this.f41112c == c13789b.f41112c && this.f41113d == c13789b.f41113d;
        }

        public int hashCode() {
            return (((((this.f41110a.hashCode() * 31) + Float.floatToIntBits(this.f41111b)) * 31) + AbstractC2394o.m11299a(this.f41112c)) * 31) + this.f41113d.hashCode();
        }

        public String toString() {
            return "HostConfiguration(colorScheme=" + this.f41110a + ", cornerRadius=" + this.f41111b + ", hasOutline=" + this.f41112c + ", locale=" + this.f41113d + ")";
        }
    }

    public YPayButtonState(ContentState contentState, C14196c personalizationConfig, C13789b hostConfiguration) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        Intrinsics.checkNotNullParameter(personalizationConfig, "personalizationConfig");
        Intrinsics.checkNotNullParameter(hostConfiguration, "hostConfiguration");
        this.f41107a = contentState;
        this.f41108b = personalizationConfig;
        this.f41109c = hostConfiguration;
    }

    /* renamed from: b */
    public static /* synthetic */ YPayButtonState m49018b(YPayButtonState yPayButtonState, ContentState contentState, C14196c c14196c, C13789b c13789b, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            contentState = yPayButtonState.f41107a;
        }
        if ((i11 & 2) != 0) {
            c14196c = yPayButtonState.f41108b;
        }
        if ((i11 & 4) != 0) {
            c13789b = yPayButtonState.f41109c;
        }
        return yPayButtonState.m49019a(contentState, c14196c, c13789b);
    }

    /* renamed from: a */
    public final YPayButtonState m49019a(ContentState contentState, C14196c personalizationConfig, C13789b hostConfiguration) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        Intrinsics.checkNotNullParameter(personalizationConfig, "personalizationConfig");
        Intrinsics.checkNotNullParameter(hostConfiguration, "hostConfiguration");
        return new YPayButtonState(contentState, personalizationConfig, hostConfiguration);
    }

    /* renamed from: c */
    public final ContentState m49020c() {
        return this.f41107a;
    }

    /* renamed from: d */
    public final C13789b m49021d() {
        return this.f41109c;
    }

    /* renamed from: e */
    public final C14196c m49022e() {
        return this.f41108b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YPayButtonState)) {
            return false;
        }
        YPayButtonState yPayButtonState = (YPayButtonState) obj;
        return this.f41107a == yPayButtonState.f41107a && Intrinsics.areEqual(this.f41108b, yPayButtonState.f41108b) && Intrinsics.areEqual(this.f41109c, yPayButtonState.f41109c);
    }

    /* renamed from: f */
    public final void m49023f(ContentState contentState) {
        Intrinsics.checkNotNullParameter(contentState, "<set-?>");
        this.f41107a = contentState;
    }

    /* renamed from: g */
    public final void m49024g(C13789b c13789b) {
        Intrinsics.checkNotNullParameter(c13789b, "<set-?>");
        this.f41109c = c13789b;
    }

    /* renamed from: h */
    public final void m49025h(C14196c c14196c) {
        Intrinsics.checkNotNullParameter(c14196c, "<set-?>");
        this.f41108b = c14196c;
    }

    public int hashCode() {
        return (((this.f41107a.hashCode() * 31) + this.f41108b.hashCode()) * 31) + this.f41109c.hashCode();
    }

    public String toString() {
        return "YPayButtonState(contentState=" + this.f41107a + ", personalizationConfig=" + this.f41108b + ", hostConfiguration=" + this.f41109c + ")";
    }
}
