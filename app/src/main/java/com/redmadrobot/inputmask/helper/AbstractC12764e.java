package com.redmadrobot.inputmask.helper;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* renamed from: com.redmadrobot.inputmask.helper.e */
/* loaded from: classes5.dex */
public abstract class AbstractC12764e {
    /* renamed from: b */
    public static final String m46561b(String str) {
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.reversed((CharSequence) str).toString(), "[\\", "\\]", false, 4, (Object) null), "]\\", "\\[", false, 4, (Object) null), "{\\", "\\}", false, 4, (Object) null), "}\\", "\\{", false, 4, (Object) null);
        ArrayList arrayList = new ArrayList(strReplace$default.length());
        for (int i11 = 0; i11 < strReplace$default.length(); i11++) {
            char cCharAt = strReplace$default.charAt(i11);
            if (cCharAt == '[') {
                cCharAt = ']';
            } else if (cCharAt == ']') {
                cCharAt = '[';
            } else if (cCharAt == '{') {
                cCharAt = '}';
            } else if (cCharAt == '}') {
                cCharAt = '{';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
