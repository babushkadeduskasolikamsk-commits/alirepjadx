package com.yandex.pay.core.auth.model;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/TokenState;", "", "Initial", "Authorized", "Empty", "Lcom/yandex/pay/core/auth/model/TokenState$Authorized;", "Lcom/yandex/pay/core/auth/model/TokenState$Empty;", "Lcom/yandex/pay/core/auth/model/TokenState$Initial;", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface TokenState {

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000b¨\u0006\u0019"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/TokenState$Authorized;", "Lcom/yandex/pay/core/auth/model/TokenState;", "token", "Lcom/yandex/pay/core/auth/model/OAuthToken;", "isYandexoid", "", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getToken-V5umj74", "()Ljava/lang/String;", "Ljava/lang/String;", "()Z", "component1", "component1-V5umj74", "component2", "copy", "copy-XKmOafs", "(Ljava/lang/String;Z)Lcom/yandex/pay/core/auth/model/TokenState$Authorized;", "equals", "other", "", "hashCode", "", "toString", "", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Authorized implements TokenState {
        private final boolean isYandexoid;

        @NotNull
        private final String token;

        public /* synthetic */ Authorized(String str, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z11);
        }

        /* renamed from: copy-XKmOafs$default, reason: not valid java name */
        public static /* synthetic */ Authorized m74295copyXKmOafs$default(Authorized authorized, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = authorized.token;
            }
            if ((i11 & 2) != 0) {
                z11 = authorized.isYandexoid;
            }
            return authorized.m74297copyXKmOafs(str, z11);
        }

        @NotNull
        /* renamed from: component1-V5umj74, reason: not valid java name and from getter */
        public final String getToken() {
            return this.token;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsYandexoid() {
            return this.isYandexoid;
        }

        @NotNull
        /* renamed from: copy-XKmOafs, reason: not valid java name */
        public final Authorized m74297copyXKmOafs(@NotNull String token, boolean isYandexoid) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new Authorized(token, isYandexoid, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Authorized)) {
                return false;
            }
            Authorized authorized = (Authorized) other;
            return OAuthToken.m74291equalsimpl0(this.token, authorized.token) && this.isYandexoid == authorized.isYandexoid;
        }

        @NotNull
        /* renamed from: getToken-V5umj74, reason: not valid java name */
        public final String m74298getTokenV5umj74() {
            return this.token;
        }

        public int hashCode() {
            return (OAuthToken.m74292hashCodeimpl(this.token) * 31) + AbstractC2394o.m11299a(this.isYandexoid);
        }

        public final boolean isYandexoid() {
            return this.isYandexoid;
        }

        @NotNull
        public String toString() {
            return "Authorized(token=" + OAuthToken.m74293toStringimpl(this.token) + ", isYandexoid=" + this.isYandexoid + ")";
        }

        private Authorized(String token, boolean z11) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.isYandexoid = z11;
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/TokenState$Empty;", "Lcom/yandex/pay/core/auth/model/TokenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Empty implements TokenState {

        @NotNull
        public static final Empty INSTANCE = new Empty();

        private Empty() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Empty);
        }

        public int hashCode() {
            return -572603703;
        }

        @NotNull
        public String toString() {
            return "Empty";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/yandex/pay/core/auth/model/TokenState$Initial;", "Lcom/yandex/pay/core/auth/model/TokenState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-auth_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Initial implements TokenState {

        @NotNull
        public static final Initial INSTANCE = new Initial();

        private Initial() {
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Initial);
        }

        public int hashCode() {
            return -1239145024;
        }

        @NotNull
        public String toString() {
            return "Initial";
        }
    }
}
