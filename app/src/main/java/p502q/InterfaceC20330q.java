package p502q;

import java.util.Map;

/* renamed from: q.q */
/* loaded from: classes.dex */
public interface InterfaceC20330q {
    public static final int FROMTYPE_CACHE = 2;
    public static final int FROMTYPE_COMBO = 8;
    public static final int FROMTYPE_NETWORK = 1;
    public static final int FROMTYPE_NETWORK_UC_ALI = 6;
    public static final int FROMTYPE_NETWORK_UC_UC = 5;
    public static final int FROMTYPE_PACKAGEAPP = 3;
    public static final int FROMTYPE_ZCACHE = 4;
    public static final int FROM_UC_WEBVIEW = 70;
    public static final int FROM_UC_WEBVIEW_E = 71;
    public static final int FROM_UC_WEBVIEW_PAGECACHE = 72;

    /* renamed from: q.q$a */
    /* loaded from: classes3.dex */
    public static class a {
        public long dataSpeed;
        public long dnsTime;
        public long firstDataTime;
        public short isDNSTimeout;
        public boolean isSSL;
        public long oneWayTime;
        public long postBodyTime;
        public long recDataTime;
        public long serverRT;
        public int spdy;
        public long tcpLinkDate;
        public long totalSize;
        public long waitTime;
    }

    void didExitAtTime(String str, long j11);

    void didGetPageStatusCode(String str, int i11, int i12, String str2, String str3, String str4, Map<String, String> map, a aVar);

    void didGetResourceStatusCode(String str, int i11, int i12, Map<String, String> map, a aVar);

    void didGetResourceVerifyCode(String str, long j11, long j12, int i11, int i12);

    void didPageDomLoadAtTime(String str, long j11);

    void didPageFinishLoadAtTime(String str, long j11);

    void didPageOccurSelfDefinedEvent(String str, String str2, long j11);

    void didPagePerformanceInfo(String str, String str2);

    void didPageReceiveFirstByteAtTime(String str, long j11);

    void didPageStartLoadAtTime(String str, long j11);

    void didPerformanceCheckResult(String str, long j11, String str2, String str3, String str4);

    void didResourceFinishLoadAtTime(String str, long j11, String str2, long j12);

    void didResourceStartLoadAtTime(String str, long j11);

    void didWebViewInitAtTime(long j11);
}
