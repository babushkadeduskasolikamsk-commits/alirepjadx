package com.google.android.gms.internal.mlkit_common;

import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;

/* renamed from: com.google.android.gms.internal.mlkit_common.p6 */
/* loaded from: classes5.dex */
public final class C9873p6 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9873p6 f30093a = new C9873p6();

    /* renamed from: b */
    public static final C14146c f30094b;

    /* renamed from: c */
    public static final C14146c f30095c;

    /* renamed from: d */
    public static final C14146c f30096d;

    /* renamed from: e */
    public static final C14146c f30097e;

    /* renamed from: f */
    public static final C14146c f30098f;

    /* renamed from: g */
    public static final C14146c f30099g;

    /* renamed from: h */
    public static final C14146c f30100h;

    /* renamed from: i */
    public static final C14146c f30101i;

    /* renamed from: j */
    public static final C14146c f30102j;

    /* renamed from: k */
    public static final C14146c f30103k;

    /* renamed from: l */
    public static final C14146c f30104l;

    /* renamed from: m */
    public static final C14146c f30105m;

    /* renamed from: n */
    public static final C14146c f30106n;

    /* renamed from: o */
    public static final C14146c f30107o;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a("appId");
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f30094b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("appVersion");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f30095c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a("firebaseProjectId");
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(3);
        f30096d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
        C14146c.b bVarM50072a4 = C14146c.m50072a("mlSdkVersion");
        C9950v c9950v4 = new C9950v();
        c9950v4.m36409a(4);
        f30097e = bVarM50072a4.m50077b(c9950v4.m36410b()).m50076a();
        C14146c.b bVarM50072a5 = C14146c.m50072a("tfliteSchemaVersion");
        C9950v c9950v5 = new C9950v();
        c9950v5.m36409a(5);
        f30098f = bVarM50072a5.m50077b(c9950v5.m36410b()).m50076a();
        C14146c.b bVarM50072a6 = C14146c.m50072a("gcmSenderId");
        C9950v c9950v6 = new C9950v();
        c9950v6.m36409a(6);
        f30099g = bVarM50072a6.m50077b(c9950v6.m36410b()).m50076a();
        C14146c.b bVarM50072a7 = C14146c.m50072a("apiKey");
        C9950v c9950v7 = new C9950v();
        c9950v7.m36409a(7);
        f30100h = bVarM50072a7.m50077b(c9950v7.m36410b()).m50076a();
        C14146c.b bVarM50072a8 = C14146c.m50072a("languages");
        C9950v c9950v8 = new C9950v();
        c9950v8.m36409a(8);
        f30101i = bVarM50072a8.m50077b(c9950v8.m36410b()).m50076a();
        C14146c.b bVarM50072a9 = C14146c.m50072a("mlSdkInstanceId");
        C9950v c9950v9 = new C9950v();
        c9950v9.m36409a(9);
        f30102j = bVarM50072a9.m50077b(c9950v9.m36410b()).m50076a();
        C14146c.b bVarM50072a10 = C14146c.m50072a("isClearcutClient");
        C9950v c9950v10 = new C9950v();
        c9950v10.m36409a(10);
        f30103k = bVarM50072a10.m50077b(c9950v10.m36410b()).m50076a();
        C14146c.b bVarM50072a11 = C14146c.m50072a("isStandaloneMlkit");
        C9950v c9950v11 = new C9950v();
        c9950v11.m36409a(11);
        f30104l = bVarM50072a11.m50077b(c9950v11.m36410b()).m50076a();
        C14146c.b bVarM50072a12 = C14146c.m50072a("isJsonLogging");
        C9950v c9950v12 = new C9950v();
        c9950v12.m36409a(12);
        f30105m = bVarM50072a12.m50077b(c9950v12.m36410b()).m50076a();
        C14146c.b bVarM50072a13 = C14146c.m50072a("buildLevel");
        C9950v c9950v13 = new C9950v();
        c9950v13.m36409a(13);
        f30106n = bVarM50072a13.m50077b(c9950v13.m36410b()).m50076a();
        C14146c.b bVarM50072a14 = C14146c.m50072a("optionalModuleVersion");
        C9950v c9950v14 = new C9950v();
        c9950v14.m36409a(14);
        f30107o = bVarM50072a14.m50077b(c9950v14.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        C9702db c9702db = (C9702db) obj;
        InterfaceC14148e interfaceC14148e = (InterfaceC14148e) obj2;
        interfaceC14148e.mo36454b(f30094b, c9702db.m36316g());
        interfaceC14148e.mo36454b(f30095c, c9702db.m36317h());
        interfaceC14148e.mo36454b(f30096d, null);
        interfaceC14148e.mo36454b(f30097e, c9702db.m36319j());
        interfaceC14148e.mo36454b(f30098f, c9702db.m36320k());
        interfaceC14148e.mo36454b(f30099g, null);
        interfaceC14148e.mo36454b(f30100h, null);
        interfaceC14148e.mo36454b(f30101i, c9702db.m36310a());
        interfaceC14148e.mo36454b(f30102j, c9702db.m36318i());
        interfaceC14148e.mo36454b(f30103k, c9702db.m36311b());
        interfaceC14148e.mo36454b(f30104l, c9702db.m36313d());
        interfaceC14148e.mo36454b(f30105m, c9702db.m36312c());
        interfaceC14148e.mo36454b(f30106n, c9702db.m36314e());
        interfaceC14148e.mo36454b(f30107o, c9702db.m36315f());
    }
}
