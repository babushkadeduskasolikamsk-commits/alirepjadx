package ua0;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.C21487a;
import sa0.InterfaceC21492f;

/* renamed from: ua0.w1 */
/* loaded from: classes3.dex */
public final class C22183w1 extends AbstractC22190y0 {

    /* renamed from: c */
    public final InterfaceC21492f f65820c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22183w1(final InterfaceC20417b keySerializer, final InterfaceC20417b valueSerializer) {
        super(keySerializer, valueSerializer, null);
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        this.f65820c = AbstractC21499m.m69004d("kotlin.Pair", new InterfaceC21492f[0], new Function1() { // from class: ua0.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22183w1.m70678g(keySerializer, valueSerializer, (C21487a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m70678g(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2, C21487a buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        C21487a.m68968b(buildClassSerialDescriptor, "first", interfaceC20417b.getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildClassSerialDescriptor, "second", interfaceC20417b2.getDescriptor(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65820c;
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object mo70536a(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.getFirst();
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Object mo70537c(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.getSecond();
    }

    @Override // ua0.AbstractC22190y0
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Pair mo70538e(Object obj, Object obj2) {
        return TuplesKt.m57998to(obj, obj2);
    }
}
