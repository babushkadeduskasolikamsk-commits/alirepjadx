package com.alibaba.mtl.appmonitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p453o9.C19606a;
import p453o9.InterfaceC19607b;

/* loaded from: classes.dex */
public class MeasureValueSet implements IMerge<MeasureValueSet>, InterfaceC19607b, Parcelable {
    public static final Parcelable.Creator<MeasureValueSet> CREATOR = new Parcelable.Creator<MeasureValueSet>() { // from class: com.alibaba.mtl.appmonitor.model.MeasureValueSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValueSet createFromParcel(Parcel parcel) {
            return MeasureValueSet.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValueSet[] newArray(int i11) {
            return new MeasureValueSet[i11];
        }
    };
    private Map<String, MeasureValue> map = new LinkedHashMap();

    @Deprecated
    public MeasureValueSet() {
    }

    public static MeasureValueSet create() {
        return (MeasureValueSet) C19606a.m62617a().m62620d(MeasureValueSet.class, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureValueSet fromStringMap(Map<String, String> map) {
        MeasureValueSet measureValueSet = (MeasureValueSet) C19606a.m62617a().m62620d(MeasureValueSet.class, new Object[0]);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Double d11 = toDouble(entry.getValue());
                if (d11 != null) {
                    measureValueSet.map.put(entry.getKey(), C19606a.m62617a().m62620d(MeasureValue.class, d11));
                }
            }
        }
        return measureValueSet;
    }

    private Measure getMeasure(List<Measure> list, String str) {
        for (Measure measure : list) {
            if (str.equalsIgnoreCase(measure.getName())) {
                return measure;
            }
        }
        return null;
    }

    public static MeasureValueSet readFromParcel(Parcel parcel) {
        try {
            MeasureValueSet measureValueSetCreate = create();
            try {
                measureValueSetCreate.map = parcel.readHashMap(DimensionValueSet.class.getClassLoader());
                return measureValueSetCreate;
            } catch (Throwable unused) {
                return measureValueSetCreate;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static Double toDouble(String str) {
        try {
            return Double.valueOf(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // p453o9.InterfaceC19607b
    public void clean() {
        Iterator<MeasureValue> it = this.map.values().iterator();
        while (it.hasNext()) {
            C19606a.m62617a().m62619c(it.next());
        }
        this.map.clear();
    }

    public boolean containValue(String str) {
        return this.map.containsKey(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
        if (this.map == null) {
            this.map = new LinkedHashMap();
        }
    }

    public Map<String, MeasureValue> getMap() {
        return this.map;
    }

    public MeasureValue getValue(String str) {
        return this.map.get(str);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public void setBuckets(List<Measure> list) {
        if (list == null) {
            return;
        }
        for (String str : this.map.keySet()) {
            this.map.get(str).setBuckets(getMeasure(list, str));
        }
    }

    public void setMap(Map<String, MeasureValue> map) {
        this.map = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MeasureValueSet setValue(String str, double d11) {
        this.map.put(str, C19606a.m62617a().m62620d(MeasureValue.class, Double.valueOf(d11)));
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeMap(this.map);
    }

    @Deprecated
    public static MeasureValueSet create(int i11) {
        return (MeasureValueSet) C19606a.m62617a().m62620d(MeasureValueSet.class, new Object[0]);
    }

    @Override // com.alibaba.mtl.appmonitor.model.IMerge
    public void merge(MeasureValueSet measureValueSet) {
        for (String str : this.map.keySet()) {
            this.map.get(str).merge(measureValueSet.getValue(str));
        }
    }

    public void setValue(String str, MeasureValue measureValue) {
        this.map.put(str, measureValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MeasureValueSet create(Map<String, Double> map) {
        MeasureValueSet measureValueSet = (MeasureValueSet) C19606a.m62617a().m62620d(MeasureValueSet.class, new Object[0]);
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    Double d11 = map.get(str);
                    if (d11 != null) {
                        measureValueSet.map.put(str, C19606a.m62617a().m62620d(MeasureValue.class, d11));
                    }
                }
            } catch (Exception unused) {
            }
        }
        return measureValueSet;
    }
}
