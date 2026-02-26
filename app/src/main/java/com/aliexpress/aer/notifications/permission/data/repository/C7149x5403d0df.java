package com.aliexpress.aer.notifications.permission.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl", m58029f = "NotificationsPermissionRepositoryImpl.kt", m58030i = {}, m58031l = {17}, m58032m = "getNotificationsPermissionInfo", m58033n = {}, m58034s = {})
/* renamed from: com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl$getNotificationsPermissionInfo$1 */
/* loaded from: classes4.dex */
public final class C7149x5403d0df extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NotificationsPermissionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7149x5403d0df(NotificationsPermissionRepositoryImpl notificationsPermissionRepositoryImpl, Continuation<? super C7149x5403d0df> continuation) {
        super(continuation);
        this.this$0 = notificationsPermissionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27277a(this);
    }
}
