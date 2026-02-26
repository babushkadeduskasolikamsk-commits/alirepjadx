package com.alibaba.aliexpress.masonry.track;

import java.util.Stack;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: com.alibaba.aliexpress.masonry.track.f */
/* loaded from: classes.dex */
public abstract class AbstractC4087f {
    /* renamed from: a */
    public static final Object m17173a(Stack stack) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((stack == null || !(stack.isEmpty() ^ true)) ? null : stack.lastElement());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            return null;
        }
        return objM74317constructorimpl;
    }

    /* renamed from: b */
    public static final Object m17174b(Stack stack) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((stack == null || !(stack.isEmpty() ^ true)) ? null : stack.peek());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            return null;
        }
        return objM74317constructorimpl;
    }
}
