package com.p130vk.sdk.api.wall.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallWallpostCommentsDonutPlaceholder;", "", "text", "", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallWallpostCommentsDonutPlaceholder {

    @SerializedName("text")
    @NotNull
    private final String text;

    public WallWallpostCommentsDonutPlaceholder(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }

    public static /* synthetic */ WallWallpostCommentsDonutPlaceholder copy$default(WallWallpostCommentsDonutPlaceholder wallWallpostCommentsDonutPlaceholder, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wallWallpostCommentsDonutPlaceholder.text;
        }
        return wallWallpostCommentsDonutPlaceholder.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final WallWallpostCommentsDonutPlaceholder copy(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new WallWallpostCommentsDonutPlaceholder(text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WallWallpostCommentsDonutPlaceholder) && Intrinsics.areEqual(this.text, ((WallWallpostCommentsDonutPlaceholder) other).text);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "WallWallpostCommentsDonutPlaceholder(text=" + this.text + ")";
    }
}
