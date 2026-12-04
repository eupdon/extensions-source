import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Toonkor"
    versionCode = 15
    contentWarning = ContentWarning.MIXED
    libVersion = "1.6"

    deeplink {
        path("/..*")
    }

    source {
        lang = "ko"
        baseUrl {
            custom("https://xn--yq5bv6mzmcca.org/")
        }
    }
}
