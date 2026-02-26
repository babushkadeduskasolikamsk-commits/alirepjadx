package com.aliexpress.aer.install.source.service;

import com.aliexpress.aer.install.source.service.InstallSource;
import com.taobao.accs.common.Constants;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ua0.AbstractC22117i0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/install/source/service/InstallSource;", "", Constants.KEY_PACKAGE_NAME, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "GOOGLE", "HUAWEI", "XIAOMI", "OTHER", "Companion", "module-install-source-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final class InstallSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstallSource[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String packageName;

    @SerialName
    public static final InstallSource GOOGLE = new InstallSource("GOOGLE", 0, "com.android.vending");

    @SerialName
    public static final InstallSource HUAWEI = new InstallSource("HUAWEI", 1, "com.huawei.appmarket");

    @SerialName
    public static final InstallSource XIAOMI = new InstallSource("XIAOMI", 2, "com.xiaomi.mipicks");

    @SerialName
    public static final InstallSource OTHER = new InstallSource("OTHER", 3, "com.android.vending");

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/install/source/service/InstallSource$Companion;", "", "<init>", "()V", "", Constants.KEY_PACKAGE_NAME, "Lcom/aliexpress/aer/install/source/service/InstallSource;", "b", "(Ljava/lang/String;)Lcom/aliexpress/aer/install/source/service/InstallSource;", "Lqa0/b;", "serializer", "()Lqa0/b;", "module-install-source-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nInstallSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallSource.kt\ncom/aliexpress/aer/install/source/service/InstallSource$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b m22413a() {
            return (InterfaceC20417b) InstallSource.$cachedSerializer$delegate.getValue();
        }

        /* renamed from: b */
        public final InstallSource m22414b(String packageName) {
            InstallSource next;
            Iterator<InstallSource> it = InstallSource.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(next.getPackageName(), packageName)) {
                    break;
                }
            }
            InstallSource installSource = next;
            return installSource == null ? InstallSource.OTHER : installSource;
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m22413a();
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ InstallSource[] $values() {
        return new InstallSource[]{GOOGLE, HUAWEI, XIAOMI, OTHER};
    }

    static {
        InstallSource[] installSourceArr$values = $values();
        $VALUES = installSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(installSourceArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ij.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InstallSource._init_$_anonymous_();
            }
        });
    }

    private InstallSource(String str, int i11, String str2) {
        this.packageName = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _init_$_anonymous_() {
        return AbstractC22117i0.m70532a("com.aliexpress.aer.install.source.service.InstallSource", values(), new String[]{"com.android.vending", "com.huawei.appmarket", "com.xiaomi.mipicks", "fallback"}, new Annotation[][]{null, null, null, null}, null);
    }

    @NotNull
    public static EnumEntries<InstallSource> getEntries() {
        return $ENTRIES;
    }

    public static InstallSource valueOf(String str) {
        return (InstallSource) Enum.valueOf(InstallSource.class, str);
    }

    public static InstallSource[] values() {
        return (InstallSource[]) $VALUES.clone();
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }
}
