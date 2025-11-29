# Multilingual Support Guide - Deba Loko App

## Supported Languages

The Deba Loko Community App supports three languages:

1. **Afaan Oromoo (om)** - Primary language
2. **Amharic (አማርኛ) (am)** - Secondary language
3. **English (en)** - International language

## Language Files Structure

```
app/src/main/res/
├── values/strings.xml           (Afaan Oromoo - Default)
├── values-am/strings.xml        (Amharic)
└── values-en/strings.xml        (English)
```

## How Language Selection Works

### 1. LanguageManager Utility
- Manages language preferences
- Stores selected language in SharedPreferences
- Updates app configuration dynamically

### 2. Settings Fragment
Users can change language from:
- More → Settings → Language Selection
- Choose from: Afaan Oromoo, አማርኛ, or English
- App restarts automatically to apply changes

### 3. Persistent Language
- Selected language is saved locally
- Applied on app startup
- Works offline

## Implementation Details

### Database Content
All database models include a `language` field:
```kotlin
data class News(
    val language: String = "om" // om, am, or en
)
```

### Filtering by Language
```kotlin
newsDao.getNewsByLanguage(currentLanguage)
```

## Adding New Translations

To add translations for a new string:

1. Add to `values/strings.xml` (Afaan Oromoo)
2. Add to `values-am/strings.xml` (Amharic)
3. Add to `values-en/strings.xml` (English)

Example:
```xml
<!-- Afaan Oromoo -->
<string name="welcome">Baga nagaan dhuftan</string>

<!-- Amharic -->
<string name="welcome">እንኳን ደህና መጡ</string>

<!-- English -->
<string name="welcome">Welcome</string>
```

## Testing

Test language switching:
1. Open app
2. Go to More → Settings
3. Select different language
4. App restarts with new language
5. All UI text updates accordingly
