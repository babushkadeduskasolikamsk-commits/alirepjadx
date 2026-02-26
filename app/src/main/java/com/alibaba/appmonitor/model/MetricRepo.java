package com.alibaba.appmonitor.model;

import java.util.ArrayList;
import java.util.List;
import p428n9.C19406d;

/* loaded from: classes4.dex */
public class MetricRepo {
    private static final int INIT_SIZE = 3;
    private static MetricRepo instance;
    public List<Metric> metrics;

    private MetricRepo(int i11) {
        this.metrics = new ArrayList(i11);
    }

    public static MetricRepo getRepo() {
        if (instance == null) {
            instance = new MetricRepo(3);
        }
        return instance;
    }

    public void add(Metric metric) {
        if (this.metrics.contains(metric)) {
            this.metrics.remove(metric);
        }
        this.metrics.add(metric);
    }

    public Metric getMetric(String str, String str2) {
        List<Metric> list;
        if (str == null || str2 == null || (list = this.metrics) == null) {
            return null;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Metric metric = this.metrics.get(i11);
            if (metric != null && metric.getModule().equals(str) && metric.getMonitorPoint().equals(str2)) {
                return metric;
            }
        }
        Metric metricM62191y = C19406d.m62174x().m62191y(str, str2);
        if (metricM62191y != null) {
            this.metrics.add(metricM62191y);
        }
        return metricM62191y;
    }

    public boolean remove(Metric metric) {
        if (this.metrics.contains(metric)) {
            return this.metrics.remove(metric);
        }
        return true;
    }

    public static MetricRepo getRepo(int i11) {
        return new MetricRepo(i11);
    }
}
