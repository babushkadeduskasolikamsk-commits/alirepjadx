package com.alipay.alipaysecuritysdk.apdid.rpc.p099a;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.rpc.InterfaceC8246a;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a.C8249a;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a.C8250b;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportRequest;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportResult;
import com.alipay.alipaysecuritysdk.apdid.rpc.service.DeviceDataReportService;
import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import com.alipay.p087a.p088a.p089a.p090a.C8198d;
import com.alipay.p087a.p088a.p089a.p090a.C8217w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.rpc.a.a */
/* loaded from: classes.dex */
public final class C8247a implements InterfaceC8246a {

    /* renamed from: a */
    DeviceDataReportService f25366a;

    /* renamed from: b */
    ReportResult f25367b = null;

    public C8247a(Context context, String str, List<Header> list) {
        this.f25366a = null;
        C8217w c8217w = new C8217w();
        c8217w.f25317a = str;
        c8217w.f25319c = false;
        c8217w.f25318b = list;
        this.f25366a = (DeviceDataReportService) new C8198d(context).mo30901a(DeviceDataReportService.class, c8217w);
    }

    @Override // com.alipay.alipaysecuritysdk.apdid.rpc.InterfaceC8246a
    /* renamed from: a */
    public final C8250b mo31014a(C8249a c8249a) throws Exception {
        if (c8249a == null) {
            throw new Exception("input apdid request is null");
        }
        final ReportRequest reportRequest = new ReportRequest();
        reportRequest.version = c8249a.f25378i;
        reportRequest.f25390os = C8267e.m31134e(c8249a.f25370a);
        reportRequest.apdid = C8267e.m31134e(c8249a.f25371b);
        reportRequest.pubApdid = c8249a.f25375f;
        reportRequest.priApdid = c8249a.f25376g;
        reportRequest.token = C8267e.m31134e(c8249a.f25372c);
        reportRequest.umidToken = C8267e.m31134e(c8249a.f25373d);
        reportRequest.lastTime = c8249a.f25377h;
        Map<String, String> map = c8249a.f25379j;
        if (map == null) {
            map = new HashMap<>();
        }
        reportRequest.dataMap = map;
        reportRequest.bizData = c8249a.f25380k;
        reportRequest.dynamicKey = c8249a.f25374e;
        if (this.f25366a != null) {
            C8268f.m31135a().m31137b(new Runnable() { // from class: com.alipay.alipaysecuritysdk.apdid.rpc.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C8247a c8247a = C8247a.this;
                        c8247a.f25367b = c8247a.f25366a.reportStaticData(reportRequest);
                    } catch (Throwable th2) {
                        C8247a.this.f25367b = new ReportResult();
                        ReportResult reportResult = C8247a.this.f25367b;
                        reportResult.success = false;
                        reportResult.resultCode = "update static data error:" + th2.getMessage();
                        C8255a.m31033a("rpc_request", "failed", th2.getMessage());
                        C8256b.m31039a("SEC_SDK-apdid", th2);
                    }
                }
            });
            for (int i11 = 600000; this.f25367b == null && i11 >= 0; i11 -= 50) {
                Thread.sleep(50L);
            }
        }
        ReportResult reportResult = this.f25367b;
        C8250b c8250b = new C8250b();
        if (reportResult == null) {
            C8256b.m31040b("SEC_SDK-apdid", "convert ReportResult failed, result isn null");
            return null;
        }
        c8250b.f25381a = reportResult.success;
        c8250b.f25382b = reportResult.resultCode;
        c8250b.f25383c = C8267e.m31134e(reportResult.apdid);
        c8250b.f25384d = C8267e.m31134e(reportResult.token);
        c8250b.f25385e = C8267e.m31134e(reportResult.currentTime);
        String str = reportResult.bugTrackSwitch;
        if (!C8267e.m31133d(str) || str.length() <= 0) {
            c8250b.f25387g = "0";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str.charAt(0));
            c8250b.f25387g = sb2.toString();
        }
        c8250b.f25388h = C8267e.m31134e(reportResult.dynamicKey);
        c8250b.f25389i = reportResult.resultData;
        return c8250b;
    }
}
