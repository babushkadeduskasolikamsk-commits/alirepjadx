package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import az.AbstractC3119m;
import com.google.android.datatransport.cct.internal.C8877c;

/* loaded from: classes3.dex */
public abstract class ComplianceData {

    public enum ProductIdOrigin {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<ProductIdOrigin> valueMap;
        private final int value;

        static {
            ProductIdOrigin productIdOrigin = NOT_SET;
            ProductIdOrigin productIdOrigin2 = EVENT_OVERRIDE;
            SparseArray<ProductIdOrigin> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, productIdOrigin);
            sparseArray.put(5, productIdOrigin2);
        }

        ProductIdOrigin(int i11) {
            this.value = i11;
        }

        @Nullable
        public static ProductIdOrigin forNumber(int i11) {
            return valueMap.get(i11);
        }

        public int getValue() {
            return this.value;
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.ComplianceData$a */
    public static abstract class AbstractC8873a {
        /* renamed from: a */
        public abstract ComplianceData mo33573a();

        /* renamed from: b */
        public abstract AbstractC8873a mo33574b(AbstractC3119m abstractC3119m);

        /* renamed from: c */
        public abstract AbstractC8873a mo33575c(ProductIdOrigin productIdOrigin);
    }

    /* renamed from: a */
    public static AbstractC8873a m33570a() {
        return new C8877c.b();
    }

    /* renamed from: b */
    public abstract AbstractC3119m mo33571b();

    /* renamed from: c */
    public abstract ProductIdOrigin mo33572c();
}
