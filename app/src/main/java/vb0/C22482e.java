package vb0;

import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.TBSdkLog;
import p775ya.AbstractC23168a;

/* renamed from: vb0.e */
/* loaded from: classes3.dex */
public class C22482e implements InterfaceC22479b {

    /* renamed from: a */
    public static boolean f66809a = false;

    public C22482e() {
        try {
            f66809a = true;
        } catch (Throwable unused) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61546d("mtopsdk.UploadStatImpl", "didn't find app-monitor-sdk or ut-analytics sdk.");
            }
        }
    }

    @Override // vb0.InterfaceC22479b
    /* renamed from: a */
    public void mo71756a(String str, String str2, Map map, Map map2) {
        DimensionValueSet dimensionValueSetCreate;
        if (f66809a) {
            MeasureValueSet measureValueSetCreate = null;
            if (map != null) {
                try {
                    dimensionValueSetCreate = DimensionValueSet.create();
                    dimensionValueSetCreate.setMap(map);
                } catch (Throwable th2) {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.m61549g("mtopsdk.UploadStatImpl", "call AppMonitor.onCommit error.", th2);
                        return;
                    }
                    return;
                }
            } else {
                dimensionValueSetCreate = null;
            }
            if (map2 != null) {
                measureValueSetCreate = MeasureValueSet.create();
                for (Map.Entry entry : map2.entrySet()) {
                    measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
                }
            }
            AbstractC23168a.f.m73450a(str, str2, dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    @Override // vb0.InterfaceC22479b
    /* renamed from: b */
    public void mo71757b(String str, String str2, Set set, Set set2, boolean z11) {
        DimensionSet dimensionSetCreate;
        if (f66809a) {
            if (set != null) {
                try {
                    dimensionSetCreate = DimensionSet.create(set);
                } catch (Throwable th2) {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.m61549g("mtopsdk.UploadStatImpl", "call AppMonitor.register error.", th2);
                        return;
                    }
                    return;
                }
            } else {
                dimensionSetCreate = null;
            }
            AbstractC23168a.m73441g(str, str2, set2 != null ? MeasureSet.create(set2) : null, dimensionSetCreate, z11);
        }
    }
}
