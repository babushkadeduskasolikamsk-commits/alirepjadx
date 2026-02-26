package tf;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tf.b */
/* loaded from: classes.dex */
public abstract class AbstractC21854b {
    /* renamed from: a */
    public static final Object m69834a(JSONObject jSONObject, Class clazz, Object obj) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(JSON.parseObject(jSONObject.toString(), clazz));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return Result.m74323isFailureimpl(objM74317constructorimpl) ? obj : objM74317constructorimpl;
    }

    /* renamed from: b */
    public static final Object m69835b(JSONObject jSONObject, Class clazz) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return m69834a(jSONObject, clazz, null);
    }
}
