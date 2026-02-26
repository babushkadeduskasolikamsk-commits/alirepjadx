package p394ll;

import a00.C0013d;
import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p030b2.AbstractC3269r;

/* renamed from: ll.f */
/* loaded from: classes4.dex */
public final class C18948f implements ReadOnlyProperty {

    /* renamed from: a */
    public final AtomicReference f55285a = new AtomicReference();

    /* renamed from: c */
    public static final int m60854c(C18948f c18948f, Context context) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = (Integer) c18948f.f55285a.get();
        if (num == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(Integer.valueOf(C0013d.m8p().mo12i(context)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            boolean zM74323isFailureimpl = Result.m74323isFailureimpl(objM74317constructorimpl);
            Object obj = objM74317constructorimpl;
            if (zM74323isFailureimpl) {
                obj = -2;
            }
            num = (Integer) obj;
            AbstractC18949g.m60858c(num.toString());
            AbstractC3269r.m14909a(c18948f.f55285a, null, num);
        }
        return num.intValue();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Function1 getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return new Function1() { // from class: ll.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(C18948f.m60854c(this.f55284a, (Context) obj2));
            }
        };
    }
}
