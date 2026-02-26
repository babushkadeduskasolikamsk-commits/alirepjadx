package wf;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;
import p814zf.C23401b;
import p814zf.InterfaceC23400a;

/* renamed from: wf.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22741a extends AbstractC17618a {

    /* renamed from: a */
    public final Context f67592a;

    /* renamed from: b */
    public final InterfaceC23400a f67593b;

    public AbstractC22741a() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f67592a = contextM30717b;
        this.f67593b = new C23401b(contextM30717b);
    }

    /* renamed from: d */
    public final Context m72369d() {
        return this.f67592a;
    }

    /* renamed from: e */
    public final InterfaceC23400a m72370e() {
        return this.f67593b;
    }
}
