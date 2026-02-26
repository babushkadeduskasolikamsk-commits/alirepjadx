package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.dto.ReloginInfo;
import com.aliexpress.aer.login.tools.dto.ReloginInfoKt;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import kotlin.jvm.internal.Intrinsics;
import p015ab.C0170f;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.j */
/* loaded from: classes.dex */
public final class C5765j implements InterfaceC5764i {
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i
    /* renamed from: a */
    public void mo23252a(ReloginInfo reloginInfo) {
        Intrinsics.checkNotNullParameter(reloginInfo, "reloginInfo");
        mo23254c(ReloginInfoKt.toReloginConfig(reloginInfo));
    }

    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i
    /* renamed from: b */
    public ReloginInfo mo23253b() {
        return AbstractC5766k.m23256b(C0170f.f416g.m586b().m568i());
    }

    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i
    /* renamed from: c */
    public void mo23254c(ReloginConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0170f.f416g.m586b().m579v(config);
    }
}
