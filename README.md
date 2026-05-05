# SymptomCheck - Patient Symptom Checker Application

## Overview
SymptomCheck is a professional mobile application designed for community health clinics to help nurses quickly record patient complaints before doctor consultation. The application provides an intuitive interface for gathering patient information and symptom details in a structured, organized manner.

## Features

### 1. **Patient Details Section** ✓
- **Patient Name Input**: Text field for entering the patient's full name
- **Patient Age Input**: Numeric field for entering patient age with validation
- Clean, organized layout with Material Design text input fields
- Input validation to ensure required fields are completed

### 2. **Symptom Selection** ✓
- **Multiple Symptom Checkboxes**:
  - Fever
  - Cough
  - Headache
  - Stomach Pain
- Nurses can select one or multiple symptoms
- Professional UI with clear visual indicators
- Validation ensures at least one symptom is selected

### 3. **Severity Level Selection** ✓
- **RadioGroup for Severity Levels**:
  - Mild
  - Moderate
  - Severe
- Single selection to determine symptom severity
- Mandatory field validation

### 4. **Data Submission & Summary** ✓
- **Submit Button**: 
  - Validates all inputs before submission
  - Provides real-time error messages
  - Shows success confirmation
  
- **Automatic Summary Display**:
  - Patient name and age
  - Selected symptoms (comma-separated list)
  - Selected severity level
  - Submission timestamp

