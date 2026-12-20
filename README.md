# Mzad Qatar patches for Morphe (unofficial)

| Patch | What it does |
|---|---|
| Hide featured listings | Removes ads tagged "Featured" from category and search results (car searches included). |

Target: Mzad Qatar **28.6** (`com.mzadqatar.mzadqatar`, versionCode 353).

## Build
1. Create a GitHub repo and push this folder to it.
2. The template's GitHub Actions workflow (`.github/workflows/release.yml`) builds the patch bundle (`.mpp`) and publishes a release. It uses the repo's built-in `GITHUB_TOKEN` to pull Morphe's packages.
3. In Morphe Manager: Repositories -> add your repo URL.
4. Pick the Mzad APK 28.6 and patch it.

Local builds need a GitHub token with `read:packages` in `gradle.properties` (`gpr.user`, `gpr.key`).

## Notes
- Not tested on a device. Class names in the app are obfuscated, so another app version needs the fingerprint re-checked.
- The patch matches the `isSilverAd` flag (the app's "Featured" badge). `T()` (star) and `U()` (VIP) are noted in `HideFeaturedListings.java` if you want to hide those too.
- If a page of results is entirely featured, the app may stop loading further pages. Scroll again or refresh.


