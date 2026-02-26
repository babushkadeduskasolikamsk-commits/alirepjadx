package p483p3;

import androidx.view.C2169q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: p3.c */
/* loaded from: classes.dex */
public final class C20044c {

    /* renamed from: a */
    public final List f58779a = new ArrayList();

    /* renamed from: a */
    public final void m64328a(KClass clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f58779a.add(new C20047f(JvmClassMappingKt.getJavaClass(clazz), initializer));
    }

    /* renamed from: b */
    public final C2169q0.b m64329b() {
        C20047f[] c20047fArr = (C20047f[]) this.f58779a.toArray(new C20047f[0]);
        return new C20043b((C20047f[]) Arrays.copyOf(c20047fArr, c20047fArr.length));
    }
}
