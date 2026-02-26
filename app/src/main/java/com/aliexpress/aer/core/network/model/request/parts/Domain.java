package com.aliexpress.aer.core.network.model.request.parts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "", "Mixer", "Wapi", "MAliexpressRu", "AliexpressRu", "Mtop", "Tracker", "Unknown", "Legacy", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$AliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$MAliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Mixer;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Mtop;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Tracker;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Unknown;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Wapi;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface Domain {

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$AliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class AliexpressRu implements Domain {

        @NotNull
        public static final AliexpressRu INSTANCE = new AliexpressRu();

        private AliexpressRu() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof AliexpressRu);
        }

        public int hashCode() {
            return 579009581;
        }

        @NotNull
        public String toString() {
            return "AliexpressRu";
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "MAliexpressCom", "AliexpressCom", "ApiAliexpressRu", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$AliexpressCom;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$ApiAliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$MAliexpressCom;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface Legacy extends Domain {

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$AliexpressCom;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class AliexpressCom implements Legacy {

            @NotNull
            public static final AliexpressCom INSTANCE = new AliexpressCom();

            private AliexpressCom() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof AliexpressCom);
            }

            public int hashCode() {
                return 538667202;
            }

            @NotNull
            public String toString() {
                return "AliexpressCom";
            }
        }

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$ApiAliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ApiAliexpressRu implements Legacy {

            @NotNull
            public static final ApiAliexpressRu INSTANCE = new ApiAliexpressRu();

            private ApiAliexpressRu() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ApiAliexpressRu);
            }

            public int hashCode() {
                return -530848478;
            }

            @NotNull
            public String toString() {
                return "ApiAliexpressRu";
            }
        }

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy$MAliexpressCom;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Legacy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class MAliexpressCom implements Legacy {

            @NotNull
            public static final MAliexpressCom INSTANCE = new MAliexpressCom();

            private MAliexpressCom() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof MAliexpressCom);
            }

            public int hashCode() {
                return 489477711;
            }

            @NotNull
            public String toString() {
                return "MAliexpressCom";
            }
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$MAliexpressRu;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class MAliexpressRu implements Domain {

        @NotNull
        public static final MAliexpressRu INSTANCE = new MAliexpressRu();

        private MAliexpressRu() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof MAliexpressRu);
        }

        public int hashCode() {
            return -1970221110;
        }

        @NotNull
        public String toString() {
            return "MAliexpressRu";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Mixer;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Mixer implements Domain {

        @NotNull
        public static final Mixer INSTANCE = new Mixer();

        private Mixer() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Mixer);
        }

        public int hashCode() {
            return 1673499857;
        }

        @NotNull
        public String toString() {
            return "Mixer";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Mtop;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Mtop implements Domain {

        @NotNull
        public static final Mtop INSTANCE = new Mtop();

        private Mtop() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Mtop);
        }

        public int hashCode() {
            return -1747121152;
        }

        @NotNull
        public String toString() {
            return "Mtop";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Tracker;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Tracker implements Domain {

        @NotNull
        public static final Tracker INSTANCE = new Tracker();

        private Tracker() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Tracker);
        }

        public int hashCode() {
            return -225456640;
        }

        @NotNull
        public String toString() {
            return "Tracker";
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Unknown;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Unknown implements Domain {

        @NotNull
        private final String value;

        public Unknown(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Unknown copy$default(Unknown unknown, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = unknown.value;
            }
            return unknown.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Unknown copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Unknown(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.areEqual(this.value, ((Unknown) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Unknown(value=" + this.value + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Domain$Wapi;", "Lcom/aliexpress/aer/core/network/model/request/parts/Domain;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Wapi implements Domain {

        @NotNull
        public static final Wapi INSTANCE = new Wapi();

        private Wapi() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Wapi);
        }

        public int hashCode() {
            return -1746841477;
        }

        @NotNull
        public String toString() {
            return "Wapi";
        }
    }
}
