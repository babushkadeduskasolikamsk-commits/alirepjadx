package com.alibaba.appmonitor.model;

import android.text.TextUtils;
import com.alibaba.analytics.core.p060db.annotation.Column;
import com.alibaba.analytics.core.p060db.annotation.Ingore;
import com.alibaba.analytics.core.p060db.annotation.TableName;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.List;
import java.util.UUID;
import p037b9.AbstractC3331b;
import p453o9.InterfaceC19607b;

@TableName("stat_register_temp")
/* loaded from: classes4.dex */
public class Metric extends AbstractC3331b implements InterfaceC19607b {

    @Ingore
    private static final String SEPERATOR = "$";

    @Ingore
    private DimensionSet dimensionSet;

    @Column("dimensions")
    private String dimensions;

    @Ingore
    private String extraArg;

    @Column("is_commit_detail")
    private boolean isCommitDetail;

    @Ingore
    private MeasureSet measureSet;

    @Column("measures")
    private String measures;

    @Column("module")
    private String module;

    @Column("monitor_point")
    private String monitorPoint;

    @Ingore
    private String transactionId;

    @Deprecated
    public Metric() {
    }

    @Deprecated
    private Measure getMeasureByName(String str, List<Measure> list) {
        if (list == null) {
            return null;
        }
        for (Measure measure : list) {
            if (TextUtils.equals(str, measure.name)) {
                return measure;
            }
        }
        return null;
    }

    @Override // p453o9.InterfaceC19607b
    public void clean() {
        this.module = null;
        this.monitorPoint = null;
        this.extraArg = null;
        this.isCommitDetail = false;
        this.dimensionSet = null;
        this.measureSet = null;
        this.transactionId = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Metric metric = (Metric) obj;
        String str = this.extraArg;
        if (str == null) {
            if (metric.extraArg != null) {
                return false;
            }
        } else if (!str.equals(metric.extraArg)) {
            return false;
        }
        String str2 = this.module;
        if (str2 == null) {
            if (metric.module != null) {
                return false;
            }
        } else if (!str2.equals(metric.module)) {
            return false;
        }
        String str3 = this.monitorPoint;
        if (str3 == null) {
            if (metric.monitorPoint != null) {
                return false;
            }
        } else if (!str3.equals(metric.monitorPoint)) {
            return false;
        }
        return true;
    }

    @Override // p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
        this.module = (String) objArr[0];
        this.monitorPoint = (String) objArr[1];
        if (objArr.length > 2) {
            this.extraArg = (String) objArr[2];
        }
    }

    public DimensionSet getDimensionSet() {
        if (this.dimensionSet == null && !TextUtils.isEmpty(this.dimensions)) {
            this.dimensionSet = (DimensionSet) JSON.parseObject(this.dimensions, DimensionSet.class);
        }
        return this.dimensionSet;
    }

    public MeasureSet getMeasureSet() {
        if (this.measureSet == null && !TextUtils.isEmpty(this.measures)) {
            this.measureSet = (MeasureSet) JSON.parseObject(this.measures, MeasureSet.class);
        }
        return this.measureSet;
    }

    public String getModule() {
        return this.module;
    }

    public String getMonitorPoint() {
        return this.monitorPoint;
    }

    public synchronized String getTransactionId() {
        try {
            if (this.transactionId == null) {
                this.transactionId = UUID.randomUUID().toString() + SEPERATOR + this.module + SEPERATOR + this.monitorPoint;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.transactionId;
    }

    public int hashCode() {
        String str = this.extraArg;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.module;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monitorPoint;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isCommitDetail() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.isCommitDetail     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L18
            p9.b r0 = p489p9.C20107b.m64478h()     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = r3.module     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = r3.monitorPoint     // Catch: java.lang.Throwable -> L16
            boolean r0 = r0.m64488k(r1, r2)     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
            goto L18
        L14:
            r0 = 0
            goto L19
        L16:
            r0 = move-exception
            goto L1b
        L18:
            r0 = 1
        L19:
            monitor-exit(r3)
            return r0
        L1b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L16
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.appmonitor.model.Metric.isCommitDetail():boolean");
    }

    public void resetTransactionId() {
        this.transactionId = null;
    }

    public boolean valid(DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        DimensionSet dimensionSet = this.dimensionSet;
        boolean zValid = dimensionSet != null ? dimensionSet.valid(dimensionValueSet) : true;
        MeasureSet measureSet = this.measureSet;
        return measureSet != null ? zValid && measureSet.valid(measureValueSet) : zValid;
    }

    public Metric(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        this.module = str;
        this.monitorPoint = str2;
        this.dimensionSet = dimensionSet;
        this.measureSet = measureSet;
        this.extraArg = null;
        this.isCommitDetail = z11;
        if (dimensionSet != null) {
            this.dimensions = JSON.toJSONString(dimensionSet);
        }
        this.measures = JSON.toJSONString(measureSet);
    }

    @Deprecated
    public Metric(String str, String str2, String str3, String str4, boolean z11) {
        this.module = str;
        this.monitorPoint = str2;
        this.dimensionSet = (DimensionSet) JSON.parseObject(str4, DimensionSet.class);
        this.measureSet = (MeasureSet) JSON.parseObject(str3, MeasureSet.class);
        this.extraArg = null;
        this.isCommitDetail = z11;
        this.dimensions = str4;
        this.measures = str3;
    }
}
