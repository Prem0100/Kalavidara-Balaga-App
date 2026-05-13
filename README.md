KALAVIDARA-BALAGA
Complete Project Documentation
Folk Artist Talent Hub - Android Application
TABLE OF CONTENTS
Project Overview
App Architecture & User Flow
Complete Screen-by-Screen Specifications
Backend & Database Structure
Authentication System
Feature Requirements (Functional & Non-Functional)
Technology Stack
API & Third-Party Integrations
Development Timeline
Testing Checklist
Deployment Instructions
1. PROJECT OVERVIEW
1.1 Project Identity
Attribute	Detail
Project Name	Kalavidara-Balaga (Artists' Alliance)
Tagline	Folk Artist Talent Hub
Domain	Folk Arts • Cultural Tech • Gig Economy
Platform	Android (Kotlin/Java)
Backend	Firebase (Firestore + Storage + Auth)
Target Region	Karnataka, India
Languages	English, Kannada
1.2 Project Vision
Kalavidara-Balaga is a mobile-first digital marketplace designed to connect traditional Karnataka folk artist troupes with customers, event managers, and cultural organizers. The platform transforms folk arts from a seasonal occupation into a sustainable, year-round profession.

1.3 Problem Statement
Karnataka's folk artists face critical challenges:

Seasonal Employment: Work limited to wedding/festival seasons (4-5 months/year)
No Digital Presence: No professional online portfolios
Discovery Gap: Urban event managers can't find authentic performers
Middleman Dependency: Reduced income through informal brokers
Cultural Erosion: Youth abandoning art forms due to economic unviability
1.4 Core Objectives
Provide professional digital identity to folk troupes
Enable direct discovery without middlemen
Showcase portfolios with photos and videos
Facilitate instant communication via WhatsApp/Call
Create a living cultural archive of Karnataka's performance arts
1.5 Supported Art Forms
Dollu Kunitha
Pooja Kunitha
Goravara Kunitha
Veeragase
Kamsale
Yakshagana
(Extensible to additional folk arts)
1.6 Target Users
User Role	Description
Artist/Vendor	Traditional folk performance troupes
Customer	Event planners, wedding organizers, corporate event managers
Admin	Platform moderators (verification & approval)
2. APP ARCHITECTURE & USER FLOW
2.1 Architectural Pattern
Architecture: MVVM (Model-View-ViewModel)

text

┌─────────────────────────────────────────┐
│           UI LAYER (View)               │
│  Activities • Fragments • Composables   │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│         VIEWMODEL LAYER                 │
│   LiveData • StateFlow • UI Logic       │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│         REPOSITORY LAYER                │
│   Single Source of Truth • Data Cache   │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│          DATA LAYER                     │
│  Firebase Firestore • Storage • Auth    │
└─────────────────────────────────────────┘
2.2 Application User Flow
text

┌──────────────────┐
│  Splash Screen   │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│ Role Selection   │
│  Artist/Customer │
└────────┬─────────┘
         │
         ▼
┌──────────────────┐
│   OTP Login      │
│ Phone Auth (FB)  │
└────────┬─────────┘
         │
    ┌────┴────┐
    │         │
NEW USER  EXISTING USER
    │         │
    ▼         ▼
┌─────────┐  ┌──────────────┐
│ Profile │  │  Dashboard   │
│  Setup  │  │ (Role-based) │
└────┬────┘  └──────┬───────┘
     │              │
     └──────┬───────┘
            ▼
    ┌───────────────┐
    │  Main App UI  │
    └───────────────┘
2.3 Customer Journey Flow
text

Customer Dashboard
        │
        ├──► Search/Filter Artists
        │           │
        │           ▼
        │    Artist Listing
        │           │
        │           ▼
        │    Artist Detail Page
        │           │
        │     ┌─────┼─────┐
        │     │     │     │
        │     ▼     ▼     ▼
        │   Call WhatsApp Book
        │              Inquiry
        │                 │
        │                 ▼
        │         Booking Form
        │                 │
        │                 ▼
        │         Confirmation
        │
        └──► Reviews & Ratings
2.4 Artist Journey Flow
text

Artist Dashboard
        │
        ├──► Manage Profile
        │         │
        │         ▼
        │   Edit Details
        │
        ├──► Upload Portfolio
        │         │
        │         ▼
        │   Add Photos/Videos
        │
        ├──► View Bookings
        │         │
        │         ▼
        │   Accept/Reject
        │
        ├──► View Reviews
        │
        └──► Earnings Overview
2.5 Navigation Architecture
Single-Activity Architecture with Jetpack Navigation Component

Navigation Graph	Destinations
auth_graph	Splash, RoleSelection, OTPLogin, ProfileSetup
customer_graph	Dashboard, ArtistList, ArtistDetail, BookingForm, Reviews
artist_graph	Dashboard, EditProfile, Gallery, Bookings, Reviews
shared_graph	Settings, About, Help
3. COMPLETE SCREEN-BY-SCREEN SPECIFICATIONS
SCREEN 1: SPLASH SCREEN
Purpose: Brand introduction and initial app loading

UI Components:

Animated app logo (center)
App name "Kalavidara-Balaga" (Kannada + English)
Tagline: "Folk Artist Talent Hub"
Background: Karnataka cultural texture (rangoli pattern)
Loading indicator (subtle)
Color Scheme:

Background: Saffron gradient (#FF6B35 → #F77F00)
Logo: Gold accent (#FFD700)
Text: White (#FFFFFF)
Behavior:

Display duration: 2-3 seconds
Auto-navigate to Role Selection or Dashboard (if logged in)
Check authentication state in background
Technical Implementation:

Kotlin

LaunchedEffect(Unit) {
    delay(2500)
    if (FirebaseAuth.getInstance().currentUser != null) {
        navController.navigate("dashboard")
    } else {
        navController.navigate("role_selection")
    }
}
SCREEN 2: ROLE SELECTION
Purpose: Direct user to appropriate authentication flow

UI Components:

Header: "Welcome to Kalavidara-Balaga"
Subtitle: "Choose your role"
Two large card buttons:
Card 1: "I am an Artist/Vendor" (with performer icon)
Card 2: "I am a Customer" (with audience icon)
Bottom: "Continue" button
Language toggle (English/Kannada)
Layout:

text

┌─────────────────────────────┐
│   🎭 Kalavidara-Balaga      │
│   Choose your role          │
│                             │
│  ┌───────────────────────┐ │
│  │   🎨 Artist/Vendor    │ │
│  │   Showcase your art   │ │
│  └───────────────────────┘ │
│                             │
│  ┌───────────────────────┐ │
│  │   🎟️ Customer         │ │
│  │   Find folk artists   │ │
│  └───────────────────────┘ │
│                             │
│   [    Continue    ]        │
└─────────────────────────────┘
Validation:

Must select one role before continuing
Selected role stored in SharedPreferences
Navigation: → OTP Login Screen

SCREEN 3: OTP LOGIN
Purpose: Phone number authentication via Firebase

UI Components:

State 1 - Phone Entry:

Country code selector (default: +91)
Phone number input field (10 digits)
"Send OTP" button
Terms & Privacy Policy link
State 2 - OTP Verification:

6-digit OTP input field (auto-detect)
Timer countdown (60 seconds)
"Resend OTP" button (after timer)
"Verify" button
Validation Rules:

Field	Rule	Error Message
Phone Number	10 digits, starts with 6-9	"Enter valid phone number"
OTP	Exactly 6 digits	"Invalid OTP"
OTP Expiry	Within 10 minutes	"OTP expired, request new"
Firebase Implementation:

Kotlin

PhoneAuthOptions.newBuilder(auth)
    .setPhoneNumber("+91$phoneNumber")
    .setTimeout(60L, TimeUnit.SECONDS)
    .setActivity(activity)
    .setCallbacks(callbacks)
    .build()
Navigation Logic:

New user → Profile Setup Screen
Existing user → Dashboard (role-based)
SCREEN 4: ARTIST PROFILE SETUP
Purpose: Create artist profile with all necessary details

Form Fields:

Field	Type	Required	Validation
Profile Photo	Image Upload	Yes	JPG/PNG, ≤5MB
Troupe Name	Text	Yes	3-50 characters
Art Form	Dropdown	Yes	Pre-defined list
District	Dropdown	Yes	31 Karnataka districts
Years Active	Number	Yes	1-100
Troupe Size	Number	Yes	1-100 members
Description/Bio	Textarea	Yes	20-200 characters
Equipment List	Dynamic List	No	Add/Remove items
WhatsApp Number	Text	Yes	10 digits
Price Range	Range Input	No	Min-Max in INR
UI Layout:

Multi-step form (3 steps)
Step 1: Basic Info
Step 2: Performance Details
Step 3: Contact & Equipment
Progress indicator at top
Back/Next navigation buttons
"Save & Continue" final button
Equipment Add Modal:

Instrument Name (text)
Quantity (number)
Ownership (Owned/Hired)
Notes (optional text)
Navigation: → Artist Dashboard (on save)

SCREEN 5: CUSTOMER DASHBOARD
Purpose: Main browsing interface for customers

UI Components:

Top Section:

Greeting: "Hello, [User]"
Search bar (prominent)
Notification icon
Profile menu
Main Sections:

Quick Filters (horizontal chips)

All • Dollu Kunitha • Yakshagana • Veeragase • etc.
Featured Artists (horizontal scroll)

Large cards with photo, name, rating
Filter Section:

Filter by District (dropdown)
Filter by Art Form (multi-select)
Sort by: Rating, Popularity, Recent
Apply Filters button
Popular Artists (vertical list)

Profile photo
Troupe name
Art form badge
District tag
Star rating
Quick actions (View, Call)
Recommended Section (based on location)

Bottom Navigation:

Home | Search | Bookings | Profile
Real-time Features:

Pull-to-refresh
Lazy loading (pagination - 20 items)
Image caching via Glide
SCREEN 6: ARTIST DETAIL PAGE
Purpose: Comprehensive artist profile view

UI Layout (Scrollable):

Section 1: Header (CollapsingToolbar)

Hero image (artist performance photo)
Troupe name overlay
Back button
Share button
Favorite/Bookmark icon
Section 2: Quick Info

Star rating + review count
District badge
Art form chip
Years active
Troupe size
Section 3: About

Description/Bio (expandable text)
"Read More" if >150 chars
Section 4: Portfolio Gallery

StaggeredGridLayout (Pinterest-style)
Mix of photos and video thumbnails
Tap to open full-screen viewer
Pinch-to-zoom support
Section 5: Equipment List

Structured list:
Instrument name
Quantity (e.g., "10×")
Ownership badge (Owned/Hired)
Section 6: Pricing

Price range display
"Negotiable" tag (if applicable)
Section 7: Reviews

Overall rating (large)
Rating breakdown (5★/4★/3★/2★/1★)
Top 3 reviews preview
"View All Reviews" link
Section 8: Action Buttons (Sticky Bottom)

📞 Call Now
💬 WhatsApp
📅 Book Inquiry
Floating Action:

Share button (Intent.ACTION_SEND)
SCREEN 7: UPLOAD GALLERY SCREEN
Purpose: Artist manages portfolio media

UI Components:

Header:

"My Gallery"
Photo count (e.g., "12/20 photos")
"+" Add button
Tab Navigation:

Photos | Videos
Photos Tab:

Grid view (3 columns)
Each photo:
Thumbnail
Long-press: Delete option
Tap: Full-screen view
"Add Photo" tile (camera/gallery)
Videos Tab:

List view of YouTube links
Each item:
Video thumbnail
Title
Delete icon
"Add Video Link" button
Upload Process:

Select source (Camera/Gallery)
Choose image
Crop (optional)
Add caption (optional)
Upload to Firebase Storage
Save URL to Firestore
Constraints:

Max 20 photos per artist
Max file size: 5MB
Supported formats: JPG, PNG
Max 5 video links
SCREEN 8: REVIEWS & RATINGS
Purpose: Display and submit reviews

Customer View - Submit Review:

5-star rating selector (large, interactive)
Review text area (max 500 chars)
"Anonymous" toggle
Submit button
View All Reviews:

Sort options: Newest, Highest, Lowest
Each review card:
Reviewer name (or "Anonymous")
Date
Star rating
Review text
"Helpful" reaction button
Helpful count
Average Rating Display:

Large number (e.g., "4.5")
Star visualization
Total review count
Distribution graph (bar chart)
Filters:

All Reviews
5-star only
4-star only
With photos
Verified bookings
SCREEN 9: ARTIST DASHBOARD
Purpose: Vendor management interface

Top Section:

Greeting + profile photo
Quick stats cards:
Total Bookings
Active Inquiries
Average Rating
This Month Earnings
Quick Actions Grid:

Edit Profile
Manage Gallery
View Bookings
View Reviews
Analytics
Settings
Recent Activity:

New booking notifications
Recent reviews
Upcoming events
Bookings Section:

Tabs: New | Confirmed | Completed | Rejected
Each booking card:
Customer name
Event date
Location
Event type
Action buttons (Accept/Reject for new)
Performance Metrics:

Profile views (this week/month)
Inquiry conversion rate
Average response time
SCREEN 10: BOOKING INQUIRY SCREEN
Purpose: Customer submits formal booking request

Form Fields:

Field	Type	Required
Event Date	Date Picker	Yes
Event Time	Time Picker	Yes
Event Duration	Number (hours)	Yes
Event Location	Text + Map	Yes
Event Type	Dropdown	Yes
Expected Audience	Number	No
Budget Range	Range Slider	No
Special Requests	Textarea	No
Customer Name	Text (auto-filled)	Yes
Contact Number	Text (auto-filled)	Yes
Event Type Options:

Wedding
Religious Festival
Corporate Event
Cultural Show
Birthday/Personal
Government Event
Other
UI Flow:

Form display
Real-time validation
Review summary
Submit button
Confirmation screen
Optional: Direct WhatsApp message
Confirmation Screen:

Success animation
Booking ID
Artist contact details
"Message on WhatsApp" button
"Back to Home" button
SCREEN 11: SETTINGS SCREEN
Purpose: App preferences and account management

Sections:

Account:

Profile information
Phone number
Email (optional)
Logout
Preferences:

Language (English/Kannada)
Notifications toggle
Dark mode toggle (future)
Privacy:

Privacy policy
Terms of service
Data deletion request
Support:

Help center
Contact support
Report a bug
Rate the app
About:

App version
Developer info
Acknowledgments
4. BACKEND & DATABASE STRUCTURE
4.1 Firebase Services Used
Service	Purpose
Firebase Authentication	Phone OTP login
Cloud Firestore	NoSQL database for all data
Firebase Storage	Image and media storage
Cloud Messaging (FCM)	Push notifications
Firebase Analytics	Usage tracking
Crashlytics	Crash reporting
4.2 Firestore Database Schema
Collection: users
JSON

{
  "userId": "string (auto-generated)",
  "phoneNumber": "+919876543210",
  "role": "artist | customer",
  "name": "string",
  "email": "string (optional)",
  "profileImage": "string (Storage URL)",
  "district": "string",
  "language": "en | kn",
  "fcmToken": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp",
  "isActive": "boolean"
}
Collection: artists
JSON

{
  "artistId": "string (auto-generated)",
  "userId": "string (reference to users)",
  "troupeName": "string",
  "artForm": "string",
  "district": "string",
  "description": "string (max 200 chars)",
  "yearsActive": "number",
  "troupeSize": "number",
  "equipmentList": "array",
  "priceRange": {
    "min": "number",
    "max": "number"
  },
  "galleryImages": "array of URLs",
  "videoLinks": "array of YouTube URLs",
  "whatsappNumber": "string",
  "phoneNumber": "string",
  "rating": "number (0-5)",
  "reviewCount": "number",
  "viewCount": "number",
  "bookingCount": "number",
  "status": "pending | approved | rejected",
  "verified": "boolean",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
Sub-collection: artists/{artistId}/equipment
JSON

{
  "equipmentId": "string",
  "instrumentName": "string",
  "quantity": "number",
  "ownership": "owned | hired",
  "condition": "good | fair | poor",
  "notes": "string"
}
Sub-collection: artists/{artistId}/gallery
JSON

{
  "photoId": "string",
  "imageUrl": "string",
  "thumbnailUrl": "string",
  "caption": "string",
  "type": "photo | video",
  "uploadedAt": "timestamp"
}
Collection: bookings
JSON

{
  "bookingId": "string",
  "artistId": "string (reference)",
  "customerId": "string (reference)",
  "customerName": "string",
  "customerPhone": "string",
  "eventDate": "timestamp",
  "eventTime": "string",
  "duration": "number (hours)",
  "location": "string",
  "eventType": "string",
  "audienceSize": "number",
  "budget": {
    "min": "number",
    "max": "number"
  },
  "specialRequests": "string",
  "status": "pending | confirmed | rejected | completed | cancelled",
  "createdAt": "timestamp",
  "respondedAt": "timestamp",
  "completedAt": "timestamp"
}
Collection: reviews
JSON

{
  "reviewId": "string",
  "artistId": "string (reference)",
  "customerId": "string (reference)",
  "customerName": "string",
  "stars": "number (1-5)",
  "reviewText": "string (max 500 chars)",
  "isAnonymous": "boolean",
  "helpfulCount": "number",
  "bookingId": "string (optional reference)",
  "verified": "boolean",
  "timestamp": "timestamp"
}
Collection: inquiries
JSON

{
  "inquiryId": "string",
  "artistId": "string",
  "customerId": "string",
  "message": "string",
  "type": "call | whatsapp | form",
  "timestamp": "timestamp",
  "status": "new | contacted | converted"
}
4.3 Firebase Storage Structure
text

/kalavidara-balaga/
│
├── users/
│   └── {userId}/
│       └── profile.jpg
│
├── artists/
│   └── {artistId}/
│       ├── profile/
│       │   └── main.jpg
│       └── gallery/
│           ├── photo_001.jpg
│           ├── photo_002.jpg
│           └── thumbnails/
│               ├── photo_001_thumb.jpg
│               └── photo_002_thumb.jpg
4.4 Firestore Indexes
Compound Indexes Required:

Collection	Fields	Order
artists	district, artForm, status	ASC, ASC, ASC
artists	district, rating	ASC, DESC
artists	artForm, rating	ASC, DESC
bookings	artistId, status, eventDate	ASC, ASC, DESC
reviews	artistId, timestamp	ASC, DESC
4.5 Security Rules
JavaScript

rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Users collection
    match /users/{userId} {
      allow read: if request.auth != null;
      allow write: if request.auth.uid == userId;
    }
    
    // Artists collection
    match /artists/{artistId} {
      allow read: if true; // Public read
      allow create: if request.auth != null;
      allow update, delete: if request.auth.uid == resource.data.userId;
      
      match /equipment/{equipmentId} {
        allow read: if true;
        allow write: if request.auth.uid == 
          get(/databases/$(database)/documents/artists/$(artistId)).data.userId;
      }
      
      match /gallery/{photoId} {
        allow read: if true;
        allow write: if request.auth.uid == 
          get(/databases/$(database)/documents/artists/$(artistId)).data.userId;
      }
    }
    
    // Bookings collection
    match /bookings/{bookingId} {
      allow read: if request.auth != null && 
        (request.auth.uid == resource.data.customerId || 
         request.auth.uid == resource.data.artistId);
      allow create: if request.auth != null;
      allow update: if request.auth.uid == resource.data.artistId;
    }
    
    // Reviews collection
    match /reviews/{reviewId} {
      allow read: if true;
      allow create: if request.auth != null;
      allow update, delete: if request.auth.uid == resource.data.customerId;
    }
  }
}
5. AUTHENTICATION SYSTEM
5.1 Authentication Method
Primary Method: Firebase Phone Authentication (OTP)

Why Phone Auth?

Universal accessibility (no email needed)
Suits target user base (rural artists)
Built-in fraud detection
Auto-OTP detection on Android
5.2 Authentication Flow
text

User Opens App
      │
      ▼
Check Firebase Auth State
      │
   ┌──┴──┐
   │     │
LOGGED LOGGED
  IN     OUT
   │     │
   │     ▼
   │  Show Login Screen
   │     │
   │     ▼
   │  Enter Phone Number
   │     │
   │     ▼
   │  Firebase Sends OTP via SMS
   │     │
   │     ▼
   │  User Enters OTP
   │     │
   │     ▼
   │  Verify with Firebase
   │     │
   │  ┌──┴──┐
   │  │     │
   │ NEW  EXISTING
   │  │     │
   │  ▼     │
   │ Profile│
   │  Setup │
   │  │     │
   ▼  ▼     ▼
  Dashboard
5.3 Implementation Code Structure
Kotlin

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    
    fun sendOTP(phoneNumber: String, activity: Activity, 
                callback: (verificationId: String?) -> Unit) {
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber("+91$phoneNumber")
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                override fun onCodeSent(
                    verificationId: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {
                    callback(verificationId)
                }
                
                override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                    signInWithCredential(credential)
                }
                
                override fun onVerificationFailed(e: FirebaseException) {
                    callback(null)
                }
            }).build()
        
        PhoneAuthProvider.verifyPhoneNumber(options)
    }
    
    fun verifyOTP(verificationId: String, otp: String, 
                  callback: (success: Boolean, isNewUser: Boolean) -> Unit) {
        val credential = PhoneAuthProvider.getCredential(verificationId, otp)
        auth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val isNewUser = task.result?.additionalUserInfo?.isNewUser ?: false
                    callback(true, isNewUser)
                } else {
                    callback(false, false)
                }
            }
    }
}
5.4 Session Management
Persistence: Firebase auto-persists user session
Auto-Login: Check FirebaseAuth.getInstance().currentUser on app start
Logout: Clear Firebase auth + SharedPreferences
Token Refresh: Automatic by Firebase SDK
5.5 Security Measures
Measure	Implementation
Rate Limiting	Firebase built-in (5 OTP/hour/number)
OTP Expiry	10 minutes
reCAPTCHA	Auto-handled by Firebase
App Verification	SafetyNet API
Token Validation	Server-side rules check
6. FEATURE REQUIREMENTS (FUNCTIONAL & NON-FUNCTIONAL)
6.1 Functional Requirements
ID	Feature	Description	Priority
FR-01	Role-Based Login	Users select role (Artist/Customer) before authentication	HIGH
FR-02	OTP Authentication	Phone number verification via Firebase OTP	HIGH
FR-03	Artist Registration	Complete profile creation with all required details	HIGH
FR-04	Profile Management	Edit profile, update photos, manage equipment	HIGH
FR-05	Artist Search	Search and filter by district + art form simultaneously	HIGH
FR-06	Artist Profile View	Complete profile display with all details	HIGH
FR-07	Portfolio Gallery	Upload up to 20 photos + 5 video links	HIGH
FR-08	Booking Inquiry	Direct call/WhatsApp via Android Intents	HIGH
FR-09	Equipment Listing	Structured instrument inventory per artist	HIGH
FR-10	Reviews & Ratings	5-star rating system with comments	HIGH
FR-11	Booking Form	Structured inquiry submission with event details	MEDIUM
FR-12	Push Notifications	FCM notifications for new inquiries/bookings	MEDIUM
FR-13	Offline Caching	View previously loaded profiles offline	MEDIUM
FR-14	Kannada Language	Full UI localization in Kannada	MEDIUM
FR-15	Admin Verification	Admin approval for new artist registrations	MEDIUM
FR-16	Share Profile	Share artist profile via Android share sheet	LOW
FR-17	YouTube Integration	Embedded YouTube video viewing	LOW
FR-18	AI Bio Generator	GenAI-powered bio creation	LOW
FR-19	Analytics Dashboard	Artist performance metrics	LOW
FR-20	Earnings Tracker	Track confirmed booking values	LOW
6.2 Non-Functional Requirements
ID	Category	Requirement	Target
NFR-01	Performance	Profile page load time	≤3 sec @ 3G
NFR-02	Performance	Image loading with placeholders	<1.5 sec/image
NFR-03	Scalability	Support 10,000+ artist records	No degradation
NFR-04	Usability	Reach any feature in tap count	≤3 taps
NFR-05	Accessibility	Text contrast ratio	WCAG AA (4.5:1)
NFR-06	Reliability	App uptime	99.9%
NFR-07	Security	Auth-gated read/write rules	All operations
NFR-08	Maintainability	MVVM architecture compliance	100%
NFR-09	Compatibility	Min Android version	API 26 (Android 8.0)
NFR-10	Offline Support	Cached data accessibility	Last 50 profiles
NFR-11	Battery	Background activity	Minimal
NFR-12	Storage	App size	<50 MB
NFR-13	Network	Optimized for 3G/2G	Low data usage
NFR-14	Localization	Multi-language support	EN + KN
NFR-15	Visual Design	Karnataka cultural theme	Brand guideline
6.3 Feature Priority Matrix
Must-Have (MVP - Phase 1):

