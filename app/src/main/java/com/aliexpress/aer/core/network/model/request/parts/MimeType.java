package com.aliexpress.aer.core.network.model.request.parts;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/MimeType;", "", "<init>", "()V", "TEXT", "", "JSON", "FORM", "MULTIPART_FORM", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MimeType {

    @NotNull
    public static final String FORM = "application/x-www-form-urlencoded";

    @NotNull
    public static final MimeType INSTANCE = new MimeType();

    @NotNull
    public static final String JSON = "application/json";

    @NotNull
    public static final String MULTIPART_FORM = "multipart/form-data";

    @NotNull
    public static final String TEXT = "text/plain";

    private MimeType() {
    }
}
