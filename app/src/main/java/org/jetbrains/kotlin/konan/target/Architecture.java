package org.jetbrains.kotlin.konan.target;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0003\r\u000e\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Architecture;", "", "bitness", "", "(Ljava/lang/String;II)V", "getBitness$annotations", "()V", "getBitness", "()I", "X64", "X86", "ARM64", "ARM32", "MIPS32", "MIPSEL32", "WASM32", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public enum Architecture {
    X64(64),
    X86(32),
    ARM64(64),
    ARM32(32);

    private final int bitness;

    @Deprecated(level = DeprecationLevel.ERROR, message = KonanTargetKt.REMOVED_TARGET_MESSAGE)
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Architecture$MIPS32;", "", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class MIPS32 {

        @NotNull
        public static final MIPS32 INSTANCE = new MIPS32();

        private MIPS32() {
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = KonanTargetKt.REMOVED_TARGET_MESSAGE)
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Architecture$MIPSEL32;", "", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class MIPSEL32 {

        @NotNull
        public static final MIPSEL32 INSTANCE = new MIPSEL32();

        private MIPSEL32() {
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = KonanTargetKt.REMOVED_TARGET_MESSAGE)
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/Architecture$WASM32;", "", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class WASM32 {

        @NotNull
        public static final WASM32 INSTANCE = new WASM32();

        private WASM32() {
        }
    }

    Architecture(int i11) {
        this.bitness = i11;
    }

    @Deprecated(message = "Compare Architecture entries instead.")
    public static /* synthetic */ void getBitness$annotations() {
    }

    public final int getBitness() {
        return this.bitness;
    }
}
