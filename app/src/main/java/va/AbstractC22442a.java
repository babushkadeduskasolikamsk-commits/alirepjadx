package va;

import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$AnimationStyle;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Mode;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Orientation;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$State;

/* renamed from: va.a */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC22442a {

    /* renamed from: a */
    public static final /* synthetic */ int[] f66717a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f66718b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f66719c;

    /* renamed from: d */
    public static final /* synthetic */ int[] f66720d;

    static {
        int[] iArr = new int[PullToRefreshBase$AnimationStyle.values().length];
        f66720d = iArr;
        try {
            iArr[PullToRefreshBase$AnimationStyle.ROTATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f66720d[PullToRefreshBase$AnimationStyle.FLIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[PullToRefreshBase$Mode.values().length];
        f66719c = iArr2;
        try {
            iArr2[PullToRefreshBase$Mode.PULL_FROM_END.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f66719c[PullToRefreshBase$Mode.PULL_FROM_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f66719c[PullToRefreshBase$Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f66719c[PullToRefreshBase$Mode.BOTH.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[PullToRefreshBase$State.values().length];
        f66718b = iArr3;
        try {
            iArr3[PullToRefreshBase$State.RESET.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f66718b[PullToRefreshBase$State.PULL_TO_REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f66718b[PullToRefreshBase$State.RELEASE_TO_REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f66718b[PullToRefreshBase$State.REFRESHING.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f66718b[PullToRefreshBase$State.MANUAL_REFRESHING.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f66718b[PullToRefreshBase$State.OVERSCROLLING.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr4 = new int[PullToRefreshBase$Orientation.values().length];
        f66717a = iArr4;
        try {
            iArr4[PullToRefreshBase$Orientation.HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f66717a[PullToRefreshBase$Orientation.VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
