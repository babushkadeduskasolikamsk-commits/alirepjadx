package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.P3 */
/* loaded from: classes6.dex */
public final class C15857P3 implements InterfaceC15590E5 {
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, String> invoke(@NotNull ContentValues contentValues) {
        String asString = contentValues.getAsString("clids");
        HashMap mapM54439c = AbstractC16055Xa.m54439c(asString);
        if (AbstractC15899Ql.m54162a(mapM54439c)) {
            return mapM54439c;
        }
        Pattern pattern = AbstractC15603Ei.f46066a;
        String.format("Passed clids (" + asString + ") are invalid.", new Object[0]);
        return null;
    }
}
