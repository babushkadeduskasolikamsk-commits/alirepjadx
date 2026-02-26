package androidx.paging;

/* renamed from: androidx.paging.y */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2416y {

    /* renamed from: a */
    public static final /* synthetic */ int[] f8619a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f8620b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f8621c;

    /* renamed from: d */
    public static final /* synthetic */ int[] f8622d;

    /* renamed from: e */
    public static final /* synthetic */ int[] f8623e;

    static {
        int[] iArr = new int[LoadType.values().length];
        f8619a = iArr;
        LoadType loadType = LoadType.REFRESH;
        iArr[loadType.ordinal()] = 1;
        int[] iArr2 = new int[LoadType.values().length];
        f8620b = iArr2;
        iArr2[loadType.ordinal()] = 1;
        int[] iArr3 = new int[LoadType.values().length];
        f8621c = iArr3;
        LoadType loadType2 = LoadType.PREPEND;
        iArr3[loadType2.ordinal()] = 1;
        LoadType loadType3 = LoadType.APPEND;
        iArr3[loadType3.ordinal()] = 2;
        iArr3[loadType.ordinal()] = 3;
        int[] iArr4 = new int[LoadType.values().length];
        f8622d = iArr4;
        iArr4[loadType2.ordinal()] = 1;
        iArr4[loadType3.ordinal()] = 2;
        int[] iArr5 = new int[LoadType.values().length];
        f8623e = iArr5;
        iArr5[loadType2.ordinal()] = 1;
    }
}
