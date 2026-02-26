package p208f5;

import anet.channel.statist.RequestStatistic;

/* renamed from: f5.a */
/* loaded from: classes3.dex */
public class C14425a {

    /* renamed from: a */
    public String f42681a;

    /* renamed from: b */
    public String f42682b;

    /* renamed from: c */
    public String f42683c;

    /* renamed from: d */
    public long f42684d;

    /* renamed from: e */
    public long f42685e;

    public C14425a() {
    }

    public String toString() {
        return "FlowStat{refer='" + this.f42681a + "', protocoltype='" + this.f42682b + "', req_identifier='" + this.f42683c + "', upstream=" + this.f42684d + ", downstream=" + this.f42685e + '}';
    }

    public C14425a(String str, RequestStatistic requestStatistic) {
        this.f42681a = str;
        this.f42682b = requestStatistic.protocolType;
        this.f42683c = requestStatistic.url;
        this.f42684d = requestStatistic.sendDataSize;
        this.f42685e = requestStatistic.recDataSize;
    }
}
