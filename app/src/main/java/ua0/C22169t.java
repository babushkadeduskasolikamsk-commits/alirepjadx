package ua0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import p315j$.util.concurrent.ConcurrentHashMap;
import qa0.InterfaceC20417b;

/* renamed from: ua0.t */
/* loaded from: classes3.dex */
public final class C22169t implements InterfaceC22191y1 {

    /* renamed from: a */
    public final Function2 f65801a;

    /* renamed from: b */
    public final C22173u f65802b;

    /* renamed from: ua0.t$a */
    public static final class a implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new C22187x1();
        }
    }

    public C22169t(Function2 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f65801a = compute;
        this.f65802b = new C22173u();
    }

    @Override // ua0.InterfaceC22191y1
    /* renamed from: a */
    public Object mo70649a(KClass key, List types) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(types, "types");
        Object obj = this.f65802b.get(JvmClassMappingKt.getJavaClass(key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C22133l1 c22133l1 = (C22133l1) obj;
        Object objM70574a = c22133l1.f65752a.get();
        if (objM70574a == null) {
            objM70574a = c22133l1.m70574a(new a());
        }
        C22187x1 c22187x1 = (C22187x1) objM70574a;
        List list = types;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C22186x0((KType) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c22187x1.f65827a;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl((InterfaceC20417b) this.f65801a.invoke(key, types));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            Result resultM74316boximpl = Result.m74316boximpl(objM74317constructorimpl);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, resultM74316boximpl);
            obj2 = objPutIfAbsent == null ? resultM74316boximpl : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrPut(...)");
        return ((Result) obj2).getValue();
    }
}
