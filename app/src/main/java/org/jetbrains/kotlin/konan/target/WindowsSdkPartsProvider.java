package org.jetbrains.kotlin.konan.target;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider;", "", "()V", "InternalServer", "Local", "Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider$InternalServer;", "Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider$Local;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
abstract class WindowsSdkPartsProvider {

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider$InternalServer;", "Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider;", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class InternalServer extends WindowsSdkPartsProvider {

        @NotNull
        public static final InternalServer INSTANCE = new InternalServer();

        private InternalServer() {
            super(null);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider$Local;", "Lorg/jetbrains/kotlin/konan/target/WindowsSdkPartsProvider;", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Local extends WindowsSdkPartsProvider {

        @NotNull
        public static final Local INSTANCE = new Local();

        private Local() {
            super(null);
        }
    }

    public /* synthetic */ WindowsSdkPartsProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WindowsSdkPartsProvider() {
    }
}
