package com.aliexpress.module.launcher.task;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.launcher.biz.task.TaggedTask;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

/* loaded from: classes.dex */
public abstract class AeTaggedTask extends TaggedTask {

    /* renamed from: c */
    public static final C7971a f24627c = new C7971a(null);

    /* renamed from: d */
    public static final Lazy f24628d = LazyKt.lazy(new Function0() { // from class: ms.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AeTaggedTask.m30065c();
        }
    });

    /* renamed from: e */
    public static final Lazy f24629e = LazyKt.lazy(new Function0() { // from class: ms.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AeTaggedTask.m30066e();
        }
    });

    /* renamed from: a */
    public final String f24630a;

    /* renamed from: b */
    public final String f24631b;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/module/launcher/task/AeTaggedTask$TaskInfo;", "", "thread", "", "name", "app_start", "", "thread_start", "cost", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJ)V", "getThread", "()Ljava/lang/String;", "getName", "getApp_start", "()J", "getThread_start", "getCost", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-launcher_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class TaskInfo {
        private final long app_start;
        private final long cost;

        @NotNull
        private final String name;

        @NotNull
        private final String thread;
        private final long thread_start;

        public TaskInfo(@NotNull String thread, @NotNull String name, long j11, long j12, long j13) {
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(name, "name");
            this.thread = thread;
            this.name = name;
            this.app_start = j11;
            this.thread_start = j12;
            this.cost = j13;
        }

        public static /* synthetic */ TaskInfo copy$default(TaskInfo taskInfo, String str, String str2, long j11, long j12, long j13, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = taskInfo.thread;
            }
            if ((i11 & 2) != 0) {
                str2 = taskInfo.name;
            }
            if ((i11 & 4) != 0) {
                j11 = taskInfo.app_start;
            }
            if ((i11 & 8) != 0) {
                j12 = taskInfo.thread_start;
            }
            if ((i11 & 16) != 0) {
                j13 = taskInfo.cost;
            }
            long j14 = j13;
            long j15 = j12;
            return taskInfo.copy(str, str2, j11, j15, j14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getThread() {
            return this.thread;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final long getApp_start() {
            return this.app_start;
        }

        /* renamed from: component4, reason: from getter */
        public final long getThread_start() {
            return this.thread_start;
        }

        /* renamed from: component5, reason: from getter */
        public final long getCost() {
            return this.cost;
        }

        @NotNull
        public final TaskInfo copy(@NotNull String thread, @NotNull String name, long app_start, long thread_start, long cost) {
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(name, "name");
            return new TaskInfo(thread, name, app_start, thread_start, cost);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskInfo)) {
                return false;
            }
            TaskInfo taskInfo = (TaskInfo) other;
            return Intrinsics.areEqual(this.thread, taskInfo.thread) && Intrinsics.areEqual(this.name, taskInfo.name) && this.app_start == taskInfo.app_start && this.thread_start == taskInfo.thread_start && this.cost == taskInfo.cost;
        }

        public final long getApp_start() {
            return this.app_start;
        }

        public final long getCost() {
            return this.cost;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getThread() {
            return this.thread;
        }

        public final long getThread_start() {
            return this.thread_start;
        }

        public int hashCode() {
            return (((((((this.thread.hashCode() * 31) + this.name.hashCode()) * 31) + AbstractC0051k.m126a(this.app_start)) * 31) + AbstractC0051k.m126a(this.thread_start)) * 31) + AbstractC0051k.m126a(this.cost);
        }

        @NotNull
        public String toString() {
            return "TaskInfo(thread=" + this.thread + ", name=" + this.name + ", app_start=" + this.app_start + ", thread_start=" + this.thread_start + ", cost=" + this.cost + ")";
        }
    }

    /* renamed from: com.aliexpress.module.launcher.task.AeTaggedTask$a */
    public static final class C7971a {
        public /* synthetic */ C7971a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7971a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AeTaggedTask(String tag) {
        super(tag);
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f24630a = tag;
        this.f24631b = "AeTaggedTask";
    }

    /* renamed from: c */
    public static final Handler m30065c() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: e */
    public static final Map m30066e() {
        return new LinkedHashMap();
    }

    /* renamed from: d */
    public abstract void mo29207d(Application application, HashMap map);

    @Override // com.taobao.android.launcher.biz.task.TaggedRunnable
    public void run(Application application, HashMap map) {
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        Intrinsics.checkNotNullExpressionValue(launchRuntime, "getLaunchRuntime(...)");
        System.currentTimeMillis();
        launchRuntime.getStartTime();
        SystemClock.currentThreadTimeMillis();
        mo29207d(application, map);
        SystemClock.currentThreadTimeMillis();
    }
}
