package com.alibaba.p065ut.abtest.internal.bucketing.model;

import android.net.Uri;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p296ic.AbstractC15357d;

/* loaded from: classes4.dex */
public class ExperimentGroup implements Serializable {
    private static final long serialVersionUID = 6233534186241353504L;

    @JSONField(name = "beginTime")
    private long beginTime;

    @JSONField(name = "cognation")
    private ExperimentCognation cognation;

    @JSONField(name = "endTime")
    private long endTime;

    @JSONField(name = "experimentId")
    private long experimentId;

    @JSONField(name = "featureCondition")
    private String featureCondition;

    @JSONField(serialize = false)
    private AbstractC15357d featureConditionExpression;

    @JSONField(name = "greyEndTime")
    private long greyEndTime;

    @JSONField(name = "greyPhase")
    private int[] greyPhase;

    @JSONField(name = "greyRoutingFactor")
    private String greyRoutingFactor;

    /* renamed from: id */
    @JSONField(name = "id")
    private long f16331id;

    @JSONField(serialize = false)
    private Set<Uri> ignoreUris;

    @JSONField(name = "ignoreUrls")
    private Set<String> ignoreUrls;

    @JSONField(name = ExperimentGroupDO.COLUMN_KEY)
    private String key;

    @JSONField(name = "ratioRange")
    private int[][] ratioRange;

    @JSONField(name = "releaseId")
    private long releaseId;

    @JSONField(name = "tracks")
    private List<ExperimentTrack> tracks;

    @JSONField(name = "type")
    private ExperimentType type;

    @JSONField(serialize = false)
    private Uri uri;

    @JSONField(name = "variations")
    private Map<String, String> variations;

    public long getBeginTime() {
        return this.beginTime;
    }

    public ExperimentCognation getCognation() {
        return this.cognation;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getExperimentId() {
        return this.experimentId;
    }

    public String getFeatureCondition() {
        return this.featureCondition;
    }

    public AbstractC15357d getFeatureConditionExpression() {
        return null;
    }

    public long getGreyEndTime() {
        return this.greyEndTime;
    }

    public int[] getGreyPhase() {
        return this.greyPhase;
    }

    public String getGreyRoutingFactor() {
        return this.greyRoutingFactor;
    }

    public long getId() {
        return this.f16331id;
    }

    public Set<Uri> getIgnoreUris() {
        return this.ignoreUris;
    }

    public Set<String> getIgnoreUrls() {
        return this.ignoreUrls;
    }

    public String getKey() {
        return this.key;
    }

    public int[][] getRatioRange() {
        return this.ratioRange;
    }

    public long getReleaseId() {
        return this.releaseId;
    }

    public List<ExperimentTrack> getTracks() {
        return this.tracks;
    }

    public ExperimentType getType() {
        return this.type;
    }

    public Uri getUri() {
        return this.uri;
    }

    public Map<String, String> getVariations() {
        return this.variations;
    }

    public void setBeginTime(long j11) {
        this.beginTime = j11;
    }

    public void setCognation(ExperimentCognation experimentCognation) {
        this.cognation = experimentCognation;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setExperimentId(long j11) {
        this.experimentId = j11;
    }

    public void setFeatureCondition(String str) {
        this.featureCondition = str;
    }

    public void setGreyEndTime(long j11) {
        this.greyEndTime = j11;
    }

    public void setGreyPhase(int[] iArr) {
        this.greyPhase = iArr;
    }

    public void setGreyRoutingFactor(String str) {
        this.greyRoutingFactor = str;
    }

    public void setId(long j11) {
        this.f16331id = j11;
    }

    public void setIgnoreUris(Set<Uri> set) {
        this.ignoreUris = set;
    }

    public void setIgnoreUrls(Set<String> set) {
        this.ignoreUrls = set;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setRatioRange(int[][] iArr) {
        this.ratioRange = iArr;
    }

    public void setReleaseId(long j11) {
        this.releaseId = j11;
    }

    public void setTracks(List<ExperimentTrack> list) {
        this.tracks = list;
    }

    public void setType(ExperimentType experimentType) {
        this.type = experimentType;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public void setVariations(Map<String, String> map) {
        this.variations = map;
    }

    public void setFeatureConditionExpression(AbstractC15357d abstractC15357d) {
    }
}
