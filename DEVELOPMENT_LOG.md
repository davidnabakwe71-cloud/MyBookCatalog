# Mobile Application Development Process: MyBookCatalog

## Project Overview
**Application Name:** MyBookCatalog  
**Platform:** Android (Java)  
**UI Framework:** Google Material Design 3  

## Development Phases

### phase 1: Core Architecture
- Created the `Book` data model to store Title, Author, Genre, and Description.
- Implemented `MainActivity` using a `RecyclerView` for efficient list rendering.
- Developed `BookAdapter` to bridge the data model and UI components.
- Created `DetailActivity` to show expanded information when a book is selected.

### Phase 2: Visual & UX Refinement
- Integrated **Material 3** components (`MaterialCardView`, `CollapsingToolbarLayout`).
- Implemented a **2-column Grid Layout** to match modern reading app standards.
- Designed a custom **Dynamic Cover Engine** that generates unique, professional book covers based on the book's data.
- Added a high-fidelity **Adaptive App Icon** featuring a stylized book stack.

### Phase 3: Advanced Functionality
- Developed a real-time **Search System** in the toolbar.
- Implemented **Category Filters** (Thriller, Fiction, Business, etc.) with active selection states.
- Applied **Color Grading** to ensure a bright, vibrant, and readable user interface.

---

## Bug Log & Resolutions

| ID | Bug/Issue Description | Status | Resolution |
|:---|:---|:---:|:---|
| 01 | **Activity Navigation Crash**: App crashed when clicking a book title. | Fixed | Registered `DetailActivity` in the `AndroidManifest.xml` and ensured the `Intent` passed the `Book` object as a `Serializable`. |
| 02 | **Search Data Loss**: Filtering the list caused the original book catalog to disappear after clearing the search. | Fixed | Updated `BookAdapter` to maintain two separate lists: `bookListFull` (reference) and `bookListFiltered` (display). |
| 03 | **UI Overlap**: The Search Bar and Toolbar overlapped with the Android status bar (clock/battery). | Fixed | Implemented `WindowInsetsCompat` to dynamically calculate system bar height and apply appropriate top padding. |
| 04 | **Low Contrast in Details**: Dark book cover colors made the title and "Story Overview" hard to read. | Fixed | Added a dynamic brightening algorithm in `DetailActivity` using HSV (Hue, Saturation, Value) manipulation to ensure the UI stays "Bright." |
| 05 | **Grid Alignment**: Book covers appeared stretched on different screen sizes. | Fixed | Set `ImageView` scaleType to `centerCrop` and used fixed-aspect ratio `MaterialCardView` dimensions. |
| 06 | **Icon Blurring**: The initial app icon looked pixelated on high-resolution devices. | Fixed | Converted the design to a **Vector Drawable** (`XML`) to ensure perfect scaling as an Adaptive Icon. |

## Testing & Debugging Tools Used
- **Logcat**: Used for tracking Intent delivery and filtering logic execution.
- **Layout Inspector**: Used to verify padding and elevation of the Material cards.
- **ADB Input**: Simulated various screen sizes and orientations to ensure responsiveness.
