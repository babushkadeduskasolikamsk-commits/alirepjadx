package com.aliexpress.aer.notifications.permission.data.repository;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.notifications.permission.data.model.PermissionInfo;
import com.aliexpress.aer.notifications.permission.domain.model.NotificationsPermissionInfo;
import jm.InterfaceC17528a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NotificationsPermissionRepositoryImpl implements InterfaceC17528a {

    /* renamed from: b */
    public final AERNetworkClient f22511b;

    public NotificationsPermissionRepositoryImpl(AERNetworkClient mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22511b = mixerClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // jm.InterfaceC17528a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27277a(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.notifications.permission.data.repository.C7149x5403d0df
            if (r0 == 0) goto L14
            r0 = r9
            com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl$getNotificationsPermissionInfo$1 r0 = (com.aliexpress.aer.notifications.permission.data.repository.C7149x5403d0df) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl$getNotificationsPermissionInfo$1 r0 = new com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl$getNotificationsPermissionInfo$1
            r0.<init>(r8, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r7 = 0
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r1 = r8.f22511b
            r9 = 1
            im.a r2 = new im.a
            r2.<init>(r7, r9, r7)
            r4.label = r9
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r9 = com.aliexpress.aer.aernetwork.core.AERNetworkClient.m19193D(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L4b
            return r0
        L4b:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9
            java.lang.Object r9 = r9.getData()
            boolean r0 = r9 instanceof com.aliexpress.aer.notifications.permission.data.model.NotificationPermissionInfoResult
            if (r0 == 0) goto L6c
            r0 = r9
            com.aliexpress.aer.notifications.permission.data.model.NotificationPermissionInfoResult r0 = (com.aliexpress.aer.notifications.permission.data.model.NotificationPermissionInfoResult) r0
            com.aliexpress.aer.notifications.permission.data.model.PermissionInfo r1 = r0.getPermissionInfo()
            if (r1 == 0) goto L6c
            com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper$Success r9 = new com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper$Success
            com.aliexpress.aer.notifications.permission.data.model.PermissionInfo r0 = r0.getPermissionInfo()
            com.aliexpress.aer.notifications.permission.domain.model.NotificationsPermissionInfo r0 = r8.m27278b(r0)
            r9.<init>(r0)
            return r9
        L6c:
            com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper$RequestFailed r0 = new com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper$RequestFailed
            boolean r1 = r9 instanceof java.lang.Exception
            if (r1 == 0) goto L75
            r7 = r9
            java.lang.Exception r7 = (java.lang.Exception) r7
        L75:
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl.mo27277a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final NotificationsPermissionInfo m27278b(PermissionInfo permissionInfo) {
        return new NotificationsPermissionInfo(permissionInfo.getTitle(), permissionInfo.getSubtitle(), permissionInfo.getImage(), permissionInfo.getTurnOnButtonTitle(), permissionInfo.getSkipButtonTitle());
    }
}
