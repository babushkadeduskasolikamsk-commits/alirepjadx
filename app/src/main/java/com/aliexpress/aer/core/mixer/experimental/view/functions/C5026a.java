package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.fusion.functions.InterfaceC8684c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.C18798h;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.a */
/* loaded from: classes.dex */
public final class C5026a implements InterfaceC8684c {

    /* renamed from: a */
    public final C4777h f17752a;

    /* renamed from: b */
    public final String f17753b;

    public C5026a(C4777h analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f17752a = analytics;
        this.f17753b = "setAnalyticsPageParams";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18798h c18798h = interfaceC18801kM32886e instanceof C18798h ? (C18798h) interfaceC18801kM32886e : null;
        if (c18798h == null) {
            return null;
        }
        this.f17752a.m19961L(c18798h.m60488d());
        AbstractC4750c.m19865a().m19832w(m20861b(c18798h.m60488d()));
        return null;
    }

    /* renamed from: b */
    public final Map m20861b(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"_", "-", " "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 1) {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i11 = 0;
                for (Object obj : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String string = (String) obj;
                    if (i11 == 0) {
                        string = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                    } else if (string.length() > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        String strValueOf = String.valueOf(string.charAt(0));
                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        sb2.append((Object) upperCase);
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                        string = sb2.toString();
                    }
                    arrayList.add(string);
                    i11 = i12;
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
                if (strJoinToString$default != null) {
                    str = strJoinToString$default;
                }
            }
            linkedHashMap.put(str, entry.getValue());
        }
        return linkedHashMap;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17753b;
    }
}
