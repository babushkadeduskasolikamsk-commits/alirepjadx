package com.yandex.pay.data.rum;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import n70.AbstractC19398a;
import ua0.C22078a1;
import ua0.C22180v2;
import va0.AbstractC22443a;

/* renamed from: com.yandex.pay.data.rum.a */
/* loaded from: classes4.dex */
public final class C13736a {

    /* renamed from: a */
    public static final a f40975a = new a(null);

    /* renamed from: b */
    public static final List f40976b;

    /* renamed from: c */
    public static final Set f40977c;

    /* renamed from: com.yandex.pay.data.rum.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        List listListOf = CollectionsKt.listOf((Object[]) new Character[]{'-', '.', '_', '~'});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f40976b = arrayList;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9'));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f40977c = CollectionsKt.toSet(arrayList2);
    }

    /* renamed from: e */
    public static /* synthetic */ String m48844e(C13736a c13736a, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return c13736a.m48848d(str, z11);
    }

    /* renamed from: a */
    public final String m48845a(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return m48844e(this, m48851h(linkedHashMap), false, 1, null);
    }

    /* renamed from: b */
    public final String m48846b(String eventName, Map params, String table, C13737b config) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("/table=" + table);
        sb2.append("/path=" + config.m48854c());
        sb2.append("/vars=" + m48847c(eventName, params, config));
        sb2.append("/*");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: c */
    public final String m48847c(String str, Map map, C13737b c13737b) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rum_id=" + c13737b.m48856e());
        sb2.append(",-version=2.11.0");
        sb2.append(",-env=" + c13737b.m48852a().getValue());
        sb2.append(",-project=" + c13737b.m48855d());
        sb2.append(",-page=" + c13737b.m48853b());
        sb2.append(",-service=" + c13737b.m48857f());
        sb2.append(",-ts=" + AbstractC19398a.m62160a().m51940b());
        sb2.append(",-name=" + str);
        sb2.append(",-additional=" + m48845a(map));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: d */
    public final String m48848d(String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b11 : bytes) {
            if (f40977c.contains(Byte.valueOf(b11)) || f40976b.contains(Byte.valueOf(b11))) {
                sb2.append((char) b11);
            } else if (z11 && b11 == 32) {
                sb2.append('+');
            } else {
                sb2.append(m48850g(b11));
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: f */
    public final char m48849f(int i11) {
        return (char) ((i11 < 0 || i11 >= 10) ? ((char) (i11 + 65)) - '\n' : i11 + 48);
    }

    /* renamed from: g */
    public final String m48850g(byte b11) {
        return StringsKt.concatToString(new char[]{'%', m48849f((b11 & UByte.MAX_VALUE) >> 4), m48849f(b11 & 15)});
    }

    /* renamed from: h */
    public final String m48851h(Map map) {
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        C22180v2 c22180v2 = C22180v2.f65818a;
        return aVar.mo65388b(new C22078a1(c22180v2, c22180v2), map);
    }
}
