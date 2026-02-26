package com.yandex.pay.core.finances;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20417b;
import x60.C22920a;
import y60.AbstractC23148a;
import z60.C23343a;

@Parcelize
@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u0003\u0010\u000bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0011\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0002J\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0004J\u0011\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0000H\u0086\u0002J\u0013\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\u0006\u0010\"\u001a\u00020\u0000J\u0006\u0010#\u001a\u00020\u0000J\u0006\u0010$\u001a\u00020\bJ\u0006\u0010%\u001a\u00020\nJ \u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020\u0010J \u0010&\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020\u0010J \u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u0010J \u0010&\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u0010J\u0006\u0010.\u001a\u00020\u001cJ\u0016\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u001cR\u001a\u0010\u0005\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000b¨\u00064"}, m57991d2 = {"Lcom/yandex/pay/core/finances/FinancialAmount;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "<init>", "()V", "amount", "", "(Ljava/lang/String;)V", "", "(D)V", "Ljava/math/BigDecimal;", "(Ljava/math/BigDecimal;)V", "getAmount$core_finances_release", "()Ljava/math/BigDecimal;", "setAmount$core_finances_release", "isInteger", "", "plus", "second", "minus", "minusOrNull", "minusOrZero", "minusAssignOrSkip", "", "minusAssignOrZero", "plusAssign", "minusAssign", "compareTo", "", "equals", "other", "", "toString", "hashCode", "getFractionalPart", "getWholePart", "toDouble", "toBigDecimal", "toFormatted", CommonUrlParts.LOCALE, "Ljava/util/Locale;", "currency", "Ljava/util/Currency;", "isNeedToRemoveFraction", "localeTag", "currencyCode", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "Companion", "core-finances_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable(with = C22920a.class)
/* loaded from: classes4.dex */
public final class FinancialAmount implements Parcelable, java.io.Serializable {

    @NotNull
    private static final FinancialAmount ZERO;

    @NotNull
    private BigDecimal amount;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<FinancialAmount> CREATOR = new C13483a();

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m57991d2 = {"Lcom/yandex/pay/core/finances/FinancialAmount$Companion;", "", "Lcom/yandex/pay/core/finances/FinancialAmount;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "", Constants.KEY_FLAGS, "", "b", "(Lcom/yandex/pay/core/finances/FinancialAmount;Landroid/os/Parcel;I)V", "a", "(Landroid/os/Parcel;)Lcom/yandex/pay/core/finances/FinancialAmount;", "Lqa0/b;", "serializer", "()Lqa0/b;", "core-finances_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public FinancialAmount m47975a(Parcel parcel) {
            FinancialAmount financialAmountM73309a;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string != null && (financialAmountM73309a = AbstractC23148a.m73309a(string)) != null) {
                return financialAmountM73309a;
            }
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return new FinancialAmount(ZERO);
        }

        /* renamed from: b */
        public void m47976b(FinancialAmount financialAmount, Parcel parcel, int i11) {
            Intrinsics.checkNotNullParameter(financialAmount, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(financialAmount.getAmount().toString());
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return new C22920a();
        }

        public Companion() {
        }
    }

    /* renamed from: com.yandex.pay.core.finances.FinancialAmount$a */
    public static final class C13483a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FinancialAmount createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return FinancialAmount.INSTANCE.m47975a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FinancialAmount[] newArray(int i11) {
            return new FinancialAmount[i11];
        }
    }

    static {
        BigDecimal ZERO2 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        ZERO = new FinancialAmount(ZERO2);
    }

    public FinancialAmount() {
        BigDecimal ZERO2 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        this.amount = ZERO2;
    }

    public static /* synthetic */ String toFormatted$default(FinancialAmount financialAmount, Locale locale, Currency currency, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return financialAmount.toFormatted(locale, currency, z11);
    }

    public final int compareTo(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        if (this.amount.compareTo(second.amount) > 0) {
            return 1;
        }
        return this.amount.compareTo(second.amount) < 0 ? -1 : 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        return other != null && (other instanceof FinancialAmount) && this.amount.compareTo(((FinancialAmount) other).amount) == 0;
    }

    @NotNull
    /* renamed from: getAmount$core_finances_release, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    @NotNull
    public final FinancialAmount getFractionalPart() {
        BigDecimal bigDecimalRemainder = this.amount.remainder(BigDecimal.ONE);
        Intrinsics.checkNotNull(bigDecimalRemainder);
        return new FinancialAmount(bigDecimalRemainder);
    }

    @NotNull
    public final FinancialAmount getWholePart() {
        return minus(getFractionalPart());
    }

    public int hashCode() {
        return this.amount.hashCode();
    }

    public final boolean isInteger() {
        return this.amount.remainder(BigDecimal.ONE).compareTo(BigDecimal.ZERO) == 0;
    }

    @NotNull
    public final FinancialAmount minus(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return new FinancialAmount(bigDecimalSubtract);
    }

    public final void minusAssign(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        this.amount = bigDecimalSubtract;
    }

    public final void minusAssignOrSkip(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        if (bigDecimalSubtract.compareTo(BigDecimal.ZERO) >= 0) {
            BigDecimal bigDecimalSubtract2 = this.amount.subtract(second.amount);
            Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract2, "subtract(...)");
            this.amount = bigDecimalSubtract2;
        }
    }

    public final void minusAssignOrZero(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        this.amount = bigDecimalSubtract;
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalSubtract.compareTo(bigDecimal) < 0) {
            this.amount = bigDecimal;
        }
    }

    @Nullable
    public final FinancialAmount minusOrNull(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        if (bigDecimalSubtract.compareTo(BigDecimal.ZERO) >= 0) {
            return new FinancialAmount(bigDecimalSubtract);
        }
        return null;
    }

    @NotNull
    public final FinancialAmount minusOrZero(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalSubtract = this.amount.subtract(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        BigDecimal ZERO2 = BigDecimal.ZERO;
        if (bigDecimalSubtract.compareTo(ZERO2) >= 0) {
            return new FinancialAmount(bigDecimalSubtract);
        }
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        return new FinancialAmount(ZERO2);
    }

    @NotNull
    public final FinancialAmount plus(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalAdd = this.amount.add(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return new FinancialAmount(bigDecimalAdd);
    }

    public final void plusAssign(@NotNull FinancialAmount second) {
        Intrinsics.checkNotNullParameter(second, "second");
        BigDecimal bigDecimalAdd = this.amount.add(second.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        this.amount = bigDecimalAdd;
    }

    public final void setAmount$core_finances_release(@NotNull BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<set-?>");
        this.amount = bigDecimal;
    }

    @NotNull
    public final BigDecimal toBigDecimal() {
        return this.amount;
    }

    public final double toDouble() {
        return this.amount.doubleValue();
    }

    @NotNull
    public final String toFormatted(@NotNull Locale locale, @NotNull Currency currency, boolean isNeedToRemoveFraction) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return C23343a.f69487a.m73862a(currency, locale, this.amount, isNeedToRemoveFraction);
    }

    @NotNull
    public String toString() {
        String string = this.amount.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.m47976b(this, dest, flags);
    }

    public static /* synthetic */ String toFormatted$default(FinancialAmount financialAmount, String str, Currency currency, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return financialAmount.toFormatted(str, currency, z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinancialAmount(@NotNull String amount) {
        this();
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.amount = new BigDecimal(amount);
    }

    public static /* synthetic */ String toFormatted$default(FinancialAmount financialAmount, Locale locale, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return financialAmount.toFormatted(locale, str, z11);
    }

    public static /* synthetic */ String toFormatted$default(FinancialAmount financialAmount, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return financialAmount.toFormatted(str, str2, z11);
    }

    @NotNull
    public final String toFormatted(@NotNull String localeTag, @NotNull Currency currency, boolean isNeedToRemoveFraction) {
        Intrinsics.checkNotNullParameter(localeTag, "localeTag");
        Intrinsics.checkNotNullParameter(currency, "currency");
        C23343a c23343a = C23343a.f69487a;
        Locale localeForLanguageTag = Locale.forLanguageTag(localeTag);
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        return c23343a.m73862a(currency, localeForLanguageTag, this.amount, isNeedToRemoveFraction);
    }

    public FinancialAmount(double d11) {
        this();
        this.amount = new BigDecimal(d11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinancialAmount(@NotNull BigDecimal amount) {
        this();
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.amount = amount;
    }

    @NotNull
    public final String toFormatted(@NotNull Locale locale, @NotNull String currencyCode, boolean isNeedToRemoveFraction) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        C23343a c23343a = C23343a.f69487a;
        Currency currency = Currency.getInstance(currencyCode);
        Intrinsics.checkNotNullExpressionValue(currency, "getInstance(...)");
        return c23343a.m73862a(currency, locale, this.amount, isNeedToRemoveFraction);
    }

    @NotNull
    public final String toFormatted(@NotNull String localeTag, @NotNull String currencyCode, boolean isNeedToRemoveFraction) {
        Intrinsics.checkNotNullParameter(localeTag, "localeTag");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        C23343a c23343a = C23343a.f69487a;
        Currency currency = Currency.getInstance(currencyCode);
        Intrinsics.checkNotNullExpressionValue(currency, "getInstance(...)");
        Locale localeForLanguageTag = Locale.forLanguageTag(localeTag);
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        return c23343a.m73862a(currency, localeForLanguageTag, this.amount, isNeedToRemoveFraction);
    }
}
