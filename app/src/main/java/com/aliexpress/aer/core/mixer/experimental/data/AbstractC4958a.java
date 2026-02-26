package com.aliexpress.aer.core.mixer.experimental.data;

import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.data.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4958a {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final Map m20533a(Bundle bundle) {
        String strM74317constructorimpl;
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString("preloaded");
        if (string != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                strM74317constructorimpl = Result.m74317constructorimpl(URLDecoder.decode(string, Constants.ENCODING));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                strM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (!Result.m74323isFailureimpl(strM74317constructorimpl)) {
                string = strM74317constructorimpl;
            }
            try {
                objM74317constructorimpl = Result.m74317constructorimpl(JSON.parseObject(string));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            Map mapEmptyMap = (JSONObject) objM74317constructorimpl;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if (mapEmptyMap != null) {
                return mapEmptyMap;
            }
        }
        return MapsKt.emptyMap();
    }
}
