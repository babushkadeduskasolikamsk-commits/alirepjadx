package com.google.android.gms.internal.mlkit_common;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;

/* renamed from: com.google.android.gms.internal.mlkit_common.i4 */
/* loaded from: classes5.dex */
public final class C9770i4 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9770i4 f29856a = new C9770i4();

    /* renamed from: b */
    public static final C14146c f29857b;

    /* renamed from: c */
    public static final C14146c f29858c;

    /* renamed from: d */
    public static final C14146c f29859d;

    /* renamed from: e */
    public static final C14146c f29860e;

    /* renamed from: f */
    public static final C14146c f29861f;

    /* renamed from: g */
    public static final C14146c f29862g;

    /* renamed from: h */
    public static final C14146c f29863h;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a("options");
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f29857b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("roughDownloadDurationMs");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f29858c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a("errorCode");
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(3);
        f29859d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
        C14146c.b bVarM50072a4 = C14146c.m50072a("exactDownloadDurationMs");
        C9950v c9950v4 = new C9950v();
        c9950v4.m36409a(4);
        f29860e = bVarM50072a4.m50077b(c9950v4.m36410b()).m50076a();
        C14146c.b bVarM50072a5 = C14146c.m50072a("downloadStatus");
        C9950v c9950v5 = new C9950v();
        c9950v5.m36409a(5);
        f29861f = bVarM50072a5.m50077b(c9950v5.m36410b()).m50076a();
        C14146c.b bVarM50072a6 = C14146c.m50072a("downloadFailureStatus");
        C9950v c9950v6 = new C9950v();
        c9950v6.m36409a(6);
        f29862g = bVarM50072a6.m50077b(c9950v6.m36410b()).m50076a();
        C14146c.b bVarM50072a7 = C14146c.m50072a("mddDownloadErrorCodes");
        C9950v c9950v7 = new C9950v();
        c9950v7.m36409a(7);
        f29863h = bVarM50072a7.m50077b(c9950v7.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        C10001y8 c10001y8 = (C10001y8) obj;
        InterfaceC14148e interfaceC14148e = (InterfaceC14148e) obj2;
        interfaceC14148e.mo36454b(f29857b, c10001y8.m36442c());
        interfaceC14148e.mo36454b(f29858c, c10001y8.m36445f());
        interfaceC14148e.mo36454b(f29859d, c10001y8.m36440a());
        interfaceC14148e.mo36454b(f29860e, c10001y8.m36444e());
        interfaceC14148e.mo36454b(f29861f, c10001y8.m36441b());
        interfaceC14148e.mo36454b(f29862g, c10001y8.m36443d());
        interfaceC14148e.mo36454b(f29863h, null);
    }
}
