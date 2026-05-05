# Developer's Guide - SymptomCheck Application

## Overview
This guide provides technical documentation for developers working on the SymptomCheck application. It covers the codebase structure, key components, and how to implement new features.

---

## Project Structure

```
Number2/
├── app/
│   ├── build.gradle.kts                    # Module dependencies and build config
│   ├── proguard-rules.pro                  # Code obfuscation rules
│   └── src/
│       ├── androidTest/                    # Instrumented tests
│       │   └── java/.../ExampleInstrumentedTest.java
│       ├── main/
│       │   ├── AndroidManifest.xml         # App configuration
│       │   ├── java/
│       │   │   └── com/example/number2/
│       │   │       └── MainActivity.java   # Main activity
│       │   └── res/
│       │       ├── drawable/               # Icons and images
│       │       ├── layout/
│       │       │   └── activity_main.xml   # Main UI layout
│       │       ├── mipmap-*/               # App icons (various densities)
│       │       ├── values/
│       │       │   ├── colors.xml          # Color definitions
│       │       │   ├── strings.xml         # String resources
│       │       │   └── themes.xml          # Theme styling
│       │       ├── values-night/           # Night theme
│       │       └── xml/                    # Backup and data extraction rules
│       └── test/                           # Unit tests
│           └── java/.../ExampleUnitTest.java
├── gradle/                                  # Gradle wrapper configuration
├── build.gradle.kts                        # Project-level build config
├── gradlew / gradlew.bat                   # Gradle wrapper scripts
├── local.properties                        # SDK path configuration
├── settings.gradle.kts                     # Project settings
└── README.md                               # Project documentation
```

---

## Key Classes

### **MainActivity.java**

#### **Class Overview**
- Extends `AppCompatActivity`
- Manages all UI interactions and business logic
- Handles form validation and data collection

#### **Key Methods**

**Initialization Methods:**
```java
protected void onCreate(Bundle savedInstanceState)
  - Entry point for activity
  - Initializes views and event listeners
  - Sets up edge-to-edge display

private void initializeViews()
  - Finds all UI component references
  - Called from onCreate()
  - Centralizes view management

private void setupListeners()
  - Attaches click listeners to buttons
  - Called from onCreate()
```

**Submission & Validation:**
```java
private void handleSubmit()
  - Main submission handler
  - Validates inputs
  - Collects and displays data
  - Shows success message

private boolean validateInputs()
  - Validates all form fields
  - Returns true if all valid
  - Shows specific error messages
  - Checks:
    * Patient name not empty
    * Patient age numeric and in range
    * At least one symptom selected
    * Severity level selected
```

**Data Collection Methods:**
```java
private boolean isAnySymptomSelected()
  - Returns true if any checkbox is checked
  - Used in validation

private ArrayList<String> getSelectedSymptoms()
  - Returns list of selected symptom names
  - Used in summary display

private String getSelectedSeverity()
  - Returns selected severity level
  - Returns "Not Selected" if none chosen
```

**UI Update Methods:**
```java
private void displaySummary(String name, String age, 
                           ArrayList<String> symptoms, 
                           String severity)
  - Updates summary TextViews with data
  - Sets current timestamp
  - Shows summary card and clear button
  - Formats symptoms as comma-separated list

private void clearForm()
  - Resets all fields to initial state
  - Hides summary and clear button
  - Shows confirmation message
  - Focuses on name field
```

**Utility Methods:**
```java
private void showError(String message)
  - Displays error toast to user
  - Called during validation
```

---

## UI Components (activity_main.xml)

### **Component Hierarchy**

```
LinearLayout (Main Container)
├── LinearLayout (Header)
│   ├── TextView (App Title)
│   └── TextView (Clinic Name)
└── ScrollView
    └── LinearLayout (Content)
        ├── CardView (Patient Details)
        │   └── LinearLayout
        │       ├── TextView (Section Title)
        │       ├── TextInputLayout (Name)
        │       │   └── TextInputEditText
        │       └── TextInputLayout (Age)
        │           └── TextInputEditText
        ├── CardView (Symptoms)
        │   └── LinearLayout
        │       ├── TextView (Section Title)
        │       ├── CheckBox (Fever)
        │       ├── CheckBox (Cough)
        │       ├── CheckBox (Headache)
        │       └── CheckBox (Stomach Pain)
        ├── CardView (Severity)
        │   └── LinearLayout
        │       ├── TextView (Section Title)
        │       └── RadioGroup
        │           ├── RadioButton (Mild)
        │           ├── RadioButton (Moderate)
        │           └── RadioButton (Severe)
        ├── MaterialButton (Submit)
        ├── CardView (Summary)
        │   └── LinearLayout
        │       ├── TextView (Section Title)
        │       ├── View (Divider)
        │       ├── LinearLayout (Name Row)
        │       ├── LinearLayout (Age Row)
        │       ├── LinearLayout (Symptoms Row)
        │       ├── LinearLayout (Severity Row)
        │       └── LinearLayout (Time Row)
        └── MaterialButton (Clear)
```

