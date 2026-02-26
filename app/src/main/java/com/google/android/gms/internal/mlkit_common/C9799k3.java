package com.google.android.gms.internal.mlkit_common;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;

/* renamed from: com.google.android.gms.internal.mlkit_common.k3 */
/* loaded from: classes5.dex */
public final class C9799k3 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9799k3 f29929a = new C9799k3();

    /* renamed from: b */
    public static final C14146c f29930b;

    /* renamed from: c */
    public static final C14146c f29931c;

    /* renamed from: d */
    public static final C14146c f29932d;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a("modelType");
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f29930b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("isSuccessful");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f29931c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a("modelName");
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(3);
        f29932d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        C10000y7 c10000y7 = (C10000y7) obj;
        InterfaceC14148e interfaceC14148e = (InterfaceC14148e) obj2;
        interfaceC14148e.mo36454b(f29930b, c10000y7.m36438a());
        interfaceC14148e.mo36454b(f29931c, c10000y7.m36439b());
        interfaceC14148e.mo36454b(f29932d, null);
    }
}
