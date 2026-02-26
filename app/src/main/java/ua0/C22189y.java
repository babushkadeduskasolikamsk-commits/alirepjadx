package ua0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p315j$.util.concurrent.ConcurrentHashMap;
import qa0.InterfaceC20417b;

/* renamed from: ua0.y */
/* loaded from: classes6.dex */
public final class C22189y implements InterfaceC22191y1 {

    /* renamed from: a */
    public final Function2 f65831a;

    /* renamed from: b */
    public final ConcurrentHashMap f65832b;

    public C22189y(Function2 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f65831a = compute;
        this.f65832b = new ConcurrentHashMap();
    }

    @Override // ua0.InterfaceC22191y1
    /* renamed from: a */
    public Object mo70649a(KClass key, List types) {
        Object objM74317constructorimpl;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(types, "types");
        ConcurrentHashMap concurrentHashMap = this.f65832b;
        Class javaClass = JvmClassMappingKt.getJavaClass(key);
        Object c22187x1 = concurrentHashMap.get(javaClass);
        if (c22187x1 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (c22187x1 = new C22187x1()))) != null) {
            c22187x1 = objPutIfAbsent;
        }
        C22187x1 c22187x12 = (C22187x1) c22187x1;
        List list = types;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C22186x0((KType) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = c22187x12.f65827a;
        Object obj = concurrentHashMap2.get(arrayList);
        if (obj == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl((InterfaceC20417b) this.f65831a.invoke(key, types));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            Result resultM74316boximpl = Result.m74316boximpl(objM74317constructorimpl);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList, resultM74316boximpl);
            obj = objPutIfAbsent2 == null ? resultM74316boximpl : objPutIfAbsent2;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return ((Result) obj).getValue();
    }
}
