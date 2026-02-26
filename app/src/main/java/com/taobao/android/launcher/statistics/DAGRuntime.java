package com.taobao.android.launcher.statistics;

import android.content.Context;
import android.os.Build;
import anet.channel.request.ByteArrayEntry;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.helper.ThreadPoolHelpers;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.statistics.LazyExecutor;
import com.taobao.android.launcher.statistics.TaoTrace;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.android.agoo.common.Config;
import p010a6.C0124e;
import p616t5.InterfaceC21766l;
import p616t5.InterfaceC21767m;
import p805z5.C23334a;

/* loaded from: classes5.dex */
public class DAGRuntime {
    private static final String CONTENT_TPYE = "application/json";
    private static final String TAG = "DAGRuntime";
    private static final String URL_OFFLINE = "http://tmq-service.taobao.org/task_exec/reportPerformance";

    public static void commitPoints(final Context context) {
        LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.DAGRuntime.2
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Set<TaoTrace.Point>> map = TaoTrace.sCustomPoints;
                if (map != null) {
                    for (String str : map.keySet()) {
                        Set<TaoTrace.Point> set = TaoTrace.sCustomPoints.get(str);
                        StringBuilder sb2 = new StringBuilder();
                        int size = set.size();
                        long j11 = 0;
                        long j12 = 0;
                        long j13 = 0;
                        for (TaoTrace.Point point : set) {
                            if (point.isValid()) {
                                long j14 = j12;
                                long j15 = j13;
                                sb2.append(String.format(Locale.ENGLISH, "%s#ExecutionSummary{startTime=%d, endTime=%d, duration=%d, total=1, executed=1, isMainThread=0}[]", point.name, Long.valueOf(point.startTime), Long.valueOf(point.endTime), Long.valueOf(point.endTime - point.startTime)));
                                sb2.append("|");
                                j13 = point.startTime;
                                if (j15 <= j13 && j15 != j14) {
                                    j13 = j15;
                                }
                                long j16 = point.endTime;
                                if (j11 < j16) {
                                    j11 = j16;
                                }
                                j12 = j14;
                            }
                        }
                        DAGRuntime.report(context, str, ExecutionSummary.create(size, size, j13, j11), sb2.toString());
                    }
                    TaoTrace.sCustomPoints.clear();
                }
            }
        });
    }

    public static boolean isCustomPointEnabled() {
        return TaoTrace.isSwitchOn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void report(Context context, String str, ExecutionSummary executionSummary, String str2) {
        C23334a c23334a = new C23334a(context);
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        InterfaceC21766l c0124e = new C0124e(URL_OFFLINE);
        c0124e.setMethod("POST");
        c0124e.mo425e(com.adjust.sdk.Constants.ENCODING);
        c0124e.mo429i(true);
        c0124e.mo443w(3);
        c0124e.addHeader("Content-Type", "application/json");
        HashMap map = new HashMap(4);
        HashMap map2 = new HashMap(20);
        map2.put("stage_name", str);
        map2.put("stage_execution_start", Long.valueOf(executionSummary.startTime));
        map2.put("stage_execution_end", Long.valueOf(executionSummary.endTime));
        map2.put("stage_execution_node_count_total", Integer.valueOf(executionSummary.total));
        map2.put("stage_execution_node_count_executed", Integer.valueOf(executionSummary.executed));
        map2.put(ShareConstants.SHARE_SCENE, TAG);
        map2.put("stage_summary", str2);
        map2.put("app_process", launchRuntime.getProcessName());
        map2.put(Config.PROPERTY_APP_VERSION, launchRuntime.getAppVersion());
        map2.put("app_device_model", Build.MODEL);
        map2.put("app_device_brand", Build.BRAND);
        map2.put("app_device_core_size", Integer.valueOf(ThreadPoolHelpers.poolSize(0.0d)));
        map2.put("app_device_score", Integer.valueOf(launchRuntime.getDeviceScore()));
        map2.put("app_status_is_full_new_install", Boolean.valueOf(launchRuntime.isFullNewInstall()));
        map2.put("app_status_is_first_launch", Boolean.valueOf(launchRuntime.isFirstLaunch()));
        map2.put("app_device_manufacturer", Build.MANUFACTURER);
        map2.put("app_device_os", ConstantDeviceInfo.APP_PLATFORM);
        map2.put("app_package_debug", Boolean.valueOf(launchRuntime.isDebuggable()));
        map2.put("app_package_tag", launchRuntime.getPackageTag());
        map.put("data_type", "launch_stage_summary");
        map.put("data", map2);
        map.put("exec_id", Long.valueOf(launchRuntime.getStartTime()));
        ByteArrayEntry byteArrayEntry = new ByteArrayEntry(JSON.toJSONBytes(map, new SerializerFeature[0]));
        byteArrayEntry.m14259f("application/json");
        c0124e.mo435o(byteArrayEntry);
        Log.m46619e(TAG, "[stage:%s][getResponse] exec_id=%d", str, Long.valueOf(launchRuntime.getStartTime()));
        try {
            InterfaceC21767m interfaceC21767mMo69598b = c23334a.mo69598b(c0124e, null);
            if (interfaceC21767mMo69598b.getStatusCode() == 200) {
                Log.m46619e(TAG, "[stage:%s][getResponse] id=%d", str, Long.valueOf(((JSONObject) JSON.parse(interfaceC21767mMo69598b.mo14387a(), new Feature[0])).getJSONObject("resultData").getLongValue("id")));
            }
        } catch (Throwable th2) {
            Log.m46619e(TAG, "[stage:%s][getResponse] failed:", str, th2);
        }
    }

    public static void reportDAGStage(final Context context, final DAGStage<String, Void> dAGStage, final ExecutionSummary executionSummary) {
        LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.DAGRuntime.1
            @Override // java.lang.Runnable
            public void run() {
                DAGRuntime.reportDAGStageInternal(context, dAGStage, executionSummary);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportDAGStageInternal(Context context, DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
        StringBuilder sb2 = new StringBuilder();
        Startups.addStage(dAGStage.getName(), executionSummary, dAGStage.print(sb2));
        report(context, dAGStage.getName(), executionSummary, sb2.toString());
    }

    public static void reportPoint(String str, String str2, long j11, long j12) {
        TaoTrace.duration(str, str2, j11, j12);
    }
}
