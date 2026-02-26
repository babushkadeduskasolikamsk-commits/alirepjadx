package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.internal.format.C18617f;
import kotlinx.datetime.internal.format.parser.AbstractC18640j;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;
import kotlinx.datetime.internal.format.parser.ParseException;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.format.a */
/* loaded from: classes6.dex */
public abstract class AbstractC18567a implements InterfaceC18585j {
    public /* synthetic */ AbstractC18567a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // kotlinx.datetime.format.InterfaceC18585j
    /* renamed from: a */
    public String mo59632a(Object obj) {
        StringBuilder sb2 = new StringBuilder();
        InterfaceC20119e.a.m64517a(mo59634c().mo59847a(), mo59636e(obj), sb2, false, 4, null);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // kotlinx.datetime.format.InterfaceC18585j
    /* renamed from: b */
    public Object mo59633b(CharSequence input) {
        CharSequence charSequence;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            charSequence = input;
            try {
                try {
                    return mo59637f(AbstractC18640j.m59912c(AbstractC18640j.m59910a(mo59634c().mo59848b()), charSequence, mo59635d(), 0, 4, null));
                } catch (IllegalArgumentException e11) {
                    String message = e11.getMessage();
                    if (message == null) {
                        str = "The value parsed from '" + ((Object) charSequence) + "' is invalid";
                    } else {
                        str = message + " (when parsing '" + ((Object) charSequence) + "')";
                    }
                    throw new DateTimeFormatException(str, e11);
                }
            } catch (ParseException e12) {
                e = e12;
                throw new DateTimeFormatException("Failed to parse value from '" + ((Object) charSequence) + '\'', e);
            }
        } catch (ParseException e13) {
            e = e13;
            charSequence = input;
        }
    }

    /* renamed from: c */
    public abstract C18617f mo59634c();

    /* renamed from: d */
    public abstract InterfaceC18633c mo59635d();

    /* renamed from: e */
    public abstract InterfaceC18633c mo59636e(Object obj);

    /* renamed from: f */
    public abstract Object mo59637f(InterfaceC18633c interfaceC18633c);

    public AbstractC18567a() {
    }
}