OTP Authentication
Role Selection
Artist Registration & Profile
Search with Filters
Artist Detail View
Portfolio Gallery
Call/WhatsApp Integration
Equipment Listing
Reviews & Ratings
Offline Caching
Good-to-Have (Phase 2):

Kannada Language
Booking Form
Push Notifications
Admin Panel
YouTube Videos
Social Sharing
AI Bio Generator
Future Scope (Phase 3+):

Online Payments
Live Streaming
AI Recommendations
iOS Version
Event Ticketing
Multi-language Support
7. TECHNOLOGY STACK
7.1 Frontend (Android)
Category	Technology	Version	Purpose
IDE	Android Studio	Hedgehog 2023.1+	Development environment
Language	Kotlin	1.9.0+	Primary programming language
UI Framework	Jetpack Compose	1.5.0+	Modern declarative UI
Material Design	Material 3	1.1.0+	Design system
Min SDK	Android API 26	Android 8.0	Minimum supported version
Target SDK	Android API 34	Android 14	Target version
Build Tool	Gradle	8.0+	Build automation
7.2 Android Jetpack Components
Component	Purpose
ViewModel	UI state management
LiveData / StateFlow	Reactive data observation
Navigation Component	In-app navigation
Room	Local database (offline cache)
DataStore	Preferences storage
WorkManager	Background tasks
Hilt	Dependency injection
7.3 Backend (Firebase)
Service	Purpose
Firebase Authentication	Phone OTP login
Cloud Firestore	NoSQL database
Firebase Storage	Media file storage
Cloud Messaging (FCM)	Push notifications
Firebase Analytics	User analytics
Crashlytics	Crash reporting
Performance Monitoring	App performance tracking
App Check	API security
7.4 Third-Party Libraries
Library	Purpose	Version
Glide	Image loading & caching	4.16.0
Coil	Compose image loading	2.4.0
Retrofit	REST API calls	2.9.0
OkHttp	HTTP client	4.11.0
Gson/Moshi	JSON parsing	2.10.1
Kotlin Coroutines	Async operations	1.7.3
Accompanist	Compose extensions	0.32.0
CameraX	Camera integration	1.3.0
Lottie	Animations	6.1.0
7.5 Development Tools
Tool	Purpose
Git	Version control
GitHub/GitLab	Code repository
Firebase Console	Backend management
Postman	API testing
Figma	UI/UX design
Jira/Trello	Project management
Slack	Team communication
7.6 Build Configuration
build.gradle (app-level):

