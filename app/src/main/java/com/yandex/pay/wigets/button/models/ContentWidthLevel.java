package com.yandex.pay.wigets.button.models;

import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z80.AbstractC23373f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BQ\b\u0002\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/yandex/pay/wigets/button/models/ContentWidthLevel;", "", "cashbackAndSplitSubtitle", "", "splitOnlySubtitle", "cashbackOnlySubtitle", "cashbackAndSplitTitle", "splitOnlyTitle", "cashbackOnlyTitle", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCashbackAndSplitSubtitle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSplitOnlySubtitle", "getCashbackOnlySubtitle", "getCashbackAndSplitTitle", "getSplitOnlyTitle", "getCashbackOnlyTitle", "MAX", "MEDIUM", "MIN", "widget-button_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ContentWidthLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContentWidthLevel[] $VALUES;
    public static final ContentWidthLevel MAX = new ContentWidthLevel("MAX", 0, Integer.valueOf(AbstractC23373f.f69624b), Integer.valueOf(AbstractC23373f.f69633k), Integer.valueOf(AbstractC23373f.f69623a), Integer.valueOf(AbstractC23373f.f69629g), Integer.valueOf(AbstractC23373f.f69628f), Integer.valueOf(AbstractC23373f.f69629g));
    public static final ContentWidthLevel MEDIUM = new ContentWidthLevel("MEDIUM", 1, Integer.valueOf(AbstractC23373f.f69627e), Integer.valueOf(AbstractC23373f.f69633k), Integer.valueOf(AbstractC23373f.f69623a), Integer.valueOf(AbstractC23373f.f69629g), Integer.valueOf(AbstractC23373f.f69632j), Integer.valueOf(AbstractC23373f.f69629g));
    public static final ContentWidthLevel MIN = new ContentWidthLevel("MIN", 2, null, null, null, null, null, null);

    @Nullable
    private final Integer cashbackAndSplitSubtitle;

    @Nullable
    private final Integer cashbackAndSplitTitle;

    @Nullable
    private final Integer cashbackOnlySubtitle;

    @Nullable
    private final Integer cashbackOnlyTitle;

    @Nullable
    private final Integer splitOnlySubtitle;

    @Nullable
    private final Integer splitOnlyTitle;

    private static final /* synthetic */ ContentWidthLevel[] $values() {
        return new ContentWidthLevel[]{MAX, MEDIUM, MIN};
    }

    static {
        ContentWidthLevel[] contentWidthLevelArr$values = $values();
        $VALUES = contentWidthLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(contentWidthLevelArr$values);
    }

    private ContentWidthLevel(@StringRes String str, @StringRes int i11, @StringRes Integer num, @StringRes Integer num2, @StringRes Integer num3, @StringRes Integer num4, Integer num5, Integer num6) {
        this.cashbackAndSplitSubtitle = num;
        this.splitOnlySubtitle = num2;
        this.cashbackOnlySubtitle = num3;
        this.cashbackAndSplitTitle = num4;
        this.splitOnlyTitle = num5;
        this.cashbackOnlyTitle = num6;
    }

    @NotNull
    public static EnumEntries<ContentWidthLevel> getEntries() {
        return $ENTRIES;
    }

    public static ContentWidthLevel valueOf(String str) {
        return (ContentWidthLevel) Enum.valueOf(ContentWidthLevel.class, str);
    }

    public static ContentWidthLevel[] values() {
        return (ContentWidthLevel[]) $VALUES.clone();
    }

    @Nullable
    public final Integer getCashbackAndSplitSubtitle() {
        return this.cashbackAndSplitSubtitle;
    }

    @Nullable
    public final Integer getCashbackAndSplitTitle() {
        return this.cashbackAndSplitTitle;
    }

    @Nullable
    public final Integer getCashbackOnlySubtitle() {
        return this.cashbackOnlySubtitle;
    }

    @Nullable
    public final Integer getCashbackOnlyTitle() {
        return this.cashbackOnlyTitle;
    }

    @Nullable
    public final Integer getSplitOnlySubtitle() {
        return this.splitOnlySubtitle;
    }

    @Nullable
    public final Integer getSplitOnlyTitle() {
        return this.splitOnlyTitle;
    }
}
