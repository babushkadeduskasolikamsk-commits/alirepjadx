package com.aliexpress.aer.search.params;

import androidx.paging.AbstractC2394o;
import com.alibaba.fastjson.JSON;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\u000501234BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u0010\u0013¨\u00065"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest;", "", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Query;", "query", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter;", "filter", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort;", "sort", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Pagination;", "pagination", "", "source", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Style;", "style", "", "dynamicParams", "<init>", "(Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Query;Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter;Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort;Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Pagination;Ljava/lang/String;Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Style;Ljava/util/Map;)V", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Query;", "getQuery", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Query;", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter;", "getFilter", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter;", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort;", "getSort", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort;", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Pagination;", "getPagination", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Pagination;", "Ljava/lang/String;", "getSource", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Style;", "getStyle", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Style;", "Ljava/util/Map;", "getDynamicParams", "Style", "Query", "Filter", "Sort", "Pagination", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSearchResultMixerRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultMixerRequest.kt\ncom/aliexpress/aer/search/params/SearchResultMixerRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class SearchResultMixerRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final transient Map dynamicParams;

    @SerializedName("filter")
    @NotNull
    private final Filter filter;

    @SerializedName("pagination")
    @NotNull
    private final Pagination pagination;

    @SerializedName("query")
    @NotNull
    private final Query query;

    @SerializedName("sort")
    @NotNull
    private final Sort sort;

    @SerializedName("source")
    @Nullable
    private final String source;

    @SerializedName("view_style")
    @Nullable
    private final Style style;

    @Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0002-.Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b&\u0010%R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b*\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b+\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b,\u0010\u0016¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter;", "", "", "categoryId", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange;", "priceRange", "", "", "selectedSwitches", "brandIds", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$ProductAttributes;", "productAttributes", "shipFromCountry", "shipToCountry", "shipToProvince", "shipToCity", "<init>", "(Ljava/lang/Integer;Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCategoryId", "()Ljava/lang/Integer;", "Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange;", "getPriceRange", "()Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange;", "Ljava/util/List;", "getSelectedSwitches", "()Ljava/util/List;", "getBrandIds", "getProductAttributes", "Ljava/lang/String;", "getShipFromCountry", "getShipToCountry", "getShipToProvince", "getShipToCity", "PriceRange", "ProductAttributes", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nSearchResultMixerRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultMixerRequest.kt\ncom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    public static final /* data */ class Filter {

        @SerializedName("brand_ids")
        @NotNull
        private final List<Integer> brandIds;

        @SerializedName("category_id")
        @Nullable
        private final Integer categoryId;

        @SerializedName("price_range")
        @Nullable
        private final PriceRange priceRange;

        @SerializedName("product_attributes")
        @NotNull
        private final List<ProductAttributes> productAttributes;

        @SerializedName("selected_switches")
        @NotNull
        private final List<String> selectedSwitches;

        @SerializedName("ship_from_country")
        @Nullable
        private final String shipFromCountry;

        @SerializedName("ship_to_city")
        @Nullable
        private final String shipToCity;

        @SerializedName("ship_to_country")
        @NotNull
        private final String shipToCountry;

        @SerializedName("ship_to_province")
        @Nullable
        private final String shipToProvince;

        @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange;", "", "", "minPrice", "maxPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMinPrice", "getMaxPrice", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        @SourceDebugExtension({"SMAP\nSearchResultMixerRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultMixerRequest.kt\ncom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$PriceRange\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
        public static final /* data */ class PriceRange {

            @SerializedName("max_price")
            @Nullable
            private final String maxPrice;

            @SerializedName("min_price")
            @Nullable
            private final String minPrice;

            public PriceRange(@Nullable String str, @Nullable String str2) {
                this.minPrice = str;
                this.maxPrice = str2;
            }

            /* renamed from: a */
            public Map m28357a() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.minPrice;
                if (str != null) {
                }
                String str2 = this.maxPrice;
                if (str2 != null) {
                    linkedHashMap.put("maxPrice", str2);
                }
                return linkedHashMap;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PriceRange)) {
                    return false;
                }
                PriceRange priceRange = (PriceRange) other;
                return Intrinsics.areEqual(this.minPrice, priceRange.minPrice) && Intrinsics.areEqual(this.maxPrice, priceRange.maxPrice);
            }

            public int hashCode() {
                String str = this.minPrice;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.maxPrice;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "PriceRange(minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ")";
            }
        }

        @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Filter$ProductAttributes;", "", "", "id", "value", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "getValue", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ProductAttributes {

            @SerializedName("id")
            private final int id;

            @SerializedName("value")
            private final int value;

            public ProductAttributes(int i11, int i12) {
                this.id = i11;
                this.value = i12;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductAttributes)) {
                    return false;
                }
                ProductAttributes productAttributes = (ProductAttributes) other;
                return this.id == productAttributes.id && this.value == productAttributes.value;
            }

            public int hashCode() {
                return (this.id * 31) + this.value;
            }

            public String toString() {
                return "ProductAttributes(id=" + this.id + ", value=" + this.value + ")";
            }
        }

        public Filter(@Nullable Integer num, @Nullable PriceRange priceRange, @NotNull List<String> selectedSwitches, @NotNull List<Integer> brandIds, @NotNull List<ProductAttributes> productAttributes, @Nullable String str, @NotNull String shipToCountry, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(selectedSwitches, "selectedSwitches");
            Intrinsics.checkNotNullParameter(brandIds, "brandIds");
            Intrinsics.checkNotNullParameter(productAttributes, "productAttributes");
            Intrinsics.checkNotNullParameter(shipToCountry, "shipToCountry");
            this.categoryId = num;
            this.priceRange = priceRange;
            this.selectedSwitches = selectedSwitches;
            this.brandIds = brandIds;
            this.productAttributes = productAttributes;
            this.shipFromCountry = str;
            this.shipToCountry = shipToCountry;
            this.shipToProvince = str2;
            this.shipToCity = str3;
        }

        /* renamed from: a */
        public Map m28356a() {
            Map mapM28357a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer num = this.categoryId;
            if (num != null) {
            }
            if (!this.selectedSwitches.isEmpty()) {
                linkedHashMap.put("selectedSwitches", CollectionsKt.joinToString$default(this.selectedSwitches, ",", null, null, 0, null, null, 62, null));
            }
            if (!this.brandIds.isEmpty()) {
                linkedHashMap.put("brandIds", CollectionsKt.joinToString$default(this.brandIds, ",", null, null, 0, null, null, 62, null));
            }
            if (!this.productAttributes.isEmpty()) {
                linkedHashMap.put("productAttributes", JSON.toJSON(this.productAttributes).toString());
            }
            linkedHashMap.put("shipToCountry", this.shipToCountry);
            String str = this.shipToProvince;
            if (str != null) {
            }
            String str2 = this.shipFromCountry;
            if (str2 != null) {
            }
            String str3 = this.shipToCity;
            if (str3 != null) {
            }
            PriceRange priceRange = this.priceRange;
            if (priceRange != null && (mapM28357a = priceRange.m28357a()) != null) {
                linkedHashMap.putAll(mapM28357a);
            }
            return linkedHashMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Filter)) {
                return false;
            }
            Filter filter = (Filter) other;
            return Intrinsics.areEqual(this.categoryId, filter.categoryId) && Intrinsics.areEqual(this.priceRange, filter.priceRange) && Intrinsics.areEqual(this.selectedSwitches, filter.selectedSwitches) && Intrinsics.areEqual(this.brandIds, filter.brandIds) && Intrinsics.areEqual(this.productAttributes, filter.productAttributes) && Intrinsics.areEqual(this.shipFromCountry, filter.shipFromCountry) && Intrinsics.areEqual(this.shipToCountry, filter.shipToCountry) && Intrinsics.areEqual(this.shipToProvince, filter.shipToProvince) && Intrinsics.areEqual(this.shipToCity, filter.shipToCity);
        }

        public int hashCode() {
            Integer num = this.categoryId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            PriceRange priceRange = this.priceRange;
            int iHashCode2 = (((((((iHashCode + (priceRange == null ? 0 : priceRange.hashCode())) * 31) + this.selectedSwitches.hashCode()) * 31) + this.brandIds.hashCode()) * 31) + this.productAttributes.hashCode()) * 31;
            String str = this.shipFromCountry;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.shipToCountry.hashCode()) * 31;
            String str2 = this.shipToProvince;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.shipToCity;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Filter(categoryId=" + this.categoryId + ", priceRange=" + this.priceRange + ", selectedSwitches=" + this.selectedSwitches + ", brandIds=" + this.brandIds + ", productAttributes=" + this.productAttributes + ", shipFromCountry=" + this.shipFromCountry + ", shipToCountry=" + this.shipToCountry + ", shipToProvince=" + this.shipToProvince + ", shipToCity=" + this.shipToCity + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Pagination;", "", "", "page", "pageSize", "firstIndex", "<init>", "(III)V", "", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getPage", "getPageSize", "getFirstIndex", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Pagination {

        @SerializedName("firstIndex")
        private final int firstIndex;

        @SerializedName("page")
        private final int page;

        @SerializedName("page_size")
        private final int pageSize;

        public Pagination(int i11, int i12, int i13) {
            this.page = i11;
            this.pageSize = i12;
            this.firstIndex = i13;
        }

        /* renamed from: a */
        public Map m28358a() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page", String.valueOf(this.page));
            linkedHashMap.put("pageSize", String.valueOf(this.pageSize));
            linkedHashMap.put("firstIndex", String.valueOf(this.firstIndex));
            return linkedHashMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pagination)) {
                return false;
            }
            Pagination pagination = (Pagination) other;
            return this.page == pagination.page && this.pageSize == pagination.pageSize && this.firstIndex == pagination.firstIndex;
        }

        public int hashCode() {
            return (((this.page * 31) + this.pageSize) * 31) + this.firstIndex;
        }

        public String toString() {
            return "Pagination(page=" + this.page + ", pageSize=" + this.pageSize + ", firstIndex=" + this.firstIndex + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001c\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Query;", "", "", "query", "queryEn", "", "spellchecked", "searchVariant", "searchInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getQuery", "getQueryEn", "Z", "getSpellchecked", "()Z", "getSearchVariant", "getSearchInfo", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nSearchResultMixerRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultMixerRequest.kt\ncom/aliexpress/aer/search/params/SearchResultMixerRequest$Query\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    public static final /* data */ class Query {

        @SerializedName("query")
        @Nullable
        private final String query;

        @SerializedName("query_en")
        @Nullable
        private final String queryEn;

        @SerializedName("search_info")
        @Nullable
        private final String searchInfo;

        @SerializedName("search_variant")
        @Nullable
        private final String searchVariant;

        @SerializedName("spell_checked")
        private final boolean spellchecked;

        public Query(@Nullable String str, @Nullable String str2, boolean z11, @Nullable String str3, @Nullable String str4) {
            this.query = str;
            this.queryEn = str2;
            this.spellchecked = z11;
            this.searchVariant = str3;
            this.searchInfo = str4;
        }

        /* renamed from: a */
        public Map m28359a() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.query;
            if (str != null) {
                linkedHashMap.put("query", str);
            }
            return linkedHashMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Query)) {
                return false;
            }
            Query query = (Query) other;
            return Intrinsics.areEqual(this.query, query.query) && Intrinsics.areEqual(this.queryEn, query.queryEn) && this.spellchecked == query.spellchecked && Intrinsics.areEqual(this.searchVariant, query.searchVariant) && Intrinsics.areEqual(this.searchInfo, query.searchInfo);
        }

        public int hashCode() {
            String str = this.query;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.queryEn;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + AbstractC2394o.m11299a(this.spellchecked)) * 31;
            String str3 = this.searchVariant;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.searchInfo;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "Query(query=" + this.query + ", queryEn=" + this.queryEn + ", spellchecked=" + this.spellchecked + ", searchVariant=" + this.searchVariant + ", searchInfo=" + this.searchInfo + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort;", "", "", "type", "order", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getOrder", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nSearchResultMixerRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultMixerRequest.kt\ncom/aliexpress/aer/search/params/SearchResultMixerRequest$Sort\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    public static final /* data */ class Sort {

        @SerializedName("order")
        @Nullable
        private final String order;

        @SerializedName("type")
        @Nullable
        private final String type;

        public Sort(@Nullable String str, @Nullable String str2) {
            this.type = str;
            this.order = str2;
        }

        /* renamed from: a */
        public Map m28360a() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.order;
            if (str != null) {
            }
            String str2 = this.type;
            if (str2 != null) {
                linkedHashMap.put("type", str2);
            }
            return linkedHashMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sort)) {
                return false;
            }
            Sort sort = (Sort) other;
            return Intrinsics.areEqual(this.type, sort.type) && Intrinsics.areEqual(this.order, sort.order);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.order;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Sort(type=" + this.type + ", order=" + this.order + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/search/params/SearchResultMixerRequest$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "LIST", "GRID", "module-aer-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @SerializedName("list")
        public static final Style LIST = new Style("LIST", 0);

        @SerializedName("grid")
        public static final Style GRID = new Style("GRID", 1);

        /* renamed from: com.aliexpress.aer.search.params.SearchResultMixerRequest$Style$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Style m28361a(String str, Style style) {
                Style style2;
                Style[] styleArrValues = Style.values();
                int length = styleArrValues.length;
                int i11 = 0;
                while (true) {
                    style2 = null;
                    String lowerCase = null;
                    if (i11 >= length) {
                        break;
                    }
                    Style style3 = styleArrValues[i11];
                    String strName = style3.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase2 = strName.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (str != null) {
                        lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                        style2 = style3;
                        break;
                    }
                    i11++;
                }
                return style2 == null ? style : style2;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{LIST, GRID};
        }

        static {
            Style[] styleArr$values = $values();
            $VALUES = styleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
            INSTANCE = new Companion(null);
        }

        private Style(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    public SearchResultMixerRequest(@NotNull Query query, @NotNull Filter filter, @NotNull Sort sort, @NotNull Pagination pagination, @Nullable String str, @Nullable Style style, @NotNull Map<String, String> dynamicParams) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(dynamicParams, "dynamicParams");
        this.query = query;
        this.filter = filter;
        this.sort = sort;
        this.pagination = pagination;
        this.source = str;
        this.style = style;
        this.dynamicParams = dynamicParams;
    }

    /* renamed from: a */
    public Map m28355a() {
        String strName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.query.m28359a());
        linkedHashMap.putAll(this.filter.m28356a());
        linkedHashMap.putAll(this.sort.m28360a());
        linkedHashMap.putAll(this.pagination.m28358a());
        String str = this.source;
        if (str != null) {
        }
        Style style = this.style;
        if (style != null && (strName = style.name()) != null) {
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
            }
        }
        linkedHashMap.putAll(this.dynamicParams);
        return linkedHashMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultMixerRequest)) {
            return false;
        }
        SearchResultMixerRequest searchResultMixerRequest = (SearchResultMixerRequest) other;
        return Intrinsics.areEqual(this.query, searchResultMixerRequest.query) && Intrinsics.areEqual(this.filter, searchResultMixerRequest.filter) && Intrinsics.areEqual(this.sort, searchResultMixerRequest.sort) && Intrinsics.areEqual(this.pagination, searchResultMixerRequest.pagination) && Intrinsics.areEqual(this.source, searchResultMixerRequest.source) && this.style == searchResultMixerRequest.style && Intrinsics.areEqual(this.dynamicParams, searchResultMixerRequest.dynamicParams);
    }

    public int hashCode() {
        int iHashCode = ((((((this.query.hashCode() * 31) + this.filter.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.pagination.hashCode()) * 31;
        String str = this.source;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Style style = this.style;
        return ((iHashCode2 + (style != null ? style.hashCode() : 0)) * 31) + this.dynamicParams.hashCode();
    }

    public String toString() {
        return "SearchResultMixerRequest(query=" + this.query + ", filter=" + this.filter + ", sort=" + this.sort + ", pagination=" + this.pagination + ", source=" + this.source + ", style=" + this.style + ", dynamicParams=" + this.dynamicParams + ")";
    }
}
