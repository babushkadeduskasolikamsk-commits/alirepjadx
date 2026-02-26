package ua0;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p315j$.util.concurrent.ConcurrentHashMap;
import qa0.InterfaceC20417b;

/* renamed from: ua0.x */
/* loaded from: classes6.dex */
public final class C22185x implements InterfaceC22164r2 {

    /* renamed from: a */
    public final Function1 f65824a;

    /* renamed from: b */
    public final ConcurrentHashMap f65825b;

    public C22185x(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f65824a = compute;
        this.f65825b = new ConcurrentHashMap();
    }

    @Override // ua0.InterfaceC22164r2
    /* renamed from: a */
    public InterfaceC20417b mo70644a(KClass key) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f65825b;
        Class javaClass = JvmClassMappingKt.getJavaClass(key);
        Object c22136m = concurrentHashMap.get(javaClass);
        if (c22136m == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (c22136m = new C22136m((InterfaceC20417b) this.f65824a.invoke(key))))) != null) {
            c22136m = objPutIfAbsent;
        }
        return ((C22136m) c22136m).f65756a;
    }
}
