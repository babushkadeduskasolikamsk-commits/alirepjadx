package com.alibaba.p065ut.abtest;

import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.Iterator;

@Keep
/* loaded from: classes4.dex */
public interface VariationSet extends Parcelable {
    boolean contains(String str);

    @Deprecated
    long getExperimentBucketId();

    @Deprecated
    long getExperimentId();

    @Deprecated
    long getExperimentReleaseId();

    Variation getVariation(String str);

    Iterator<Variation> iterator();

    int size();
}
