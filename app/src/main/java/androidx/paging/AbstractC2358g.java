package androidx.paging;

/* renamed from: androidx.paging.g */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2358g {

    /* renamed from: a */
    public static final /* synthetic */ int[] f8514a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f8515b;

    static {
        int[] iArr = new int[LoadType.values().length];
        f8514a = iArr;
        LoadType loadType = LoadType.PREPEND;
        iArr[loadType.ordinal()] = 1;
        LoadType loadType2 = LoadType.APPEND;
        iArr[loadType2.ordinal()] = 2;
        int[] iArr2 = new int[LoadType.values().length];
        f8515b = iArr2;
        iArr2[LoadType.REFRESH.ordinal()] = 1;
        iArr2[loadType.ordinal()] = 2;
        iArr2[loadType2.ordinal()] = 3;
    }
}
