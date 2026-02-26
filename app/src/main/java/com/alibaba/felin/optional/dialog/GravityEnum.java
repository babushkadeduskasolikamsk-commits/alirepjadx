package com.alibaba.felin.optional.dialog;

/* loaded from: classes4.dex */
public enum GravityEnum {
    START,
    CENTER,
    END;

    private static final boolean HAS_RTL = true;

    /* renamed from: com.alibaba.felin.optional.dialog.GravityEnum$a */
    public static /* synthetic */ class C4412a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15425a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f15425a = iArr;
            try {
                iArr[GravityEnum.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15425a[GravityEnum.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15425a[GravityEnum.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int getGravityInt() {
        int i11 = C4412a.f15425a[ordinal()];
        if (i11 == 1) {
            return HAS_RTL ? 8388611 : 3;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return HAS_RTL ? 8388613 : 5;
        }
        throw new IllegalStateException("Invalid gravity constant");
    }

    public int getTextAlignment() {
        int i11 = C4412a.f15425a[ordinal()];
        if (i11 != 2) {
            return i11 != 3 ? 5 : 6;
        }
        return 4;
    }
}
