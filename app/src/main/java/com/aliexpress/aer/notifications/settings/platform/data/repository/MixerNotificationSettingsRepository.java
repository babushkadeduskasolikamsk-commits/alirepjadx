package com.aliexpress.aer.notifications.settings.platform.data.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MixerNotificationSettingsRepository implements InterfaceC7157a {

    /* renamed from: b */
    public final ClientCompat f22533b;

    public MixerNotificationSettingsRepository(ClientCompat mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22533b = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        if (r8 == r1) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[Catch: IOException -> 0x002f, AkException -> 0x0032, TryCatch #2 {AkException -> 0x0032, IOException -> 0x002f, blocks: (B:12:0x002b, B:43:0x0095, B:45:0x009f, B:47:0x00ab, B:49:0x00b1, B:50:0x00b4, B:20:0x003d, B:28:0x005a, B:30:0x0064, B:32:0x0070, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:38:0x0081, B:23:0x0044, B:25:0x004a, B:40:0x0085), top: B:55:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078 A[Catch: IOException -> 0x002f, AkException -> 0x0032, TryCatch #2 {AkException -> 0x0032, IOException -> 0x002f, blocks: (B:12:0x002b, B:43:0x0095, B:45:0x009f, B:47:0x00ab, B:49:0x00b1, B:50:0x00b4, B:20:0x003d, B:28:0x005a, B:30:0x0064, B:32:0x0070, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:38:0x0081, B:23:0x0044, B:25:0x004a, B:40:0x0085), top: B:55:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.notifications.settings.platform.data.repository.InterfaceC7157a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27315a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository$getNotificationSettings$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository$getNotificationSettings$1 r0 = (com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository$getNotificationSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository$getNotificationSettings$1 r0 = new com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository$getNotificationSettings$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = ""
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            goto L95
        L2f:
            r8 = move-exception
            goto Lb8
        L32:
            r8 = move-exception
            goto Lc2
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            goto L5a
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = p364kf.C17759a.m57865t0()     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r8 == 0) goto L85
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r8 = r7.f22533b     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            qm.b r2 = new qm.b     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            r2.<init>()     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            r0.label = r5     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            java.lang.Object r8 = r8.m19228g(r2, r0)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r8 != r1) goto L5a
            goto L94
        L5a:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            com.aliexpress.aer.core.network.pojo.Result r8 = r8.getResult()     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            boolean r0 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r0 == 0) goto L78
            rm.b$b r0 = new rm.b$b     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            java.lang.Object r8 = r8.getData()     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse r8 = (com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse) r8     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r8 == 0) goto L74
            java.util.List r6 = pm.AbstractC20251a.m64811a(r8)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
        L74:
            r0.<init>(r6)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            return r0
        L78:
            rm.b$a r0 = new rm.b$a     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            boolean r1 = r8 instanceof java.lang.Exception     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r1 == 0) goto L81
            r6 = r8
            java.lang.Exception r6 = (java.lang.Exception) r6     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
        L81:
            r0.<init>(r3, r6)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            return r0
        L85:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r8 = r7.f22533b     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            qm.a r2 = new qm.a     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            r2.<init>(r6, r5, r6)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            r0.label = r4     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            java.lang.Object r8 = r8.m19231j(r2, r0)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r8 != r1) goto L95
        L94:
            return r1
        L95:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r8 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r8     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            java.lang.Object r8 = r8.getData()     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            boolean r0 = r8 instanceof com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r0 == 0) goto Lab
            rm.b$b r0 = new rm.b$b     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse r8 = (com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse) r8     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            java.util.List r8 = pm.AbstractC20251a.m64811a(r8)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            r0.<init>(r8)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            return r0
        Lab:
            rm.b$a r0 = new rm.b$a     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            boolean r1 = r8 instanceof java.lang.Exception     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            if (r1 == 0) goto Lb4
            r6 = r8
            java.lang.Exception r6 = (java.lang.Exception) r6     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
        Lb4:
            r0.<init>(r3, r6)     // Catch: java.io.IOException -> L2f com.aliexpress.common.p085io.net.akita.exception.AkException -> L32
            return r0
        Lb8:
            rm.b$a r0 = new rm.b$a
            java.lang.String r1 = r8.getMessage()
            r0.<init>(r1, r8)
            goto Lcb
        Lc2:
            rm.b$a r0 = new rm.b$a
            java.lang.String r1 = r8.getMessage()
            r0.<init>(r1, r8)
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository.mo27315a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        if (r9 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[Catch: IOException -> 0x00fa, AkException -> 0x0104, TryCatch #2 {AkException -> 0x0104, IOException -> 0x00fa, blocks: (B:13:0x002e, B:39:0x00b3, B:41:0x00bd, B:43:0x00c5, B:45:0x00d5, B:47:0x00e2, B:46:0x00de, B:49:0x00e6, B:51:0x00f0, B:18:0x003f, B:26:0x006b, B:28:0x0075, B:30:0x0085, B:32:0x0092, B:31:0x008e, B:34:0x0096, B:21:0x0046, B:23:0x0059, B:36:0x00a0), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096 A[Catch: IOException -> 0x00fa, AkException -> 0x0104, TryCatch #2 {AkException -> 0x0104, IOException -> 0x00fa, blocks: (B:13:0x002e, B:39:0x00b3, B:41:0x00bd, B:43:0x00c5, B:45:0x00d5, B:47:0x00e2, B:46:0x00de, B:49:0x00e6, B:51:0x00f0, B:18:0x003f, B:26:0x006b, B:28:0x0075, B:30:0x0085, B:32:0x0092, B:31:0x008e, B:34:0x0096, B:21:0x0046, B:23:0x0059, B:36:0x00a0), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.notifications.settings.platform.data.repository.InterfaceC7157a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27316b(com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.settings.platform.data.repository.MixerNotificationSettingsRepository.mo27316b(com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
