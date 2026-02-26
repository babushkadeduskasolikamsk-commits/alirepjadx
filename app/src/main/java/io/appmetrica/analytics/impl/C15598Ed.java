package io.appmetrica.analytics.impl;

import java.lang.reflect.Field;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Ed */
/* loaded from: classes6.dex */
public final class C15598Ed {
    /* renamed from: a */
    public static final C16702x9 m53779a(C15598Ed c15598Ed, EnumC15594E9 enumC15594E9, Object obj) throws SecurityException {
        int i11;
        c15598Ed.getClass();
        C16702x9 c16702x9 = new C16702x9();
        int iOrdinal = enumC15594E9.ordinal();
        if (iOrdinal != 0) {
            i11 = 1;
            if (iOrdinal != 1) {
                i11 = 2;
                if (iOrdinal != 2) {
                    i11 = 3;
                    if (iOrdinal != 3) {
                        i11 = 4;
                        if (iOrdinal != 4) {
                            i11 = 5;
                            if (iOrdinal != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                }
            }
        } else {
            i11 = 0;
        }
        c16702x9.f48857a = i11;
        C15623Fd.f46103b.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Field field : obj.getClass().getFields()) {
            try {
                jSONObject.put(field.getName(), field.get(obj));
            } catch (Throwable unused) {
            }
        }
        c16702x9.f48858b = jSONObject.toString().getBytes(Charsets.UTF_8);
        return c16702x9;
    }
}
