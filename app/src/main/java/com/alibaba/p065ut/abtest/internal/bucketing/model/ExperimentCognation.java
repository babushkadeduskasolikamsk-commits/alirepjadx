package com.alibaba.p065ut.abtest.internal.bucketing.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentRoutingType;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class ExperimentCognation implements Serializable {
    private static final long serialVersionUID = -9063276129655812466L;

    @JSONField(name = "child")
    private ExperimentCognation child;

    @JSONField(name = "code")
    private String code;

    @JSONField(name = "featureCondition")
    private String featureCondition;

    /* renamed from: id */
    @JSONField(name = "id")
    private long f16329id;

    @JSONField(name = "parent")
    private ExperimentCognation parent;

    @JSONField(name = "ratioRange")
    private int[][] ratioRange;

    @JSONField(name = "routingFactor")
    private String routingFactor;

    @JSONField(name = "routingType")
    private ExperimentRoutingType routingType;

    @JSONField(name = "type")
    private ExperimentCognationType type;

    public ExperimentCognation getChild() {
        return this.child;
    }

    public String getCode() {
        return this.code;
    }

    public String getFeatureCondition() {
        return this.featureCondition;
    }

    public long getId() {
        return this.f16329id;
    }

    public ExperimentCognation getParent() {
        return this.parent;
    }

    public int[][] getRatioRange() {
        return this.ratioRange;
    }

    public String getRoutingFactor() {
        return this.routingFactor;
    }

    public ExperimentRoutingType getRoutingType() {
        return this.routingType;
    }

    public ExperimentCognationType getType() {
        return this.type;
    }

    public void setChild(ExperimentCognation experimentCognation) {
        this.child = experimentCognation;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setFeatureCondition(String str) {
        this.featureCondition = str;
    }

    public void setId(long j11) {
        this.f16329id = j11;
    }

    public void setParent(ExperimentCognation experimentCognation) {
        this.parent = experimentCognation;
    }

    public void setRatioRange(int[][] iArr) {
        this.ratioRange = iArr;
    }

    public void setRoutingFactor(String str) {
        this.routingFactor = str;
    }

    public void setRoutingType(ExperimentRoutingType experimentRoutingType) {
        this.routingType = experimentRoutingType;
    }

    public void setType(ExperimentCognationType experimentCognationType) {
        this.type = experimentCognationType;
    }
}