### **Important UI IDs**

**Text Inputs:**
- `etPatientName` - Patient name field
- `etPatientAge` - Patient age field

**Symptoms (Checkboxes):**
- `cbFever` - Fever checkbox
- `cbCough` - Cough checkbox
- `cbHeadache` - Headache checkbox
- `cbStomachPain` - Stomach pain checkbox

**Severity (RadioGroup):**
- `rgSeverity` - RadioGroup container
- `rbMild` - Mild severity option
- `rbModerate` - Moderate severity option
- `rbSevere` - Severe severity option

**Buttons:**
- `btnSubmit` - Submit report button
- `btnClear` - Clear form button

**Summary Display:**
- `cvSummary` - Summary card container
- `tvSummaryName` - Summary name display
- `tvSummaryAge` - Summary age display
- `tvSummarySymptoms` - Summary symptoms display
- `tvSummarySeverity` - Summary severity display
- `tvSubmissionTime` - Submission timestamp display

---

## Resources

### **colors.xml**
Defines application color palette:
```xml
primary_color (#2E7D32)      - Main brand color (healthcare green)
primary_dark (#1B5E20)        - Dark variant for header
accent_color (#FF9800)        - Accent color (orange)
background_light (#F5F5F5)    - Light background
text_primary (#212121)        - Main text color
text_secondary (#757575)      - Secondary text color
card_background (#FFFFFF)     - Card surface color
divider_color (#BDBDBD)       - Divider lines
error_color (#D32F2F)         - Error messages
success_color (#388E3C)       - Success indicators
```

### **strings.xml**
Application-level string constants:
```xml
app_name                      - Application name
clinic_name                   - Clinic name for branding
app_title                     - App title displayed in header
```

### **themes.xml**
Material Design 3 theme configuration:
- Applies custom colors to theme
- Sets primary, secondary, and error colors
- Configures background color
- Inherits from Material3.DayNight theme

---

## How to Add New Features

### **1. Adding a New Symptom**

**Step 1: Update Layout (activity_main.xml)**
```xml
<CheckBox
    android:id="@+id/cbNewSymptom"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="New Symptom Name"
    android:textColor="@color/text_primary"
    android:textSize="16sp"
    android:padding="8dp" />
```

**Step 2: Add Reference in MainActivity**
```java
private CheckBox cbNewSymptom;

// In initializeViews()
cbNewSymptom = findViewById(R.id.cbNewSymptom);
```

**Step 3: Update getSelectedSymptoms()**
```java
private ArrayList<String> getSelectedSymptoms() {
    ArrayList<String> symptoms = new ArrayList<>();
    
    if (cbNewSymptom.isChecked()) {
        symptoms.add("New Symptom Name");
    }
    
    // ... existing code ...
    return symptoms;
}
```

---

### **2. Adding Validation**

**Add new validation in validateInputs():**
```java
private boolean validateInputs() {
    // ... existing validations ...
    
    // New validation
    if (!isNewConditionValid()) {
        showError("Error message here");
        return false;
    }
    
    return true;
}

private boolean isNewConditionValid() {
    // Your validation logic here
    return true; // or false
}
```

---

### **3. Adding Additional Fields**

**Step 1: Add UI Component to Layout**
```xml
<TextInputLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
    <TextInputEditText
        android:id="@+id/etNewField"
        android:hint="New Field"
        android:inputType="text" />
</TextInputLayout>
```

**Step 2: Add to MainActivity**
```java
private TextInputEditText etNewField;

// In initializeViews()
etNewField = findViewById(R.id.etNewField);

// In handleSubmit()
String newField = etNewField.getText().toString().trim();

// In clearForm()
etNewField.setText("");
```

---

### **4. Storing Data to Database**

**Add Room Database dependency:**
```gradle
implementation "androidx.room:room-runtime:2.5.1"
annotationProcessor "androidx.room:room-compiler:2.5.1"
```

**Create Entity:**
```java
@Entity
public class PatientRecord {
    @PrimaryKey
    public int id;
    public String patientName;
    public int patientAge;
    public String symptoms;
    public String severity;
    public String submissionTime;
}
```

