package com.fusion.identifiers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ua0.AbstractC22117i0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, m57991d2 = {"Lcom/fusion/identifiers/NumberMode;", "", "(Ljava/lang/String;I)V", "encodeValue", "", "WriteByte", "WriteShort", "WriteInt", "Companion", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final class NumberMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NumberMode[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC20417b> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final NumberMode WriteByte = new NumberMode("WriteByte", 0);
    public static final NumberMode WriteShort = new NumberMode("WriteShort", 1);
    public static final NumberMode WriteInt = new NumberMode("WriteInt", 2);

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lcom/fusion/identifiers/NumberMode$Companion;", "", "<init>", "()V", "", "byte", "Lcom/fusion/identifiers/NumberMode;", "a", "(B)Lcom/fusion/identifiers/NumberMode;", "Lqa0/b;", "serializer", "()Lqa0/b;", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NumberMode m32965a(byte b11) {
            return b11 == 0 ? NumberMode.WriteByte : b11 == 1 ? NumberMode.WriteShort : b11 == 2 ? NumberMode.WriteInt : NumberMode.WriteInt;
        }

        /* renamed from: b */
        public final /* synthetic */ InterfaceC20417b m32966b() {
            return (InterfaceC20417b) NumberMode.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return m32966b();
        }

        public Companion() {
        }
    }

    /* renamed from: com.fusion.identifiers.NumberMode$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C8781a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27156a;

        static {
            int[] iArr = new int[NumberMode.values().length];
            try {
                iArr[NumberMode.WriteByte.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NumberMode.WriteShort.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NumberMode.WriteInt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27156a = iArr;
        }
    }

    private static final /* synthetic */ NumberMode[] $values() {
        return new NumberMode[]{WriteByte, WriteShort, WriteInt};
    }

    static {
        NumberMode[] numberModeArr$values = $values();
        $VALUES = numberModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(numberModeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<InterfaceC20417b>() { // from class: com.fusion.identifiers.NumberMode.Companion.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC20417b invoke() {
                return AbstractC22117i0.m70533b("com.fusion.identifiers.NumberMode", NumberMode.values());
            }
        });
    }

    private NumberMode(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<NumberMode> getEntries() {
        return $ENTRIES;
    }

    public static NumberMode valueOf(String str) {
        return (NumberMode) Enum.valueOf(NumberMode.class, str);
    }

    public static NumberMode[] values() {
        return (NumberMode[]) $VALUES.clone();
    }

    public final byte encodeValue() {
        int i11 = C8781a.f27156a[ordinal()];
        if (i11 == 1) {
            return (byte) 0;
        }
        if (i11 == 2) {
            return (byte) 1;
        }
        if (i11 == 3) {
            return (byte) 2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
