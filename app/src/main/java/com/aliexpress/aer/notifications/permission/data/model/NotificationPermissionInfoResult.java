package com.aliexpress.aer.notifications.permission.data.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/permission/data/model/NotificationPermissionInfoResult;", "", "permissionInfo", "Lcom/aliexpress/aer/notifications/permission/data/model/PermissionInfo;", "<init>", "(Lcom/aliexpress/aer/notifications/permission/data/model/PermissionInfo;)V", "getPermissionInfo", "()Lcom/aliexpress/aer/notifications/permission/data/model/PermissionInfo;", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NotificationPermissionInfoResult {

    @Nullable
    private final PermissionInfo permissionInfo;

    public NotificationPermissionInfoResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final PermissionInfo getPermissionInfo() {
        return this.permissionInfo;
    }

    public NotificationPermissionInfoResult(@Nullable PermissionInfo permissionInfo) {
        this.permissionInfo = permissionInfo;
    }

    public /* synthetic */ NotificationPermissionInfoResult(PermissionInfo permissionInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : permissionInfo);
    }
}
