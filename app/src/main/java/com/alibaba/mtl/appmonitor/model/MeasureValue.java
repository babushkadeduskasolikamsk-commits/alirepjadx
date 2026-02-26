package com.alibaba.mtl.appmonitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p453o9.C19606a;
import p453o9.InterfaceC19607b;

/* loaded from: classes.dex */
public class MeasureValue implements IMerge<MeasureValue>, InterfaceC19607b, Parcelable {
    public static final Parcelable.Creator<MeasureValue> CREATOR = new Parcelable.Creator<MeasureValue>() { // from class: com.alibaba.mtl.appmonitor.model.MeasureValue.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue createFromParcel(Parcel parcel) {
            return MeasureValue.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue[] newArray(int i11) {
            return new MeasureValue[i11];
        }
    };
    private List<Bucket> buckets;
    private boolean finish;
    private Double offset;
    private double value;

    /* loaded from: classes4.dex */
    public class Bucket {
        private long count = 0;
        private Double max;
        private Double min;

        public Bucket(Double d11, Double d12) {
            this.min = d11;
            this.max = d12;
        }

        /* renamed from: in */
        public boolean m18835in(Double d11) {
            if (d11 == null) {
                return false;
            }
            Double dValueOf = this.min;
            Double dValueOf2 = this.max;
            if (dValueOf == null) {
                dValueOf = Double.valueOf(Double.MIN_VALUE);
            }
            if (dValueOf2 == null) {
                dValueOf2 = Double.valueOf(Double.MAX_VALUE);
            }
            return d11.doubleValue() >= dValueOf.doubleValue() && d11.doubleValue() < dValueOf2.doubleValue();
        }

        public void increase() {
            this.count++;
        }
    }

    @Deprecated
    public MeasureValue() {
    }

    public static MeasureValue create() {
        return (MeasureValue) C19606a.m62617a().m62620d(MeasureValue.class, new Object[0]);
    }

    private Bucket getBucket(double d11) {
        if (this.buckets == null) {
            return null;
        }
        for (int i11 = 0; i11 < this.buckets.size(); i11++) {
            if (this.buckets.get(i11).m18835in(Double.valueOf(d11))) {
                return this.buckets.get(i11);
            }
        }
        return null;
    }

    public static MeasureValue readFromParcel(Parcel parcel) {
        MeasureValue measureValueCreate = null;
        try {
            boolean z11 = parcel.readInt() != 0;
            Double dValueOf = Double.valueOf(parcel.readDouble());
            double d11 = parcel.readDouble();
            measureValueCreate = create();
            measureValueCreate.finish = z11;
            measureValueCreate.offset = dValueOf;
            measureValueCreate.value = d11;
            return measureValueCreate;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return measureValueCreate;
        }
    }

    @Override // p453o9.InterfaceC19607b
    public synchronized void clean() {
        this.value = 0.0d;
        this.offset = null;
        this.finish = false;
        this.buckets = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p453o9.InterfaceC19607b
    public synchronized void fill(Object... objArr) {
        if (objArr == null) {
            return;
        }
        try {
            if (objArr.length > 0) {
                this.value = ((Double) objArr[0]).doubleValue();
            }
            if (objArr.length > 1) {
                this.offset = (Double) objArr[1];
                this.finish = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized Map<String, Double> getBuckets() {
        try {
            if (this.buckets == null) {
                return null;
            }
            HashMap map = new HashMap();
            for (Bucket bucket : this.buckets) {
                if (bucket.count > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bucket.min == null ? "-∞" : bucket.min);
                    sb2.append(",");
                    sb2.append(bucket.max == null ? "∞" : bucket.max);
                    map.put(sb2.toString(), Long.valueOf(bucket.count));
                }
            }
            return map;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public Double getOffset() {
        return this.offset;
    }

    public double getValue() {
        return this.value;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public synchronized void setBuckets(Measure measure) {
        try {
            List<Double> bounds = measure.getBounds();
            if (bounds != null && bounds.size() >= 2) {
                if (this.buckets != null) {
                    return;
                }
                this.buckets = new ArrayList();
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    if (i12 >= bounds.size()) {
                        break;
                    }
                    this.buckets.add(new Bucket(bounds.get(i11), bounds.get(i12)));
                    i11 = i12;
                }
                Bucket bucket = getBucket(this.value);
                if (bucket != null) {
                    bucket.increase();
                }
            }
        } finally {
        }
    }

    public void setFinish(boolean z11) {
        this.finish = z11;
    }

    public void setOffset(double d11) {
        this.offset = Double.valueOf(d11);
    }

    public void setValue(double d11) {
        this.value = d11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        try {
            parcel.writeInt(this.finish ? 1 : 0);
            Double d11 = this.offset;
            parcel.writeDouble(d11 == null ? 0.0d : d11.doubleValue());
            parcel.writeDouble(this.value);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public MeasureValue(double d11) {
        this.value = d11;
    }

    public static MeasureValue create(double d11) {
        return (MeasureValue) C19606a.m62617a().m62620d(MeasureValue.class, Double.valueOf(d11));
    }

    @Override // com.alibaba.mtl.appmonitor.model.IMerge
    public synchronized void merge(MeasureValue measureValue) {
        if (measureValue == null) {
            return;
        }
        try {
            this.value += measureValue.getValue();
            if (measureValue.getOffset() != null) {
                if (this.offset == null) {
                    this.offset = Double.valueOf(0.0d);
                }
                this.offset = Double.valueOf(this.offset.doubleValue() + measureValue.getOffset().doubleValue());
            }
            Bucket bucket = getBucket(measureValue.getValue());
            if (bucket != null) {
                bucket.increase();
            }
        } catch (Throwable unused) {
        }
    }

    public static MeasureValue create(double d11, double d12) {
        return (MeasureValue) C19606a.m62617a().m62620d(MeasureValue.class, Double.valueOf(d11), Double.valueOf(d12));
    }

    @Deprecated
    public MeasureValue(double d11, double d12) {
        this.offset = Double.valueOf(d12);
        this.value = d11;
        this.finish = false;
    }
}
