package com.aliexpress.aer.module.reviews.gallery.data.pojo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/AnalyticsEventDto;", "", "name", "", "spmC", "spmD", "params", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getSpmC", "getSpmD", "getParams", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AnalyticsEventDto {

    @NotNull
    private final String name;

    @NotNull
    private final Map<String, Object> params;

    @NotNull
    private final String spmC;

    @NotNull
    private final String spmD;

    public AnalyticsEventDto(@NotNull String name, @NotNull String spmC, @NotNull String spmD, @NotNull Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(spmC, "spmC");
        Intrinsics.checkNotNullParameter(spmD, "spmD");
        Intrinsics.checkNotNullParameter(params, "params");
        this.name = name;
        this.spmC = spmC;
        this.spmD = spmD;
        this.params = params;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsEventDto copy$default(AnalyticsEventDto analyticsEventDto, String str, String str2, String str3, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = analyticsEventDto.name;
        }
        if ((i11 & 2) != 0) {
            str2 = analyticsEventDto.spmC;
        }
        if ((i11 & 4) != 0) {
            str3 = analyticsEventDto.spmD;
        }
        if ((i11 & 8) != 0) {
            map = analyticsEventDto.params;
        }
        return analyticsEventDto.copy(str, str2, str3, map);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSpmC() {
        return this.spmC;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSpmD() {
        return this.spmD;
    }

    @NotNull
    public final Map<String, Object> component4() {
        return this.params;
    }

    @NotNull
    public final AnalyticsEventDto copy(@NotNull String name, @NotNull String spmC, @NotNull String spmD, @NotNull Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(spmC, "spmC");
        Intrinsics.checkNotNullParameter(spmD, "spmD");
        Intrinsics.checkNotNullParameter(params, "params");
        return new AnalyticsEventDto(name, spmC, spmD, params);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsEventDto)) {
            return false;
        }
        AnalyticsEventDto analyticsEventDto = (AnalyticsEventDto) other;
        return Intrinsics.areEqual(this.name, analyticsEventDto.name) && Intrinsics.areEqual(this.spmC, analyticsEventDto.spmC) && Intrinsics.areEqual(this.spmD, analyticsEventDto.spmD) && Intrinsics.areEqual(this.params, analyticsEventDto.params);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Map<String, Object> getParams() {
        return this.params;
    }

    @NotNull
    public final String getSpmC() {
        return this.spmC;
    }

    @NotNull
    public final String getSpmD() {
        return this.spmD;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.spmC.hashCode()) * 31) + this.spmD.hashCode()) * 31) + this.params.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsEventDto(name=" + this.name + ", spmC=" + this.spmC + ", spmD=" + this.spmD + ", params=" + this.params + ")";
    }
}
