package com.p130vk.api.sdk.internal;

import android.net.Uri;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p130vk.api.sdk.utils.AbstractC13369f;
import com.p130vk.api.sdk.utils.InterfaceC13367d;
import com.p130vk.api.sdk.utils.VKUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class QueryStringGenerator {

    /* renamed from: b */
    public static final /* synthetic */ KProperty[] f39677b = {Reflection.property1(new PropertyReference1Impl(QueryStringGenerator.class, "strBuilder", "getStrBuilder()Ljava/lang/StringBuilder;", 0))};

    /* renamed from: a */
    public static final QueryStringGenerator f39676a = new QueryStringGenerator();

    /* renamed from: c */
    public static final InterfaceC13367d f39678c = AbstractC13369f.m47791a(new Function0<StringBuilder>() { // from class: com.vk.api.sdk.internal.QueryStringGenerator$strBuilder$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final StringBuilder invoke() {
            return new StringBuilder();
        }
    });

    /* renamed from: b */
    public static /* synthetic */ String m47539b(QueryStringGenerator queryStringGenerator, String str, Map map, String str2, String str3, String str4, int i11, Map map2, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str3 = null;
        }
        if ((i12 & 16) != 0) {
            str4 = null;
        }
        if ((i12 & 32) != 0) {
            i11 = 0;
        }
        if ((i12 & 64) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return queryStringGenerator.m47540a(str, map, str2, str3, str4, i11, map2);
    }

    /* renamed from: a */
    public final String m47540a(String path, Map args, String version, String str, String str2, int i11, Map arrayArgs) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(arrayArgs, "arrayArgs");
        Map mutableMap = MapsKt.toMutableMap(args);
        mutableMap.put(MtopJSBridge.MtopJSParam.f38572V, version);
        mutableMap.put("https", "1");
        if (str != null && str.length() != 0) {
            mutableMap.put(InsAccessToken.ACCESS_TOKEN, str);
        } else if (i11 != 0) {
            mutableMap.put("api_id", String.valueOf(i11));
        }
        return m47542d(path, mutableMap, str2, arrayArgs);
    }

    /* renamed from: c */
    public final String m47541c(String methodName, Map methodArgs, String methodVersion, String str, String str2, int i11) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodArgs, "methodArgs");
        Intrinsics.checkNotNullParameter(methodVersion, "methodVersion");
        return m47539b(this, Intrinsics.stringPlus("/method/", methodName), methodArgs, methodVersion, str, str2, i11, null, 64, null);
    }

    /* renamed from: d */
    public final String m47542d(String path, Map args, String str, Map arrayArgs) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(arrayArgs, "arrayArgs");
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry entry : args.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "sig")) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Map.Entry entry2 : arrayArgs.entrySet()) {
            String str2 = (String) entry2.getKey();
            Iterator it = ((List) entry2.getValue()).iterator();
            while (it.hasNext()) {
                builder.appendQueryParameter(Intrinsics.stringPlus(str2, "[]"), (String) it.next());
            }
        }
        Uri uriBuild = builder.build();
        if (str == null || str.length() == 0) {
            String encodedQuery = uriBuild.getEncodedQuery();
            return encodedQuery == null ? "" : encodedQuery;
        }
        String query = uriBuild.getQuery();
        m47543e().setLength(0);
        StringBuilder sbM47543e = m47543e();
        sbM47543e.append(path);
        sbM47543e.append('?');
        if (query != null && !StringsKt.isBlank(query)) {
            m47543e().append(query);
        }
        m47543e().append(str);
        String string = m47543e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "strBuilder.toString()");
        String encodedQuery2 = uriBuild.buildUpon().appendQueryParameter("sig", VKUtils.MD5.m47770a(string)).build().getEncodedQuery();
        return encodedQuery2 == null ? "" : encodedQuery2;
    }

    /* renamed from: e */
    public final StringBuilder m47543e() {
        return (StringBuilder) f39678c.getValue(this, f39677b[0]);
    }
}
