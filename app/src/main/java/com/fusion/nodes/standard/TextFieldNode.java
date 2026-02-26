package com.fusion.nodes.standard;

import androidx.paging.AbstractC2394o;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import uy.C22302f;

/* loaded from: classes4.dex */
public final class TextFieldNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27391g;

    /* renamed from: h */
    public final AbstractC8853p.a f27392h;

    /* renamed from: i */
    public final AbstractC8853p.e f27393i;

    /* renamed from: j */
    public final InterfaceC8816f f27394j;

    /* renamed from: k */
    public final InterfaceC8816f f27395k;

    /* renamed from: l */
    public final InterfaceC8816f f27396l;

    /* renamed from: m */
    public final TextNode.LineHeightStyle f27397m;

    /* renamed from: n */
    public final InterfaceC8816f f27398n;

    /* renamed from: o */
    public final InterfaceC8816f f27399o;

    /* renamed from: p */
    public final C8830a f27400p;

    /* renamed from: q */
    public final C22302f f27401q;

    /* renamed from: r */
    public final C22302f f27402r;

    /* renamed from: s */
    public final InterfaceC8816f f27403s;

    /* renamed from: t */
    public final String f27404t;

    public static final class KeyboardOptions {

        /* renamed from: f */
        public static final C8829a f27405f = new C8829a(null);

        /* renamed from: g */
        public static final KeyboardOptions f27406g;

        /* renamed from: a */
        public final KeyboardCapitalization f27407a;

        /* renamed from: b */
        public final boolean f27408b;

        /* renamed from: c */
        public final KeyboardType f27409c;

        /* renamed from: d */
        public final ImeAction f27410d;

        /* renamed from: e */
        public final ImeAction f27411e;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextFieldNode$KeyboardOptions$ImeAction;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Default", "None", "Go", "Search", "Send", "Previous", "Next", "Done", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class ImeAction {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ImeAction[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final ImeAction Default = new ImeAction("Default", 0);
            public static final ImeAction None = new ImeAction("None", 1);

            /* renamed from: Go */
            public static final ImeAction f27412Go = new ImeAction("Go", 2);
            public static final ImeAction Search = new ImeAction("Search", 3);
            public static final ImeAction Send = new ImeAction("Send", 4);
            public static final ImeAction Previous = new ImeAction("Previous", 5);
            public static final ImeAction Next = new ImeAction("Next", 6);
            public static final ImeAction Done = new ImeAction("Done", 7);

            /* renamed from: com.fusion.nodes.standard.TextFieldNode$KeyboardOptions$ImeAction$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final ImeAction m33242a(Object obj) {
                    Long lM60512g = AbstractC18807q.m60512g(obj);
                    Integer numValueOf = lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null;
                    return (numValueOf != null && numValueOf.intValue() == 0) ? ImeAction.Default : (numValueOf != null && numValueOf.intValue() == 1) ? ImeAction.None : (numValueOf != null && numValueOf.intValue() == 2) ? ImeAction.f27412Go : (numValueOf != null && numValueOf.intValue() == 3) ? ImeAction.Search : (numValueOf != null && numValueOf.intValue() == 4) ? ImeAction.Send : (numValueOf != null && numValueOf.intValue() == 5) ? ImeAction.Previous : (numValueOf != null && numValueOf.intValue() == 6) ? ImeAction.Next : (numValueOf != null && numValueOf.intValue() == 7) ? ImeAction.Done : ImeAction.Default;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ ImeAction[] $values() {
                return new ImeAction[]{Default, None, f27412Go, Search, Send, Previous, Next, Done};
            }

            static {
                ImeAction[] imeActionArr$values = $values();
                $VALUES = imeActionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(imeActionArr$values);
                INSTANCE = new Companion(null);
            }

            private ImeAction(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<ImeAction> getEntries() {
                return $ENTRIES;
            }

            public static ImeAction valueOf(String str) {
                return (ImeAction) Enum.valueOf(ImeAction.class, str);
            }

            public static ImeAction[] values() {
                return (ImeAction[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextFieldNode$KeyboardOptions$KeyboardCapitalization;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "None", "Characters", "Words", "Sentences", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class KeyboardCapitalization {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ KeyboardCapitalization[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final KeyboardCapitalization None = new KeyboardCapitalization("None", 0);
            public static final KeyboardCapitalization Characters = new KeyboardCapitalization("Characters", 1);
            public static final KeyboardCapitalization Words = new KeyboardCapitalization("Words", 2);
            public static final KeyboardCapitalization Sentences = new KeyboardCapitalization("Sentences", 3);

            /* renamed from: com.fusion.nodes.standard.TextFieldNode$KeyboardOptions$KeyboardCapitalization$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final KeyboardCapitalization m33243a(Object obj) {
                    Long lM60512g = AbstractC18807q.m60512g(obj);
                    Integer numValueOf = lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null;
                    return (numValueOf != null && numValueOf.intValue() == 0) ? KeyboardCapitalization.None : (numValueOf != null && numValueOf.intValue() == 1) ? KeyboardCapitalization.Characters : (numValueOf != null && numValueOf.intValue() == 2) ? KeyboardCapitalization.Words : (numValueOf != null && numValueOf.intValue() == 3) ? KeyboardCapitalization.Sentences : KeyboardCapitalization.None;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ KeyboardCapitalization[] $values() {
                return new KeyboardCapitalization[]{None, Characters, Words, Sentences};
            }

            static {
                KeyboardCapitalization[] keyboardCapitalizationArr$values = $values();
                $VALUES = keyboardCapitalizationArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(keyboardCapitalizationArr$values);
                INSTANCE = new Companion(null);
            }

            private KeyboardCapitalization(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<KeyboardCapitalization> getEntries() {
                return $ENTRIES;
            }

            public static KeyboardCapitalization valueOf(String str) {
                return (KeyboardCapitalization) Enum.valueOf(KeyboardCapitalization.class, str);
            }

            public static KeyboardCapitalization[] values() {
                return (KeyboardCapitalization[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextFieldNode$KeyboardOptions$KeyboardType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Text", "Ascii", "Number", "Phone", "Uri", "Email", "Password", "NumberPassword", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class KeyboardType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ KeyboardType[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final KeyboardType Text = new KeyboardType("Text", 0);
            public static final KeyboardType Ascii = new KeyboardType("Ascii", 1);
            public static final KeyboardType Number = new KeyboardType("Number", 2);
            public static final KeyboardType Phone = new KeyboardType("Phone", 3);
            public static final KeyboardType Uri = new KeyboardType("Uri", 4);
            public static final KeyboardType Email = new KeyboardType("Email", 5);
            public static final KeyboardType Password = new KeyboardType("Password", 6);
            public static final KeyboardType NumberPassword = new KeyboardType("NumberPassword", 7);

            /* renamed from: com.fusion.nodes.standard.TextFieldNode$KeyboardOptions$KeyboardType$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final KeyboardType m33244a(Object obj) {
                    Long lM60512g = AbstractC18807q.m60512g(obj);
                    Integer numValueOf = lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null;
                    return (numValueOf != null && numValueOf.intValue() == 0) ? KeyboardType.Text : (numValueOf != null && numValueOf.intValue() == 1) ? KeyboardType.Ascii : (numValueOf != null && numValueOf.intValue() == 2) ? KeyboardType.Number : (numValueOf != null && numValueOf.intValue() == 3) ? KeyboardType.Phone : (numValueOf != null && numValueOf.intValue() == 4) ? KeyboardType.Uri : (numValueOf != null && numValueOf.intValue() == 5) ? KeyboardType.Email : (numValueOf != null && numValueOf.intValue() == 6) ? KeyboardType.Password : (numValueOf != null && numValueOf.intValue() == 7) ? KeyboardType.NumberPassword : KeyboardType.Text;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ KeyboardType[] $values() {
                return new KeyboardType[]{Text, Ascii, Number, Phone, Uri, Email, Password, NumberPassword};
            }

            static {
                KeyboardType[] keyboardTypeArr$values = $values();
                $VALUES = keyboardTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(keyboardTypeArr$values);
                INSTANCE = new Companion(null);
            }

            private KeyboardType(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<KeyboardType> getEntries() {
                return $ENTRIES;
            }

            public static KeyboardType valueOf(String str) {
                return (KeyboardType) Enum.valueOf(KeyboardType.class, str);
            }

            public static KeyboardType[] values() {
                return (KeyboardType[]) $VALUES.clone();
            }
        }

        /* renamed from: com.fusion.nodes.standard.TextFieldNode$KeyboardOptions$a */
        public static final class C8829a {
            public /* synthetic */ C8829a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final KeyboardOptions m33245a() {
                return KeyboardOptions.f27406g;
            }

            /* renamed from: b */
            public final KeyboardOptions m33246b(Object obj) {
                if (!(obj instanceof Map)) {
                    return m33245a();
                }
                Map map = (Map) obj;
                Object obj2 = map.get("keyboard_capitalization");
                Object obj3 = map.get("keyboard_auto_correct");
                Object obj4 = map.get("keyboard_type");
                Object obj5 = map.get("keyboard_ime_action");
                Object obj6 = map.get("input_accessory_action");
                KeyboardCapitalization keyboardCapitalizationM33243a = KeyboardCapitalization.INSTANCE.m33243a(obj2);
                boolean zM60508c = AbstractC18807q.m60508c(obj3);
                KeyboardType keyboardTypeM33244a = KeyboardType.INSTANCE.m33244a(obj4);
                ImeAction.Companion companion = ImeAction.INSTANCE;
                return new KeyboardOptions(keyboardCapitalizationM33243a, zM60508c, keyboardTypeM33244a, companion.m33242a(obj5), companion.m33242a(obj6));
            }

            public C8829a() {
            }
        }

        static {
            KeyboardCapitalization keyboardCapitalization = KeyboardCapitalization.None;
            KeyboardType keyboardType = KeyboardType.Text;
            ImeAction imeAction = ImeAction.Default;
            f27406g = new KeyboardOptions(keyboardCapitalization, false, keyboardType, imeAction, imeAction);
        }

        public KeyboardOptions(KeyboardCapitalization capitalization, boolean z11, KeyboardType keyboardType, ImeAction imeAction, ImeAction inputAccessoryAction) {
            Intrinsics.checkNotNullParameter(capitalization, "capitalization");
            Intrinsics.checkNotNullParameter(keyboardType, "keyboardType");
            Intrinsics.checkNotNullParameter(imeAction, "imeAction");
            Intrinsics.checkNotNullParameter(inputAccessoryAction, "inputAccessoryAction");
            this.f27407a = capitalization;
            this.f27408b = z11;
            this.f27409c = keyboardType;
            this.f27410d = imeAction;
            this.f27411e = inputAccessoryAction;
        }

        /* renamed from: b */
        public final boolean m33238b() {
            return this.f27408b;
        }

        /* renamed from: c */
        public final KeyboardCapitalization m33239c() {
            return this.f27407a;
        }

        /* renamed from: d */
        public final ImeAction m33240d() {
            return this.f27410d;
        }

        /* renamed from: e */
        public final KeyboardType m33241e() {
            return this.f27409c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KeyboardOptions)) {
                return false;
            }
            KeyboardOptions keyboardOptions = (KeyboardOptions) obj;
            return this.f27407a == keyboardOptions.f27407a && this.f27408b == keyboardOptions.f27408b && this.f27409c == keyboardOptions.f27409c && this.f27410d == keyboardOptions.f27410d && this.f27411e == keyboardOptions.f27411e;
        }

        public int hashCode() {
            return (((((((this.f27407a.hashCode() * 31) + AbstractC2394o.m11299a(this.f27408b)) * 31) + this.f27409c.hashCode()) * 31) + this.f27410d.hashCode()) * 31) + this.f27411e.hashCode();
        }

        public String toString() {
            return "KeyboardOptions(capitalization=" + this.f27407a + ", autoCorrect=" + this.f27408b + ", keyboardType=" + this.f27409c + ", imeAction=" + this.f27410d + ", inputAccessoryAction=" + this.f27411e + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.TextFieldNode$a */
    public static final class C8830a {

        /* renamed from: a */
        public final C22302f f27413a;

        /* renamed from: b */
        public final C22302f f27414b;

        /* renamed from: c */
        public final C22302f f27415c;

        /* renamed from: d */
        public final C22302f f27416d;

        /* renamed from: e */
        public final C22302f f27417e;

        /* renamed from: f */
        public final C22302f f27418f;

        /* renamed from: com.fusion.nodes.standard.TextFieldNode$a$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f27419a;

            static {
                int[] iArr = new int[KeyboardOptions.ImeAction.values().length];
                try {
                    iArr[KeyboardOptions.ImeAction.Done.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[KeyboardOptions.ImeAction.f27412Go.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[KeyboardOptions.ImeAction.Next.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[KeyboardOptions.ImeAction.Previous.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[KeyboardOptions.ImeAction.Search.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[KeyboardOptions.ImeAction.Send.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f27419a = iArr;
            }
        }

        public C8830a(C22302f c22302f, C22302f c22302f2, C22302f c22302f3, C22302f c22302f4, C22302f c22302f5, C22302f c22302f6) {
            this.f27413a = c22302f;
            this.f27414b = c22302f2;
            this.f27415c = c22302f3;
            this.f27416d = c22302f4;
            this.f27417e = c22302f5;
            this.f27418f = c22302f6;
        }

        /* renamed from: a */
        public final boolean m33247a(KeyboardOptions.ImeAction imeAction) {
            C22302f c22302f;
            Intrinsics.checkNotNullParameter(imeAction, "imeAction");
            switch (a.f27419a[imeAction.ordinal()]) {
                case 1:
                    c22302f = this.f27413a;
                    break;
                case 2:
                    c22302f = this.f27414b;
                    break;
                case 3:
                    c22302f = this.f27415c;
                    break;
                case 4:
                    c22302f = this.f27416d;
                    break;
                case 5:
                    c22302f = this.f27417e;
                    break;
                case 6:
                    c22302f = this.f27418f;
                    break;
                default:
                    return false;
            }
            if (c22302f == null) {
                return false;
            }
            c22302f.m71179b();
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8830a)) {
                return false;
            }
            C8830a c8830a = (C8830a) obj;
            return Intrinsics.areEqual(this.f27413a, c8830a.f27413a) && Intrinsics.areEqual(this.f27414b, c8830a.f27414b) && Intrinsics.areEqual(this.f27415c, c8830a.f27415c) && Intrinsics.areEqual(this.f27416d, c8830a.f27416d) && Intrinsics.areEqual(this.f27417e, c8830a.f27417e) && Intrinsics.areEqual(this.f27418f, c8830a.f27418f);
        }

        public int hashCode() {
            C22302f c22302f = this.f27413a;
            int iHashCode = (c22302f == null ? 0 : c22302f.hashCode()) * 31;
            C22302f c22302f2 = this.f27414b;
            int iHashCode2 = (iHashCode + (c22302f2 == null ? 0 : c22302f2.hashCode())) * 31;
            C22302f c22302f3 = this.f27415c;
            int iHashCode3 = (iHashCode2 + (c22302f3 == null ? 0 : c22302f3.hashCode())) * 31;
            C22302f c22302f4 = this.f27416d;
            int iHashCode4 = (iHashCode3 + (c22302f4 == null ? 0 : c22302f4.hashCode())) * 31;
            C22302f c22302f5 = this.f27417e;
            int iHashCode5 = (iHashCode4 + (c22302f5 == null ? 0 : c22302f5.hashCode())) * 31;
            C22302f c22302f6 = this.f27418f;
            return iHashCode5 + (c22302f6 != null ? c22302f6.hashCode() : 0);
        }

        public String toString() {
            return "KeyboardActions(onDone=" + this.f27413a + ", onGo=" + this.f27414b + ", onNext=" + this.f27415c + ", onPrevious=" + this.f27416d + ", onSearch=" + this.f27417e + ", onSend=" + this.f27418f + ")";
        }
    }

    public TextFieldNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f text, InterfaceC8816f config, InterfaceC8816f lineHeight, TextNode.LineHeightStyle lineHeightStyle, InterfaceC8816f letterSpacing, InterfaceC8816f keyboardOptions, C8830a keyboardActions, C22302f c22302f, C22302f c22302f2, InterfaceC8816f isMultiLine) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(lineHeight, "lineHeight");
        Intrinsics.checkNotNullParameter(lineHeightStyle, "lineHeightStyle");
        Intrinsics.checkNotNullParameter(letterSpacing, "letterSpacing");
        Intrinsics.checkNotNullParameter(keyboardOptions, "keyboardOptions");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        Intrinsics.checkNotNullParameter(isMultiLine, "isMultiLine");
        this.f27391g = viewAttributes;
        this.f27392h = layoutAttributes;
        this.f27393i = tapAttributes;
        this.f27394j = text;
        this.f27395k = config;
        this.f27396l = lineHeight;
        this.f27397m = lineHeightStyle;
        this.f27398n = letterSpacing;
        this.f27399o = keyboardOptions;
        this.f27400p = keyboardActions;
        this.f27401q = c22302f;
        this.f27402r = c22302f2;
        this.f27403s = isMultiLine;
        this.f27404t = "TextField";
    }

    /* renamed from: B */
    public final InterfaceC8816f m33227B() {
        return this.f27395k;
    }

    /* renamed from: C */
    public final C8830a m33228C() {
        return this.f27400p;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33229D() {
        return this.f27399o;
    }

    /* renamed from: E */
    public final InterfaceC8816f m33230E() {
        return this.f27398n;
    }

    /* renamed from: F */
    public final InterfaceC8816f m33231F() {
        return this.f27396l;
    }

    /* renamed from: G */
    public final TextNode.LineHeightStyle m33232G() {
        return this.f27397m;
    }

    /* renamed from: H */
    public final C22302f m33233H() {
        return this.f27402r;
    }

    /* renamed from: I */
    public final C22302f m33234I() {
        return this.f27401q;
    }

    /* renamed from: J */
    public final InterfaceC8816f m33235J() {
        return this.f27394j;
    }

    /* renamed from: K */
    public final InterfaceC8816f m33236K() {
        return this.f27403s;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27404t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldNode)) {
            return false;
        }
        TextFieldNode textFieldNode = (TextFieldNode) obj;
        return Intrinsics.areEqual(this.f27391g, textFieldNode.f27391g) && Intrinsics.areEqual(this.f27392h, textFieldNode.f27392h) && Intrinsics.areEqual(this.f27393i, textFieldNode.f27393i) && Intrinsics.areEqual(this.f27394j, textFieldNode.f27394j) && Intrinsics.areEqual(this.f27395k, textFieldNode.f27395k) && Intrinsics.areEqual(this.f27396l, textFieldNode.f27396l) && Intrinsics.areEqual(this.f27397m, textFieldNode.f27397m) && Intrinsics.areEqual(this.f27398n, textFieldNode.f27398n) && Intrinsics.areEqual(this.f27399o, textFieldNode.f27399o) && Intrinsics.areEqual(this.f27400p, textFieldNode.f27400p) && Intrinsics.areEqual(this.f27401q, textFieldNode.f27401q) && Intrinsics.areEqual(this.f27402r, textFieldNode.f27402r) && Intrinsics.areEqual(this.f27403s, textFieldNode.f27403s);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f27391g.hashCode() * 31) + this.f27392h.hashCode()) * 31) + this.f27393i.hashCode()) * 31) + this.f27394j.hashCode()) * 31) + this.f27395k.hashCode()) * 31) + this.f27396l.hashCode()) * 31) + this.f27397m.hashCode()) * 31) + this.f27398n.hashCode()) * 31) + this.f27399o.hashCode()) * 31) + this.f27400p.hashCode()) * 31;
        C22302f c22302f = this.f27401q;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f27402r;
        return ((iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0)) * 31) + this.f27403s.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27392h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27393i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27391g;
    }

    public String toString() {
        return "TextFieldNode(viewAttributes=" + this.f27391g + ", layoutAttributes=" + this.f27392h + ", tapAttributes=" + this.f27393i + ", text=" + this.f27394j + ", config=" + this.f27395k + ", lineHeight=" + this.f27396l + ", lineHeightStyle=" + this.f27397m + ", letterSpacing=" + this.f27398n + ", keyboardOptions=" + this.f27399o + ", keyboardActions=" + this.f27400p + ", onTextChange=" + this.f27401q + ", onFocusedChange=" + this.f27402r + ", isMultiLine=" + this.f27403s + ")";
    }
}
