package org.jetbrains.kotlin.buildtools.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/CompilerArgumentsParseException;", "Lorg/jetbrains/kotlin/buildtools/api/KotlinBuildToolsException;", "message", "", "(Ljava/lang/String;)V", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class CompilerArgumentsParseException extends KotlinBuildToolsException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilerArgumentsParseException(@NotNull String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
