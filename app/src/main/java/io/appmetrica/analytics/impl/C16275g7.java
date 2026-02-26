package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.g7 */
/* loaded from: classes6.dex */
public final class C16275g7 implements Converter {

    /* renamed from: a */
    public final C16200d7 f47719a;

    public C16275g7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(@NotNull C16250f7 c16250f7) {
        ContentValues contentValues = new ContentValues();
        Long l11 = c16250f7.f47653a;
        if (l11 != null) {
            contentValues.put("session_id", Long.valueOf(l11.longValue()));
        }
        EnumC16163bk enumC16163bk = c16250f7.f47654b;
        if (enumC16163bk != null) {
            contentValues.put("session_type", Integer.valueOf(enumC16163bk.f47403a));
        }
        Long l12 = c16250f7.f47655c;
        if (l12 != null) {
            contentValues.put("number_in_session", Long.valueOf(l12.longValue()));
        }
        EnumC15935Sa enumC15935Sa = c16250f7.f47656d;
        if (enumC15935Sa != null) {
            contentValues.put("type", Integer.valueOf(enumC15935Sa.f46848a));
        }
        Long l13 = c16250f7.f47657e;
        if (l13 != null) {
            contentValues.put("global_number", Long.valueOf(l13.longValue()));
        }
        Long l14 = c16250f7.f47658f;
        if (l14 != null) {
            contentValues.put("time", Long.valueOf(l14.longValue()));
        }
        C16200d7 c16200d7 = this.f47719a;
        contentValues.put("event_description", MessageNano.toByteArray(c16200d7.f47518a.fromModel(c16250f7.f47659g)));
        return contentValues;
    }

    public C16275g7(@NotNull C16200d7 c16200d7) {
        this.f47719a = c16200d7;
    }

    public /* synthetic */ C16275g7(C16200d7 c16200d7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C16200d7(null, 1, 0 == true ? 1 : 0) : c16200d7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16250f7 toModel(@NotNull ContentValues contentValues) {
        EnumC16163bk enumC16163bk;
        Long asLong = contentValues.getAsLong("session_id");
        Integer asInteger = contentValues.getAsInteger("session_type");
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            enumC16163bk = EnumC16163bk.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                enumC16163bk = EnumC16163bk.BACKGROUND;
            }
        } else {
            enumC16163bk = null;
        }
        Long asLong2 = contentValues.getAsLong("number_in_session");
        Integer asInteger2 = contentValues.getAsInteger("type");
        return new C16250f7(asLong, enumC16163bk, asLong2, asInteger2 != null ? EnumC15935Sa.m54226a(asInteger2.intValue()) : null, contentValues.getAsLong("global_number"), contentValues.getAsLong("time"), this.f47719a.toModel(contentValues.getAsByteArray("event_description")));
    }
}
