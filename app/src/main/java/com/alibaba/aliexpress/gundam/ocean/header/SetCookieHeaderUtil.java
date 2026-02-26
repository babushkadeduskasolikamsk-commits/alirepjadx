package com.alibaba.aliexpress.gundam.ocean.header;

import android.util.Pair;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class SetCookieHeaderUtil {

    /* renamed from: a */
    public static final SetCookieHeaderUtil f13868a = new SetCookieHeaderUtil();

    /* renamed from: b */
    public static final List f13869b = CollectionsKt.listOf((Object[]) new String[]{"xman_t", "xman_f"});

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/alibaba/aliexpress/gundam/ocean/header/SetCookieHeaderUtil$LongCookie;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "gundam-ocean_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes3.dex */
    public static final class LongCookie extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LongCookie(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/alibaba/aliexpress/gundam/ocean/header/SetCookieHeaderUtil$SuperLongCookie;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "gundam-ocean_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes3.dex */
    public static final class SuperLongCookie extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuperLongCookie(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: d */
    public static final void m17074d(String str, List list, String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (f13868a.m17075a(str) || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f13868a.m17077c(str, (String) it.next(), api);
        }
    }

    /* renamed from: a */
    public final boolean m17075a(String str) {
        return !StringsKt.equals("set-cookie", str, true);
    }

    /* renamed from: b */
    public final void m17076b(String str, String str2, String api) {
        int length;
        Intrinsics.checkNotNullParameter(api, "api");
        if (str2 == null) {
            return;
        }
        if (str == null) {
            str = "null8(";
        }
        if (!f13869b.contains(str) && (length = str2.length()) > 300) {
            String str3 = "Set long cookie " + str + " with length " + length + " from " + api;
            C21415i.m68740b().m68743e(length > 600 ? new SuperLongCookie(str3) : new LongCookie(str3));
        }
    }

    /* renamed from: c */
    public final void m17077c(String str, String str2, String api) {
        Pair pairM17078e;
        Intrinsics.checkNotNullParameter(api, "api");
        if (m17075a(str) || (pairM17078e = m17078e(str2)) == null) {
            return;
        }
        m17076b((String) pairM17078e.first, (String) pairM17078e.second, api);
    }

    /* renamed from: e */
    public final Pair m17078e(String str) {
        int iIndexOf$default;
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty() || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) listSplit$default.get(0), "=", 0, false, 6, (Object) null)) <= 0) {
            return null;
        }
        String strSubstring = StringsKt.substring((String) listSplit$default.get(0), RangesKt.until(0, iIndexOf$default));
        String strSubstring2 = ((String) listSplit$default.get(0)).substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new Pair(strSubstring, strSubstring2);
    }
}
