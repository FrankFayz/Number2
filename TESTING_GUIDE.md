# Testing Guide - SymptomCheck Application

## Pre-Testing Requirements
- Android Studio installed
- Android Emulator or physical device with Android 6.0 (API 24) or higher
- Application built and deployed

---

## Test Scenarios

### **Test 1: Successful Form Submission**

**Steps:**
1. Open the application
2. Enter patient name: "John Doe"
3. Enter patient age: "35"
4. Select symptom: Check "Fever"
5. Select severity: Choose "Moderate"
6. Click "Submit Report" button

**Expected Results:**
- ✓ No error messages displayed
- ✓ Toast notification: "Report submitted successfully!"
- ✓ Summary card becomes visible with patient details
- ✓ Summary shows:
  - Patient Name: John Doe
  - Patient Age: 35 years
  - Symptoms: Fever
  - Severity: Moderate
  - Submitted At: [Current date/time]
- ✓ Clear Form button appears

---

### **Test 2: Multiple Symptoms Selection**

**Steps:**
1. Open the application
2. Enter patient name: "Jane Smith"
3. Enter patient age: "42"
4. Select multiple symptoms: Check "Fever", "Cough", "Headache"
5. Select severity: Choose "Severe"
6. Click "Submit Report" button

**Expected Results:**
- ✓ Summary shows all selected symptoms separated by commas
- ✓ Symptoms display as: "Fever, Cough, Headache"
- ✓ Severity displays as: "Severe"

---

### **Test 3: Empty Patient Name Validation**

**Steps:**
1. Open the application
2. Leave patient name empty
3. Enter patient age: "25"
4. Select any symptom
5. Select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please enter patient name"
- ✓ Summary card remains hidden

---

### **Test 4: Empty Patient Age Validation**

**Steps:**
1. Open the application
2. Enter patient name: "Test Patient"
3. Leave patient age empty
4. Select any symptom
5. Select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please enter patient age"
- ✓ Summary card remains hidden

---

### **Test 5: Invalid Patient Age (Non-Numeric)**

**Steps:**
1. Open the application
2. Enter patient name: "Test Patient"
3. Enter patient age: "abc" (non-numeric)
4. Select any symptom
5. Select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Age must be a valid number"
- ✓ Summary card remains hidden

---

### **Test 6: Invalid Patient Age (Out of Range)**

**Steps:**
1. Open the application
2. Enter patient name: "Test Patient"
3. Enter patient age: "200" (> 150)
4. Select any symptom
5. Select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please enter a valid age (1-150)"
- ✓ Summary card remains hidden

---

### **Test 7: No Symptom Selected Validation**

**Steps:**
1. Open the application
2. Enter patient name: "Test Patient"
3. Enter patient age: "30"
4. DO NOT select any symptom
5. Select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please select at least one symptom"
- ✓ Summary card remains hidden

---

### **Test 8: No Severity Selected Validation**

**Steps:**
1. Open the application
2. Enter patient name: "Test Patient"
3. Enter patient age: "30"
4. Select any symptom
5. DO NOT select severity
6. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please select severity level"
- ✓ Summary card remains hidden

---

### **Test 9: Clear Form Functionality**

**Steps:**
1. Complete a form submission (Test 1)
2. Verify summary is visible
3. Click "Clear Form" button

**Expected Results:**
- ✓ All text fields cleared
- ✓ All checkboxes unchecked
- ✓ RadioGroup selection cleared
- ✓ Summary card hidden
- ✓ Clear button hidden
- ✓ Toast notification: "Form cleared"
- ✓ Focus moves to patient name field

---

### **Test 10: Timestamp Recording**

**Steps:**
1. Submit form at a specific time (e.g., 2:30 PM)
2. Observe submitted timestamp in summary

**Expected Results:**
- ✓ Timestamp displays in format "dd MMM yyyy, HH:mm"
- ✓ Timestamp matches submission time (within 1 minute)

---

### **Test 11: Edge Case - Age 1**

**Steps:**
1. Enter patient name: "Infant"
2. Enter patient age: "1"
3. Select symptom
4. Select severity
5. Click "Submit Report" button

**Expected Results:**
- ✓ Form accepted
- ✓ Age displays as "1 years"

---

### **Test 12: Edge Case - Age 150**

**Steps:**
1. Enter patient name: "Elderly Patient"
2. Enter patient age: "150"
3. Select symptom
4. Select severity
5. Click "Submit Report" button

**Expected Results:**
- ✓ Form accepted
- ✓ Age displays as "150 years"

---

### **Test 13: Age 151 (Out of Range)**

**Steps:**
1. Enter patient name: "Test Patient"
2. Enter patient age: "151"
3. Select symptom
4. Select severity
5. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please enter a valid age (1-150)"

---

### **Test 14: Whitespace in Name Input**

