package app.mzad.extension;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Filters featured ads out of the listing response.
 *
 * In Mzad Qatar 28.6 the ad model class is "oj7". Its accessor "Q()" returns the
 * isSilverAd flag, which the app shows as the "Featured" badge (view id feature_tag).
 * Other tiers, in case you want to hide them too:
 *   T() = isStarAd  -> "promo_tag"
 *   U() = isVipAd   -> "vip_tag"
 *
 * Fails safe: on any error the original list is returned untouched.
 */
@SuppressWarnings({"unused", "rawtypes", "unchecked"})
public class HideFeaturedListings {

    private static final String FEATURED_ACCESSOR = "Q";

    private static Method accessor;

    public static List filter(List original) {
        try {
            if (original == null || original.isEmpty()) {
                return original;
            }

            ArrayList kept = new ArrayList(original.size());
            for (Object ad : original) {
                if (!isFeatured(ad)) {
                    kept.add(ad);
                }
            }
            return kept;
        } catch (Throwable ignored) {
            return original;
        }
    }

    private static boolean isFeatured(Object ad) throws Exception {
        if (ad == null) {
            return false;
        }
        if (accessor == null) {
            accessor = ad.getClass().getMethod(FEATURED_ACCESSOR);
        }
        Object value = accessor.invoke(ad);
        return value != null && "1".equals(value.toString().trim());
    }
}
