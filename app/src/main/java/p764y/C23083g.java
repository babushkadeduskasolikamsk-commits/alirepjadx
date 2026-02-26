package p764y;

import p235g0.AbstractC14663d;
import p235g0.AbstractC14668i;
import p235g0.AbstractC14671l;

/* renamed from: y.g */
/* loaded from: classes3.dex */
public class C23083g {
    public static boolean validConfigFile(String str, String str2) {
        try {
            return AbstractC14668i.m51714a(str2, AbstractC14668i.m51716c("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAr4QTVnTHJ/W1hfBkEfTdWMMAxsQHW22gK0JProk3hmdwwal+Up7Ty/8NUXs+8SKufik2ASXQLFkqeoZu60sXmtlQGZJ+kAezC8pS9MboHZWywO9VJwxRUQuXI/Hn0jjZsA8tZPpN6Ty9wkz80GrQJrRuhjEjT0JAjElhpZUxTXMKIIPqM+ndgcfF55f9wWYFKW+o/Z0Nil0yP1crvLryq3sbSbDTnz7+j4zUE7aCGb0ECyS/ii1o53C08YKyhzpSTICSzILvHMdHFHGeuH1LfrinuLYdyORlC0f6qoSODBSaXO7UI+uHxhb6K3e1YzUYsMRuEjyDUTETeT/b07LIgwIDAQAB")).equals(AbstractC14663d.m51687c(str));
        } catch (Exception e11) {
            AbstractC14671l.m51722d("PackageApp-ZipAppSecurityUtils", "decrypt fail: " + e11.getMessage());
            return false;
        }
    }
}