gradle

android {
    compileSdk 34
    defaultConfig {
        applicationId "com.kalavidara.balaga"
        minSdk 26
        targetSdk 34
        versionCode 1
        versionName "1.0.0"
    }
    buildFeatures {
        compose true
    }
    composeOptions {
        kotlinCompilerExtensionVersion '1.5.4'
    }
}

dependencies {
    // Firebase
    implementation platform('com.google.firebase:firebase-bom:32.5.0')
    implementation 'com.google.firebase:firebase-auth-ktx'
    implementation 'com.google.firebase:firebase-firestore-ktx'
    implementation 'com.google.firebase:firebase-storage-ktx'
    implementation 'com.google.firebase:firebase-messaging-ktx'
    
    // Compose
    implementation 'androidx.compose.ui:ui:1.5.4'
    implementation 'androidx.compose.material3:material3:1.1.2'
    
    // Navigation
    implementation 'androidx.navigation:navigation-compose:2.7.5'
    
    // Hilt
    implementation 'com.google.dagger:hilt-android:2.48'
    kapt 'com.google.dagger:hilt-compiler:2.48'
    
    // Image Loading
    implementation 'io.coil-kt:coil-compose:2.4.0'
    
    // Coroutines
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'
}
8. API & THIRD-PARTY INTEGRATIONS
8.1 Firebase APIs
Firebase Authentication
Endpoint: Auto-handled by Firebase SDK

