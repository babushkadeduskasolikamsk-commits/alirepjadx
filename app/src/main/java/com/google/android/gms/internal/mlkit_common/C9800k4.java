package com.google.android.gms.internal.mlkit_common;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;

/* renamed from: com.google.android.gms.internal.mlkit_common.k4 */
/* loaded from: classes5.dex */
public final class C9800k4 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9800k4 f29933a = new C9800k4();

    /* renamed from: b */
    public static final C14146c f29934b;

    /* renamed from: c */
    public static final C14146c f29935c;

    /* renamed from: d */
    public static final C14146c f29936d;

    /* renamed from: e */
    public static final C14146c f29937e;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a("modelInfo");
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f29934b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("initialDownloadConditions");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f29935c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a("updateDownloadConditions");
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(3);
        f29936d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
        C14146c.b bVarM50072a4 = C14146c.m50072a("isModelUpdateEnabled");
        C9950v c9950v4 = new C9950v();
        c9950v4.m36409a(4);
        f29937e = bVarM50072a4.m50077b(c9950v4.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        InterfaceC14148e interfaceC14148e = (InterfaceC14148e) obj2;
        interfaceC14148e.mo36454b(f29934b, ((C9730f9) obj).m36337a());
        interfaceC14148e.mo36454b(f29935c, null);
        interfaceC14148e.mo36454b(f29936d, null);
        interfaceC14148e.mo36454b(f29937e, null);
    }
}
