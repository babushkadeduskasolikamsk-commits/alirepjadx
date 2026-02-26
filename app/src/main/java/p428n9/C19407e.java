package p428n9;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;

/* renamed from: n9.e */
/* loaded from: classes4.dex */
public class C19407e extends AbstractC19405c {

    /* renamed from: f */
    public String f56931f;

    /* renamed from: g */
    public String f56932g;

    public C19407e(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet, String str3, String str4) {
        super(str, str2, str3, str4);
        this.f56931f = JSON.toJSONString(dimensionValueSet);
        this.f56932g = JSON.toJSONString(measureValueSet);
    }

    /* renamed from: a */
    public DimensionValueSet m62193a() {
        if (TextUtils.isEmpty(this.f56931f)) {
            return null;
        }
        return (DimensionValueSet) JSON.parseObject(this.f56931f, DimensionValueSet.class);
    }

    /* renamed from: c */
    public MeasureValueSet m62194c() {
        if (TextUtils.isEmpty(this.f56932g)) {
            return null;
        }
        return (MeasureValueSet) JSON.parseObject(this.f56932g, MeasureValueSet.class);
    }

    public String toString() {
        return "TempStat{module='" + this.f56912a + "'monitorPoint='" + this.f56913b + "'dimension_values='" + this.f56931f + "', measure_values='" + this.f56932g + "'}";
    }
}
