package com.alibaba.aliexpresshd.firebase.repositories;

import dk.C14060b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.alibaba.aliexpresshd.firebase.repositories.d */
/* loaded from: classes.dex */
public final class C4166d implements InterfaceC4165c {

    /* renamed from: a */
    public final C14060b f14219a;

    /* renamed from: b */
    public final List f14220b;

    public C4166d(C14060b prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.f14219a = prefs;
        this.f14220b = new ArrayList();
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4165c
    /* renamed from: a */
    public String mo17532a() {
        return this.f14219a.m49724f("firebase_token_key", "");
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4165c
    /* renamed from: b */
    public void mo17533b(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f14220b.add(callback);
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4165c
    /* renamed from: c */
    public void mo17534c(String str) {
        Iterator it = this.f14220b.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(str);
        }
        this.f14219a.m49729k("firebase_token_key", str);
    }
}
