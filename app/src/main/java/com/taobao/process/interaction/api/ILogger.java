package com.taobao.process.interaction.api;

import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;

@DefaultImpl("com.taobao.process.interaction.utils.log.DefaultLogImpl")
/* loaded from: classes.dex */
public interface ILogger extends Proxiable {
    /* renamed from: d */
    void mo46637d(String str, String str2);

    /* renamed from: e */
    void mo46638e(String str, String str2);

    /* renamed from: e */
    void mo46639e(String str, String str2, Throwable th2);

    /* renamed from: w */
    void mo46640w(String str, String str2);
}
