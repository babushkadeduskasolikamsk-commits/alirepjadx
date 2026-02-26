package com.aliexpress.aer.core.network.model.request.parts;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "", "ClientDefault", "IgnoreCache", "CacheOrLoad", "CacheOrFail", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$CacheOrFail;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$CacheOrLoad;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$ClientDefault;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$IgnoreCache;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface CachePolicy {

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$CacheOrFail;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class CacheOrFail implements CachePolicy {

        @NotNull
        public static final CacheOrFail INSTANCE = new CacheOrFail();

        private CacheOrFail() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof CacheOrFail);
        }

        public int hashCode() {
            return 1711632439;
        }

        @NotNull
        public String toString() {
            return "CacheOrFail";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$CacheOrLoad;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class CacheOrLoad implements CachePolicy {

        @NotNull
        public static final CacheOrLoad INSTANCE = new CacheOrLoad();

        private CacheOrLoad() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof CacheOrLoad);
        }

        public int hashCode() {
            return 1711824383;
        }

        @NotNull
        public String toString() {
            return "CacheOrLoad";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$ClientDefault;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ClientDefault implements CachePolicy {

        @NotNull
        public static final ClientDefault INSTANCE = new ClientDefault();

        private ClientDefault() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof ClientDefault);
        }

        public int hashCode() {
            return -582340246;
        }

        @NotNull
        public String toString() {
            return "ClientDefault";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy$IgnoreCache;", "Lcom/aliexpress/aer/core/network/model/request/parts/CachePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class IgnoreCache implements CachePolicy {

        @NotNull
        public static final IgnoreCache INSTANCE = new IgnoreCache();

        private IgnoreCache() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof IgnoreCache);
        }

        public int hashCode() {
            return -1511726268;
        }

        @NotNull
        public String toString() {
            return "IgnoreCache";
        }
    }
}
