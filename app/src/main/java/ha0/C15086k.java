package ha0;

import java.util.regex.Pattern;

/* renamed from: ha0.k */
/* loaded from: classes6.dex */
public final class C15086k implements InterfaceC15088m {

    /* renamed from: b */
    public static final Pattern f44646b = Pattern.compile("^[\\p{L}\\p{N}]+$");

    /* renamed from: a */
    public final String f44647a;

    public C15086k(String str) {
        this.f44647a = str + "_";
    }

    @Override // ha0.InterfaceC15088m
    /* renamed from: a */
    public String mo52681a(Object obj) {
        String string = obj.toString();
        if (f44646b.matcher(string).matches()) {
            return this.f44647a + obj;
        }
        throw new IllegalArgumentException("Invalid key: " + string);
    }
}
