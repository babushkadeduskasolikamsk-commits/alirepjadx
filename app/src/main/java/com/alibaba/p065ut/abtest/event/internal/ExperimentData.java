package com.alibaba.p065ut.abtest.event.internal;

import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroupPO;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class ExperimentData implements Serializable {
    private List<ExperimentGroupPO> betaExperimentGroups;
    private String experimentData;

    public ExperimentData() {
    }

    public List<ExperimentGroupPO> getBetaExperimentGroups() {
        return this.betaExperimentGroups;
    }

    public String getExperimentData() {
        return this.experimentData;
    }

    public void setBetaExperimentGroups(List<ExperimentGroupPO> list) {
        this.betaExperimentGroups = list;
    }

    public void setExperimentData(String str) {
        this.experimentData = str;
    }

    public ExperimentData(String str, List<ExperimentGroupPO> list) {
        this.experimentData = str;
        this.betaExperimentGroups = list;
    }
}
