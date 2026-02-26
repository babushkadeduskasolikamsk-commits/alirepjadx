package p502q;

import p692w.C22604c;

/* renamed from: q.p */
/* loaded from: classes.dex */
public interface InterfaceC20329p {
    public static final String CONFIG_CLOSED_FAILED = "23";
    public static final String CREATE_STREAM_FAILED = "11";
    public static final String FORCE_ONLINE_FAILED = "22";
    public static final String FORCE_UPDATE_FAILED = "21";
    public static final String MAPPING_URL_MATCH_FAILED = "14";
    public static final String MAPPING_URL_NULL_FAILED = "13";
    public static final String NOT_INSTALL_FAILED = "20";
    public static final String READ_COMBO_LOCAL_FILE_FAILED = "15";
    public static final String READ_LOCAL_FILE_FAILED = "12";
    public static final String SECURITY_FAILED = "10";
    public static final String UNKNOWN_FAILED = "9";
    public static final String ZIP_CONFIG_EMPTY_FAILED = "26";
    public static final String ZIP_REMOVED_BY_CLEAR = "24";
    public static final String ZIP_REMOVED_BY_CONFIG = "25";

    void commitFail(String str, int i11, String str2, String str3);

    void commitPackageQueueInfo(String str, long j11, long j12);

    void commitPackageUpdateStartInfo(long j11, long j12);

    void commitPackageVisitError(String str, String str2, String str3);

    void commitPackageVisitInfo(String str, String str2, long j11, long j12, long j13, long j14, long j15);

    void commitPackageVisitSuccess(String str, long j11);

    void commitPackageWarning(String str, String str2);

    void commitZCacheDiurnalOverview(String str);

    void commitZCacheDownLoadTime(String str, long j11, long j12, long j13, String str2, boolean z11);

    void onStartCleanAppCache(long j11, int i11, int i12, int i13, float f11, int i14, int i15, float f12, int i16);

    void packageApp(C22604c c22604c, String str, String str2, String str3, boolean z11, long j11, long j12, int i11, String str4, boolean z12, long j13);

    void uploadBackgroundTime(long j11);

    void uploadDiffTimeTime(long j11);

    void uploadStartAppTime(long j11);
}
