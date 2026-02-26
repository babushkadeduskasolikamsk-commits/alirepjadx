package com.p130vk.sdk.api.newsfeed.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m57991d2 = {"Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidgetRating;", "", "value", "", "highlighted", "", "(Ljava/lang/Float;Ljava/lang/Boolean;)V", "getHighlighted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getValue", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/vk/sdk/api/newsfeed/dto/NewsfeedExpertCardWidgetRating;", "equals", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NewsfeedExpertCardWidgetRating {

    @SerializedName("highlighted")
    @Nullable
    private final Boolean highlighted;

    @SerializedName("value")
    @Nullable
    private final Float value;

    public NewsfeedExpertCardWidgetRating() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NewsfeedExpertCardWidgetRating copy$default(NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating, Float f11, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = newsfeedExpertCardWidgetRating.value;
        }
        if ((i11 & 2) != 0) {
            bool = newsfeedExpertCardWidgetRating.highlighted;
        }
        return newsfeedExpertCardWidgetRating.copy(f11, bool);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Float getValue() {
        return this.value;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Boolean getHighlighted() {
        return this.highlighted;
    }

    @NotNull
    public final NewsfeedExpertCardWidgetRating copy(@Nullable Float value, @Nullable Boolean highlighted) {
        return new NewsfeedExpertCardWidgetRating(value, highlighted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedExpertCardWidgetRating)) {
            return false;
        }
        NewsfeedExpertCardWidgetRating newsfeedExpertCardWidgetRating = (NewsfeedExpertCardWidgetRating) other;
        return Intrinsics.areEqual((Object) this.value, (Object) newsfeedExpertCardWidgetRating.value) && Intrinsics.areEqual(this.highlighted, newsfeedExpertCardWidgetRating.highlighted);
    }

    @Nullable
    public final Boolean getHighlighted() {
        return this.highlighted;
    }

    @Nullable
    public final Float getValue() {
        return this.value;
    }

    public int hashCode() {
        Float f11 = this.value;
        int iHashCode = (f11 == null ? 0 : f11.hashCode()) * 31;
        Boolean bool = this.highlighted;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewsfeedExpertCardWidgetRating(value=" + this.value + ", highlighted=" + this.highlighted + ")";
    }

    public NewsfeedExpertCardWidgetRating(@Nullable Float f11, @Nullable Boolean bool) {
        this.value = f11;
        this.highlighted = bool;
    }

    public /* synthetic */ NewsfeedExpertCardWidgetRating(Float f11, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : f11, (i11 & 2) != 0 ? null : bool);
    }
}
