package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class TinkFipsUtil {

    /* renamed from: a */
    public static final Logger f35782a = Logger.getLogger(TinkFipsUtil.class.getName());

    /* renamed from: b */
    public static final AtomicBoolean f35783b = new AtomicBoolean(false);

    public enum AlgorithmFipsCompatibility {
        ALGORITHM_NOT_FIPS { // from class: com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility.1
            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                return !TinkFipsUtil.m41983c();
            }
        },
        ALGORITHM_REQUIRES_BORINGCRYPTO { // from class: com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility.2
            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                return !TinkFipsUtil.m41983c() || TinkFipsUtil.m41982b();
            }
        };

        public abstract boolean isCompatible();
    }

    /* renamed from: a */
    public static Boolean m41981a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f35782a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    /* renamed from: b */
    public static boolean m41982b() {
        return m41981a().booleanValue();
    }

    /* renamed from: c */
    public static boolean m41983c() {
        return AbstractC11785a.m41984a() || f35783b.get();
    }
}
