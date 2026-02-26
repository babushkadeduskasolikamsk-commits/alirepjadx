package com.aliexpress.service.nav;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: com.aliexpress.service.nav.c */
/* loaded from: classes.dex */
public final class C8174c {

    /* renamed from: a */
    public static final C8174c f25194a = new C8174c();

    /* renamed from: a */
    public static final void m30779a(String messageToLog) {
        Intrinsics.checkNotNullParameter(messageToLog, "messageToLog");
    }

    /* renamed from: b */
    public static final void m30780b(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    /* renamed from: c */
    public static final void m30781c(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    /* renamed from: d */
    public static final void m30782d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getClass();
    }

    /* renamed from: e */
    public static final void m30783e(String str) {
    }

    /* renamed from: f */
    public static final void m30784f(Object dispatcher, String uri) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(uri, "uri");
        dispatcher.getClass();
    }

    /* renamed from: g */
    public static final void m30785g(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    /* renamed from: h */
    public static final void m30786h(String uri, String reason) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    /* renamed from: i */
    public static final void m30787i(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    /* renamed from: j */
    public static final void m30788j(String str, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    /* renamed from: k */
    public static final void m30789k(String str, Nav.InterfaceC8168e processor, String result) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(result, "result");
        processor.getClass();
    }

    /* renamed from: l */
    public static final void m30790l(Intent intent) {
        if (intent != null) {
            intent.getDataString();
        }
        Bundle extras = intent != null ? intent.getExtras() : null;
        Set<String> setKeySet = extras != null ? extras.keySet() : null;
        if (setKeySet == null) {
            setKeySet = SetsKt.emptySet();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            linkedHashMap.put(obj, extras != null ? extras.get((String) obj) : null);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(entry.getKey() + ": " + entry.getValue() + " \n");
        }
        arrayList.toString();
    }

    /* renamed from: m */
    public static final void m30791m(String str, String navigationType) {
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
    }

    /* renamed from: n */
    public static final void m30792n(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    /* renamed from: o */
    public static final void m30793o(String str, Nav.InterfaceC8168e processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        processor.getClass();
    }

    /* renamed from: p */
    public static final void m30794p(String str, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    /* renamed from: q */
    public static final void m30795q(String from, String to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
    }
}
