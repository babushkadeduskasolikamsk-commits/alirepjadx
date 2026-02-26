package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* loaded from: classes5.dex */
public abstract class AggregateFuture extends AbstractC11757c {

    /* renamed from: l */
    public static final Logger f35729l = Logger.getLogger(AggregateFuture.class.getName());

    public enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }
}