Methods Used:

PhoneAuthProvider.verifyPhoneNumber()
signInWithCredential()
signOut()
Cloud Firestore
Operations:

Collection queries with compound indexes
Real-time listeners
Offline persistence
Sample Query:

Kotlin

db.collection("artists")
  .whereEqualTo("district", selectedDistrict)
  .whereEqualTo("artForm", selectedArtForm)
  .whereEqualTo("status", "approved")
  .orderBy("rating", Query.Direction.DESCENDING)
  .limit(20)
  .get()
Firebase Storage
Operations:

Image upload with progress
Download URL generation
Thumbnail creation
Kotlin

val storageRef = FirebaseStorage.getInstance().reference
val imageRef = storageRef.child("artists/$artistId/gallery/${UUID.randomUUID()}.jpg")
imageRef.putFile(imageUri)
    .addOnSuccessListener { 
        imageRef.downloadUrl.addOnSuccessListener { uri ->
            // Save URL to Firestore
        }
    }
8.2 Android System Intents
Phone Call Intent
Kotlin

val intent = Intent(Intent.ACTION_DIAL).apply {
    data = Uri.parse("tel:+91${phoneNumber}")
}
context.startActivity(intent)
WhatsApp Deep Link
Kotlin

val message = "Hi, I'm interested in booking your troupe..."
val url = "https://wa.me/91${whatsappNumber}?text=${URLEncoder.encode(message, "UTF-8")}"
val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
intent.setPackage("com.whatsapp")
context.startActivity(intent)
Share Intent
Kotlin

