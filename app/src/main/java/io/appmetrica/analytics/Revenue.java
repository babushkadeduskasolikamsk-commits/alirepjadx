package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C15582Dm;
import io.appmetrica.analytics.impl.C16731yd;
import java.util.Currency;

/* loaded from: classes5.dex */
public class Revenue {

    @NonNull
    public final Currency currency;

    @Nullable
    public final String payload;
    public final long priceMicros;

    @Nullable
    public final String productID;

    @Nullable
    public final Integer quantity;

    @Nullable
    public final Receipt receipt;

    public static class Builder {

        /* renamed from: g */
        private static final C15582Dm f45593g = new C15582Dm(new C16731yd("revenue currency"));

        /* renamed from: a */
        final long f45594a;

        /* renamed from: b */
        final Currency f45595b;

        /* renamed from: c */
        Integer f45596c;

        /* renamed from: d */
        String f45597d;

        /* renamed from: e */
        String f45598e;

        /* renamed from: f */
        Receipt f45599f;

        public /* synthetic */ Builder(long j11, Currency currency, int i11) {
            this(j11, currency);
        }

        @NonNull
        public Revenue build() {
            return new Revenue(this, 0);
        }

        @NonNull
        public Builder withPayload(@Nullable String str) {
            this.f45598e = str;
            return this;
        }

        @NonNull
        public Builder withProductID(@Nullable String str) {
            this.f45597d = str;
            return this;
        }

        @NonNull
        public Builder withQuantity(@Nullable Integer num) {
            this.f45596c = num;
            return this;
        }

        @NonNull
        public Builder withReceipt(@Nullable Receipt receipt) {
            this.f45599f = receipt;
            return this;
        }

        private Builder(long j11, Currency currency) {
            f45593g.mo53754a(currency);
            this.f45594a = j11;
            this.f45595b = currency;
        }
    }

    public static class Receipt {

        @Nullable
        public final String data;

        @Nullable
        public final String signature;

        public static class Builder {

            /* renamed from: a */
            private String f45600a;

            /* renamed from: b */
            private String f45601b;

            private Builder() {
            }

            @NonNull
            public Receipt build() {
                return new Receipt(this, 0);
            }

            @NonNull
            public Builder withData(@Nullable String str) {
                this.f45600a = str;
                return this;
            }

            @NonNull
            public Builder withSignature(@Nullable String str) {
                this.f45601b = str;
                return this;
            }

            public /* synthetic */ Builder(int i11) {
                this();
            }
        }

        public /* synthetic */ Receipt(Builder builder, int i11) {
            this(builder);
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(0);
        }

        private Receipt(Builder builder) {
            this.data = builder.f45600a;
            this.signature = builder.f45601b;
        }
    }

    public /* synthetic */ Revenue(Builder builder, int i11) {
        this(builder);
    }

    @NonNull
    public static Builder newBuilder(long j11, @NonNull Currency currency) {
        return new Builder(j11, currency, 0);
    }

    private Revenue(Builder builder) {
        this.priceMicros = builder.f45594a;
        this.currency = builder.f45595b;
        this.quantity = builder.f45596c;
        this.productID = builder.f45597d;
        this.payload = builder.f45598e;
        this.receipt = builder.f45599f;
    }
}
