# 🛡️ Parent Control Features for KidPlayer
*The "YouTube Clone" that puts parents in charge.*

This document outlines the features designed specifically for parents of toddlers (0-3+ years). The goal is to provide a **safe, controlled environment** that visually mimics YouTube Mobile so the child feels satisfied, while the parent maintains absolute authority over content and consumption.

---

## 1. 🔌 Content Injection (The "Share" Workflow)
*Most important feature: Easy adding of content.*

*   **"Share to KidPlayer"**: The primary way to add videos.
    *   **Workflow**: Parent is browsing the *real* YouTube app -> finds a good video -> taps **Share** -> selects **KidPlayer**.
    *   **Result**: The video is instantly whitelisted and added to the child's Library/Feed.
*   **Channel Subscriptions**: Whitelist entire channels (e.g., "Ms. Rachel", "Super Simple Songs"). Any new video from these channels appears in the Feed automatically.
*   **Clipboard Paste**: Manually paste links in the Admin Panel.

## 2. 🕵️‍♀️ The "Illusion" Engine
*Keeping the child convinced they are on YouTube.*

*   **Sanitized Search**:
    *   The Search Bar works and looks real.
    *   **Logic**: It *only* queries the local database of whitelisted videos.
    *   **Example**: Kid types "Spiderman". If you haven't approved any Spiderman videos, it says "No results found" or shows approved "Spider" nursery rhymes. It *never* fetches from the open web.
*   **Curated "Algorithm"**:
    *   The Home Feed isn't random. It shuffles *only* the approved videos to look like a "Trending" feed.
    *   **"New to You"**: Prioritizes videos added in the last 48 hours.
*   **Fake Shorts Feed**:
    *   Vertical scrolling works exactly like Shorts.
    *   Content is strictly limited to whitelisted Shorts/Vertical videos.

## 3. 👶 Toddler & Baby Protections
*Physical and behavioral controls.*

*   **Touch Lock (Baby Mode)**:
    *   An overlay button to "Lock" the screen touches.
    *   Video keeps playing, but tapping the screen does nothing (prevents accidental pauses/skips by grabby hands).
    *   **Unlock**: Triple-tap or Long-press specific corner.
*   **Loop "Obsession" Mode**:
    *   Option to force-loop a single video (for the "Again! Again!" phase).
    *   Prevents auto-play to the next video.
*   **Volume Limiter**:
    *   Set a maximum volume level in Admin settings that the hardware buttons cannot override.

## 4. 🔐 Hidden Admin Panel
*Invisible to the child.*

*   **Access**:
    *   No "Settings" gear in the main UI (or it does nothing).
    *   **Trigger**: Long-press the "Profile" icon for 3 seconds -> Enter PIN (e.g., specific math problem or passcode).
*   **Dashboard Features**:
    *   **Manage Content**: List of all allowed videos/channels with swipe-to-delete.
    *   **History**: See exactly what was watched and when.
    *   **Time Limits**:
        *   *Soft Limit*: "Sleepy Phone" animation appears.
        *   *Hard Limit*: App closes or locks.

## 5. 🚫 Ad & Distraction Blocking
*   **Zero External Links**: All clicks on descriptions, comments, or ads are intercepted and disabled. The child cannot leave the app.
*   **Clean Interface**: Hides "More from this channel" or "Related videos" overlays that often lead down rabbit holes.

## 6. ✈️ Travel / Offline Mode (Future Phase)
*   **Local Caching**: If legally compliant, allow "pinning" favorite videos for airplane mode/offline playback.
*   **Low Data Mode**: Force lower resolution (360p/480p) to save data on mobile networks.

---

## 🗓️ Implementation Priority
1.  **Phase 1 (Core)**: "Share to KidPlayer" intent handler + Whitelist Database.
2.  **Phase 2 (Control)**: Hidden Admin Panel + PIN Auth.
3.  **Phase 3 (Baby Proofing)**: Touch Lock + Loop Mode.
4.  **Phase 4 (Polish)**: Sanitized Search + Volume Limiter.
