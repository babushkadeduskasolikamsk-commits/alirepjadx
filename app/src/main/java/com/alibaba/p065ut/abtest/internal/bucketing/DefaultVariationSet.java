package com.alibaba.p065ut.abtest.internal.bucketing;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.p065ut.abtest.Variation;
import com.alibaba.p065ut.abtest.VariationSet;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentActivateGroup;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p551rc.AbstractC20728d;

/* loaded from: classes4.dex */
public class DefaultVariationSet implements VariationSet {
    public static final Parcelable.Creator<DefaultVariationSet> CREATOR = new C4519a();

    /* renamed from: a */
    public long f16325a;

    /* renamed from: b */
    public long f16326b;

    /* renamed from: c */
    public long f16327c;

    /* renamed from: d */
    public Map f16328d;

    /* renamed from: com.alibaba.ut.abtest.internal.bucketing.DefaultVariationSet$a */
    public static class C4519a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultVariationSet createFromParcel(Parcel parcel) {
            try {
                return new DefaultVariationSet(parcel);
            } catch (Throwable th2) {
                AbstractC20728d.m66356n("DefaultVariationSet", th2.getMessage(), th2);
                return null;
            }
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultVariationSet[] newArray(int i11) {
            return new DefaultVariationSet[i11];
        }
    }

    public DefaultVariationSet(Parcel parcel) {
        this.f16325a = parcel.readLong();
        this.f16326b = parcel.readLong();
        this.f16327c = parcel.readLong();
        this.f16328d = parcel.readHashMap(DefaultVariationSet.class.getClassLoader());
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public boolean contains(String str) {
        return this.f16328d.containsKey(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public long getExperimentBucketId() {
        return this.f16327c;
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public long getExperimentId() {
        return this.f16325a;
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public long getExperimentReleaseId() {
        return this.f16326b;
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public Variation getVariation(String str) {
        return (Variation) this.f16328d.get(str);
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public Iterator iterator() {
        return this.f16328d.values().iterator();
    }

    @Override // com.alibaba.p065ut.abtest.VariationSet
    public int size() {
        return this.f16328d.size();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        try {
            parcel.writeLong(this.f16325a);
            parcel.writeLong(this.f16326b);
            parcel.writeLong(this.f16327c);
            parcel.writeMap(this.f16328d);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DefaultVariationSet", th2.getMessage(), th2);
        }
    }

    public DefaultVariationSet(ExperimentActivateGroup experimentActivateGroup) {
        HashMap map = new HashMap();
        if (experimentActivateGroup != null) {
            if (experimentActivateGroup.getGroups() != null && !experimentActivateGroup.getGroups().isEmpty()) {
                this.f16325a = experimentActivateGroup.getGroups().get(0).getExperimentId();
                this.f16326b = experimentActivateGroup.getGroups().get(0).getReleaseId();
                this.f16327c = experimentActivateGroup.getGroups().get(0).getId();
            }
            if (experimentActivateGroup.getVariations() != null) {
                for (Map.Entry<String, String> entry : experimentActivateGroup.getVariations().entrySet()) {
                    map.put(entry.getKey(), new DefaultVariation(entry.getKey(), entry.getValue()));
                }
            }
        }
        this.f16328d = Collections.unmodifiableMap(map);
    }
}
