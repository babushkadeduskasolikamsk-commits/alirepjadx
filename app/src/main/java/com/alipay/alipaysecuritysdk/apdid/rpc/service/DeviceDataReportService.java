package com.alipay.alipaysecuritysdk.apdid.rpc.service;

import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportRequest;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportResult;
import com.alipay.p110c.p111a.p112a.p113a.InterfaceC8292a;

/* loaded from: classes.dex */
public interface DeviceDataReportService {
    @InterfaceC8292a(m31176a = "alipay.security.deviceFingerPrint.dynamicData.report")
    ReportResult reportDynamicData(ReportRequest reportRequest);

    @InterfaceC8292a(m31176a = "alipay.security.deviceFingerPrint.staticData.report.v2")
    ReportResult reportStaticData(ReportRequest reportRequest);
}
