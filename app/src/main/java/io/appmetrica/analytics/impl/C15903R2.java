package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.R2 */
/* loaded from: classes6.dex */
public class C15903R2 implements ExternalAttribution {

    /* renamed from: a */
    public final C16702x9 f46759a;

    public C15903R2(@NotNull C16702x9 c16702x9) {
        this.f46759a = c16702x9;
    }

    @Override // io.appmetrica.analytics.ExternalAttribution
    @NotNull
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.f46759a);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExternalAttribution(type=`");
        int i11 = this.f46759a.f48857a;
        sb2.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "UNKNOWN" : "AIRBRIDGE" : "TENJIN" : "KOCHAVA" : "ADJUST" : "APPSFLYER");
        sb2.append("`value=`");
        sb2.append(new String(this.f46759a.f48858b, Charsets.UTF_8));
        sb2.append("`)");
        return sb2.toString();
    }
}
