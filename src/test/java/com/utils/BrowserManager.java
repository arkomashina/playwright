package com.utils;

import com.microsoft.playwright.*;

import static com.config.ConfigurationManager.config;

public class BrowserManager {

    public static Browser getBrowser(final Playwright playwright) {
        return BrowserFactory.valueOf(config().browser().toUpperCase()).createInstance(playwright);
    }
}
