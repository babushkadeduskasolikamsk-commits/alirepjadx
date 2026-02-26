package androidx.paging;

/* renamed from: androidx.paging.a0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2341a0 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f8458a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f8459b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f8460c;

    /* renamed from: d */
    public static final /* synthetic */ int[] f8461d;

    /* renamed from: e */
    public static final /* synthetic */ int[] f8462e;

    /* renamed from: f */
    public static final /* synthetic */ int[] f8463f;

    /* renamed from: g */
    public static final /* synthetic */ int[] f8464g;

    /* renamed from: h */
    public static final /* synthetic */ int[] f8465h;

    /* renamed from: i */
    public static final /* synthetic */ int[] f8466i;

    static {
        int[] iArr = new int[LoadType.values().length];
        f8458a = iArr;
        LoadType loadType = LoadType.REFRESH;
        iArr[loadType.ordinal()] = 1;
        LoadType loadType2 = LoadType.PREPEND;
        iArr[loadType2.ordinal()] = 2;
        LoadType loadType3 = LoadType.APPEND;
        iArr[loadType3.ordinal()] = 3;
        int[] iArr2 = new int[LoadType.values().length];
        f8459b = iArr2;
        iArr2[loadType.ordinal()] = 1;
        iArr2[loadType2.ordinal()] = 2;
        iArr2[loadType3.ordinal()] = 3;
        int[] iArr3 = new int[LoadType.values().length];
        f8460c = iArr3;
        iArr3[loadType.ordinal()] = 1;
        iArr3[loadType2.ordinal()] = 2;
        iArr3[loadType3.ordinal()] = 3;
        int[] iArr4 = new int[LoadType.values().length];
        f8461d = iArr4;
        iArr4[loadType.ordinal()] = 1;
        iArr4[loadType2.ordinal()] = 2;
        iArr4[loadType3.ordinal()] = 3;
        int[] iArr5 = new int[LoadType.values().length];
        f8462e = iArr5;
        iArr5[loadType2.ordinal()] = 1;
        iArr5[loadType3.ordinal()] = 2;
        int[] iArr6 = new int[LoadType.values().length];
        f8463f = iArr6;
        iArr6[loadType2.ordinal()] = 1;
        int[] iArr7 = new int[LoadType.values().length];
        f8464g = iArr7;
        iArr7[loadType2.ordinal()] = 1;
        int[] iArr8 = new int[LoadType.values().length];
        f8465h = iArr8;
        iArr8[loadType2.ordinal()] = 1;
        int[] iArr9 = new int[LoadType.values().length];
        f8466i = iArr9;
        iArr9[loadType2.ordinal()] = 1;
    }
}
