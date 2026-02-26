package ru.mail.libverify.api;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import gh0.AbstractC14873u;
import gh0.C14855c;
import hh0.AbstractC15131a;
import hh0.InterfaceC15133c;
import ih0.InterfaceC15398a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mail.libverify.p582o0.InterfaceC21219c;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.utils.C21282a;

/* renamed from: ru.mail.libverify.api.r */
/* loaded from: classes6.dex */
public final class C21097r extends AbstractC14873u {

    /* renamed from: e */
    public final InterfaceC21267y f62656e;

    public C21097r(Context context, InterfaceC21267y interfaceC21267y, InterfaceC15398a interfaceC15398a, C14855c.a aVar, InterfaceC15133c interfaceC15133c) {
        super(context, interfaceC15398a, aVar, interfaceC15133c);
        this.f62656e = interfaceC21267y;
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: b */
    public final InterfaceC21219c mo67729b(String str, Network network, boolean z11) {
        if (z11) {
            try {
                str = m67731j(m67730i(str));
            } catch (Exception e11) {
                AbstractC15131a.m52860i("VerifyNetworkManager", e11, "failed to replace token in url %s", str);
            }
        }
        m52155h();
        return C21282a.m68382b(str, null, network);
    }

    /* renamed from: i */
    public final String m67730i(String str) {
        Map<String, String> apiEndpoints = this.f62656e.getApiEndpoints();
        if (!apiEndpoints.isEmpty()) {
            for (Map.Entry<String, String> entry : apiEndpoints.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    str = str.replace(entry.getKey(), entry.getValue());
                }
            }
        }
        return str;
    }

    /* renamed from: j */
    public final String m67731j(String str) {
        URL url;
        int port;
        String apiProxyDomain = this.f62656e.getApiProxyDomain();
        if (TextUtils.isEmpty(apiProxyDomain) || str == null || apiProxyDomain == null) {
            return str;
        }
        try {
            URL url2 = new URL(str);
            int i11 = -1;
            if (StringsKt.indexOf$default((CharSequence) apiProxyDomain, StringUtils.PROCESS_POSTFIX_DELIMITER, 0, false, 6, (Object) null) != -1) {
                try {
                    url = new URL("http://".concat(apiProxyDomain));
                } catch (MalformedURLException e11) {
                    e11.printStackTrace();
                    url = null;
                }
                apiProxyDomain = url.getHost();
                port = url.getPort();
            } else {
                port = -1;
            }
            boolean zAreEqual = Intrinsics.areEqual(url2.getProtocol(), "https");
            if ((port != 443 || !zAreEqual) && (port != 80 || zAreEqual)) {
                i11 = port;
            }
            return new URL(url2.getProtocol(), apiProxyDomain, i11, url2.getFile()).toString();
        } catch (MalformedURLException unused) {
            throw new RuntimeException("Couldn't replace host in url, originalUrl=" + str + ", newHost=" + apiProxyDomain);
        }
    }
}
