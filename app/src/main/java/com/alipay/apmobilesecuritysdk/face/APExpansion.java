package com.alipay.apmobilesecuritysdk.face;

import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.util.Map;

/* loaded from: classes4.dex */
public class APExpansion {
    private static ExpansionForEvent mExpansionForEvent;
    private static ExpansionForLog mExpansionForLog;

    public interface ExpansionForEvent {
        /* renamed from: on */
        void m31175on(String str, String str2, String str3, Map<String, String> map);
    }

    public interface ExpansionForLog {
        void print(String str, String str2);
    }

    public static void registerLog(ExpansionForLog expansionForLog, ExpansionForEvent expansionForEvent) {
        mExpansionForLog = expansionForLog;
        C8256b.f25394a = new C8256b.a() { // from class: com.alipay.apmobilesecuritysdk.face.APExpansion.1
            @Override // com.alipay.alipaysecuritysdk.common.p103c.C8256b.a
            public final void print(String str, String str2) {
                try {
                    APExpansion.mExpansionForLog.print(str, str2);
                } catch (Throwable th2) {
                    C8256b.m31039a("SEC_SDK-apdid", th2);
                }
            }
        };
        mExpansionForEvent = expansionForEvent;
        C8255a.f25393a = new C8255a.a() { // from class: com.alipay.apmobilesecuritysdk.face.APExpansion.2
            @Override // com.alipay.alipaysecuritysdk.common.p103c.C8255a.a
            /* renamed from: on */
            public final void mo31034on(String str, String str2, String str3, Map<String, String> map) {
                try {
                    APExpansion.mExpansionForEvent.m31175on(str, str2, str3, map);
                } catch (Throwable th2) {
                    C8256b.m31039a("SEC_SDK-apdid", th2);
                }
            }
        };
    }
}
