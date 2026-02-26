package ua0;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ua0.l1 */
/* loaded from: classes3.dex */
public final class C22133l1 {

    /* renamed from: a */
    public volatile SoftReference f65752a = new SoftReference(null);

    /* renamed from: a */
    public final synchronized Object m70574a(Function0 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Object obj = this.f65752a.get();
        if (obj != null) {
            return obj;
        }
        Object objInvoke = factory.invoke();
        this.f65752a = new SoftReference(objInvoke);
        return objInvoke;
    }
}
