package p458oe;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import s30.C21415i;

/* renamed from: oe.d */
/* loaded from: classes.dex */
public abstract class AbstractC19642d {
    /* renamed from: a */
    public static final void m62731a(AdjustEvent adjustEvent, Map parameters) {
        Intrinsics.checkNotNullParameter(adjustEvent, "<this>");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        for (Map.Entry entry : parameters.entrySet()) {
            adjustEvent.addCallbackParameter((String) entry.getKey(), (String) entry.getValue());
            adjustEvent.addPartnerParameter((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: b */
    public static final Object m62732b(AdjustEvent adjustEvent) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(adjustEvent, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (C17759a.m57864t()) {
                Adjust.trackEvent(adjustEvent);
            }
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            C21415i.m68740b().m68743e(thM74320exceptionOrNullimpl);
        }
        return objM74317constructorimpl;
    }
}