val shareIntent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_TEXT, "Check out ${troupeName} on Kalavidara-Balaga!\n${profileLink}")
}
context.startActivity(Intent.createChooser(shareIntent, "Share Profile"))
YouTube Intent
Kotlin

val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://youtube.com/watch?v=$videoId"))
intent.setPackage("com.google.android.youtube")
context.startActivity(intent)
8.3 Google Maps Integration (Optional)
For event location selection:

Google Maps SDK for Android
Places API for address autocomplete
gradle

implementation 'com.google.android.gms:play-services-maps:18.2.0'
implementation 'com.google.android.libraries.places:places:3.3.0'
8.4 GenAI Integration (Future)
Google Gemini API for Bio Generation:

Kotlin

val generativeModel = GenerativeModel(
    modelName = "gemini-pro",
    apiKey = BuildConfig.GEMINI_API_KEY
)

val prompt = """
    Generate a professional 100-word bio for a Karnataka folk troupe:
    - Art Form: $artForm
    - District: $district
    - Years Active: $years
    - Specialty: $specialty
    Output in both English and Kannada.
""".trimIndent()

val response = generativeModel.generateContent(prompt)
8.5 Push Notifications (FCM)
Firebase Cloud Messaging Setup:

Kotlin

class FCMService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        val title = message.notification?.title
        val body = message.notification?.body
        showNotification(title, body)
    }
    
    override fun onNewToken(token: String) {
        // Update token in Firestore
        FirebaseFirestore.getInstance()
            .collection("users")
            .document(currentUserId)
            .update("fcmToken", token)
    }
}
8.6 Analytics Events
Custom Firebase Analytics Events:

