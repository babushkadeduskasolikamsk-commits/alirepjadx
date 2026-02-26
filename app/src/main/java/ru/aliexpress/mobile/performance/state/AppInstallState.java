package ru.aliexpress.mobile.performance.state;

import android.content.Context;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xe0.AbstractC22979a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m57991d2 = {"Lru/aliexpress/mobile/performance/state/AppInstallState;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "", "savedAppVerCode", "", "check", "(Landroid/content/Context;Ljava/lang/Long;)Z", "Companion", "a", "INSTALL", "UPDATE", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public abstract class AppInstallState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppInstallState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final AppInstallState INSTALL = new AppInstallState("INSTALL", 0) { // from class: ru.aliexpress.mobile.performance.state.AppInstallState.INSTALL
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mobile.performance.state.AppInstallState
        public boolean check(@NotNull Context context, @Nullable Long savedAppVerCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            return savedAppVerCode == null;
        }
    };
    public static final AppInstallState UPDATE = new AppInstallState("UPDATE", 1) { // from class: ru.aliexpress.mobile.performance.state.AppInstallState.UPDATE
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mobile.performance.state.AppInstallState
        public boolean check(@NotNull Context context, @Nullable Long savedAppVerCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AbstractC22979a.m72834a(context) > (savedAppVerCode != null ? savedAppVerCode.longValue() : 0L);
        }
    };

    /* renamed from: ru.aliexpress.mobile.performance.state.AppInstallState$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AppInstallState m67328a(Context context, Long l11) {
            AppInstallState next;
            Intrinsics.checkNotNullParameter(context, "context");
            Iterator<AppInstallState> it = AppInstallState.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.check(context, l11)) {
                    break;
                }
            }
            return next;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ AppInstallState[] $values() {
        return new AppInstallState[]{INSTALL, UPDATE};
    }

    static {
        AppInstallState[] appInstallStateArr$values = $values();
        $VALUES = appInstallStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(appInstallStateArr$values);
        INSTANCE = new Companion(null);
    }

    public /* synthetic */ AppInstallState(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11);
    }

    @NotNull
    public static EnumEntries<AppInstallState> getEntries() {
        return $ENTRIES;
    }

    public static AppInstallState valueOf(String str) {
        return (AppInstallState) Enum.valueOf(AppInstallState.class, str);
    }

    public static AppInstallState[] values() {
        return (AppInstallState[]) $VALUES.clone();
    }

    public abstract boolean check(@NotNull Context context, @Nullable Long savedAppVerCode);

    private AppInstallState(String str, int i11) {
    }
}