**Steps:**
1. Enter patient name: "   " (only spaces)
2. Enter patient age: "30"
3. Select symptom
4. Select severity
5. Click "Submit Report" button

**Expected Results:**
- ✗ Form NOT submitted
- ✓ Toast error: "Please enter patient name"

---

### **Test 15: All Symptoms Selected**

**Steps:**
1. Enter patient name: "Test Patient"
2. Enter patient age: "30"
3. Select ALL symptoms (Fever, Cough, Headache, Stomach Pain)
4. Select severity: "Moderate"
5. Click "Submit Report" button

**Expected Results:**
- ✓ Form submitted successfully
- ✓ Summary shows: "Fever, Cough, Headache, Stomach Pain"

---

### **Test 16: UI Responsiveness - Scroll**

**Steps:**
1. Open application on small screen (4" phone)
2. Try to scroll content

**Expected Results:**
- ✓ All content is accessible via scrolling
- ✓ Header remains visible at top
- ✓ No overlapping content

---

### **Test 17: Checkbox Independence**

**Steps:**
1. Select "Fever"
2. Select "Cough"
3. Deselect "Fever"
4. Click Submit

**Expected Results:**
- ✓ Only "Cough" appears in summary
- ✓ "Fever" is not included

---

### **Test 18: RadioButton Exclusivity**

**Steps:**
1. Select "Mild" severity
2. Then select "Severe" severity
3. Click Submit

**Expected Results:**
- ✓ Only "Severe" is selected
- ✓ "Mild" is automatically deselected
- ✓ Summary shows "Severe"

---

### **Test 19: Material Design Appearance**

**Steps:**
1. Open application
2. Observe UI elements

**Expected Results:**
- ✓ Header displays with green background
- ✓ Cards display with shadows and rounded corners
- ✓ Buttons display with Material Design styling
- ✓ Text fields display with Material Design styling
- ✓ Color scheme is consistent (green/orange theme)

---

### **Test 20: Landscape Orientation**

**Steps:**
1. Open application in portrait mode
2. Rotate device to landscape
3. Enter data and submit

**Expected Results:**
- ✓ UI adapts to landscape
- ✓ All content remains accessible
- ✓ Form submission works correctly

---

## Test Summary Template

| Test # | Test Name | Status | Notes |
|--------|-----------|--------|-------|
| 1 | Successful Submission | ☐ Pass / ☐ Fail | |
| 2 | Multiple Symptoms | ☐ Pass / ☐ Fail | |
| 3 | Empty Name Validation | ☐ Pass / ☐ Fail | |
| 4 | Empty Age Validation | ☐ Pass / ☐ Fail | |
| 5 | Invalid Age (Non-Numeric) | ☐ Pass / ☐ Fail | |
| 6 | Invalid Age (Out of Range) | ☐ Pass / ☐ Fail | |
| 7 | No Symptom Selected | ☐ Pass / ☐ Fail | |
| 8 | No Severity Selected | ☐ Pass / ☐ Fail | |
| 9 | Clear Form | ☐ Pass / ☐ Fail | |
| 10 | Timestamp Recording | ☐ Pass / ☐ Fail | |
| 11 | Edge Case - Age 1 | ☐ Pass / ☐ Fail | |
| 12 | Edge Case - Age 150 | ☐ Pass / ☐ Fail | |
| 13 | Age 151 Rejection | ☐ Pass / ☐ Fail | |
| 14 | Whitespace in Name | ☐ Pass / ☐ Fail | |
| 15 | All Symptoms | ☐ Pass / ☐ Fail | |
| 16 | Scroll Responsiveness | ☐ Pass / ☐ Fail | |
| 17 | Checkbox Independence | ☐ Pass / ☐ Fail | |
| 18 | RadioButton Exclusivity | ☐ Pass / ☐ Fail | |
| 19 | Material Design UI | ☐ Pass / ☐ Fail | |
| 20 | Landscape Orientation | ☐ Pass / ☐ Fail | |

---

## Performance Testing

### **Memory Usage**
- Monitor RAM usage after opening app
- Expected: < 100MB on modern devices

### **Responsiveness**
- All button clicks respond within 200ms
- Form submission completes within 500ms
- No UI freezing or stuttering

### **Load Time**
- App loads and displays UI within 2-3 seconds
- Summary generation is instant

---

## Regression Testing

After any code changes, verify:
1. All 20 test cases still pass
2. No new error messages introduced
3. No performance degradation
4. All features remain functional

---

## Compatibility Testing

Test on:
- Android 6.0 (API 24) - Minimum
- Android 10 (API 29) - Common
- Android 12 (API 31) - Modern
- Android 13 (API 33+) - Latest

---

**Test Document Version**: 1.0  
**Last Updated**: 2026  
**Application**: SymptomCheck v1.0
