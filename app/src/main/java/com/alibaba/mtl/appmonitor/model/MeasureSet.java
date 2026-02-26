package com.alibaba.mtl.appmonitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class MeasureSet implements Parcelable {
    public static final Parcelable.Creator<MeasureSet> CREATOR = new Parcelable.Creator<MeasureSet>() { // from class: com.alibaba.mtl.appmonitor.model.MeasureSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureSet createFromParcel(Parcel parcel) {
            return MeasureSet.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureSet[] newArray(int i11) {
            return new MeasureSet[i11];
        }
    };
    private static final int INIT_SIZE = 3;
    private List<Measure> measures = new ArrayList(3);

    private MeasureSet() {
    }

    public static MeasureSet create() {
        return new MeasureSet();
    }

    public static MeasureSet readFromParcel(Parcel parcel) {
        MeasureSet measureSetCreate = create();
        try {
            Parcelable[] parcelableArray = parcel.readParcelableArray(MeasureSet.class.getClassLoader());
            if (parcelableArray != null) {
                ArrayList arrayList = new ArrayList(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((Measure) parcelable);
                }
                measureSetCreate.measures = arrayList;
            }
            return measureSetCreate;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return measureSetCreate;
        }
    }

    public MeasureSet addMeasure(Measure measure) {
        if (!this.measures.contains(measure)) {
            this.measures.add(measure);
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Measure getMeasure(String str) {
        for (Measure measure : this.measures) {
            if (measure.getName().equals(str)) {
                return measure;
            }
        }
        return null;
    }

    public List<Measure> getMeasures() {
        return this.measures;
    }

    public void setConstantValue(MeasureValueSet measureValueSet) {
        List<Measure> list = this.measures;
        if (list == null || measureValueSet == null) {
            return;
        }
        for (Measure measure : list) {
            if (measure.getConstantValue() != null && measureValueSet.getValue(measure.getName()) == null) {
                measureValueSet.setValue(measure.getName(), measure.getConstantValue().doubleValue());
            }
        }
    }

    public void upateMeasure(Measure measure) {
        int size = this.measures.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (TextUtils.equals(this.measures.get(i11).name, measure.name)) {
                this.measures.get(i11).setRange(measure.getMin(), measure.getMax());
                this.measures.get(i11).setConstantValue(measure.getConstantValue());
            }
        }
    }

    public void upateMeasures(List<Measure> list) {
        int size = this.measures.size();
        int size2 = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            for (int i12 = 0; i12 < size2; i12++) {
                if (TextUtils.equals(this.measures.get(i11).name, list.get(i12).name)) {
                    this.measures.get(i11).setRange(list.get(i12).getMin(), list.get(i12).getMax());
                }
            }
        }
    }

    public boolean valid(MeasureValueSet measureValueSet) {
        if (this.measures == null) {
            return true;
        }
        if (measureValueSet == null) {
            return false;
        }
        for (int i11 = 0; i11 < this.measures.size(); i11++) {
            Measure measure = this.measures.get(i11);
            if (measure != null) {
                String name = measure.getName();
                if (!measureValueSet.containValue(name) || !measure.valid(measureValueSet.getValue(name))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        Measure[] measureArr;
        List<Measure> list = this.measures;
        if (list != null) {
            try {
                Object[] array = list.toArray();
                if (array != null) {
                    measureArr = new Measure[array.length];
                    for (int i12 = 0; i12 < array.length; i12++) {
                        measureArr[i12] = (Measure) array[i12];
                    }
                } else {
                    measureArr = null;
                }
                parcel.writeParcelableArray(measureArr, i11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public static MeasureSet create(Collection<String> collection) {
        MeasureSet measureSet = new MeasureSet();
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                measureSet.addMeasure(it.next());
            }
        }
        return measureSet;
    }

    public MeasureSet addMeasure(String str) {
        return addMeasure(new Measure(str));
    }

    public static MeasureSet create(String[] strArr) {
        MeasureSet measureSet = new MeasureSet();
        if (strArr != null) {
            for (String str : strArr) {
                measureSet.addMeasure(str);
            }
        }
        return measureSet;
    }
}