### 5. **Professional UI/UX Features** ✓
- **Header Section**: Application title and clinic name branding
- **Card-based Layout**: Organized sections using Material Design CardView
- **Color Scheme**: Professional medical app color palette
  - Primary Color: Healthcare Green (#2E7D32)
  - Accent: Professional Orange (#FF9800)
  - Error: Alert Red (#D32F2F)
- **Scrollable Content**: Handles various screen sizes and content
- **Material Design Components**: Modern, accessible UI elements

### 6. **Additional Features** ✓
- **Form Validation**:
  - Patient name cannot be empty
  - Age must be numeric and between 1-150
  - At least one symptom must be selected
  - Severity level must be selected
  - Error messages guide users to correct mistakes
  
- **Clear Form Button**: 
  - Resets all fields to initial state
  - Clears the summary display
  - Allows for new patient entry
  
- **Timestamp Recording**: 
  - Automatic recording of submission time
  - Format: "dd MMM yyyy, HH:mm"

---

## Technical Stack

### **Architecture**
- **Language**: Java
- **Android API Level**: Minimum 24, Target 36
- **Framework**: AndroidX
- **UI**: Material Design 3

### **Dependencies**
- AndroidX Core
- Material Design Components
- ConstraintLayout (used in Material design components)
- AppCompat for backward compatibility

### **Project Structure**
```
Number2/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/number2/
│   │   │   │   └── MainActivity.java          # Main activity logic
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml      # UI Layout
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml             # Color definitions
│   │   │   │   │   ├── strings.xml            # String resources
│   │   │   │   │   └── themes.xml             # Theme styling
│   │   │   │   └── AndroidManifest.xml        # App configuration
│   │   ├── androidTest/                       # Instrumented tests
│   │   └── test/                              # Unit tests
│   └── build.gradle.kts                       # Module build config
├── build.gradle.kts                           # Project build config
├── settings.gradle.kts                        # Project settings
└── gradle.properties                          # Gradle properties
```

---

## Code Overview

### **MainActivity.java**
The main application logic implements:

1. **View Initialization** (`initializeViews()`)
   - Finds and references all UI components
   - Centralizes view management

2. **Input Validation** (`validateInputs()`)
   - Validates patient name (non-empty)
   - Validates patient age (numeric, 1-150)
   - Validates symptom selection (at least one)
   - Validates severity selection
   - Provides specific error messages

3. **Data Collection Methods**
   - `getSelectedSymptoms()`: Returns list of checked symptoms
   - `getSelectedSeverity()`: Returns selected severity level

4. **Display & Submission**
   - `handleSubmit()`: Main submission logic
   - `displaySummary()`: Shows formatted summary
   - `clearForm()`: Resets all fields

5. **User Feedback**
   - `showError()`: Displays validation error messages
   - Toast notifications for user confirmation

### **activity_main.xml**
Professional layout featuring:
- **LinearLayout** with vertical orientation for proper flow
- **ScrollView** for content that may exceed screen height
- **CardView** components for organized sections
- **TextInputLayout** from Material Design for enhanced text inputs
- **RadioGroup** for severity selection
- **CheckBox** components for symptom selection
- **MaterialButton** components for actions

---

## How to Use

### **For Nurses**
1. **Enter Patient Details**
   - Type patient's full name in the "Patient Name" field
   - Enter patient's age in the "Patient Age" field

2. **Select Symptoms**
   - Check all applicable symptoms:
     - ✓ Fever
     - ✓ Cough
     - ✓ Headache
     - ✓ Stomach Pain

3. **Select Severity**
   - Choose one severity level:
     - Mild: Symptoms are manageable, minimal impact
     - Moderate: Symptoms are noticeable, some impact on daily activities
     - Severe: Symptoms are significantly impacting daily activities

4. **Submit Report**
   - Click "Submit Report" button
   - System validates all inputs
   - Review the summary displayed below

5. **Clear for Next Patient**
   - Click "Clear Form" button to reset
   - Start new patient entry

---

## Error Handling & Validation

The application provides comprehensive error messages:

| Error | Message | Resolution |
|-------|---------|-----------|
| Empty Name | "Please enter patient name" | Enter patient's name |
| Empty Age | "Please enter patient age" | Enter patient's age |
| Invalid Age | "Age must be a valid number" | Enter numeric value |
| Out of Range Age | "Please enter a valid age (1-150)" | Enter age between 1-150 |
| No Symptoms | "Please select at least one symptom" | Check at least one symptom |
| No Severity | "Please select severity level" | Select Mild, Moderate, or Severe |

---

## Professional Features

### **Data Organization**
- Structured sections using cards
- Clear visual hierarchy
- Organized information flow

### **Accessibility**
- Clear labels for all inputs
- Sufficient color contrast
- Responsive design

### **User Experience**
- Immediate feedback for errors
- Success confirmation messages
- One-click form clearing
- Automatic timestamp recording
- Professional color scheme

### **Compliance**
- Input validation prevents invalid data entry
- Timestamp recording for audit trail
- Structured data collection format

---

## Color Palette

- **Primary Green**: #2E7D32 (Medical/Healthcare)
- **Dark Green**: #1B5E20 (Header background)
- **Accent Orange**: #FF9800 (Highlights)
- **Background Light**: #F5F5F5 (Light background)
- **Text Primary**: #212121 (Main text)
- **Text Secondary**: #757575 (Secondary text)
- **Card Background**: #FFFFFF (Card surfaces)
- **Error Red**: #D32F2F (Error messages)
- **Success Green**: #388E3C (Success indicators)

---

## Installation & Build

### **Prerequisites**
- Android Studio 4.2 or higher
- Java 11 or higher
- Android SDK 36 (target version)

### **Build Instructions**
```bash
# Navigate to project directory
cd Number2

# Build the application
./gradlew build

# Create APK
./gradlew assembleDebug

# Run on emulator or device
./gradlew installDebug
```

---

## Future Enhancement Possibilities

1. **Database Integration**: Store patient records
2. **Report Export**: Generate PDF reports
3. **Multiple Language Support**: Localization
4. **Doctor Notes Section**: Add recommendations field
5. **Patient History**: View previous submissions
6. **Statistics Dashboard**: View clinic-wide data
7. **Camera Integration**: Photo of patient
8. **Vital Signs Recording**: Temperature, BP, etc.

---

## Requirements Completed

✅ **Patient details section** using EditText (name & age)  
✅ **Symptom checkboxes** (Fever, Cough, Headache, Stomach Pain)  
✅ **Severity RadioGroup** (Mild, Moderate, Severe)  
✅ **Submit button** with data collection  
✅ **Summary TextView** displaying all collected data  
✅ **Professional, clean design** with Material Design  
✅ **Input validation** for data integrity  
✅ **Timestamp recording** for audit trail  
✅ **Clear form functionality** for reusability  

---

## Version History
- **v1.0** (Initial Release): Core functionality implemented with all required features

---

## Support & Contact
For issues or feature requests, please contact the development team.

---

**Application Name**: SymptomCheck  
**Version**: 1.0  
**Last Updated**: 2026  
**Organization**: Community Health Clinic
