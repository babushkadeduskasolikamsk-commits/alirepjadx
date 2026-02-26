package p186ef;

import com.alibaba.fastjson.JSON;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ef.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14229b {
    /* renamed from: a */
    public static final Object m50292a(Object obj) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(m50293b(JSON.parseObject(String.valueOf(obj))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return Result.m74320exceptionOrNullimpl(objM74317constructorimpl) == null ? objM74317constructorimpl : obj;
    }

    /* renamed from: b */
    public static final Object m50293b(Object obj) {
        if (!(obj instanceof Map)) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Pair pairM57998to = TuplesKt.m57998to(entry.getKey(), m50292a(entry.getValue()));
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* renamed from: c */
    public static final String m50294c(Map map) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object objM50293b = m50293b(map);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(JSON.toJSON(objM50293b));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        if (objM74317constructorimpl == null) {
            return null;
        }
        return objM74317constructorimpl.toString();
    }
}
