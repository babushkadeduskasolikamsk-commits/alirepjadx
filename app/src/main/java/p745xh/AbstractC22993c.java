package p745xh;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.remote.config.core.RemoteConfigException;
import com.google.firebase.remoteconfig.C12254k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;
import p315j$.util.concurrent.ConcurrentHashMap;
import p676vh.AbstractC22500a;
import qa0.InterfaceC20416a;
import s30.C21415i;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: xh.c */
/* loaded from: classes.dex */
public abstract class AbstractC22993c extends AbstractC22500a {

    /* renamed from: g */
    public static final a f68270g = new a(null);

    /* renamed from: c */
    public final AbstractC22443a f68271c = AbstractC22465t.m71739b(null, new Function1() { // from class: xh.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractC22993c.m72847o((C22449d) obj);
        }
    }, 1, null);

    /* renamed from: d */
    public final JSONObject f68272d = new JSONObject();

    /* renamed from: e */
    public final ConcurrentHashMap f68273e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Map f68274f = new LinkedHashMap();

    /* renamed from: xh.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: o */
    public static final Unit m72847o(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public final void m72848g() {
        this.f68273e.clear();
        this.f68274f.clear();
    }

    @Override // p676vh.InterfaceC22506g
    public String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set setM44292p = mo72851j().m44292p(key);
        Intrinsics.checkNotNullExpressionValue(setM44292p, "getKeysByPrefix(...)");
        if (AbstractC14982b.m52392a(setM44292p) && setM44292p.isEmpty()) {
            return str;
        }
        Iterator it = setM44292p.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), key)) {
                return m72855n(key);
            }
        }
        return str;
    }

    /* renamed from: h */
    public final void m72849h(Set keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.f68273e.remove(str);
            this.f68274f.remove(str);
        }
    }

    /* renamed from: i */
    public final boolean m72850i(String key, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JSONObject jSONObjectM72853l = m72853l(key);
            if (jSONObjectM72853l == null) {
                return z11;
            }
            String string = jSONObjectM72853l.getString("android_enabled");
            if (string != null) {
                return Boolean.parseBoolean(string);
            }
            Boolean bool = jSONObjectM72853l.getBoolean("android_enabled");
            Intrinsics.checkNotNullExpressionValue(bool, "getBoolean(...)");
            return bool.booleanValue();
        } catch (Exception e11) {
            m72856p(new RemoteConfigException("JSON parse failed, config_name = " + key + ", key = android_enabled", e11));
            return z11;
        }
    }

    /* renamed from: j */
    public abstract C12254k mo72851j();

    /* renamed from: k */
    public final AbstractC22443a m72852k() {
        return this.f68271c;
    }

    /* renamed from: l */
    public final JSONObject m72853l(String key) {
        JSONObject object;
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = (JSONObject) this.f68273e.get(key);
        if (jSONObject != null) {
            return m72857q(jSONObject);
        }
        synchronized (this) {
            JSONObject jSONObject2 = (JSONObject) this.f68273e.get(key);
            if (jSONObject2 != null) {
                return m72857q(jSONObject2);
            }
            try {
                object = JSON.parseObject(mo72851j().m44294r(key));
                if (object == null) {
                    object = this.f68272d;
                }
            } catch (Exception e11) {
                m72856p(new RemoteConfigException("JSON parse failed, config_name = " + key, e11));
                object = this.f68272d;
            }
            this.f68273e.put(key, object);
            return m72857q(object);
        }
    }

    /* renamed from: m */
    public final Object m72854m(String key, Class clazz, InterfaceC20416a strategy) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Object obj = this.f68274f.get(key);
        if (obj != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                return clazz.cast(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m74323isFailureimpl(Result.m74317constructorimpl(ResultKt.createFailure(th2)));
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(this.f68271c.mo65389c(strategy, m72855n(key)));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            m72856p(new RemoteConfigException("json.decodeFromString failed, config_name = " + key, thM74320exceptionOrNullimpl));
            objM74317constructorimpl = null;
        }
        this.f68274f.put(key, objM74317constructorimpl);
        return objM74317constructorimpl;
    }

    /* renamed from: n */
    public final String m72855n(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strM44294r = mo72851j().m44294r(key);
        Intrinsics.checkNotNullExpressionValue(strM44294r, "getString(...)");
        return strM44294r;
    }

    /* renamed from: p */
    public final void m72856p(Exception exc) {
        Log.e("FirebaseConfigAccessor", exc.getMessage(), exc);
        C21415i.m68740b().m68743e(exc);
    }

    /* renamed from: q */
    public final JSONObject m72857q(JSONObject jSONObject) {
        if (jSONObject != this.f68272d) {
            return jSONObject;
        }
        return null;
    }
}
