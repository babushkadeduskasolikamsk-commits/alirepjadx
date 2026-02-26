package ag;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import com.fusion.engine.FusionEngine;
import kotlin.jvm.internal.Intrinsics;
import o90.C19609a;
import p347jy.C17566a;
import p475ow.C19980a;
import p606sf.C21526a;
import p606sf.C21528c;
import re0.C20771a;
import sy.C21645a;
import x90.C22947a;

/* renamed from: ag.c */
/* loaded from: classes.dex */
public final class C0211c {

    /* renamed from: a */
    public static final C0211c f508a = new C0211c();

    /* renamed from: b */
    public static final FusionEngine f509b;

    static {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        f509b = new FusionEngine(contextM30717b, C21528c.f63788a.m69079a(), new C21645a(), new C22947a(), new C19609a(new C21526a()), new C19980a(), new C20771a(), new C17566a(), new C0209a());
    }

    /* renamed from: a */
    public final FusionEngine m694a() {
        return f509b;
    }
}
