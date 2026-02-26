package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: io.appmetrica.analytics.impl.w7 */
/* loaded from: classes6.dex */
public final class C16675w7 implements ProtobufConverter {
    @NonNull
    /* renamed from: a */
    public final BigDecimal m55541a(@NonNull C16226e8 c16226e8) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16226e8 fromModel(@NonNull BigDecimal bigDecimal) {
        BigInteger bigInteger = AbstractC16725y7.f48890a;
        int i11 = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC16725y7.f48890a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC16725y7.f48891b) >= 0) {
                Pair pairM57998to = TuplesKt.m57998to(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i11));
                C16700x7 c16700x7 = new C16700x7(((Number) pairM57998to.getSecond()).intValue(), ((Number) pairM57998to.getFirst()).longValue());
                C16226e8 c16226e8 = new C16226e8();
                c16226e8.f47584a = c16700x7.f48848a;
                c16226e8.f47585b = c16700x7.f48849b;
                return c16226e8;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i11++;
        }
    }
}
