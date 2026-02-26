package com.aliexpress.aer.webview.data.pojo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/SourceType;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "NATIVE", "WEB_VIEW", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SourceType implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SourceType[] $VALUES;

    @SerializedName("native")
    public static final SourceType NATIVE = new SourceType("NATIVE", 0);

    @SerializedName("webview")
    public static final SourceType WEB_VIEW = new SourceType("WEB_VIEW", 1);

    private static final /* synthetic */ SourceType[] $values() {
        return new SourceType[]{NATIVE, WEB_VIEW};
    }

    static {
        SourceType[] sourceTypeArr$values = $values();
        $VALUES = sourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr$values);
    }

    private SourceType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }
}
