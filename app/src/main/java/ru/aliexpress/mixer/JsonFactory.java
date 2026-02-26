package ru.aliexpress.mixer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* loaded from: classes3.dex */
public final class JsonFactory {

    /* renamed from: a */
    public static final JsonFactory f61955a = new JsonFactory();

    /* renamed from: a */
    public final AbstractC22443a m66871a() {
        return AbstractC22465t.m71739b(null, new Function1<C22449d, Unit>() { // from class: ru.aliexpress.mixer.JsonFactory$makeJson$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C22449d c22449d) {
                invoke2(c22449d);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C22449d Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.m71675e(true);
                Json.m71674d(false);
            }
        }, 1, null);
    }
}
