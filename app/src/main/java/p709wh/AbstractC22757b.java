package p709wh;

import android.util.Log;
import com.aliexpress.aer.core.remote.config.core.RemoteConfigException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p676vh.InterfaceC22506g;
import qa0.InterfaceC20416a;
import s30.C21415i;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: wh.b */
/* loaded from: classes.dex */
public abstract class AbstractC22757b {

    /* renamed from: a */
    public static final AbstractC22443a f67612a = AbstractC22465t.m71739b(null, new Function1() { // from class: wh.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractC22757b.m72412c((C22449d) obj);
        }
    }, 1, null);

    /* renamed from: b */
    public static final Object m72411b(InterfaceC22506g interfaceC22506g, String key, InterfaceC20416a strategy) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(interfaceC22506g, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        String string = interfaceC22506g.getString(key, null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(f67612a.mo65389c(strategy, string));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl == null) {
            return objM74317constructorimpl;
        }
        m72413d(new RemoteConfigException("json.decodeFromString failed, config_name = " + key, thM74320exceptionOrNullimpl));
        return null;
    }

    /* renamed from: c */
    public static final Unit m72412c(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    /* renamed from: d */
    public static final void m72413d(Exception exc) {
        Log.e("RemoteConfig", exc.getMessage(), exc);
        C21415i.m68740b().m68743e(exc);
    }
}
