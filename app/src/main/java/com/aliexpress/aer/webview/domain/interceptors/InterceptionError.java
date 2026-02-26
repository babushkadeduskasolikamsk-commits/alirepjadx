package com.aliexpress.aer.webview.domain.interceptors;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/webview/domain/interceptors/InterceptionError;", "", "<init>", "(Ljava/lang/String;I)V", "CanNotOpenExternalDeeplink", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class InterceptionError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InterceptionError[] $VALUES;
    public static final InterceptionError CanNotOpenExternalDeeplink = new InterceptionError("CanNotOpenExternalDeeplink", 0);

    private static final /* synthetic */ InterceptionError[] $values() {
        return new InterceptionError[]{CanNotOpenExternalDeeplink};
    }

    static {
        InterceptionError[] interceptionErrorArr$values = $values();
        $VALUES = interceptionErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptionErrorArr$values);
    }

    private InterceptionError(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<InterceptionError> getEntries() {
        return $ENTRIES;
    }

    public static InterceptionError valueOf(String str) {
        return (InterceptionError) Enum.valueOf(InterceptionError.class, str);
    }

    public static InterceptionError[] values() {
        return (InterceptionError[]) $VALUES.clone();
    }
}
