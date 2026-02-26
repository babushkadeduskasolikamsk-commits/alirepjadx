package cf;

import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.analytics.C4778i;
import com.aliexpress.aer.core.analytics.C4824o;
import com.aliexpress.aer.core.analytics.C4825p;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p623te.C21850b;
import p645ue.AbstractC22211b;

/* renamed from: cf.a */
/* loaded from: classes.dex */
public final class C3675a {

    /* renamed from: e */
    public static final a f12542e = new a(null);

    /* renamed from: a */
    public final String f12543a;

    /* renamed from: b */
    public final String f12544b;

    /* renamed from: c */
    public final String f12545c;

    /* renamed from: d */
    public final Map f12546d;

    /* renamed from: cf.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ C3675a m15899b(a aVar, String str, String str2, String str3, Map map, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str2 = "0";
            }
            if ((i11 & 4) != 0) {
                str3 = "0";
            }
            if ((i11 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return aVar.m15901a(str, str2, str3, map);
        }

        /* renamed from: e */
        public static /* synthetic */ C3675a m15900e(a aVar, String str, String str2, String str3, Map map, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str2 = "0";
            }
            if ((i11 & 4) != 0) {
                str3 = "0";
            }
            if ((i11 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return aVar.m15903d(str, str2, str3, map);
        }

        /* renamed from: a */
        public final C3675a m15901a(String eventName, String spmC, String spmD, Map params) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(spmC, "spmC");
            Intrinsics.checkNotNullParameter(spmD, "spmD");
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                Result.Companion companion = Result.INSTANCE;
                C4825p c4825p = C4825p.f17293a;
                String strM20160n = c4825p.m20160n(params);
                String strM20163q = c4825p.m20163q(params, spmC, spmD);
                Map mutableMap = MapsKt.toMutableMap(params);
                if (AbstractC22211b.m70843b(mutableMap, "spm-cnt") == null) {
                    mutableMap.put("spm-cnt", strM20163q);
                }
                if (AbstractC22211b.m70843b(mutableMap, "ae_page_type") == null) {
                    mutableMap.put("ae_page_type", c4825p.m20165t(params));
                }
                if (AbstractC22211b.m70843b(mutableMap, "ae_page_area") == null) {
                    mutableMap.put("ae_page_area", spmC);
                }
                mutableMap.put(DictionaryKeys.V2_PAGENAME, c4825p.m20159m(params));
                AbstractC22211b.m70844c(mutableMap, C4778i.f17180a.m19973a());
                C4824o c4824o = C4824o.f17287a;
                mutableMap.putAll(c4824o.m20139l());
                mutableMap.putAll(c4824o.m20145r());
                return new C3675a(c4825p.m20152d(eventName, strM20160n, "Click", params), c4825p.m20153f("2101", params), strM20160n, mutableMap);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
                if (thM74320exceptionOrNullimpl != null) {
                    C21850b.m69822f(C21850b.f64903a, thM74320exceptionOrNullimpl, null, 2, null);
                    objM74317constructorimpl = null;
                }
                return (C3675a) objM74317constructorimpl;
            }
        }

        /* renamed from: c */
        public final C3675a m15902c(String eventName, Map params) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(params, "params");
            Object obj = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                C4825p c4825p = C4825p.f17293a;
                String strM20160n = c4825p.m20160n(params);
                String strM20148r = C4825p.m20148r(c4825p, params, null, null, 6, null);
                String strM20147g = C4825p.m20147g(c4825p, null, params, 1, null);
                Map mutableMap = MapsKt.toMutableMap(params);
                if (AbstractC22211b.m70843b(mutableMap, "spm-cnt") == null) {
                    mutableMap.put("spm-cnt", strM20148r);
                }
                mutableMap.put(DictionaryKeys.V2_PAGENAME, c4825p.m20159m(params));
                AbstractC22211b.m70844c(mutableMap, C4778i.f17180a.m19973a());
                C4824o c4824o = C4824o.f17287a;
                mutableMap.putAll(c4824o.m20139l());
                mutableMap.putAll(c4824o.m20145r());
                return new C3675a(C4825p.m20146e(c4825p, eventName, strM20160n, null, params, 4, null), strM20147g, strM20160n, mutableMap);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
                if (thM74320exceptionOrNullimpl == null) {
                    obj = objM74317constructorimpl;
                } else {
                    C21850b.m69822f(C21850b.f64903a, thM74320exceptionOrNullimpl, null, 2, null);
                }
                return (C3675a) obj;
            }
        }

        /* renamed from: d */
        public final C3675a m15903d(String eventName, String spmC, String spmD, Map params) {
            Object objM74317constructorimpl;
            Object objM74317constructorimpl2;
            Unit unit;
            Map mutableMap;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(spmC, "spmC");
            Intrinsics.checkNotNullParameter(spmD, "spmD");
            Intrinsics.checkNotNullParameter(params, "params");
            Object obj = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                C4825p c4825p = C4825p.f17293a;
                String strM20160n = c4825p.m20160n(params);
                String strM20163q = c4825p.m20163q(params, spmC, spmD);
                Map mutableMap2 = MapsKt.toMutableMap(params);
                if (AbstractC22211b.m70843b(mutableMap2, "exp_page") == null) {
                    mutableMap2.put("exp_page", c4825p.m20165t(params));
                }
                if (AbstractC22211b.m70843b(mutableMap2, "exp_page_area") == null) {
                    mutableMap2.put("exp_page_area", spmC);
                }
                mutableMap2.put(DictionaryKeys.V2_PAGENAME, c4825p.m20159m(params));
                AbstractC22211b.m70844c(mutableMap2, C4778i.f17180a.m19973a());
                try {
                    Object obj2 = mutableMap2.get("exposure");
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map == null || (mutableMap = MapsKt.toMutableMap(map)) == null) {
                        unit = null;
                    } else {
                        if (mutableMap.get("spm-cnt") == null) {
                            mutableMap.put("spm-cnt", strM20163q);
                        }
                        mutableMap2.put("exposure", JSON.toJSONString(mutableMap));
                        mutableMap2.put("spm-cnt", strM20163q);
                        unit = Unit.INSTANCE;
                    }
                    objM74317constructorimpl2 = Result.m74317constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl2 = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m74323isFailureimpl(objM74317constructorimpl2)) {
                    objM74317constructorimpl2 = null;
                }
                if (((Unit) objM74317constructorimpl2) == null) {
                    String strM70843b = AbstractC22211b.m70843b(mutableMap2, "exposure");
                    if (strM70843b != null) {
                        StringsKt.contains$default((CharSequence) strM70843b, (CharSequence) "spm-cnt", false, 2, (Object) null);
                    } else {
                        mutableMap2.put("spm-cnt", strM20163q);
                    }
                }
                C4824o c4824o = C4824o.f17287a;
                mutableMap2.putAll(c4824o.m20139l());
                mutableMap2.putAll(c4824o.m20145r());
                C4825p c4825p2 = C4825p.f17293a;
                objM74317constructorimpl = Result.m74317constructorimpl(new C3675a(c4825p2.m20152d(eventName, strM20160n, "Exposure", params), c4825p2.m20153f("2201", params), strM20160n, mutableMap2));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
            if (thM74320exceptionOrNullimpl == null) {
                obj = objM74317constructorimpl;
            } else {
                C21850b.m69822f(C21850b.f64903a, thM74320exceptionOrNullimpl, null, 2, null);
            }
            return (C3675a) obj;
        }

        public a() {
        }
    }

    public C3675a(String name, String type, String pageName, Map params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f12543a = name;
        this.f12544b = type;
        this.f12545c = pageName;
        this.f12546d = params;
    }

    /* renamed from: a */
    public final String m15895a() {
        return this.f12543a;
    }

    /* renamed from: b */
    public final String m15896b() {
        return this.f12545c;
    }

    /* renamed from: c */
    public final Map m15897c() {
        return this.f12546d;
    }

    /* renamed from: d */
    public final String m15898d() {
        return this.f12544b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3675a)) {
            return false;
        }
        C3675a c3675a = (C3675a) obj;
        return Intrinsics.areEqual(this.f12543a, c3675a.f12543a) && Intrinsics.areEqual(this.f12544b, c3675a.f12544b) && Intrinsics.areEqual(this.f12545c, c3675a.f12545c) && Intrinsics.areEqual(this.f12546d, c3675a.f12546d);
    }

    public int hashCode() {
        return (((((this.f12543a.hashCode() * 31) + this.f12544b.hashCode()) * 31) + this.f12545c.hashCode()) * 31) + this.f12546d.hashCode();
    }

    public String toString() {
        return "UTAnalyticsEvent(name=" + this.f12543a + ", type=" + this.f12544b + ", pageName=" + this.f12545c + ", params=" + this.f12546d + ")";
    }
}