Event Name	Parameters	Purpose
artist_search	district, artForm	Track search behavior
artist_view	artistId	Track profile views
call_initiated	artistId	Track call clicks
whatsapp_initiated	artistId	Track WhatsApp clicks
booking_submitted	artistId, eventType	Track bookings
review_submitted	artistId, rating	Track reviews
gallery_uploaded	artistId, photoCount	Track uploads
9. DEVELOPMENT TIMELINE
9.1 Project Phases (16 Weeks Total)
text

Phase 1: Planning & Setup    [Weeks 1-2]
Phase 2: Authentication      [Weeks 3-4]
Phase 3: Core Features       [Weeks 5-9]
Phase 4: Advanced Features   [Weeks 10-12]
Phase 5: Testing & QA        [Weeks 13-14]
Phase 6: Deployment          [Weeks 15-16]
9.2 Detailed Sprint Plan
Phase 1: Planning & Setup (Weeks 1-2)
Week	Tasks	Deliverables
1	Requirements gathering, SRS finalization	SRS document
1	UI/UX design in Figma	Design mockups
2	Android Studio project setup	Boilerplate code
2	Firebase project setup	Firebase configured
2	Git repository setup	Repo initialized
Phase 2: Authentication (Weeks 3-4)
Week	Tasks	Deliverables
3	Splash screen implementation	Splash screen
3	Role selection screen	Role selection
3	Phone OTP integration	OTP login working
4	Profile setup screens	Profile setup flow
4	Authentication testing	Auth fully tested
Phase 3: Core Features (Weeks 5-9)
Week	Tasks	Deliverables
5	Customer dashboard UI	Dashboard ready
5	Search & filter implementation	Search working
6	Artist listing with pagination	List functional
6	Artist detail page	Detail page complete
7	Gallery upload (Storage)	Upload working
7	Equipment management	Equipment CRUD
8	Call/WhatsApp intents	Communication working
8	Reviews & ratings UI	Reviews functional
9	Artist dashboard	Dashboard complete
Phase 4: Advanced Features (Weeks 10-12)
Week	Tasks	Deliverables
10	Booking inquiry form	Booking system
10	Push notifications (FCM)	Notifications working
11	Offline caching (Room)	Offline mode
11	Kannada localization	Language switcher
12	Admin verification panel	Admin features
12	Share profile feature	Share working
Phase 5: Testing & QA (Weeks 13-14)
Week	Tasks	Deliverables
13	Unit testing	Test coverage 70%+
13	Integration testing	Integration tests
14	UI testing (Espresso)	UI tests
14	Performance testing	Performance report
14	Bug fixing	All critical bugs fixed
Phase 6: Deployment (Weeks 15-16)
Week	Tasks	Deliverables
15	Internal testing	Beta APK
15	UAT (User Acceptance Testing)	UAT complete
16	Play Store submission	App live
16	Marketing launch	Launch campaign
9.3 Resource Allocation
Role	Hours/Week	Total Hours
Project Manager	10	160
Android Developer (Lead)	40	640
Android Developer	40	640
UI/UX Designer	20	160 (8 weeks)
Backend Developer	20	160 (8 weeks)
QA Tester	20	80 (4 weeks)
9.4 Milestones
Milestone	Date	Status
Project Kickoff	Week 1	⬜
Design Approval	Week 2	⬜
Authentication Complete	Week 4	⬜
Core Features Demo	Week 9	⬜
Beta Release	Week 12	⬜
Testing Complete	Week 14	⬜
Production Launch	Week 16	⬜
10. TESTING CHECKLIST
10.1 Unit Testing
Coverage Target: 70%+

