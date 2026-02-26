package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.AbstractC16391kn;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;

/* loaded from: classes5.dex */
public class AdRevenue {

    @Nullable
    public final String adNetwork;

    @Nullable
    public final String adPlacementId;

    @Nullable
    public final String adPlacementName;

    @NonNull
    public final BigDecimal adRevenue;

    @Nullable
    public final AdType adType;

    @Nullable
    public final String adUnitId;

    @Nullable
    public final String adUnitName;

    @NonNull
    public final Currency currency;

    @Nullable
    public final Map<String, String> payload;

    @Nullable
    public final String precision;

    public static class Builder {

        /* renamed from: a */
        private final BigDecimal f45515a;

        /* renamed from: b */
        private final Currency f45516b;

        /* renamed from: c */
        private AdType f45517c;

        /* renamed from: d */
        private String f45518d;

        /* renamed from: e */
        private String f45519e;

        /* renamed from: f */
        private String f45520f;

        /* renamed from: g */
        private String f45521g;

        /* renamed from: h */
        private String f45522h;

        /* renamed from: i */
        private String f45523i;

        /* renamed from: j */
        private Map f45524j;

        public /* synthetic */ Builder(BigDecimal bigDecimal, Currency currency, int i11) {
            this(bigDecimal, currency);
        }

        public AdRevenue build() {
            return new AdRevenue(this.f45515a, this.f45516b, this.f45517c, this.f45518d, this.f45519e, this.f45520f, this.f45521g, this.f45522h, this.f45523i, this.f45524j, 0);
        }

        public Builder withAdNetwork(@Nullable String str) {
            this.f45518d = str;
            return this;
        }

        public Builder withAdPlacementId(@Nullable String str) {
            this.f45521g = str;
            return this;
        }

        public Builder withAdPlacementName(@Nullable String str) {
            this.f45522h = str;
            return this;
        }

        public Builder withAdType(@Nullable AdType adType) {
            this.f45517c = adType;
            return this;
        }

        public Builder withAdUnitId(@Nullable String str) {
            this.f45519e = str;
            return this;
        }

        public Builder withAdUnitName(@Nullable String str) {
            this.f45520f = str;
            return this;
        }

        public Builder withPayload(@Nullable Map<String, String> map) {
            this.f45524j = map == null ? null : CollectionUtils.copyOf(map);
            return this;
        }

        public Builder withPrecision(@Nullable String str) {
            this.f45523i = str;
            return this;
        }

        private Builder(BigDecimal bigDecimal, Currency currency) {
            this.f45515a = bigDecimal;
            this.f45516b = currency;
        }
    }

    public /* synthetic */ AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map, int i11) {
        this(bigDecimal, currency, adType, str, str2, str3, str4, str5, str6, map);
    }

    public static Builder newBuilder(@NonNull BigDecimal bigDecimal, @NonNull Currency currency) {
        return new Builder(bigDecimal, currency, 0);
    }

    private AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.adRevenue = bigDecimal;
        this.currency = currency;
        this.adType = adType;
        this.adNetwork = str;
        this.adUnitId = str2;
        this.adUnitName = str3;
        this.adPlacementId = str4;
        this.adPlacementName = str5;
        this.precision = str6;
        this.payload = map == null ? null : CollectionUtils.unmodifiableMapCopy(map);
    }

    public static Builder newBuilder(long j11, @NonNull Currency currency) {
        return new Builder(AbstractC16391kn.m55069a(j11), currency, 0);
    }

    public static Builder newBuilder(double d11, @NonNull Currency currency) {
        return new Builder(new BigDecimal(AbstractC16391kn.m55067a(d11)), currency, 0);
    }
}
