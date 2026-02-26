package com.alibaba.p065ut.abtest.internal.windvane;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes4.dex */
public class WVActivateApiResponseData implements Serializable {

    @JSONField(name = "experimentBucketId")
    private long experimentBucketId;

    @JSONField(name = "experimentId")
    private long experimentId;

    @JSONField(name = "experimentReleaseId")
    private long experimentReleaseId;

    @JSONField(name = "variations")
    private Map<String, Object> variations;

    @Deprecated
    public long getExperimentBucketId() {
        return this.experimentBucketId;
    }

    @Deprecated
    public long getExperimentId() {
        return this.experimentId;
    }

    @Deprecated
    public long getExperimentReleaseId() {
        return this.experimentReleaseId;
    }

    public Map<String, Object> getVariations() {
        return this.variations;
    }

    @Deprecated
    public void setExperimentBucketId(long j11) {
        this.experimentBucketId = j11;
    }

    @Deprecated
    public void setExperimentId(long j11) {
        this.experimentId = j11;
    }

    @Deprecated
    public void setExperimentReleaseId(long j11) {
        this.experimentReleaseId = j11;
    }

    public void setVariations(Map<String, Object> map) {
        this.variations = map;
    }
}
