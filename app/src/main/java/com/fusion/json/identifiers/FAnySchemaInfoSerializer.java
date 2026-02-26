package com.fusion.json.identifiers;

import com.fusion.json.identifiers.FAnySchemaInfoSerializer;
import com.fusion.json.identifiers.InterfaceC8787a;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import p026ay.AbstractC3105a;
import p026ay.AbstractC3106b;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* loaded from: classes4.dex */
public final class FAnySchemaInfoSerializer implements InterfaceC20417b {

    /* renamed from: a */
    public static final FAnySchemaInfoSerializer f27188a = new FAnySchemaInfoSerializer();

    /* renamed from: b */
    public static final InterfaceC20417b f27189b;

    /* renamed from: c */
    public static final InterfaceC21492f f27190c;

    public static final class DescriptionSerializer implements InterfaceC20417b {

        /* renamed from: a */
        public static final DescriptionSerializer f27191a = new DescriptionSerializer();

        /* renamed from: b */
        public static final InterfaceC21492f f27192b = AbstractC21499m.m69004d("CustomDescription", new InterfaceC21492f[0], new Function1<C21487a, Unit>() { // from class: com.fusion.json.identifiers.FAnySchemaInfoSerializer$DescriptionSerializer$descriptor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21487a c21487a) {
                invoke2(c21487a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C21487a buildClassSerialDescriptor) {
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                AbstractC21491e.b bVar = AbstractC21491e.b.f63727a;
                C21487a.m68968b(buildClassSerialDescriptor, "d", AbstractC21499m.m69003c("DescriptionType", bVar), null, false, 12, null);
                C21487a.m68968b(buildClassSerialDescriptor, "a", AbstractC21499m.m69003c("DescriptionTypeName", AbstractC21491e.i.f63734a), null, true, 4, null);
                C21487a.m68968b(buildClassSerialDescriptor, "b", AbstractC21499m.m69005e("NestedDescription", new InterfaceC21492f[0], null, 4, null), null, true, 4, null);
                C21487a.m68968b(buildClassSerialDescriptor, "c", AbstractC21499m.m69003c("DescriptionElementTypeByte", bVar), null, true, 4, null);
            }
        });

