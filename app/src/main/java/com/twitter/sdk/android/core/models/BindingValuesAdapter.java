package com.twitter.sdk.android.core.models;

import com.google.gson.AbstractC12373i;
import com.google.gson.C12445k;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12447m;
import com.google.gson.InterfaceC12448n;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public class BindingValuesAdapter implements InterfaceC12448n, InterfaceC12372h {
    @Override // com.google.gson.InterfaceC12372h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C13047a deserialize(AbstractC12373i abstractC12373i, Type type, InterfaceC12367g interfaceC12367g) {
        if (!abstractC12373i.m44647p()) {
            return new C13047a();
        }
        Set<Map.Entry> setEntrySet = abstractC12373i.m44643d().entrySet();
        HashMap map = new HashMap(32);
        for (Map.Entry entry : setEntrySet) {
            map.put((String) entry.getKey(), m46769b(((AbstractC12373i) entry.getValue()).m44643d(), interfaceC12367g));
        }
        return new C13047a(map);
    }

    /* renamed from: b */
    public Object m46769b(C12445k c12445k, InterfaceC12367g interfaceC12367g) {
        AbstractC12373i abstractC12373iM44848t = c12445k.m44848t("type");
        if (abstractC12373iM44848t == null || !abstractC12373iM44848t.m44648q()) {
            return null;
        }
        String strMo44626k = abstractC12373iM44848t.mo44626k();
        strMo44626k.getClass();
        switch (strMo44626k) {
            case "STRING":
                return interfaceC12367g.mo44629a(c12445k.m44848t("string_value"), String.class);
            case "USER":
                return interfaceC12367g.mo44629a(c12445k.m44848t("user_value"), UserValue.class);
            case "IMAGE":
                return interfaceC12367g.mo44629a(c12445k.m44848t("image_value"), ImageValue.class);
            case "BOOLEAN":
                return interfaceC12367g.mo44629a(c12445k.m44848t("boolean_value"), Boolean.class);
            default:
                return null;
        }
    }

    @Override // com.google.gson.InterfaceC12448n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC12373i serialize(C13047a c13047a, Type type, InterfaceC12447m interfaceC12447m) {
        return null;
    }
}
