package com.taobao.orange.util;

import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import p775ya.AbstractC23168a;

/* loaded from: classes.dex */
public class OrangeMonitor {
    public static final String TAG = "OrangeMonitor";
    public static boolean mAppMonitorValid = true;
    public static boolean mPerformanceInfoRecordDone = false;

    public static void commitBootPerformanceInfo(OrangeMonitorData orangeMonitorData) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("bootType", orangeMonitorData.performance.bootType ? "1" : "0");
            dimensionValueSetCreate.setValue("downgradeType", String.valueOf(orangeMonitorData.performance.downgradeType));
            dimensionValueSetCreate.setValue("monitorType", String.valueOf(orangeMonitorData.performance.monitorType));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("requestCount", orangeMonitorData.performance.requestCount);
            measureValueSetCreate.setValue("persistCount", orangeMonitorData.performance.persistCount);
            measureValueSetCreate.setValue("restoreCount", orangeMonitorData.performance.restoreCount);
            measureValueSetCreate.setValue("persistTime", orangeMonitorData.performance.persistTime);
            measureValueSetCreate.setValue("restoreTime", orangeMonitorData.performance.restoreTime);
            measureValueSetCreate.setValue("ioTime", orangeMonitorData.performance.ioTime);
            commitStat(OConstant.MONITOR_MODULE, OConstant.POINT_BOOT_PERF, dimensionValueSetCreate, measureValueSetCreate);
            OLog.m46630d(TAG, "commit boot stat", orangeMonitorData.performance.toString());
        }
    }

    public static void commitConfigMonitor(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                OLog.m46632e(TAG, "commit error because data empty!", new Object[0]);
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_NAME, str2);
            dimensionValueSetCreate.setValue("configVersion", str3);
            commitStat(OConstant.MONITOR_MODULE, str, dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitCount(String str, String str2, String str3, double d11) {
        if (mAppMonitorValid) {
            AbstractC23168a.e.m73449a(str, str2, str3, d11);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4, String str5) {
        if (mAppMonitorValid) {
            AbstractC23168a.d.m73447b(str, str2, str3, str4, str5);
        }
    }

    public static void commitIndexUpdateMonitor(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION, str);
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_BASE_VERSION, str2);
            dimensionValueSetCreate.setValue("indexDiff", String.valueOf(GlobalOrange.indexDiff));
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, str3);
            commitStat(OConstant.MONITOR_MODULE, OConstant.POINT_DIFF_INDEX_UPDATE, dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitStat(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        if (mAppMonitorValid) {
            AbstractC23168a.f.m73450a(str, str2, dimensionValueSet, measureValueSet);
        }
    }

    public static void commitSuccess(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            AbstractC23168a.d.m73448c(str, str2, str3);
        }
    }

    private static Measure createMeasureWithRange(String str, double d11) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(0.0d), Double.valueOf(d11));
        return measure;
    }

    public static void init() {
        if (mAppMonitorValid) {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("bootType");
            dimensionSetCreate.addDimension("downgradeType");
            dimensionSetCreate.addDimension("monitorType");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure(createMeasureWithRange("requestCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("ioTime", 1000000.0d));
            register(OConstant.MONITOR_MODULE, OConstant.POINT_BOOT_PERF, measureSetCreate, dimensionSetCreate, false);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension(OConstant.DIMEN_CONFIG_NAME);
            dimensionSetCreate2.addDimension("configVersion");
            MeasureSet measureSetCreate2 = MeasureSet.create();
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_UPDATE, measureSetCreate2, dimensionSetCreate2, false);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_USE, measureSetCreate2, dimensionSetCreate2, false);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION);
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_BASE_VERSION);
            dimensionSetCreate3.addDimension("indexDiff");
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_DIFF_INDEX_UPDATE, measureSetCreate2, dimensionSetCreate3, false);
        }
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        if (mAppMonitorValid) {
            AbstractC23168a.m73441g(str, str2, measureSet, dimensionSet, z11);
        }
    }
}
