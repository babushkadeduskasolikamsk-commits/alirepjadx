package com.p130vk.api.sdk;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m57991d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, m57992k = 3, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class VKScheduler$networkExecutor$2 extends Lambda implements Function0<ExecutorService> {
    public static final VKScheduler$networkExecutor$2 INSTANCE = new VKScheduler$networkExecutor$2();

    public VKScheduler$networkExecutor$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-0, reason: not valid java name */
    public static final Thread m74287invoke$lambda0(Runnable runnable) {
        return new Thread(runnable, Intrinsics.stringPlus("vk-api-network-thread-", Integer.valueOf(VKScheduler.f39632b.getAndIncrement())));
    }

    @Override // kotlin.jvm.functions.Function0
    public final ExecutorService invoke() {
        return Executors.newFixedThreadPool(32, new ThreadFactory() { // from class: com.vk.api.sdk.r
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return VKScheduler$networkExecutor$2.m74287invoke$lambda0(runnable);
            }
        });
    }
}
