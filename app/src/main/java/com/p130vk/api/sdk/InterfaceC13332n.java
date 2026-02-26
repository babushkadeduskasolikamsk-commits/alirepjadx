package com.p130vk.api.sdk;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.n */
/* loaded from: classes.dex */
public interface InterfaceC13332n {

    /* renamed from: com.vk.api.sdk.n$a */
    /* loaded from: classes5.dex */
    public static final class a {
        /* renamed from: a */
        public static void m47575a(InterfaceC13332n interfaceC13332n, String key, String str) {
            Unit unit;
            Intrinsics.checkNotNullParameter(interfaceC13332n, "this");
            Intrinsics.checkNotNullParameter(key, "key");
            if (str == null) {
                unit = null;
            } else {
                interfaceC13332n.mo47573a(key, str);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                interfaceC13332n.remove(key);
            }
        }
    }

    /* renamed from: a */
    void mo47573a(String str, String str2);

    /* renamed from: b */
    void mo47574b(String str, String str2);

    String get(String str);

    void remove(String str);
}
