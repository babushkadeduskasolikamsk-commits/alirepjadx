package com.google.android.gms.internal.mlkit_common;

import android.support.v4.media.AbstractC0272a;
import com.taobao.accs.common.Constants;
import e40.C14146c;
import e40.InterfaceC14147d;

/* renamed from: com.google.android.gms.internal.mlkit_common.u3 */
/* loaded from: classes5.dex */
public final class C9940u3 implements InterfaceC14147d {

    /* renamed from: a */
    public static final C9940u3 f30223a = new C9940u3();

    /* renamed from: b */
    public static final C14146c f30224b;

    /* renamed from: c */
    public static final C14146c f30225c;

    /* renamed from: d */
    public static final C14146c f30226d;

    /* renamed from: e */
    public static final C14146c f30227e;

    /* renamed from: f */
    public static final C14146c f30228f;

    /* renamed from: g */
    public static final C14146c f30229g;

    static {
        C14146c.b bVarM50072a = C14146c.m50072a(Constants.KEY_MODE);
        C9950v c9950v = new C9950v();
        c9950v.m36409a(1);
        f30224b = bVarM50072a.m50077b(c9950v.m36410b()).m50076a();
        C14146c.b bVarM50072a2 = C14146c.m50072a("landmark");
        C9950v c9950v2 = new C9950v();
        c9950v2.m36409a(2);
        f30225c = bVarM50072a2.m50077b(c9950v2.m36410b()).m50076a();
        C14146c.b bVarM50072a3 = C14146c.m50072a("classification");
        C9950v c9950v3 = new C9950v();
        c9950v3.m36409a(3);
        f30226d = bVarM50072a3.m50077b(c9950v3.m36410b()).m50076a();
        C14146c.b bVarM50072a4 = C14146c.m50072a("prominentFaceOnly");
        C9950v c9950v4 = new C9950v();
        c9950v4.m36409a(4);
        f30227e = bVarM50072a4.m50077b(c9950v4.m36410b()).m50076a();
        C14146c.b bVarM50072a5 = C14146c.m50072a("tracking");
        C9950v c9950v5 = new C9950v();
        c9950v5.m36409a(5);
        f30228f = bVarM50072a5.m50077b(c9950v5.m36410b()).m50076a();
        C14146c.b bVarM50072a6 = C14146c.m50072a("minFaceSize");
        C9950v c9950v6 = new C9950v();
        c9950v6.m36409a(6);
        f30229g = bVarM50072a6.m50077b(c9950v6.m36410b()).m50076a();
    }

    @Override // e40.InterfaceC14145b
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        AbstractC0272a.m854a(obj);
        throw null;
    }
}
