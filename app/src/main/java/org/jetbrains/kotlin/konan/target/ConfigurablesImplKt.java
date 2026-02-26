package org.jetbrains.kotlin.konan.target;

import java.util.Properties;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001aw\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2Q\b\u0002\u0010\t\u001aK\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\nj\u0002`\u0012¨\u0006\u0013"}, m57991d2 = {"loadConfigurables", "Lorg/jetbrains/kotlin/konan/target/Configurables;", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "properties", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependenciesRoot", "", "progressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class ConfigurablesImplKt {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Family.values().length];
            try {
                iArr[Family.LINUX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Family.TVOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Family.WATCHOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Family.IOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Family.OSX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Family.ANDROID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Family.MINGW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Configurables loadConfigurables(@NotNull KonanTarget target, @NotNull Properties properties, @Nullable String str, @NotNull Function3<? super String, ? super Long, ? super Long, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        switch (WhenMappings.$EnumSwitchMapping$0[target.getFamily().ordinal()]) {
            case 1:
                return new GccConfigurablesImpl(target, properties, str, progressCallback);
            case 2:
            case 3:
            case 4:
            case 5:
                return new AppleConfigurablesImpl(target, properties, str, progressCallback);
            case 6:
                return new AndroidConfigurablesImpl(target, properties, str, progressCallback);
            case 7:
                return new MingwConfigurablesImpl(target, properties, str, progressCallback);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ Configurables loadConfigurables$default(KonanTarget konanTarget, Properties properties, String str, Function3 function3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function3 = new Function3<String, Long, Long, Unit>() { // from class: org.jetbrains.kotlin.konan.target.ConfigurablesImplKt.loadConfigurables.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Long l11, Long l12) {
                    invoke(str2, l11.longValue(), l12.longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(String url, long j11, long j12) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    System.out.print((Object) ("\n(KonanProperties) Downloading dependency: " + url + " (" + j11 + '/' + j12 + "). "));
                }
            };
        }
        return loadConfigurables(konanTarget, properties, str, function3);
    }
}
