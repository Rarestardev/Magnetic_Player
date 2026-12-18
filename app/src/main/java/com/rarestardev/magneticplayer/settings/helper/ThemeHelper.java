package com.rarestardev.magneticplayer.settings.helper;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.util.TypedValue;

import com.rarestardev.magneticplayer.R;

public class ThemeHelper {

    /**
     * Extracts a color from the current theme.
     * @param context The context with the active theme.
     * @param attrResId The attribute resource ID (e.g. R.attr.colorPrimary).
     * @return The resolved color as int.
     */
    public static int resolveThemeColor(Context context, int attrResId) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(attrResId, typedValue, true)) {
            return typedValue.data;
        }
        return Color.BLACK;
    }

    public static int themeColorManager(Context context) {
        return context.getColor(R.color.base_color_theme);
    }

    public static int systemTheme(Context context) {
        int nightModeFlags = context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
            return context.getColor(R.color.icons_night_mode);
        } else {
            return context.getColor(R.color.icons_light_mode);
        }
    }
}
