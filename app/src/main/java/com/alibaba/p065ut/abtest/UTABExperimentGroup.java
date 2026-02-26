package com.alibaba.p065ut.abtest;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class UTABExperimentGroup implements Serializable {
    private static final long serialVersionUID = 3009834165387339552L;

    @JSONField(name = "experimentGroupId")
    private long experimentGroupId;

    @JSONField(name = "experimentId")
    private long experimentId;

    @JSONField(name = "experimentReleaseId")
    private long experimentReleaseId;

    public long getExperimentGroupId() {
        return this.experimentGroupId;
    }

    public long getExperimentId() {
        return this.experimentId;
    }

    public long getExperimentReleaseId() {
        return this.experimentReleaseId;
    }

    public void setExperimentGroupId(long j11) {
        this.experimentGroupId = j11;
    }

    public void setExperimentId(long j11) {
        this.experimentId = j11;
    }

    public void setExperimentReleaseId(long j11) {
        this.experimentReleaseId = j11;
    }
}
