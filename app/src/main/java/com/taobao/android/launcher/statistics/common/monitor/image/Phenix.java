package com.taobao.android.launcher.statistics.common.monitor.image;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.phenix.lifecycle.IPhenixLifeCycle;
import com.taobao.phenix.lifecycle.PhenixLifeCycleManager;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class Phenix implements IPhenixLifeCycle {
    public final List<ImageInfo> requestedImages = new ArrayList(256);
    public final List<ImageInfo> finishedImages = new ArrayList(256);
    public final List<ImageInfo> canceledImages = new ArrayList(256);
    public final List<ImageInfo> failedImages = new ArrayList(256);

    public static class ImageInfo {
        final long endTime;
        final String extension;
        final String name;
        final String requestId;
        final String requestUrl;
        final long size;
        final long startTime;

        public ImageInfo(String str, String str2, String str3) {
            this(str, str2, str3, null, -1L, 0L, 0L);
        }

        public Map<String, Object> toMap() {
            HashMap map = new HashMap(7);
            map.put("name", this.name);
            map.put("size", Long.valueOf(this.size));
            map.put(CommonUrlParts.REQUEST_ID, this.requestId);
            map.put("request_url", this.requestUrl);
            map.put("start_time", Long.valueOf(this.startTime));
            map.put(ExperimentGroupDO.COLUMN_END_TIME, Long.valueOf(this.endTime));
            map.put("extension", this.extension);
            return map;
        }

        public ImageInfo(String str, String str2, String str3, String str4, long j11, long j12, long j13) {
            this.requestId = str;
            this.requestUrl = str2;
            this.name = str3;
            this.extension = str4;
            this.size = j11;
            this.startTime = j12;
            this.endTime = j13;
        }
    }

    public void clear() {
        this.requestedImages.clear();
        this.finishedImages.clear();
        this.canceledImages.clear();
        this.failedImages.clear();
    }

    public void onCancel(String str, String str2, Map<String, Object> map) {
        this.canceledImages.add(new ImageInfo(str, str2, str2));
    }

    public void onError(String str, String str2, Map<String, Object> map) {
        this.failedImages.add(new ImageInfo(str, str2, str2));
    }

    public void onEvent(String str, String str2, Map<String, Object> map) {
    }

    public void onFinished(String str, String str2, Map<String, Object> map) {
        this.finishedImages.add(new ImageInfo(str, str2, str2));
    }

    public void onRequest(String str, String str2, Map<String, Object> map) {
        this.requestedImages.add(new ImageInfo(str, str2, str2));
    }

    public void start() {
        PhenixLifeCycleManager.instance().addLifeCycle(this);
    }

    public void stop() {
        PhenixLifeCycleManager.instance().removeLifeCycle(this);
    }
}
