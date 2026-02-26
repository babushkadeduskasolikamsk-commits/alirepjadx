package com.alibaba.p065ut.abtest;

/* loaded from: classes4.dex */
public enum UTABEnvironment {
    Product(0),
    Prepare(1),
    Daily(2);

    private final int value;

    UTABEnvironment(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }

    public static UTABEnvironment valueOf(int i11) {
        for (UTABEnvironment uTABEnvironment : values()) {
            if (uTABEnvironment.getValue() == i11) {
                return uTABEnvironment;
            }
        }
        return Product;
    }
}
