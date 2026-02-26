package com.aliexpress.app.init.navPreProcessor;

import android.content.Context;
import android.net.Uri;
import bi.C3407e;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.utils.C5291c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p317j0.InterfaceC17370c;
import p469oq.InterfaceC19843a;
import s30.C21413g;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class ChannelsPreProcessor implements InterfaceC19843a {

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/app/init/navPreProcessor/ChannelsPreProcessor$OldChannelUrlException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class OldChannelUrlException extends Exception {
    }

    @Override // p469oq.InterfaceC19843a
    /* renamed from: a */
    public String mo29178a(Context context, InterfaceC17370c interfaceC17370c, String url) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Uri uriM29182e = m29182e(uri);
        if (uriM29182e != null && (string = uriM29182e.toString()) != null) {
            return string;
        }
        Uri uriM29183f = m29183f(uri);
        if (uriM29183f != null) {
            return uriM29183f.toString();
        }
        return null;
    }

    /* renamed from: b */
    public final Uri m29179b(Uri uri, String str) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("aecmd").authority(str);
        for (String str2 : uri.getQueryParameterNames()) {
            builderAuthority.appendQueryParameter(str2, uri.getQueryParameter(str2));
        }
        Uri uriBuild = builderAuthority.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* renamed from: c */
    public final String m29180c(String str, String str2) throws JSONException {
        try {
            try {
                String string = new JSONObject(str).getString("path_to_replace");
                Intrinsics.checkNotNull(string);
                return string;
            } catch (JSONException unused) {
                String string2 = new JSONObject(str2).getString("path_to_replace");
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: d */
    public final boolean m29181d(String str, C3407e c3407e) {
        String strM15248e;
        String strM15249f = c3407e.m15249f();
        if (strM15249f == null || (strM15248e = c3407e.m15248e()) == null) {
            return false;
        }
        return Intrinsics.areEqual(m29180c(strM15249f, strM15248e), str);
    }

    /* renamed from: e */
    public final Uri m29182e(Uri uri) {
        String path = uri.getPath();
        String strM15249f = C5291c.m21526i().m15249f();
        if (strM15249f == null || !StringsKt.startsWith$default(strM15249f, AgooConstants.MESSAGE_LOCAL, false, 2, (Object) null) || !m29181d(path, C5291c.m21525h())) {
            return null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m29184g(string, "flashdeal");
        return m29179b(uri, "flashdeal");
    }

    /* renamed from: f */
    public final Uri m29183f(Uri uri) {
        String path = uri.getPath();
        if (!m29181d(path, C5291c.m21523f()) && !m29181d(path, C5291c.m21524g())) {
            return null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m29184g(string, "1pnn");
        return m29179b(uri, "1pnn");
    }

    /* renamed from: g */
    public final void m29184g(String str, String str2) {
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20317e(c21415iM68740b, new OldChannelUrlException(), new C21413g.a().m68738c("channelUrl", str).m68738c("channel", str2).m68737b());
    }
}
