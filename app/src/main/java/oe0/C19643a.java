package oe0;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: oe0.a */
/* loaded from: classes3.dex */
public final class C19643a {

    /* renamed from: a */
    public static final C19643a f57603a = new C19643a();

    /* renamed from: b */
    public static final Regex f57604b = new Regex("\\{([^{}]+)\\}");

    /* renamed from: a */
    public final String m62733a(String translate, Map args) {
        String strM62734b;
        Intrinsics.checkNotNullParameter(translate, "translate");
        Intrinsics.checkNotNullParameter(args, "args");
        String strReplace$default = translate;
        for (MatchResult matchResult : Regex.findAll$default(f57604b, translate, 0, 2, null)) {
            try {
                strM62734b = m62734b(StringsKt.removeSurrounding(matchResult.getValue(), (CharSequence) "{", (CharSequence) "}"), args);
                if (strM62734b.length() <= 0) {
                    strM62734b = null;
                }
                if (strM62734b == null) {
                    strM62734b = matchResult.getValue();
                }
            } catch (IllegalArgumentException unused) {
                strM62734b = "";
            }
            strReplace$default = StringsKt.replace$default(strReplace$default, matchResult.getValue(), strM62734b, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    /* renamed from: b */
    public final String m62734b(String str, Map map) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{StringUtils.PROCESS_POSTFIX_DELIMITER}, false, 0, 6, (Object) null);
        Object obj = map.get((String) listSplit$default.get(0));
        if (obj == null) {
            obj = "";
        }
        if (listSplit$default.size() == 1) {
            return obj.toString();
        }
        if (!(obj instanceof Integer)) {
            return "";
        }
        return C19644b.f57605a.m62736b(((Number) obj).intValue(), (String) listSplit$default.get(1), CollectionsKt.drop(listSplit$default, 2));
    }
}
