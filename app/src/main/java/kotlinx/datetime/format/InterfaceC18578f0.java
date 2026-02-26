package kotlinx.datetime.format;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.format.InterfaceC18587k;

/* renamed from: kotlinx.datetime.format.f0 */
/* loaded from: classes6.dex */
public interface InterfaceC18578f0 {

    /* renamed from: a */
    public static final a f53919a = a.f53920a;

    /* renamed from: kotlinx.datetime.format.f0$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f53920a = new a();

        /* renamed from: a */
        public final InterfaceC18578f0 m59698a(String pattern) {
            List list;
            List list2;
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            List listMutableListOf = CollectionsKt.mutableListOf(new ArrayList());
            int length = pattern.length();
            String str = "";
            Character chValueOf = null;
            int i11 = 0;
            boolean z11 = false;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = pattern.charAt(i12);
                if (chValueOf != null && cCharAt == chValueOf.charValue()) {
                    i11++;
                } else if (!z11) {
                    if (i11 > 0) {
                        List list3 = (List) CollectionsKt.last(listMutableListOf);
                        if (list3 != null) {
                            Intrinsics.checkNotNull(chValueOf);
                            list3.add(UnicodeKt.m59619l(chValueOf.charValue(), i11));
                        }
                        chValueOf = null;
                        i11 = 0;
                    }
                    if (UnicodeKt.f53908a.contains(Character.valueOf(cCharAt))) {
                        if (!Intrinsics.areEqual(str, "")) {
                            List list4 = (List) CollectionsKt.last(listMutableListOf);
                            if (list4 != null) {
                                list4.add(new e(str));
                            }
                            str = "";
                        }
                        if (cCharAt == '\'') {
                            str = "";
                            z11 = true;
                        } else if (cCharAt == '[') {
                            listMutableListOf.add(new ArrayList());
                        } else if (cCharAt == ']') {
                            List list5 = (List) CollectionsKt.removeLast(listMutableListOf);
                            if (list5 == null) {
                                throw new IllegalArgumentException("Unmatched closing bracket");
                            }
                            List list6 = (List) CollectionsKt.last(listMutableListOf);
                            if (list6 != null) {
                                list6.add(new c(new d(list5)));
                            }
                        } else {
                            chValueOf = Character.valueOf(cCharAt);
                            i11 = 1;
                        }
                    } else {
                        str = str + cCharAt;
                    }
                } else if (cCharAt == '\'') {
                    List list7 = (List) CollectionsKt.last(listMutableListOf);
                    if (list7 != null) {
                        if (str.length() == 0) {
                            str = "'";
                        }
                        list7.add(new e(str));
                    }
                    str = "";
                    z11 = false;
                } else {
                    str = str + cCharAt;
                }
            }
            if (i11 > 0 && (list2 = (List) CollectionsKt.last(listMutableListOf)) != null) {
                Intrinsics.checkNotNull(chValueOf);
                list2.add(UnicodeKt.m59619l(chValueOf.charValue(), i11));
            }
            if (!Intrinsics.areEqual(str, "") && (list = (List) CollectionsKt.last(listMutableListOf)) != null) {
                list.add(new e(str));
            }
            List list8 = (List) CollectionsKt.removeLast(listMutableListOf);
            if (list8 != null) {
                return new d(list8);
            }
            throw new IllegalArgumentException("Unmatched opening bracket");
        }
    }

    /* renamed from: kotlinx.datetime.format.f0$b */
    public static abstract class b implements InterfaceC18578f0 {

        /* renamed from: kotlinx.datetime.format.f0$b$a */
        public static abstract class a extends b {

            /* renamed from: kotlinx.datetime.format.f0$b$a$a, reason: collision with other inner class name */
            public static final class C23781a extends a {

                /* renamed from: b */
                public final int f53921b;

                /* renamed from: c */
                public final char f53922c;

                public C23781a(int i11) {
                    super(null);
                    this.f53921b = i11;
                    this.f53922c = 'U';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53921b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53922c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("cyclic-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$b, reason: collision with other inner class name */
            public static final class C23782b extends a {

                /* renamed from: b */
                public final int f53923b;

                /* renamed from: c */
                public final char f53924c;

                public C23782b(int i11) {
                    super(null);
                    this.f53923b = i11;
                    this.f53924c = 'd';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53923b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53924c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59773w(Padding.NONE);
                    } else if (iMo59699a == 2) {
                        builder.mo59773w(Padding.ZERO);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$c */
            public static final class c extends a {

                /* renamed from: b */
                public final int f53925b;

                /* renamed from: c */
                public final char f53926c;

                public c(int i11) {
                    super(null);
                    this.f53925b = i11;
                    this.f53926c = 'E';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53925b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53926c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$d */
            public static final class d extends a {

                /* renamed from: b */
                public final int f53927b;

                /* renamed from: c */
                public final char f53928c;

                public d(int i11) {
                    super(null);
                    this.f53927b = i11;
                    this.f53928c = 'F';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53927b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53928c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("day-of-week-in-month", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$e */
            public static final class e extends a {

                /* renamed from: b */
                public final int f53929b;

                /* renamed from: c */
                public final char f53930c;

                public e(int i11) {
                    super(null);
                    this.f53929b = i11;
                    this.f53930c = 'D';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53929b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53930c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("day-of-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$f */
            public static final class f extends a {

                /* renamed from: b */
                public final int f53931b;

                /* renamed from: c */
                public final char f53932c;

                public f(int i11) {
                    super(null);
                    this.f53931b = i11;
                    this.f53932c = 'G';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53931b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53932c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$g */
            public static final class g extends a {

                /* renamed from: b */
                public final int f53933b;

                /* renamed from: c */
                public final char f53934c;

                public g(int i11) {
                    super(null);
                    this.f53933b = i11;
                    this.f53934c = 'e';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53933b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53934c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$h */
            public static final class h extends a {

                /* renamed from: b */
                public final int f53935b;

                /* renamed from: c */
                public final char f53936c;

                public h(int i11) {
                    super(null);
                    this.f53935b = i11;
                    this.f53936c = 'g';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53935b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53936c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("modified-julian-day", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$i */
            public static final class i extends a {

                /* renamed from: b */
                public final int f53937b;

                /* renamed from: c */
                public final char f53938c;

                public i(int i11) {
                    super(null);
                    this.f53937b = i11;
                    this.f53938c = 'M';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53937b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53938c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59758c(Padding.NONE);
                        return;
                    }
                    if (iMo59699a == 2) {
                        builder.mo59758c(Padding.ZERO);
                    } else {
                        if (iMo59699a == 3 || iMo59699a == 4 || iMo59699a == 5) {
                            UnicodeKt.m59618k(this, null, 1, null);
                            throw new KotlinNothingValueException();
                        }
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$j */
            public static final class j extends a {

                /* renamed from: b */
                public final int f53939b;

                /* renamed from: c */
                public final char f53940c;

                public j(int i11) {
                    super(null);
                    this.f53939b = i11;
                    this.f53940c = 'Q';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53939b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53940c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1 || iMo59699a == 2) {
                        UnicodeKt.m59622o("quarter-of-year", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                    if (iMo59699a == 3 || iMo59699a == 4 || iMo59699a == 5) {
                        UnicodeKt.m59618k(this, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    UnicodeKt.m59620m(this);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$k */
            public static final class k extends a {

                /* renamed from: b */
                public final int f53941b;

                /* renamed from: c */
                public final char f53942c;

                public k(int i11) {
                    super(null);
                    this.f53941b = i11;
                    this.f53942c = 'r';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53941b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53942c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("related-gregorian-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$l */
            public static final class l extends a {

                /* renamed from: b */
                public final int f53943b;

                /* renamed from: c */
                public final char f53944c;

                public l(int i11) {
                    super(null);
                    this.f53943b = i11;
                    this.f53944c = 'c';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53943b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53944c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$m */
            public static final class m extends a {

                /* renamed from: b */
                public final int f53945b;

                /* renamed from: c */
                public final char f53946c;

                public m(int i11) {
                    super(null);
                    this.f53945b = i11;
                    this.f53946c = 'L';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53945b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53946c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59758c(Padding.NONE);
                        return;
                    }
                    if (iMo59699a == 2) {
                        builder.mo59758c(Padding.ZERO);
                    } else {
                        if (iMo59699a == 3 || iMo59699a == 4 || iMo59699a == 5) {
                            UnicodeKt.m59618k(this, null, 1, null);
                            throw new KotlinNothingValueException();
                        }
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$n */
            public static final class n extends a {

                /* renamed from: b */
                public final int f53947b;

                /* renamed from: c */
                public final char f53948c;

                public n(int i11) {
                    super(null);
                    this.f53947b = i11;
                    this.f53948c = 'q';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53947b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53948c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1 || iMo59699a == 2) {
                        UnicodeKt.m59622o("standalone-quarter-of-year", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                    if (iMo59699a == 3 || iMo59699a == 4 || iMo59699a == 5) {
                        UnicodeKt.m59618k(this, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    UnicodeKt.m59620m(this);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$o */
            public static final class o extends a {

                /* renamed from: b */
                public final int f53949b;

                /* renamed from: c */
                public final char f53950c;

                public o(int i11) {
                    super(null);
                    this.f53949b = i11;
                    this.f53950c = 'Y';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53949b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53950c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("week-based-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$p */
            public static final class p extends a {

                /* renamed from: b */
                public final int f53951b;

                /* renamed from: c */
                public final char f53952c;

                public p(int i11) {
                    super(null);
                    this.f53951b = i11;
                    this.f53952c = 'W';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53951b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53952c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("week-of-month", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$q */
            public static final class q extends a {

                /* renamed from: b */
                public final int f53953b;

                /* renamed from: c */
                public final char f53954c;

                public q(int i11) {
                    super(null);
                    this.f53953b = i11;
                    this.f53954c = 'w';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53953b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53954c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59622o("week-of-week-based-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$r */
            public static final class r extends a {

                /* renamed from: b */
                public final int f53955b;

                /* renamed from: c */
                public final char f53956c;

                public r(int i11) {
                    super(null);
                    this.f53955b = i11;
                    this.f53956c = 'u';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53955b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53956c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59768r(Padding.NONE);
                        return;
                    }
                    if (iMo59699a == 2) {
                        builder.mo59761g(2000);
                        return;
                    }
                    if (iMo59699a == 3) {
                        UnicodeKt.m59623p(this, mo59699a());
                        throw new KotlinNothingValueException();
                    }
                    if (iMo59699a == 4) {
                        builder.mo59768r(Padding.ZERO);
                    } else {
                        UnicodeKt.m59623p(this, mo59699a());
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$a$s */
            public static final class s extends a {

                /* renamed from: b */
                public final int f53957b;

                /* renamed from: c */
                public final char f53958c;

                public s(int i11) {
                    super(null);
                    this.f53957b = i11;
                    this.f53958c = 'y';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53957b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53958c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.a
                /* renamed from: c */
                public void mo59701c(InterfaceC18587k.a builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        LocalDateFormatKt.m59589e(builder, Padding.NONE);
                        return;
                    }
                    if (iMo59699a == 2) {
                        LocalDateFormatKt.m59590f(builder, 2000);
                        return;
                    }
                    if (iMo59699a == 3) {
                        UnicodeKt.m59623p(this, mo59699a());
                        throw new KotlinNothingValueException();
                    }
                    if (iMo59699a == 4) {
                        LocalDateFormatKt.m59589e(builder, Padding.ZERO);
                    } else {
                        UnicodeKt.m59623p(this, mo59699a());
                        throw new KotlinNothingValueException();
                    }
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public abstract void mo59701c(InterfaceC18587k.a aVar);

            public a() {
                super(null);
            }
        }

        /* renamed from: kotlinx.datetime.format.f0$b$b, reason: collision with other inner class name */
        public static abstract class AbstractC23783b extends b {

            /* renamed from: kotlinx.datetime.format.f0$b$b$a */
            public static final class a extends AbstractC23783b {

                /* renamed from: b */
                public final int f53959b;

                /* renamed from: c */
                public final char f53960c;

                public a(int i11) {
                    super(null);
                    this.f53959b = i11;
                    this.f53960c = 'O';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53959b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53960c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: e */
                public WhenToOutput mo59716e() {
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: f */
                public WhenToOutput mo59717f() {
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public Void mo59714c(InterfaceC18587k.e builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$b$b, reason: collision with other inner class name */
            public static final class C23784b extends AbstractC23783b {

                /* renamed from: b */
                public final int f53961b;

                /* renamed from: c */
                public final char f53962c;

                public C23784b(int i11) {
                    super(null);
                    this.f53961b = i11;
                    this.f53962c = 'X';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53961b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53962c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: c */
                public void mo59714c(InterfaceC18587k.e builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        m59715d(builder, true, false);
                        return;
                    }
                    if (iMo59699a == 2) {
                        m59715d(builder, true, false);
                        return;
                    }
                    if (iMo59699a == 3) {
                        m59715d(builder, true, true);
                        return;
                    }
                    if (iMo59699a == 4) {
                        m59715d(builder, true, false);
                    } else if (iMo59699a == 5) {
                        m59715d(builder, true, true);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: e */
                public WhenToOutput mo59716e() {
                    return mo59699a() == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: f */
                public WhenToOutput mo59717f() {
                    return mo59699a() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$b$c */
            public static final class c extends AbstractC23783b {

                /* renamed from: b */
                public final int f53963b;

                /* renamed from: c */
                public final char f53964c;

                public c(int i11) {
                    super(null);
                    this.f53963b = i11;
                    this.f53964c = 'x';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53963b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53964c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: c */
                public void mo59714c(InterfaceC18587k.e builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        m59715d(builder, false, false);
                        return;
                    }
                    if (iMo59699a == 2) {
                        m59715d(builder, false, false);
                        return;
                    }
                    if (iMo59699a == 3) {
                        m59715d(builder, false, true);
                        return;
                    }
                    if (iMo59699a == 4) {
                        m59715d(builder, false, false);
                    } else if (iMo59699a == 5) {
                        m59715d(builder, false, true);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: e */
                public WhenToOutput mo59716e() {
                    return mo59699a() == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: f */
                public WhenToOutput mo59717f() {
                    return mo59699a() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$b$d */
            public static final class d extends AbstractC23783b {

                /* renamed from: b */
                public final int f53965b;

                /* renamed from: c */
                public final char f53966c;

                public d(int i11) {
                    super(null);
                    this.f53965b = i11;
                    this.f53966c = 'Z';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53965b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53966c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: c */
                public void mo59714c(InterfaceC18587k.e builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1 || iMo59699a == 2 || iMo59699a == 3) {
                        m59715d(builder, false, false);
                        return;
                    }
                    if (iMo59699a == 4) {
                        new a(4).mo59714c(builder);
                        throw new KotlinNothingValueException();
                    }
                    if (iMo59699a == 5) {
                        m59715d(builder, false, true);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: e */
                public WhenToOutput mo59716e() {
                    return WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.AbstractC23783b
                /* renamed from: f */
                public WhenToOutput mo59717f() {
                    return mo59699a() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            public /* synthetic */ AbstractC23783b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public abstract void mo59714c(InterfaceC18587k.e eVar);

            /* renamed from: d */
            public final void m59715d(InterfaceC18587k.e eVar, boolean z11, boolean z12) {
                Intrinsics.checkNotNullParameter(eVar, "<this>");
                UtcOffsetFormatKt.m59629f(eVar, z11, z12, mo59716e(), mo59717f());
            }

            /* renamed from: e */
            public abstract WhenToOutput mo59716e();

            /* renamed from: f */
            public abstract WhenToOutput mo59717f();

            public AbstractC23783b() {
                super(null);
            }
        }

        /* renamed from: kotlinx.datetime.format.f0$b$c */
        public static abstract class c extends b {

            /* renamed from: kotlinx.datetime.format.f0$b$c$a */
            public static final class a extends c {

                /* renamed from: b */
                public final int f53967b;

                /* renamed from: c */
                public final char f53968c;

                public a(int i11) {
                    super(null);
                    this.f53967b = i11;
                    this.f53968c = 'h';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53967b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53968c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59719c(InterfaceC18587k.d builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$c$b, reason: collision with other inner class name */
            public static final class C23785b extends c {

                /* renamed from: b */
                public final int f53969b;

                /* renamed from: c */
                public final char f53970c;

                public C23785b(int i11) {
                    super(null);
                    this.f53969b = i11;
                    this.f53970c = 'a';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53969b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53970c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59719c(InterfaceC18587k.d builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$c$c, reason: collision with other inner class name */
            public static final class C23786c extends c {

                /* renamed from: b */
                public final int f53971b;

                /* renamed from: c */
                public final char f53972c;

                public C23786c(int i11) {
                    super(null);
                    this.f53971b = i11;
                    this.f53972c = 'H';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53971b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53972c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                /* renamed from: c */
                public void mo59719c(InterfaceC18587k.d builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59770t(Padding.NONE);
                    } else if (iMo59699a == 2) {
                        builder.mo59770t(Padding.ZERO);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$c$d */
            public static final class d extends c {

                /* renamed from: b */
                public final int f53973b;

                /* renamed from: c */
                public final char f53974c;

                public d(int i11) {
                    super(null);
                    this.f53973b = i11;
                    this.f53974c = 'm';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53973b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53974c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                /* renamed from: c */
                public void mo59719c(InterfaceC18587k.d builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int iMo59699a = mo59699a();
                    if (iMo59699a == 1) {
                        builder.mo59766o(Padding.NONE);
                    } else if (iMo59699a == 2) {
                        builder.mo59766o(Padding.ZERO);
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$c$e */
            public static abstract class e extends c {

                /* renamed from: kotlinx.datetime.format.f0$b$c$e$a */
                public static final class a extends e {

                    /* renamed from: b */
                    public final int f53975b;

                    /* renamed from: c */
                    public final char f53976c;

                    public a(int i11) {
                        super(null);
                        this.f53975b = i11;
                        this.f53976c = 's';
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: a */
                    public int mo59699a() {
                        return this.f53975b;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: b */
                    public char mo59700b() {
                        return this.f53976c;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                    /* renamed from: c */
                    public void mo59719c(InterfaceC18587k.d builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        int iMo59699a = mo59699a();
                        if (iMo59699a == 1) {
                            builder.mo59767p(Padding.NONE);
                        } else if (iMo59699a == 2) {
                            builder.mo59767p(Padding.ZERO);
                        } else {
                            UnicodeKt.m59620m(this);
                            throw new KotlinNothingValueException();
                        }
                    }
                }

                public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public e() {
                    super(null);
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$c$f */
            public static abstract class f extends e {

                /* renamed from: kotlinx.datetime.format.f0$b$c$f$a */
                public static final class a extends f {

                    /* renamed from: b */
                    public final int f53977b;

                    /* renamed from: c */
                    public final char f53978c;

                    public a(int i11) {
                        super(null);
                        this.f53977b = i11;
                        this.f53978c = 'S';
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: a */
                    public int mo59699a() {
                        return this.f53977b;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: b */
                    public char mo59700b() {
                        return this.f53978c;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                    /* renamed from: c */
                    public void mo59719c(InterfaceC18587k.d builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        builder.mo59764l(mo59699a());
                    }
                }

                /* renamed from: kotlinx.datetime.format.f0$b$c$f$b, reason: collision with other inner class name */
                public static final class C23787b extends f {

                    /* renamed from: b */
                    public final int f53979b;

                    /* renamed from: c */
                    public final char f53980c;

                    public C23787b(int i11) {
                        super(null);
                        this.f53979b = i11;
                        this.f53980c = 'A';
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: a */
                    public int mo59699a() {
                        return this.f53979b;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: b */
                    public char mo59700b() {
                        return this.f53980c;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                    /* renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Void mo59719c(InterfaceC18587k.d builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.m59622o("millisecond-of-day", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                }

                /* renamed from: kotlinx.datetime.format.f0$b$c$f$c, reason: collision with other inner class name */
                public static final class C23788c extends f {

                    /* renamed from: b */
                    public final int f53981b;

                    /* renamed from: c */
                    public final char f53982c;

                    public C23788c(int i11) {
                        super(null);
                        this.f53981b = i11;
                        this.f53982c = 'N';
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: a */
                    public int mo59699a() {
                        return this.f53981b;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: b */
                    public char mo59700b() {
                        return this.f53982c;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                    /* renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Void mo59719c(InterfaceC18587k.d builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.m59622o("nanosecond-of-day", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                }

                /* renamed from: kotlinx.datetime.format.f0$b$c$f$d */
                public static final class d extends f {

                    /* renamed from: b */
                    public final int f53983b;

                    /* renamed from: c */
                    public final char f53984c;

                    public d(int i11) {
                        super(null);
                        this.f53983b = i11;
                        this.f53984c = 'n';
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: a */
                    public int mo59699a() {
                        return this.f53983b;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                    /* renamed from: b */
                    public char mo59700b() {
                        return this.f53984c;
                    }

                    @Override // kotlinx.datetime.format.InterfaceC18578f0.b.c
                    /* renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Void mo59719c(InterfaceC18587k.d builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.m59621n("nano-of-second", "Maybe you meant 'S' instead of 'n'?");
                        throw new KotlinNothingValueException();
                    }
                }

                public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public f() {
                    super(null);
                }
            }

            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public abstract void mo59719c(InterfaceC18587k.d dVar);

            public c() {
                super(null);
            }
        }

        /* renamed from: kotlinx.datetime.format.f0$b$d */
        public static abstract class d extends b {

            /* renamed from: kotlinx.datetime.format.f0$b$d$a */
            public static final class a extends d {

                /* renamed from: b */
                public final int f53985b;

                /* renamed from: c */
                public final char f53986c;

                public a(int i11) {
                    super(null);
                    this.f53985b = i11;
                    this.f53986c = 'v';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53985b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53986c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.d
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59725c(InterfaceC18587k.c builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59618k(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$d$b, reason: collision with other inner class name */
            public static final class C23789b extends d {

                /* renamed from: b */
                public final int f53987b;

                /* renamed from: c */
                public final char f53988c;

                public C23789b(int i11) {
                    super(null);
                    this.f53987b = i11;
                    this.f53988c = 'V';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53987b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53988c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.d
                /* renamed from: c */
                public void mo59725c(InterfaceC18587k.c builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    if (mo59699a() == 2) {
                        builder.mo59759d();
                    } else {
                        UnicodeKt.m59620m(this);
                        throw new KotlinNothingValueException();
                    }
                }
            }

            /* renamed from: kotlinx.datetime.format.f0$b$d$c */
            public static final class c extends d {

                /* renamed from: b */
                public final int f53989b;

                /* renamed from: c */
                public final char f53990c;

                public c(int i11) {
                    super(null);
                    this.f53989b = i11;
                    this.f53990c = 'z';
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: a */
                public int mo59699a() {
                    return this.f53989b;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b
                /* renamed from: b */
                public char mo59700b() {
                    return this.f53990c;
                }

                @Override // kotlinx.datetime.format.InterfaceC18578f0.b.d
                /* renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void mo59725c(InterfaceC18587k.c builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.m59617j(this, "Format 'V' can be used to format time zone IDs in a locale-invariant manner.");
                    throw new KotlinNothingValueException();
                }
            }

            public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public abstract void mo59725c(InterfaceC18587k.c cVar);

            public d() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public abstract int mo59699a();

        /* renamed from: b */
        public abstract char mo59700b();

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return mo59700b() == bVar.mo59700b() && mo59699a() == bVar.mo59699a();
        }

        public int hashCode() {
            return (mo59700b() * 31) + mo59699a();
        }

        public String toString() {
            return StringsKt.repeat(String.valueOf(mo59700b()), mo59699a());
        }

        public b() {
        }
    }

    /* renamed from: kotlinx.datetime.format.f0$c */
    public static final class c implements InterfaceC18578f0 {

        /* renamed from: b */
        public final InterfaceC18578f0 f53991b;

        public c(InterfaceC18578f0 format) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.f53991b = format;
        }

        /* renamed from: a */
        public final InterfaceC18578f0 m59728a() {
            return this.f53991b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f53991b, ((c) obj).f53991b);
        }

        public int hashCode() {
            return this.f53991b.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            sb2.append(this.f53991b);
            sb2.append(']');
            return sb2.toString();
        }
    }

    /* renamed from: kotlinx.datetime.format.f0$d */
    public static final class d implements InterfaceC18578f0 {

        /* renamed from: b */
        public final List f53992b;

        public d(List formats) {
            Intrinsics.checkNotNullParameter(formats, "formats");
            this.f53992b = formats;
        }

        /* renamed from: a */
        public final List m59729a() {
            return this.f53992b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f53992b, ((d) obj).f53992b);
        }

        public int hashCode() {
            return this.f53992b.hashCode();
        }

        public String toString() {
            return CollectionsKt.joinToString$default(this.f53992b, "", null, null, 0, null, null, 62, null);
        }
    }

    /* renamed from: kotlinx.datetime.format.f0$e */
    public static final class e implements InterfaceC18578f0 {

        /* renamed from: b */
        public final String f53993b;

        public e(String literal) {
            Intrinsics.checkNotNullParameter(literal, "literal");
            this.f53993b = literal;
        }

        /* renamed from: a */
        public final String m59730a() {
            return this.f53993b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.areEqual(this.f53993b, ((e) obj).f53993b);
        }

        public int hashCode() {
            return this.f53993b.hashCode();
        }

        public String toString() {
            if (Intrinsics.areEqual(this.f53993b, "'")) {
                return "''";
            }
            String str = this.f53993b;
            for (int i11 = 0; i11 < str.length(); i11++) {
                if (Character.isLetter(str.charAt(i11))) {
                    return '\'' + this.f53993b + '\'';
                }
            }
            return this.f53993b.length() == 0 ? "" : this.f53993b;
        }
    }
}
