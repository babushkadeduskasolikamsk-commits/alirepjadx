package com.aliexpress.aer.legacy.channel;

import com.aliexpress.aer.legacy.channel.PreInstalledUtil;

/* renamed from: com.aliexpress.aer.legacy.channel.l */
/* loaded from: classes.dex */
public class C5640l extends Thread {
    public C5640l() {
        super("thread_fraud_detector");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        C5632d.m22646e("FraudDetectorThread", "doing fraud detect process ...", new Object[0]);
        PreInstalledUtil.m22638b(PreInstalledUtil.GetChannelType.FRAUD_DETECTOR);
    }
}
