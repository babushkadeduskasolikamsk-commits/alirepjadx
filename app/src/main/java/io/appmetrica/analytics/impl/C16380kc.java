package io.appmetrica.analytics.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.kc */
/* loaded from: classes6.dex */
public final class C16380kc {
    /* renamed from: a */
    public static final C16702x9 m55045a(C16380kc c16380kc, EnumC15594E9 enumC15594E9, Map map) {
        int i11;
        JSONObject jSONObject;
        String string;
        c16380kc.getClass();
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
        if (AbstractC16391kn.m55075a(map)) {
            jSONObject = null;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String string2 = entry.getKey().toString();
                if (string2 != null) {
                    linkedHashMap.put(string2, AbstractC16055Xa.m54428a(entry.getValue()));
                }
            }
            jSONObject = new JSONObject(linkedHashMap);
        }
        if (jSONObject != null && (string = jSONObject.toString()) != null) {
            c16702x9.f48858b = string.getBytes(Charsets.UTF_8);
        }
        return c16702x9;
    }
}