        /* renamed from: b */
        public final InterfaceC8787a m32996b(byte b11, String str, InterfaceC8787a interfaceC8787a, byte b12) {
            if (b11 == 0) {
                if (str != null) {
                    return new InterfaceC8787a.e(str);
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            if (b11 == 1) {
                if (interfaceC8787a != null) {
                    return new InterfaceC8787a.c(interfaceC8787a);
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            if (b11 == 2) {
                if (interfaceC8787a != null) {
                    return new InterfaceC8787a.b(interfaceC8787a);
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            if (b11 == 3) {
                return new InterfaceC8787a.d(b12);
            }
            if (b11 == 4) {
                return InterfaceC8787a.a.f27193a;
            }
            throw new IllegalStateException(("Unknown type: " + ((int) b11)).toString());
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8787a deserialize(InterfaceC21831e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
            String strMo60357D = null;
            InterfaceC8787a interfaceC8787aM14468a = null;
            byte bMo60360e = -1;
            byte bMo60360e2 = -1;
            while (true) {
                DescriptionSerializer descriptionSerializer = f27191a;
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptionSerializer.getDescriptor());
                if (iMo60093w == -1) {
                    InterfaceC8787a interfaceC8787aM32996b = descriptionSerializer.m32996b(bMo60360e, strMo60357D, interfaceC8787aM14468a, bMo60360e2);
                    interfaceC21829cMo60071b.mo60072c(descriptor);
                    return interfaceC8787aM32996b;
                }
                if (iMo60093w == 0) {
                    bMo60360e = interfaceC21829cMo60071b.mo60360e(descriptionSerializer.getDescriptor(), 0);
                } else if (iMo60093w == 1) {
                    strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptionSerializer.getDescriptor(), 1);
                } else if (iMo60093w == 2) {
                    interfaceC8787aM14468a = AbstractC3105a.m14468a(interfaceC21829cMo60071b, descriptionSerializer.getDescriptor(), 2);
                } else {
                    if (iMo60093w != 3) {
                        throw new IllegalStateException(("Unexpected index: " + iMo60093w).toString());
                    }
                    bMo60360e2 = interfaceC21829cMo60071b.mo60360e(descriptionSerializer.getDescriptor(), 3);
                }
            }
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, InterfaceC8787a value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor);
            if (value instanceof InterfaceC8787a.e) {
                DescriptionSerializer descriptionSerializer = f27191a;
                interfaceC21830dMo60114b.mo69758p(descriptionSerializer.getDescriptor(), 0, (byte) 0);
                interfaceC21830dMo60114b.mo69759s(descriptionSerializer.getDescriptor(), 1, ((InterfaceC8787a.e) value).m33003a());
            } else if (value instanceof InterfaceC8787a.c) {
                DescriptionSerializer descriptionSerializer2 = f27191a;
                interfaceC21830dMo60114b.mo69758p(descriptionSerializer2.getDescriptor(), 0, (byte) 1);
                AbstractC3106b.m14469a(interfaceC21830dMo60114b, descriptionSerializer2.getDescriptor(), 2, ((InterfaceC8787a.c) value).m33000a());
            } else if (value instanceof InterfaceC8787a.b) {
                DescriptionSerializer descriptionSerializer3 = f27191a;
                interfaceC21830dMo60114b.mo69758p(descriptionSerializer3.getDescriptor(), 0, (byte) 2);
                AbstractC3106b.m14469a(interfaceC21830dMo60114b, descriptionSerializer3.getDescriptor(), 2, ((InterfaceC8787a.b) value).m32999a());
            } else if (value instanceof InterfaceC8787a.d) {
                DescriptionSerializer descriptionSerializer4 = f27191a;
                interfaceC21830dMo60114b.mo69758p(descriptionSerializer4.getDescriptor(), 0, (byte) 3);
                interfaceC21830dMo60114b.mo69758p(descriptionSerializer4.getDescriptor(), 3, ((InterfaceC8787a.d) value).m33002b());
            } else if (Intrinsics.areEqual(value, InterfaceC8787a.a.f27193a)) {
                interfaceC21830dMo60114b.mo69758p(f27191a.getDescriptor(), 0, (byte) 4);
            }
            interfaceC21830dMo60114b.mo60221c(descriptor);
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public InterfaceC21492f getDescriptor() {
            return f27192b;
        }
    }

    static {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        f27189b = AbstractC20722a.m66300k(AbstractC20722a.m66287I(stringCompanionObject), AbstractC20722a.m66300k(AbstractC20722a.m66287I(stringCompanionObject), DescriptionSerializer.f27191a));
        f27190c = AbstractC21499m.m69004d("FAnySchemaInfo", new InterfaceC21492f[0], new Function1<C21487a, Unit>() { // from class: com.fusion.json.identifiers.FAnySchemaInfoSerializer$descriptor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21487a c21487a) {
                invoke2(c21487a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C21487a buildClassSerialDescriptor) {
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                C21487a.m68968b(buildClassSerialDescriptor, "a", FAnySchemaInfoSerializer.f27189b.getDescriptor(), null, false, 12, null);
                C21487a.m68968b(buildClassSerialDescriptor, "b", FAnySchemaInfoSerializer.DescriptionSerializer.f27191a.getDescriptor(), null, false, 12, null);
            }
        });
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8788b deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        Map map = null;
        InterfaceC8787a interfaceC8787aM14468a = null;
        while (true) {
            FAnySchemaInfoSerializer fAnySchemaInfoSerializer = f27188a;
            int iMo60093w = interfaceC21829cMo60071b.mo60093w(fAnySchemaInfoSerializer.getDescriptor());
            if (iMo60093w == -1) {
                if (map == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (interfaceC8787aM14468a == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                C8788b c8788b = new C8788b(map, interfaceC8787aM14468a);
                interfaceC21829cMo60071b.mo60072c(descriptor);
                return c8788b;
            }
            if (iMo60093w == 0) {
                map = (Map) InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, fAnySchemaInfoSerializer.getDescriptor(), 0, f27189b, null, 8, null);
            } else {
                if (iMo60093w != 1) {
                    throw new IllegalStateException(("Unexpected index: " + iMo60093w).toString());
                }
                interfaceC8787aM14468a = AbstractC3105a.m14468a(interfaceC21829cMo60071b, fAnySchemaInfoSerializer.getDescriptor(), 1);
            }
        }
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, C8788b value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor);
        FAnySchemaInfoSerializer fAnySchemaInfoSerializer = f27188a;
        interfaceC21830dMo60114b.mo69755k(fAnySchemaInfoSerializer.getDescriptor(), 0, f27189b, value.m33005b());
        AbstractC3106b.m14469a(interfaceC21830dMo60114b, fAnySchemaInfoSerializer.getDescriptor(), 1, value.m33004a());
        interfaceC21830dMo60114b.mo60221c(descriptor);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f27190c;
    }
}
