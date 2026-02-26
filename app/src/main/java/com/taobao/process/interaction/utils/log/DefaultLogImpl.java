package com.taobao.process.interaction.utils.log;

import android.util.Log;
import com.taobao.process.interaction.api.ILogger;

/* loaded from: classes.dex */
public class DefaultLogImpl implements ILogger {
    @Override // com.taobao.process.interaction.api.ILogger
    /* renamed from: d */
    public void mo46637d(String str, String str2) {
    }

    @Override // com.taobao.process.interaction.api.ILogger
    /* renamed from: e */
    public void mo46639e(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    @Override // com.taobao.process.interaction.api.ILogger
    /* renamed from: w */
    public void mo46640w(String str, String str2) {
    }

    @Override // com.taobao.process.interaction.api.ILogger
    /* renamed from: e */
    public void mo46638e(String str, String str2) {
        Log.e(str, str2);
    }
}
