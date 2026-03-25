# CI/CD - GitHub Actions

## Screenshot Comparison Pipeline

Three workflows handle automated screenshot regression detection on PRs.

```
push to main ──> StoreScreenshot (record + upload baseline artifact)

pull_request ──> CompareScreenshot (download baseline, compare, upload diffs)
                      │
                      └──> CompareScreenshotComment (post comparison images on PR)
```

## Workflows

### 1. StoreScreenshot

**File:** `.github/workflows/StoreScreenshot.yml`
**Triggers:** push to `main`, manual (`workflow_dispatch`)

Records baseline screenshots and uploads them as a GitHub Actions artifact (`screenshot`).

**Steps:**
1. Checkout + setup JDK 17 + Gradle
2. `./gradlew :design-system:recordRoborazziDebug`
3. Upload `design-system/src/test/screenshots/` as artifact `screenshot` (30 day retention)

### 2. CompareScreenshot

**File:** `.github/workflows/CompareScreenshot.yml`
**Triggers:** `pull_request`
**Permissions:** `actions: read`, `contents: read`

Downloads the baseline from the latest `StoreScreenshot` run on `main`, then compares current screenshots against it.

**Steps:**
1. Checkout + setup JDK 17 + Gradle
2. Download baseline artifact from `StoreScreenshot` on `main` (uses `dawidd6/action-download-artifact`)
   - If no baseline exists yet: falls back to `recordRoborazziDebug` instead of compare
3. `./gradlew :design-system:compareRoborazziDebug`
4. Upload diff images (`*_compare.png`, `*_actual.png`) as artifact `screenshot-diff`
5. Save PR number as artifact `pr-number`

### 3. CompareScreenshotComment

**File:** `.github/workflows/CompareScreenshotComment.yml`
**Triggers:** `workflow_run` after `CompareScreenshot` completes
**Permissions:** `actions: read`, `contents: write`, `pull-requests: write`

Posts a sticky comment on the PR with comparison images.

**Steps:**
1. Download `screenshot-diff` and `pr-number` artifacts from the triggering run
2. If diff images exist: push them to a `companion_<PR_NUMBER>` branch
3. Generate a markdown table with image links pointing to the companion branch
4. Post a sticky comment on the PR using `marocchino/sticky-pull-request-comment`

If no differences are detected, the comment shows "No visual differences detected."

## First-Time Setup

The pipeline requires a baseline to exist before comparison works:

1. **Merge the initial Roborazzi setup to `main`** (or trigger `StoreScreenshot` manually via `workflow_dispatch`)
2. Wait for `StoreScreenshot` to complete and produce the `screenshot` artifact
3. Subsequent PRs will automatically download the baseline and compare

## Manual Trigger

`StoreScreenshot` can be triggered manually from the GitHub Actions tab (via `workflow_dispatch`) to re-record baselines without pushing to `main`.

## Artifact Retention

All artifacts are retained for **30 days**. After expiry, `CompareScreenshot` will fail to download the baseline and fall back to recording instead of comparing.

## Troubleshooting

| Error | Cause | Fix |
|-------|-------|-----|
| `Resource not accessible by integration` | Missing permissions | Ensure `actions: read` is in the workflow's `permissions` block |
| `no matching workflow run found with any artifacts` | `StoreScreenshot` never ran on `main` | Merge to `main` or trigger `StoreScreenshot` manually |
| No comment on PR | `CompareScreenshotComment` must exist on `main` to trigger via `workflow_run` | Merge the workflow file to `main` first |
| "No visual differences detected" | No `_compare.png` files generated | Expected when there are no visual changes in the PR |
