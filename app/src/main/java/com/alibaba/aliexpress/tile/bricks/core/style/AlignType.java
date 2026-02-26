package com.alibaba.aliexpress.tile.bricks.core.style;

import java.util.HashMap;
import java.util.Map;
import p261h8.AbstractC15061f;

/* loaded from: classes4.dex */
public enum AlignType {
    TOP("top"),
    LEFT("left"),
    RIGHT("right"),
    BOTTOM("bottom"),
    CENTERHORIZONTAL("centerH"),
    CENTERVERTICAL("centerV"),
    NOGRAVITY("nogravity");

    public static final String TAG = "align-type";
    private static final Map<String, AlignType> sMap = new HashMap();
    private String desc;

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.style.AlignType$a */
    public static /* synthetic */ class C4124a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14071a;

        static {
            int[] iArr = new int[AlignType.values().length];
            f14071a = iArr;
            try {
                iArr[AlignType.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14071a[AlignType.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14071a[AlignType.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14071a[AlignType.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14071a[AlignType.CENTERVERTICAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14071a[AlignType.CENTERHORIZONTAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        for (AlignType alignType : (AlignType[]) AlignType.class.getEnumConstants()) {
            sMap.put(alignType.desc, alignType);
        }
    }

    AlignType(String str) {
        this.desc = str;
    }

    public static AlignType fromDesc(String str) {
        Map<String, AlignType> map = sMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        AlignType alignType = NOGRAVITY;
        AbstractC15061f.m52608a(TAG, String.format("There is no value [%s] of attribute %s, Bricks will use default value [%s]!", str, TAG, alignType.desc), new Object[0]);
        return alignType;
    }

    public static int getLayoutGravity(AlignType alignType) {
        switch (C4124a.f14071a[alignType.ordinal()]) {
            case 1:
                return 48;
            case 2:
                return 8388611;
            case 3:
                return 8388613;
            case 4:
                return 80;
            case 5:
                return 16;
            case 6:
                return 1;
            default:
                return 0;
        }
    }

    public String getDesc() {
        return this.desc;
    }
}
