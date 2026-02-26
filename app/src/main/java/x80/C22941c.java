package x80;

import com.yandex.pay.PaymentData;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: x80.c */
/* loaded from: classes4.dex */
public final class C22941c extends AbstractC22940b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22941c(PaymentData data, long j11) {
        super("pay_data_received", "Хост предоставил данные", MapsKt.mapOf(TuplesKt.m57998to("data_type", String.valueOf(Reflection.getOrCreateKotlinClass(data.getClass()).getSimpleName())), TuplesKt.m57998to("time", String.valueOf(j11))), null, 8, null);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
