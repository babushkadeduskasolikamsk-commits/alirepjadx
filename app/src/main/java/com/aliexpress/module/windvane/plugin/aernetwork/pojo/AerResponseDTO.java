package com.aliexpress.module.windvane.plugin.aernetwork.pojo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO;", "", "data", "Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO$Data;", "<init>", "(Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO$Data;)V", "getData", "()Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO$Data;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Data", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AerResponseDTO {

    @SerializedName("data")
    @Nullable
    private final Data data;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO$Data;", "", "path", "", "headers", "", "data", "statusCode", "", "error", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;)V", "getPath", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getData", "()Ljava/lang/Object;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;)Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerResponseDTO$Data;", "equals", "", "other", "hashCode", "toString", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Data {

        @SerializedName("data")
        @Nullable
        private final Object data;

        @SerializedName("error")
        @Nullable
        private final Object error;

        @SerializedName("headers")
        @Nullable
        private final Map<String, String> headers;

        @SerializedName("path")
        @Nullable
        private final String path;

        @SerializedName("statusCode")
        @Nullable
        private final Integer statusCode;

        public Data() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ Data copy$default(Data data, String str, Map map, Object obj, Integer num, Object obj2, int i11, Object obj3) {
            if ((i11 & 1) != 0) {
                str = data.path;
            }
            if ((i11 & 2) != 0) {
                map = data.headers;
            }
            if ((i11 & 4) != 0) {
                obj = data.data;
            }
            if ((i11 & 8) != 0) {
                num = data.statusCode;
            }
            if ((i11 & 16) != 0) {
                obj2 = data.error;
            }
            Object obj4 = obj2;
            Object obj5 = obj;
            return data.copy(str, map, obj5, num, obj4);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        @Nullable
        public final Map<String, String> component2() {
            return this.headers;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final Object getData() {
            return this.data;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final Object getError() {
            return this.error;
        }

        @NotNull
        public final Data copy(@Nullable String path, @Nullable Map<String, String> headers, @Nullable Object data, @Nullable Integer statusCode, @Nullable Object error) {
            return new Data(path, headers, data, statusCode, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.path, data.path) && Intrinsics.areEqual(this.headers, data.headers) && Intrinsics.areEqual(this.data, data.data) && Intrinsics.areEqual(this.statusCode, data.statusCode) && Intrinsics.areEqual(this.error, data.error);
        }

        @Nullable
        public final Object getData() {
            return this.data;
        }

        @Nullable
        public final Object getError() {
            return this.error;
        }

        @Nullable
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Nullable
        public final String getPath() {
            return this.path;
        }

        @Nullable
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            String str = this.path;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Map<String, String> map = this.headers;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Object obj = this.data;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            Integer num = this.statusCode;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Object obj2 = this.error;
            return iHashCode4 + (obj2 != null ? obj2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Data(path=" + this.path + ", headers=" + this.headers + ", data=" + this.data + ", statusCode=" + this.statusCode + ", error=" + this.error + ")";
        }

        public Data(@Nullable String str, @Nullable Map<String, String> map, @Nullable Object obj, @Nullable Integer num, @Nullable Object obj2) {
            this.path = str;
            this.headers = map;
            this.data = obj;
            this.statusCode = num;
            this.error = obj2;
        }

        public /* synthetic */ Data(String str, Map map, Object obj, Integer num, Object obj2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : map, (i11 & 4) != 0 ? null : obj, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : obj2);
        }
    }

    public AerResponseDTO() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AerResponseDTO copy$default(AerResponseDTO aerResponseDTO, Data data, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            data = aerResponseDTO.data;
        }
        return aerResponseDTO.copy(data);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    @NotNull
    public final AerResponseDTO copy(@Nullable Data data) {
        return new AerResponseDTO(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AerResponseDTO) && Intrinsics.areEqual(this.data, ((AerResponseDTO) other).data);
    }

    @Nullable
    public final Data getData() {
        return this.data;
    }

    public int hashCode() {
        Data data = this.data;
        if (data == null) {
            return 0;
        }
        return data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AerResponseDTO(data=" + this.data + ")";
    }

    public AerResponseDTO(@Nullable Data data) {
        this.data = data;
    }

    public /* synthetic */ AerResponseDTO(Data data, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : data);
    }
}
