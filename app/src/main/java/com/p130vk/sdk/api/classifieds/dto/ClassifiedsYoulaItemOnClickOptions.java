package com.p130vk.sdk.api.classifieds.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m57991d2 = {"Lcom/vk/sdk/api/classifieds/dto/ClassifiedsYoulaItemOnClickOptions;", "", "w", "", "(Ljava/lang/String;)V", "getW", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ClassifiedsYoulaItemOnClickOptions {

    @SerializedName("w")
    @NotNull
    private final String w;

    public ClassifiedsYoulaItemOnClickOptions(@NotNull String w11) {
        Intrinsics.checkNotNullParameter(w11, "w");
        this.w = w11;
    }

    public static /* synthetic */ ClassifiedsYoulaItemOnClickOptions copy$default(ClassifiedsYoulaItemOnClickOptions classifiedsYoulaItemOnClickOptions, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = classifiedsYoulaItemOnClickOptions.w;
        }
        return classifiedsYoulaItemOnClickOptions.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getW() {
        return this.w;
    }

    @NotNull
    public final ClassifiedsYoulaItemOnClickOptions copy(@NotNull String w11) {
        Intrinsics.checkNotNullParameter(w11, "w");
        return new ClassifiedsYoulaItemOnClickOptions(w11);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClassifiedsYoulaItemOnClickOptions) && Intrinsics.areEqual(this.w, ((ClassifiedsYoulaItemOnClickOptions) other).w);
    }

    @NotNull
    public final String getW() {
        return this.w;
    }

    public int hashCode() {
        return this.w.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassifiedsYoulaItemOnClickOptions(w=" + this.w + ")";
    }
}
