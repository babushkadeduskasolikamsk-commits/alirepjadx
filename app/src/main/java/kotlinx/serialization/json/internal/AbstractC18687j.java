package kotlinx.serialization.json.internal;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: kotlinx.serialization.json.internal.j */
/* loaded from: classes3.dex */
public abstract class AbstractC18687j {

    /* renamed from: a */
    public static final int f54222a;

    static {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            objM74317constructorimpl = Result.m74317constructorimpl(StringsKt.toIntOrNull(property));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        Integer num = (Integer) objM74317constructorimpl;
        f54222a = num != null ? num.intValue() : UCCore.VERIFY_POLICY_WITH_SHA1;
    }
}
