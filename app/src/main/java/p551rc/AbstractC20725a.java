package p551rc;

import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHitBuilders;
import java.util.Map;
import p775ya.AbstractC23168a;

/* renamed from: rc.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20725a {
    /* renamed from: a */
    public static void m66326a(String str, String str2) {
        AbstractC23168a.e.m73449a("Yixiu", str, str2, 1.0d);
    }

    /* renamed from: b */
    public static void m66327b(String str, boolean z11, long j11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m66329d("ExperimentActivateStat", DimensionValueSet.create().setValue("type", str).setValue(IWaStat.KEY_VERIFY_RESULT, String.valueOf(z11)), MeasureValueSet.create().setValue("time", j11));
    }

    /* renamed from: c */
    public static void m66328c(String str, String str2, String str3, String str4) {
        AbstractC23168a.d.m73447b("Yixiu", str, str2, str3, str4);
    }

    /* renamed from: d */
    public static void m66329d(String str, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        AbstractC23168a.f.m73450a("Yixiu", str, dimensionValueSet, measureValueSet);
    }

    /* renamed from: e */
    public static void m66330e(boolean z11, long j11) {
        m66329d("TrackStat", DimensionValueSet.create().setValue(IWaStat.KEY_VERIFY_RESULT, String.valueOf(z11)), MeasureValueSet.create().setValue("time", j11));
    }

    /* renamed from: f */
    public static void m66331f(String str, MeasureSet measureSet, DimensionSet dimensionSet) {
        AbstractC23168a.m73440f("Yixiu", str, measureSet, dimensionSet);
    }

    /* renamed from: g */
    public static void m66332g() {
        DimensionSet dimensionSetAddDimension = DimensionSet.create().addDimension("type").addDimension(IWaStat.KEY_VERIFY_RESULT);
        Measure measure = new Measure("time");
        measure.setRange(Double.valueOf(0.0d), Double.valueOf(120000.0d));
        m66331f("ExperimentActivateStat", MeasureSet.create().addMeasure(measure), dimensionSetAddDimension);
    }

    /* renamed from: h */
    public static void m66333h() {
        DimensionSet dimensionSetAddDimension = DimensionSet.create().addDimension(IWaStat.KEY_VERIFY_RESULT);
        Measure measure = new Measure("time");
        measure.setRange(Double.valueOf(0.0d), Double.valueOf(120000.0d));
        m66331f("TrackStat", MeasureSet.create().addMeasure(measure), dimensionSetAddDimension);
    }

    /* renamed from: i */
    public static void m66334i(String str, Map map) {
        try {
            UTHitBuilders.UTHitBuilder uTHitBuilder = new UTHitBuilders.UTHitBuilder();
            uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_EVENT_ID, "19999");
            uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG1, "utabtest");
            uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG2, "1.4.0.1");
            uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG3, str);
            if (map != null) {
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry entry : map.entrySet()) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append((String) entry.getKey());
                    sb2.append("=");
                    sb2.append((String) entry.getValue());
                }
                uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARGS, sb2.toString());
            }
            UTAnalytics.getInstance().getDefaultTracker().send(uTHitBuilder.build());
        } catch (Throwable th2) {
            AbstractC20728d.m66350h("Analytics", th2.getMessage());
        }
    }
}
