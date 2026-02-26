package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.q7 */
/* loaded from: classes6.dex */
public final class C16525q7 implements ProtobufConverter {

    /* renamed from: a */
    public final C15698Id f48381a;

    public C16525q7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16500p7 fromModel(@NotNull C16575s7 c16575s7) {
        C16500p7 c16500p7 = new C16500p7();
        Long l11 = c16575s7.f48526a;
        if (l11 != null) {
            c16500p7.f48341a = l11.longValue();
        }
        Long l12 = c16575s7.f48527b;
        if (l12 != null) {
            c16500p7.f48342b = l12.longValue();
        }
        Boolean bool = c16575s7.f48528c;
        if (bool != null) {
            c16500p7.f48343c = this.f48381a.fromModel(bool).intValue();
        }
        return c16500p7;
    }

    public C16525q7(@NotNull C15698Id c15698Id) {
        this.f48381a = c15698Id;
    }

    public /* synthetic */ C16525q7(C15698Id c15698Id, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C15698Id() : c15698Id);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16575s7 toModel(@NotNull C16500p7 c16500p7) {
        C16500p7 c16500p72 = new C16500p7();
        long j11 = c16500p7.f48341a;
        Long lValueOf = Long.valueOf(j11);
        if (j11 == c16500p72.f48341a) {
            lValueOf = null;
        }
        long j12 = c16500p7.f48342b;
        return new C16575s7(lValueOf, j12 != c16500p72.f48342b ? Long.valueOf(j12) : null, this.f48381a.m53888a(c16500p7.f48343c));
    }
}
