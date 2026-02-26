package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: retrofit2.l */
/* loaded from: classes6.dex */
public final class C20791l {

    /* renamed from: a */
    public final Method f61417a;

    /* renamed from: b */
    public final List f61418b;

    public C20791l(Method method, List list) {
        this.f61417a = method;
        this.f61418b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method m66545a() {
        return this.f61417a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f61417a.getDeclaringClass().getName(), this.f61417a.getName(), this.f61418b);
    }
}
