package com.p130vk.sdk.api.widgets.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/vk/sdk/api/widgets/dto/WidgetsGetCommentsResponse;", "", "count", "", "posts", "", "Lcom/vk/sdk/api/widgets/dto/WidgetsWidgetComment;", "(ILjava/util/List;)V", "getCount", "()I", "getPosts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WidgetsGetCommentsResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("posts")
    @NotNull
    private final List<WidgetsWidgetComment> posts;

    public WidgetsGetCommentsResponse(int i11, @NotNull List<WidgetsWidgetComment> posts) {
        Intrinsics.checkNotNullParameter(posts, "posts");
        this.count = i11;
        this.posts = posts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WidgetsGetCommentsResponse copy$default(WidgetsGetCommentsResponse widgetsGetCommentsResponse, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = widgetsGetCommentsResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = widgetsGetCommentsResponse.posts;
        }
        return widgetsGetCommentsResponse.copy(i11, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<WidgetsWidgetComment> component2() {
        return this.posts;
    }

    @NotNull
    public final WidgetsGetCommentsResponse copy(int count, @NotNull List<WidgetsWidgetComment> posts) {
        Intrinsics.checkNotNullParameter(posts, "posts");
        return new WidgetsGetCommentsResponse(count, posts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetsGetCommentsResponse)) {
            return false;
        }
        WidgetsGetCommentsResponse widgetsGetCommentsResponse = (WidgetsGetCommentsResponse) other;
        return this.count == widgetsGetCommentsResponse.count && Intrinsics.areEqual(this.posts, widgetsGetCommentsResponse.posts);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<WidgetsWidgetComment> getPosts() {
        return this.posts;
    }

    public int hashCode() {
        return (this.count * 31) + this.posts.hashCode();
    }

    @NotNull
    public String toString() {
        return "WidgetsGetCommentsResponse(count=" + this.count + ", posts=" + this.posts + ")";
    }
}
