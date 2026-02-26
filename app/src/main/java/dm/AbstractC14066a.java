package dm;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dm.a */
/* loaded from: classes.dex */
public abstract class AbstractC14066a {

    /* renamed from: a */
    public Function1 f41599a;

    /* renamed from: b */
    public volatile Object f41600b;

    public AbstractC14066a(Function1 creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.f41599a = creator;
    }

    /* renamed from: a */
    public final Object m49732a(Object obj) {
        Object objInvoke;
        Object obj2 = this.f41600b;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            objInvoke = this.f41600b;
            if (objInvoke == null) {
                Function1 function1 = this.f41599a;
                Intrinsics.checkNotNull(function1);
                objInvoke = function1.invoke(obj);
                this.f41600b = objInvoke;
                this.f41599a = null;
            }
        }
        return objInvoke;
    }
}
