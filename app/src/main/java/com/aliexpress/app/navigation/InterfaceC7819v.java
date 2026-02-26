package com.aliexpress.app.navigation;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.app.navigation.v */
/* loaded from: classes4.dex */
public interface InterfaceC7819v {

    /* renamed from: a */
    public static final c f23943a = c.f23945a;

    /* renamed from: com.aliexpress.app.navigation.v$a */
    public static final class a implements InterfaceC7819v {

        /* renamed from: b */
        public static final C23675a f23944b = new C23675a(null);

        /* renamed from: com.aliexpress.app.navigation.v$a$a, reason: collision with other inner class name */
        public static final class C23675a {
            public /* synthetic */ C23675a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C23675a() {
            }
        }

        @Override // com.aliexpress.app.navigation.InterfaceC7819v
        /* renamed from: a */
        public ComponentName mo29393a(Context context) throws SecurityException {
            Object next;
            String className;
            Intrinsics.checkNotNullParameter(context, "context");
            Object objM6908l = ContextCompat.m6908l(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM6908l);
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) objM6908l).getRunningTasks(20);
            Intrinsics.checkNotNullExpressionValue(runningTasks, "getRunningTasks(...)");
            Iterator<T> it = runningTasks.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
                ComponentName componentName = runningTaskInfo.topActivity;
                if (Intrinsics.areEqual(componentName != null ? componentName.getPackageName() : null, context.getPackageName())) {
                    ComponentName componentName2 = runningTaskInfo.topActivity;
                    if (componentName2 != null && (className = componentName2.getClassName()) != null) {
                        String strM29397d = InterfaceC7819v.f23943a.m29397d();
                        Intrinsics.checkNotNullExpressionValue(strM29397d, "access$getDispatcherClassName(...)");
                        if (!StringsKt.startsWith$default(className, strM29397d, false, 2, (Object) null)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) next;
            if (runningTaskInfo2 != null) {
                return runningTaskInfo2.topActivity;
            }
            return null;
        }
    }

    /* renamed from: com.aliexpress.app.navigation.v$b */
    public static final class b implements InterfaceC7819v {
        @Override // com.aliexpress.app.navigation.InterfaceC7819v
        /* renamed from: a */
        public ComponentName mo29393a(Context context) {
            Object next;
            ActivityManager.RecentTaskInfo taskInfo;
            String className;
            Intrinsics.checkNotNullParameter(context, "context");
            Object objM6908l = ContextCompat.m6908l(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM6908l);
            ActivityManager activityManager = (ActivityManager) objM6908l;
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            Intrinsics.checkNotNullExpressionValue(appTasks, "getAppTasks(...)");
            List<ActivityManager.AppTask> list = appTasks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ActivityManager.AppTask) it.next()).getTaskInfo());
            }
            List<ActivityManager.AppTask> appTasks2 = activityManager.getAppTasks();
            Intrinsics.checkNotNullExpressionValue(appTasks2, "getAppTasks(...)");
            Iterator<T> it2 = appTasks2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
                ComponentName componentName = appTask.getTaskInfo().topActivity;
                if (componentName != null && (className = componentName.getClassName()) != null) {
                    String strM29397d = InterfaceC7819v.f23943a.m29397d();
                    Intrinsics.checkNotNullExpressionValue(strM29397d, "access$getDispatcherClassName(...)");
                    if (StringsKt.startsWith$default(className, strM29397d, false, 2, (Object) null)) {
                        continue;
                    }
                }
                c cVar = InterfaceC7819v.f23943a;
                ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
                Intrinsics.checkNotNullExpressionValue(taskInfo2, "getTaskInfo(...)");
                if (cVar.m29398e(taskInfo2)) {
                    break;
                }
            }
            ActivityManager.AppTask appTask2 = (ActivityManager.AppTask) next;
            if (appTask2 == null || (taskInfo = appTask2.getTaskInfo()) == null) {
                return null;
            }
            return taskInfo.topActivity;
        }
    }

    /* renamed from: com.aliexpress.app.navigation.v$c */
    public static final class c {

        /* renamed from: a */
        public static final /* synthetic */ c f23945a = new c();

        /* renamed from: c */
        public final InterfaceC7819v m29396c() {
            return Build.VERSION.SDK_INT >= 23 ? new b() : new a();
        }

        /* renamed from: d */
        public final String m29397d() {
            return IntentDispatcherActivity.class.getName();
        }

        /* renamed from: e */
        public final boolean m29398e(ActivityManager.RecentTaskInfo recentTaskInfo) {
            return Build.VERSION.SDK_INT >= 29 ? recentTaskInfo.isRunning : recentTaskInfo.id != -1;
        }
    }

    /* renamed from: a */
    ComponentName mo29393a(Context context);
}