Component	Test Cases
AuthRepository	sendOTP, verifyOTP, signOut, isLoggedIn
ArtistRepository	createProfile, getArtist, updateProfile, deleteArtist
BookingRepository	createBooking, getBookings, updateStatus
ReviewRepository	submitReview, getReviews, calculateRating
ViewModels	All state transitions and data flows
Validators	Phone, name, description validators
Tools: JUnit, Mockito, Mockk, Truth

10.2 Integration Testing
Test Case	Description	Expected Result
Login Flow	OTP → Verify → Dashboard	User logged in successfully
Profile Creation	Form → Save → Firestore	Profile saved with all fields
Image Upload	Select → Upload → URL retrieved	Image in Storage + URL in DB
Search Query	Filter → Query → Results	Correct filtered results
Booking Flow	Form → Submit → Notification	Booking saved + artist notified
10.3 UI Testing (Espresso)
Test Scenarios:

Kotlin

@Test
fun testLoginFlow() {
    onView(withId(R.id.phoneInput)).perform(typeText("9876543210"))
    onView(withId(R.id.sendOtpButton)).perform(click())
    onView(withId(R.id.otpInput)).perform(typeText("123456"))
    onView(withId(R.id.verifyButton)).perform(click())
    onView(withId(R.id.dashboard)).check(matches(isDisplayed()))
}
Coverage:

 Splash to dashboard navigation
 Role selection
 OTP entry and verification
 Profile setup form validation
 Search functionality
 Filter application
 Artist detail navigation
 Booking form submission
 Review submission
10.4 Performance Testing
Test	Target	Tool
App cold start	<3 sec	Android Profiler
Profile page load	<3 sec @ 3G	Network Profiler
Image load time	<1.5 sec	Glide stats
Search query	<2 sec	Firestore Console
Memory usage	<150 MB	Memory Profiler
APK size	<50 MB	APK Analyzer
Battery drain	<2%/hour	Battery Historian
10.5 Functional Testing Checklist
Authentication
 Valid phone number accepted
 Invalid phone number rejected
 OTP sent within 10 seconds
 Auto-OTP detection works
 Manual OTP entry works
 Resend OTP after 60 seconds
 Wrong OTP shows error
 OTP expires after 10 minutes
 New user redirected to setup
 Existing user goes to dashboard
Artist Profile
 All mandatory fields validated
 Photo upload works
 File size limit enforced (5MB)
 Equipment can be added/edited/deleted
 WhatsApp number validated
 Profile saved successfully
 Profile editable post-creation
 Gallery accepts up to 20 images
Search & Filter
 Search bar real-time filter
 District filter works alone
 Art form filter works alone
 Combined filters work
 No results message displays
 Pagination loads next page
 Pull-to-refresh works
Communication
 Call button launches dialer
 WhatsApp opens with prefilled message
 Share intent opens share sheet
 YouTube link opens YouTube app
Booking
 Date picker only future dates
 All fields validated
 Form submission saves to Firestore
 Confirmation screen displays
 Artist receives notification
Reviews
 Star rating selectable (1-5)
 Review text validated (max 500)
 Submit saves to database
 Average rating updates
 Reviews display correctly
10.6 Compatibility Testing
Devices to Test:

Device	Android Version	Screen Size
Samsung Galaxy A12	Android 11	6.5"
Xiaomi Redmi 9	Android 10	6.5"
OnePlus Nord	Android 13	6.4"
Google Pixel 6	Android 14	6.4"
Tablet (Galaxy Tab)	Android 12	10"
10.7 Network Testing
 WiFi (high speed)
 4G/LTE
 3G (throttled)
 2G (basic)
 Offline mode
 Network switching
 Airplane mode handling
10.8 Security Testing
 Firestore rules block unauthorized reads
 Firestore rules block unauthorized writes
 OTP brute force protected
 No sensitive data in logs
 API keys not exposed in APK
 HTTPS enforced
 User data encrypted in transit
10.9 Accessibility Testing
 TalkBack screen reader works
 Touch targets ≥48dp
 Color contrast WCAG AA (4.5:1)
 Font scaling supported
 Content descriptions on images
 Keyboard navigation works
10.10 User Acceptance Testing (UAT)
Test with 10 real users:

5 artists from different districts
5 customers (event planners)
Feedback Areas:

Ease of use
Cultural appropriateness of design
Feature usefulness
Bug reports
Suggestions
11. DEPLOYMENT INSTRUCTIONS
11.1 Pre-Deployment Checklist
 All HIGH-priority bugs fixed
 Performance benchmarks met
 Security audit completed
 Privacy policy published
 Terms of service published
 App icon finalized (512×512 PNG)
 Feature graphic created (1024×500)
 Screenshots prepared (8 minimum)
 App description written (EN + KN)
 Release notes prepared