**Create DAO:**
```java
@Dao
public interface RecordDao {
    @Insert
    void insertRecord(PatientRecord record);
    
    @Query("SELECT * FROM PatientRecord")
    List<PatientRecord> getAllRecords();
}
```

---

### **5. Exporting Data to PDF**

**Add iTextPDF dependency:**
```gradle
implementation 'com.itextpdf:itextpdf:5.5.13.3'
```

**Create export method:**
```java
private void exportToPDF(String name, String age, 
                        ArrayList<String> symptoms, 
                        String severity) {
    // PDF export logic here
}
```

---

## Extending the Summary Display

### **To Add More Summary Fields:**

**1. Add TextView to Summary Card:**
```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">
    
    <TextView
        android:layout_width="0dp"
        android:layout_weight="0.4"
        android:text="New Field:"
        android:textStyle="bold" />
    
    <TextView
        android:id="@+id/tvSummaryNewField"
        android:layout_width="0dp"
        android:layout_weight="0.6"
        android:text="-" />
</LinearLayout>
```

**2. Add Reference in MainActivity:**
```java
private TextView tvSummaryNewField;

// In initializeViews()
tvSummaryNewField = findViewById(R.id.tvSummaryNewField);

// In displaySummary()
tvSummaryNewField.setText(newFieldValue);
```

---

## Error Handling Best Practices

### **Current Error Handling:**
- Input validation before submission
- Specific error messages for each field
- Toast notifications for user feedback
- Summary visibility toggled based on validation

### **Recommended Enhancements:**
```java
// Add try-catch blocks for future database operations
try {
    // Database operation
} catch (Exception e) {
    Log.e("SymptomCheck", "Error: " + e.getMessage());
    showError("An error occurred. Please try again.");
}

// Use Log for debugging
Log.d("SymptomCheck", "Submission data: " + dataString);
```

---

## Testing Guidelines

### **Unit Testing:**
```java
// Example unit test
@Test
public void testAgeValidation() {
    MainActivity activity = new MainActivity();
    // Test logic here
    assertTrue(isValidAge(25));
    assertFalse(isValidAge(151));
}
```

### **Instrumented Testing:**
- Test on Android 6.0 minimum
- Verify UI interactions
- Check data persistence

---

## Performance Considerations

1. **Avoid Heavy Operations on Main Thread:**
   - Database queries should be async
   - File operations should use background threads

2. **Memory Management:**
   - Clear large objects in onDestroy()
   - Use weak references for listeners

3. **Layout Optimization:**
   - Current layout uses efficient hierarchies
   - ScrollView properly handles content overflow

---

## Code Style Guidelines

### **Naming Conventions:**
- **Classes**: PascalCase (`MainActivity`)
- **Methods**: camelCase (`handleSubmit()`)
- **Variables**: camelCase (`patientName`)
- **Constants**: UPPER_SNAKE_CASE (`MAX_AGE`)
- **UI IDs**: Prefix indicating type (`et` = EditText, `cb` = CheckBox, etc.)

### **Documentation:**
- All public methods should have JavaDoc comments
- Use meaningful variable names
- Add comments for complex logic

### **Formatting:**
- Use 4-space indentation
- Maximum line length: 100 characters
- Braces on same line (Allman style)

---

## Dependencies

### **Core Dependencies:**
```
androidx.appcompat:appcompat - Material Design 3 support
com.google.android.material:material - Material Design components
androidx.constraintlayout - Layout management
androidx.activity:activity-ktx - Activity utilities
```

### **Testing Dependencies:**
```
junit:junit - Unit testing
androidx.test.ext:junit - AndroidX testing
androidx.test.espresso:espresso-core - UI testing
```

---

## Build & Deployment

### **Building:**
```bash
./gradlew build           # Full build
./gradlew assembleDebug   # Debug APK
./gradlew assembleRelease # Release APK
```

### **Running:**
```bash
./gradlew installDebug    # Install on device/emulator
./gradlew run             # Run activity
```

---

## Troubleshooting

### **Common Issues:**

**Build Fails with Material Dependencies Error:**
- Solution: Update gradle and ensure material dependency is in build.gradle.kts

**Runtime Crash on findViewById:**
- Solution: Ensure ID names match exactly between layout XML and Java code

**Summary Not Displaying:**
- Solution: Verify validation passes and cvSummary visibility is set to VISIBLE

**Form Not Clearing:**
- Solution: Check that all UI component references are properly initialized

---

## Version History
- **v1.0**: Initial release with core features

---

## Contact & Support
For development questions or contributions, contact the development team.

---

**Document Version**: 1.0  
**Last Updated**: 2026  
**Android SDK**: Minimum 24, Target 36  
**Material Design**: Version 3
