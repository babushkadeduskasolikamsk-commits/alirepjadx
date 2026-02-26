package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.u7 */
/* loaded from: classes6.dex */
public final class C16625u7 implements Converter {

    /* renamed from: a */
    public final C16550r7 f48691a;

    public C16625u7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(@NotNull C16600t7 c16600t7) {
        ContentValues contentValues = new ContentValues();
        Long l11 = c16600t7.f48611a;
        if (l11 != null) {
            contentValues.put("id", Long.valueOf(l11.longValue()));
        }
        EnumC16163bk enumC16163bk = c16600t7.f48612b;
        if (enumC16163bk != null) {
            contentValues.put("type", Integer.valueOf(enumC16163bk.f47403a));
        }
        String str = c16600t7.f48613c;
        if (str != null) {
            contentValues.put("report_request_parameters", str);
        }
        C16550r7 c16550r7 = this.f48691a;
        contentValues.put("session_description", MessageNano.toByteArray(c16550r7.f48467a.fromModel(c16600t7.f48614d)));
        return contentValues;
    }

    public C16625u7(@NotNull C16550r7 c16550r7) {
        this.f48691a = c16550r7;
    }

    public /* synthetic */ C16625u7(C16550r7 c16550r7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C16550r7(null, 1, 0 == true ? 1 : 0) : c16550r7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16600t7 toModel(@NotNull ContentValues contentValues) {
        EnumC16163bk enumC16163bk;
        Long asLong = contentValues.getAsLong("id");
        Integer asInteger = contentValues.getAsInteger("type");
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            enumC16163bk = EnumC16163bk.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                enumC16163bk = EnumC16163bk.BACKGROUND;
            }
        } else {
            enumC16163bk = null;
        }
        return new C16600t7(asLong, enumC16163bk, contentValues.getAsString("report_request_parameters"), this.f48691a.toModel(contentValues.getAsByteArray("session_description")));
    }
}
