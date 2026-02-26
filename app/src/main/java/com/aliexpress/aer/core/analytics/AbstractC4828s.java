package com.aliexpress.aer.core.analytics;

import com.taobao.accs.flowcontrol.FlowControl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.analytics.s */
/* loaded from: classes.dex */
public abstract class AbstractC4828s {

    /* renamed from: b */
    public static final a f17297b = new a(null);

    /* renamed from: a */
    public final Map f17298a = MapsKt.emptyMap();

    /* renamed from: com.aliexpress.aer.core.analytics.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final Map m20170a(String key, Map parameters) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Map mapMo19670c = mo19670c();
        if (mapMo19670c != null) {
            List list = (List) mapMo19670c.get(FlowControl.SERVICE_ALL);
            if (list != null) {
                m20171b(list, parameters, mapCreateMapBuilder);
            }
            List list2 = (List) mapMo19670c.get(key);
            if (list2 != null) {
                m20171b(list2, parameters, mapCreateMapBuilder);
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: b */
    public final void m20171b(List list, Map map, Map map2) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        Object obj;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParameterExtractorConfig parameterExtractorConfig = (ParameterExtractorConfig) it.next();
            Iterator it2 = StringsKt.split$default((CharSequence) parameterExtractorConfig.getSource(), new char[]{'.'}, false, 0, 6, (Object) null).iterator();
            Object objM20172d = map;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str = (String) it2.next();
                Map map3 = objM20172d instanceof Map ? (Map) objM20172d : null;
                objM20172d = (map3 == null || (obj = map3.get(str)) == null) ? m20172d(objM20172d, str) : obj;
            }
            String regex = parameterExtractorConfig.getRegex();
            if (regex != null) {
                String str2 = objM20172d instanceof String ? (String) objM20172d : null;
                objM20172d = (str2 == null || (matchResultFind$default = Regex.find$default(new Regex(regex), str2, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : groupValues.get(1);
            }
            if (objM20172d == null) {
                objM20172d = parameterExtractorConfig.getDefault();
            }
            if (objM20172d != null) {
                map2.put(parameterExtractorConfig.getTarget(), objM20172d);
            }
        }
    }

    /* renamed from: c */
    public abstract Map mo19670c();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20172d(java.lang.Object r4, java.lang.String r5) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L8
            java.util.List r4 = (java.util.List) r4
            goto L9
        L8:
            r4 = r1
        L9:
            if (r4 == 0) goto L38
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r4.next()
            boolean r2 = r0 instanceof kotlin.Pair
            if (r2 == 0) goto L22
            kotlin.Pair r0 = (kotlin.Pair) r0
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 != 0) goto L27
        L25:
            r0 = r1
            goto L35
        L27:
            java.lang.Object r2 = r0.component1()
            java.lang.Object r0 = r0.component2()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r2 == 0) goto L25
        L35:
            if (r0 == 0) goto L11
            return r0
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.AbstractC4828s.m20172d(java.lang.Object, java.lang.String):java.lang.Object");
    }
}
