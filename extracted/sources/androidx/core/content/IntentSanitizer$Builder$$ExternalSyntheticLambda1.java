package androidx.core.content;

import androidx.core.util.Predicate;
/* loaded from: classes.jar:androidx/core/content/IntentSanitizer$Builder$$ExternalSyntheticLambda1.class */
public final /* synthetic */ class IntentSanitizer$Builder$$ExternalSyntheticLambda1 implements Predicate {
    public final String f$0;

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate and(Predicate predicate) {
        return Predicate._CC.$default$and(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate negate() {
        return Predicate._CC.$default$negate(this);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate or(Predicate predicate) {
        return Predicate._CC.$default$or(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f$0.equals((String) obj);
    }
}
