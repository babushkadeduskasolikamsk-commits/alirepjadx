package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.Sm */
/* loaded from: classes6.dex */
public abstract class AbstractC15947Sm {
    /* renamed from: a */
    public static final C15876Pm m54240a(Throwable th2, C16020W c16020w, List list, String str, Boolean bool) {
        ArrayList arrayList = null;
        C15632Fm c15632FmM53837a = th2 != null ? AbstractC15657Gm.m53837a(th2, 1, 0) : null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C15802Mk((StackTraceElement) it.next()));
            }
        }
        return new C15876Pm(c15632FmM53837a, c16020w, arrayList, null, null, null, str, bool);
    }
}