11.2 Firebase Production Setup
Step 1: Create Production Firebase Project
text

1. Go to console.firebase.google.com
2. Create new project: "kalavidara-balaga-prod"
3. Enable required services:
   - Authentication (Phone)
   - Firestore Database
   - Storage
   - Cloud Messaging
   - Analytics
   - Crashlytics
Step 2: Configure Firestore
text

1. Create collections (users, artists, bookings, reviews)
2. Deploy security rules
3. Create compound indexes
4. Enable backup (daily)
Step 3: Setup Authentication
text

1. Enable Phone authentication
2. Add SHA-1 certificate fingerprint
3. Configure reCAPTCHA
4. Set OTP template (Indian Languages)
Step 4: Configure Storage
text

1. Set storage rules
2. Create folder structure
3. Configure CORS (if needed)
4. Set up CDN
11.3 Build Production APK/AAB
Generate Signed AAB
Bash

# In Android Studio
Build → Generate Signed Bundle/APK
→ Android App Bundle
→ Create new keystore (if first time)
   - Save .jks file securely
   - Password: <strong-password>
   - Alias: kalavidara-release
   - Validity: 25+ years
→ Build Variant: release
→ Generate
Keystore Backup
text

Store securely:
- Keystore file (.jks)
- Keystore password
- Key alias
- Key password

⚠️ LOSING KEYSTORE = CANNOT UPDATE APP EVER
11.4 Google Play Console Setup
Step 1: Create Developer Account
text

1. Go to play.google.com/console
2. Pay $25 one-time registration fee
3. Complete identity verification
4. Add payment profile
Step 2: Create App
text

1. Create new app
2. App details:
   - App name: Kalavidara-Balaga
   - Default language: English
   - App or game: App
   - Free or paid: Free
3. Declarations:
   - Developer Program Policies ✓
   - US export laws ✓
Step 3: App Setup
text

1. Privacy Policy URL: https://kalavidara.app/privacy
2. App access: All functionality available without restrictions
3. Ads: No ads
4. Content rating: Complete questionnaire (Everyone)
5. Target audience: 18+
6. Data safety: Declare data collection
Step 4: Store Listing
text

- App name: Kalavidara-Balaga - Folk Artists
- Short description (80 chars):
  "Discover and book Karnataka's traditional folk artists"
  
- Full description (4000 chars):
  Complete description in EN + KN
  
- App icon: 512×512 PNG
- Feature graphic: 1024×500 PNG
- Phone screenshots: 8 images (1080×1920)
- Tablet screenshots: 4 images (1200×1920)
- Promotional video (optional): YouTube URL
Step 5: Upload AAB
text

1. Production → Create new release
2. Upload .aab file
3. Release name: 1.0.0 (1)
4. Release notes (EN + KN):
   "Initial release of Kalavidara-Balaga - 
    Connecting Karnataka's folk artists with the world."
5. Review release
6. Start rollout to Production
11.5 Staged Rollout Strategy
Phase 1: Internal Testing (Week 15)

Upload to Internal Testing track
Add 10-20 internal testers
Duration: 3-5 days
Goal: Find critical bugs
Phase 2: Closed Beta (Week 15-16)

Move to Closed Testing
Add 50-100 beta testers
Duration: 5-7 days
Goal: Real user feedback
Phase 3: Open Beta (Week 16)

Open Testing track
Public beta link
Duration: 7 days
Goal: Stress testing
Phase 4: Production Release

Staged rollout:
Day 1: 5% of users
Day 3: 20% of users
Day 5: 50% of users
Day 7: 100% of users
Monitor crash rate, ANR, reviews
Halt rollout if issues detected
11.6 Post-Deployment Monitoring
Daily Monitoring:

Firebase Crashlytics dashboard
Play Console statistics
User reviews and ratings
Firebase Performance metrics
Server costs (Firebase usage)
Key Metrics to Track:

Metric	Target	Action if Missed
Crash-free users	>99%	Hotfix release
ANR rate	<0.5%	Investigate immediately
User rating	>4.0★	Address common complaints
Install conversion	>3%	Improve store listing
Day-1 retention	>40%	Improve onboarding
Day-30 retention	>20%	Improve engagement
11.7 Hotfix Procedure
If critical bug found in production:

text

1. Identify issue (Crashlytics)
2. Create hotfix branch
3. Fix and test (within 4 hours)
4. Increment versionCode (1.0.1)
5. Build new AAB
6. Upload to Play Console
7. Submit for review (expedited if critical)
8. Staged rollout: 100% (skip stages)
9. Monitor closely for 24 hours
11.8 Update Process
Regular Updates (Bi-weekly):

text

1. Develop features in development branch
2. Test in staging environment
3. Merge to release branch
4. Increment versionName (1.1.0)
5. Increment versionCode
6. Update release notes
7. Build signed AAB
8. Upload to Play Console
9. Staged rollout (5% → 20% → 50% → 100%)
10. Monitor for 48 hours
11.9 Backup & Disaster Recovery
Backup Strategy:

Asset	Backup Frequency	Retention
Firestore Data	Daily	30 days
Storage Files	Weekly	90 days
Source Code	Real-time (Git)	Permanent
Keystore	Multiple offline copies	Permanent
Documentation	Weekly	Permanent
Disaster Recovery Plan:

Firestore corruption: Restore from latest backup
Storage data loss: Restore from backup
Account compromise: Rotate all keys
Production outage: Switch to backup Firebase project
Data breach: Notify users within 72 hours
11.10 Launch Marketing
Pre-Launch (Week 14-15):

Social media teasers
Reach out to cultural organizations
Press release to local media
Partner with art schools
Launch Day (Week 16):

Official announcement
Demo videos
Influencer partnerships
Government cultural department outreach
Post-Launch (Ongoing):

Weekly artist features
Cultural event coverage
User testimonials
Regular content marketing