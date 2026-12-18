package com.rarestardev.magneticplayer.settings.storage;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

public class ThemesStorage {

    private static final String PREF_NAME = "com.rarestardev.magneticplayer.THEME_STORAGE";
    private static final String THEME_PREF_KEY = "com.rarestardev.magneticplayer.THEME_KEY";
    private final SharedPreferences preferences;

    public ThemesStorage(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void doInitializationTheme() {
        int themeId = preferences.getInt(THEME_PREF_KEY, 0);
        if (themeId == 0) {
            preferences.edit().putInt(THEME_PREF_KEY, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
                    .apply();
        }
    }

    public void changeTheme(int themeId) {
        if (themeId != 0) {
            preferences.edit().putInt(THEME_PREF_KEY, themeId)
                    .apply();
        }
    }

    public int getCurrentTheme() {
        return preferences.getInt(THEME_PREF_KEY, 0);
    }
}
