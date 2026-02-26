package l80;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l80.d */
/* loaded from: classes4.dex */
public final class C18891d {

    /* renamed from: a */
    public static final C18891d f55141a = new C18891d();

    /* renamed from: b */
    public static volatile InterfaceC18890c f55142b;

    /* renamed from: a */
    public final InterfaceC18890c m60739a(Context context) {
        return AbstractC18888a.m60714a().mo60716a(context);
    }

    /* renamed from: b */
    public final InterfaceC18890c m60740b(Context context) {
        InterfaceC18890c interfaceC18890cM60739a;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC18890c interfaceC18890c = f55142b;
        if (interfaceC18890c != null) {
            return interfaceC18890c;
        }
        synchronized (this) {
            interfaceC18890cM60739a = f55142b;
            if (interfaceC18890cM60739a == null) {
                interfaceC18890cM60739a = f55141a.m60739a(context);
                f55142b = interfaceC18890cM60739a;
            }
        }
        return interfaceC18890cM60739a;
    }
}
