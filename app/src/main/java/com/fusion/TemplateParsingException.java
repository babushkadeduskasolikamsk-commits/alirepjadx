package com.fusion;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/fusion/TemplateParsingException;", "Lcom/fusion/FusionException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TemplateParsingException extends FusionException {
    public TemplateParsingException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ TemplateParsingException(String str, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "Unable to read atom" : str, (i11 & 2) != 0 ? null : th2);
    }

    public TemplateParsingException(@Nullable String str, @Nullable Throwable th2) {
        super(str, th2, null, 4, null);
    }
}
