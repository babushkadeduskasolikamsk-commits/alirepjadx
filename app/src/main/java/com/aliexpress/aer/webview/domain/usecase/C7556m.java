package com.aliexpress.aer.webview.domain.usecase;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.m */
/* loaded from: classes4.dex */
public final class C7556m {
    /* renamed from: a */
    public final boolean m28615a(String host, Set hosts) {
        Object obj;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Iterator it = hosts.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "*", false, 2, (Object) null) ? m28616b(str, host) : Intrinsics.areEqual(str, host)) {
                obj = next;
                break;
            }
        }
        return ((String) obj) != null;
    }

    /* renamed from: b */
    public final boolean m28616b(String str, String str2) {
        return new Regex("^[^\\.]+" + StringsKt.replace$default(StringsKt.drop(str, 1), ".", "\\.", false, 4, (Object) null)).matches(str2);
    }
}
