package androidx.paging;

/* renamed from: androidx.paging.s */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2404s {

    /* renamed from: a */
    public static final /* synthetic */ int[] f8595a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f8596b;

    static {
        int[] iArr = new int[LoadType.values().length];
        f8595a = iArr;
        LoadType loadType = LoadType.APPEND;
        iArr[loadType.ordinal()] = 1;
        LoadType loadType2 = LoadType.PREPEND;
        iArr[loadType2.ordinal()] = 2;
        LoadType loadType3 = LoadType.REFRESH;
        iArr[loadType3.ordinal()] = 3;
        int[] iArr2 = new int[LoadType.values().length];
        f8596b = iArr2;
        iArr2[loadType3.ordinal()] = 1;
        iArr2[loadType.ordinal()] = 2;
        iArr2[loadType2.ordinal()] = 3;
    }
}
