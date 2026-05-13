@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.kalavidara.balaga

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import com.google.android.gms.tasks.Tasks
import com.google.firebase.storage.FirebaseStorage
import com.kalavidara.balaga.ui.theme.KalavidaraBalagaTheme
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KalavidaraBalagaTheme {
                CulturalBackdrop {
                    KalavidaraBalagaApp()
                }
            }
        }
    }
}

private object Routes {
    const val Splash = "splash"
    const val Role = "role"
    const val Otp = "otp"
    const val CustomerHome = "customer_home"
    const val ArtistHome = "artist_home"
    const val ArtistDetail = "artist_detail"
    const val Booking = "booking"
    const val Bookings = "bookings"
    const val Gallery = "gallery"
    const val Profile = "profile"
    const val EditProfile = "edit_profile"
    const val PrivacySecurity = "privacy_security"
    const val AppPreferences = "app_preferences"
    const val Language = "language"
    const val Reviews = "reviews"
    const val Chat = "chat"

    fun artistDetail(artistId: String) = "$ArtistDetail/${Uri.encode(artistId)}"
    fun booking(artistId: String) = "$Booking/${Uri.encode(artistId)}"
    fun chat(bookingId: String) = "$Chat/${Uri.encode(bookingId)}"
}

private enum class UserRole(val label: String) {
    Artist("Artist/Vendor"),
    Customer("Customer")
}

private data class Artist(
    val id: String,
    val troupeName: String,
    val artForm: String,
    val district: String,
    val yearsActive: Int,
    val troupeSize: Int,
    val rating: Double,
    val reviewCount: Int,
    val priceRange: String,
    val phone: String,
    val bio: String,
    val equipment: List<String>,
    val gallery: List<String>,
    val imageUrl: String,
    val localImageRes: Int? = null,
    val galleryImages: List<String>,
    val availability: String
)

private data class AppUser(
    val id: String,
    val name: String,
    val phone: String,
    val district: String,
    val role: UserRole,
    val favoriteArtistIds: List<String>,
    val bookingHistory: List<String>
)

private data class BookingInquiry(
    val customerId: String,
    val customerName: String,
    val eventDate: String,
    val eventType: String,
    val location: String,
    val budget: String,
    val customerMessage: String
)

private data class CustomerReview(
    val customerId: String,
    val artistId: String,
    val customerName: String,
    val bookingType: String,
    val reviewDate: String,
    val rating: Int,
    val comment: String
)

private data class ArtistInquiry(
    val id: String,
    val artistId: String,
    val customerId: String,
    val title: String,
    val artistName: String,
    val customer: String,
    val location: String,
    val date: String,
    val status: String,
    val paymentStatus: String,
    val artistAvailable: Boolean?,
    val artistMessage: String,
    val timestamp: String,
    val createdAtMillis: Long
)

private data class ChatMessage(
    val id: String,
    val senderId: String,
    val senderName: String,
    val senderRole: UserRole,
    val text: String,
    val sentAt: String,
    val createdAtMillis: Long
)

private fun List<String>.toggleFavorite(artistId: String): List<String> =
    if (artistId in this) filterNot { it == artistId } else this + artistId

private fun Artist.maxListedPrice(): Int {
    return Regex("\\d[\\d,]*")
        .findAll(priceRange)
        .mapNotNull { it.value.replace(",", "").toIntOrNull() }
        .maxOrNull() ?: Int.MAX_VALUE
}

private fun Artist.matchesEventType(eventType: String): Boolean {
    if (eventType == "All") return true
    return listOf(artForm, bio, gallery.joinToString(" "), equipment.joinToString(" "))
        .any { it.contains(eventType, ignoreCase = true) }
}

@Composable
private fun CulturalBackdrop(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFF8F1),
                        Color(0xFFFFE9DA),
                        Color(0xFFFFF7EE)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val motifColor = Color(0xFF8A2E1B).copy(alpha = 0.06f)
            val accentColor = Color(0xFF176B87).copy(alpha = 0.055f)
            val step = 96.dp.toPx()

            var y = -step
            while (y < size.height + step) {
                var x = -step
                while (x < size.width + step) {
                    drawCircle(
                        color = motifColor,
                        radius = 18.dp.toPx(),
                        center = androidx.compose.ui.geometry.Offset(x + step / 2, y + step / 2),
                        style = Stroke(width = 1.3.dp.toPx())
                    )
                    drawLine(
                        color = accentColor,
                        start = androidx.compose.ui.geometry.Offset(x + 18.dp.toPx(), y + step / 2),
                        end = androidx.compose.ui.geometry.Offset(x + step - 18.dp.toPx(), y + step / 2),
                        strokeWidth = 1.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = accentColor,
                        start = androidx.compose.ui.geometry.Offset(x + step / 2, y + 18.dp.toPx()),
                        end = androidx.compose.ui.geometry.Offset(x + step / 2, y + step - 18.dp.toPx()),
                        strokeWidth = 1.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    x += step
                }
                y += step
            }

            val yakshaLine = Path().apply {
                moveTo(size.width * 0.72f, size.height * 0.08f)
                cubicTo(size.width * 0.82f, size.height * 0.04f, size.width * 0.9f, size.height * 0.12f, size.width * 0.84f, size.height * 0.2f)
                cubicTo(size.width * 0.78f, size.height * 0.28f, size.width * 0.68f, size.height * 0.2f, size.width * 0.72f, size.height * 0.08f)
            }
            drawPath(yakshaLine, Color(0xFF7A1F13).copy(alpha = 0.055f), style = Stroke(width = 2.dp.toPx()))
        }
        content()
    }
}

private class FirestoreRepository {
    private val db: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val storage: FirebaseStorage by lazy { FirebaseStorage.getInstance() }

    fun seedArtistsIfMissing(artists: List<Artist>) {
        val batch = db.batch()
        artists.forEach { artist ->
            val artistRef = db.collection("artists").document(artist.id)
            batch.set(
                artistRef,
                mapOf(
                    "id" to artist.id,
                    "artistName" to artist.troupeName,
                    "troupeName" to artist.troupeName,
                    "artForm" to artist.artForm,
                    "district" to artist.district,
                    "phone" to artist.phone,
                    "description" to artist.bio,
                    "bio" to artist.bio,
                    "availability" to artist.availability,
                    "galleryUrls" to artist.galleryImages,
                    "galleryImages" to artist.galleryImages,
                    "gallery" to artist.gallery,
                    "rating" to artist.rating,
                    "reviewCount" to artist.reviewCount,
                    "pricing" to artist.priceRange,
                    "priceRange" to artist.priceRange,
                    "yearsActive" to artist.yearsActive,
                    "troupeSize" to artist.troupeSize,
                    "equipment" to artist.equipment,
                    "imageUrl" to artist.imageUrl,
                    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                ),
                com.google.firebase.firestore.SetOptions.merge()
            )
        }
        batch.commit()
    }

    fun listenArtists(onArtists: (List<Artist>) -> Unit, onError: (Exception) -> Unit): ListenerRegistration {
        return db.collection("artists").addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error)
                return@addSnapshotListener
            }

            val artists = snapshot
                ?.documents
                ?.mapNotNull { document ->
                    val id = document.getString("id") ?: document.id
                    val troupeName = document.getString("artistName")
                        ?: document.getString("troupeName")
                        ?: return@mapNotNull null
                    Artist(
                        id = id,
                        troupeName = troupeName,
                        artForm = document.getString("artForm").orEmpty(),
                        district = document.getString("district").orEmpty(),
                        yearsActive = document.getLong("yearsActive")?.toInt() ?: 0,
                        troupeSize = document.getLong("troupeSize")?.toInt() ?: 0,
                        rating = document.getDouble("rating") ?: 0.0,
                        reviewCount = document.getLong("reviewCount")?.toInt() ?: 0,
                        priceRange = document.getString("pricing")
                            ?: document.getString("priceRange").orEmpty(),
                        phone = document.getString("phone").orEmpty(),
                        bio = document.getString("description")
                            ?: document.getString("bio").orEmpty(),
                        equipment = document.getStringList("equipment"),
                        gallery = document.getStringList("gallery"),
                        imageUrl = document.getString("imageUrl") ?: defaultImageForArtForm(document.getString("artForm").orEmpty()),
                        galleryImages = document.getStringList("galleryUrls").ifEmpty {
                            document.getStringList("galleryImages")
                        }.ifEmpty {
                            defaultGalleryForArtForm(document.getString("artForm").orEmpty())
                        },
                        availability = document.getString("availability") ?: "Available"
                    )
                }
                .orEmpty()

            onArtists(artists)
        }
    }

    fun listenUserProfile(
        userId: String,
        role: UserRole,
        onUser: (AppUser) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        return db.collection("users").document(userId).addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error)
                return@addSnapshotListener
            }

            val user = AppUser(
                id = userId,
                name = snapshot?.getString("name").orEmpty().ifBlank { "Demo User" },
                phone = snapshot?.getString("phone").orEmpty(),
                district = snapshot?.getString("district").orEmpty().ifBlank { "Bengaluru" },
                role = snapshot?.getString("role")?.let { storedRole ->
                    runCatching { UserRole.valueOf(storedRole) }.getOrNull()
                } ?: role,
                favoriteArtistIds = snapshot?.getStringList("favorites").orEmpty(),
                bookingHistory = snapshot?.getStringList("bookingHistory").orEmpty()
            )
            onUser(user)
        }
    }

    fun upsertUserProfile(
        userId: String,
        role: UserRole,
        name: String,
        phone: String,
        district: String,
        favoriteArtistIds: List<String>,
        bookingHistory: List<String>,
        onSuccess: () -> Unit = {},
        onError: (Exception) -> Unit = {}
    ) {
        val data = mapOf(
            "userId" to userId,
            "name" to name,
            "phone" to phone,
            "district" to district,
            "role" to role.name,
            "favorites" to favoriteArtistIds,
            "bookingHistory" to bookingHistory,
            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )

        db.collection("users").document(userId)
            .set(data, com.google.firebase.firestore.SetOptions.merge())
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun updateUserFavorites(userId: String, favoriteArtistIds: List<String>) {
        db.collection("users").document(userId)
            .set(
                mapOf(
                    "favorites" to favoriteArtistIds,
                    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                ),
                com.google.firebase.firestore.SetOptions.merge()
            )
    }

    fun upsertArtistProfile(
        artistId: String,
        artistName: String,
        artForm: String,
        district: String,
        phone: String,
        description: String,
        availability: String,
        pricing: String,
        galleryUrls: List<String>,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val data = mapOf(
            "id" to artistId,
            "artistName" to artistName,
            "troupeName" to artistName,
            "artForm" to artForm,
            "district" to district,
            "phone" to phone,
            "description" to description,
            "bio" to description,
            "availability" to availability,
            "pricing" to pricing,
            "priceRange" to pricing,
            "galleryUrls" to galleryUrls,
            "galleryImages" to galleryUrls,
            "rating" to 0.0,
            "reviewCount" to 0,
            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )

        db.collection("artists").document(artistId)
            .set(data, com.google.firebase.firestore.SetOptions.merge())
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun uploadGalleryImages(
        artistId: String,
        imageUris: List<Uri>,
        onSuccess: (List<String>) -> Unit,
        onError: (Exception) -> Unit
    ) {
        if (imageUris.isEmpty()) {
            onSuccess(emptyList())
            return
        }

        val timestamp = System.currentTimeMillis()
        val uploads = imageUris.mapIndexed { index, uri ->
            val imageRef = storage.reference.child("artists/$artistId/gallery/${timestamp}_$index.jpg")
            imageRef.putFile(uri).continueWithTask { task ->
                if (!task.isSuccessful) {
                    task.exception?.let { throw it }
                }
                imageRef.downloadUrl
            }
        }

        Tasks.whenAllSuccess<Uri>(uploads)
            .addOnSuccessListener { downloadUris ->
                onSuccess(downloadUris.map { it.toString() })
            }
            .addOnFailureListener(onError)
    }

    fun submitBooking(
        artist: Artist,
        inquiry: BookingInquiry,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        val data = mapOf(
            "artistId" to artist.id,
            "artistName" to artist.troupeName,
            "artForm" to artist.artForm,
            "customerId" to inquiry.customerId,
            "customerName" to inquiry.customerName,
            "customerPhone" to inquiry.customerId.removePrefix("phone_"),
            "bookingDate" to inquiry.eventDate,
            "eventDate" to inquiry.eventDate,
            "eventType" to inquiry.eventType,
            "eventLocation" to inquiry.location,
            "location" to inquiry.location,
            "budget" to inquiry.budget,
            "bookingStatus" to "pending",
            "status" to "pending",
            "paymentStatus" to "unpaid",
            "messages" to listOf(
                mapOf(
                    "senderId" to inquiry.customerId,
                    "senderRole" to UserRole.Customer.name,
                    "text" to inquiry.customerMessage.ifBlank { "Booking inquiry submitted." },
                    "createdAt" to Date()
                )
            ),
            "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )

        db.collection("bookings")
            .add(data)
            .addOnSuccessListener { document ->
                if (inquiry.customerMessage.isNotBlank()) {
                    sendChatMessage(
                        bookingId = document.id,
                        senderId = inquiry.customerId,
                        senderName = inquiry.customerName,
                        senderRole = UserRole.Customer,
                        text = inquiry.customerMessage,
                        onSuccess = {},
                        onError = {}
                    )
                }
                db.collection("users").document(inquiry.customerId)
                    .set(
                        mapOf(
                            "bookingHistory" to com.google.firebase.firestore.FieldValue.arrayUnion(document.id),
                            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                        ),
                        com.google.firebase.firestore.SetOptions.merge()
                    )
                onSuccess(document.id)
            }
            .addOnFailureListener(onError)
    }

    fun listenChatMessages(
        bookingId: String,
        onMessages: (List<ChatMessage>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        return db.collection("bookings")
            .document(bookingId)
            .collection("messages")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                val messages = snapshot
                    ?.documents
                    ?.map { document ->
                        val createdDate = document.getDate("createdAt")
                        ChatMessage(
                            id = document.id,
                            senderId = document.getString("senderId").orEmpty(),
                            senderName = document.getString("senderName").orEmpty().ifBlank { "User" },
                            senderRole = document.getString("senderRole")?.let { storedRole ->
                                runCatching { UserRole.valueOf(storedRole) }.getOrNull()
                            } ?: UserRole.Customer,
                            text = document.getString("text").orEmpty(),
                            sentAt = createdDate?.let { formatInquiryTimestamp(it) } ?: "Just now",
                            createdAtMillis = createdDate?.time ?: 0L
                        )
                    }
                    ?.sortedBy { it.createdAtMillis }
                    .orEmpty()

                onMessages(messages)
            }
    }

    fun sendChatMessage(
        bookingId: String,
        senderId: String,
        senderName: String,
        senderRole: UserRole,
        text: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val trimmedText = text.trim()
        if (trimmedText.isBlank()) return

        val message = mapOf(
            "senderId" to senderId,
            "senderName" to senderName.ifBlank { senderRole.label },
            "senderRole" to senderRole.name,
            "text" to trimmedText,
            "createdAt" to Date()
        )

        db.collection("bookings")
            .document(bookingId)
            .collection("messages")
            .add(message)
            .addOnSuccessListener {
                db.collection("bookings").document(bookingId)
                    .set(
                        mapOf(
                            "lastMessage" to trimmedText,
                            "lastMessageAt" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                        ),
                        com.google.firebase.firestore.SetOptions.merge()
                    )
                onSuccess()
            }
            .addOnFailureListener(onError)
    }

    fun listenBookingInquiries(
        artistId: String? = null,
        customerId: String? = null,
        onInquiries: (List<ArtistInquiry>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        val query: Query = when {
            !artistId.isNullOrBlank() -> db.collection("bookings").whereEqualTo("artistId", artistId)
            !customerId.isNullOrBlank() -> db.collection("bookings").whereEqualTo("customerId", customerId)
            else -> db.collection("bookings")
        }

        return query
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                val inquiries = snapshot
                    ?.documents
                    ?.map { document ->
                        val createdDate = document.getTimestamp("createdAt")?.toDate()
                        ArtistInquiry(
                            id = document.id,
                            artistId = document.getString("artistId").orEmpty(),
                            customerId = document.getString("customerId").orEmpty(),
                            title = document.getString("eventType").orEmpty().ifBlank { "Booking inquiry" },
                            artistName = document.getString("artistName").orEmpty().ifBlank { "Selected artist" },
                            customer = document.getString("customerName").orEmpty().ifBlank { "Customer inquiry" },
                            location = document.getString("eventLocation")
                                ?: document.getString("location").orEmpty().ifBlank { "Location pending" },
                            date = document.getString("bookingDate")
                                ?: document.getString("eventDate").orEmpty().ifBlank { "Date pending" },
                            status = document.getString("bookingStatus")
                                ?: document.getString("status").orEmpty().ifBlank { "pending" },
                            paymentStatus = document.getString("paymentStatus").orEmpty().ifBlank { "unpaid" },
                            artistAvailable = document.getBoolean("artistAvailable"),
                            artistMessage = document.getString("artistMessage").orEmpty(),
                            timestamp = createdDate?.let { formatInquiryTimestamp(it) } ?: "Just now",
                            createdAtMillis = createdDate?.time ?: 0L
                        )
                    }
                    ?.sortedByDescending { it.createdAtMillis }
                    .orEmpty()

                onInquiries(inquiries)
            }
    }

    fun updateBookingInquiry(
        inquiryId: String,
        status: String? = null,
        artistAvailable: Boolean? = null,
        artistMessage: String? = null,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val updates = mutableMapOf<String, Any>(
            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )
        status?.let { updates["status"] = it }
        status?.let { updates["bookingStatus"] = it }
        artistAvailable?.let { updates["artistAvailable"] = it }
        artistMessage?.let { updates["artistMessage"] = it }
        artistMessage?.let {
            updates["messages"] = com.google.firebase.firestore.FieldValue.arrayUnion(
                mapOf(
                    "senderRole" to UserRole.Artist.name,
                    "text" to it,
                    "createdAt" to Date()
                )
            )
        }

        db.collection("bookings")
            .document(inquiryId)
            .update(updates)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun deleteCompletedBooking(
        inquiryId: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        db.collection("bookings")
            .document(inquiryId)
            .delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener(onError)
    }

    fun submitReview(
        booking: ArtistInquiry,
        rating: Int,
        comment: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val data = mapOf(
            "bookingId" to booking.id,
            "customerId" to booking.customerId,
            "artistId" to booking.artistId,
            "artistName" to booking.artistName,
            "customerName" to booking.customer,
            "bookingType" to booking.title,
            "rating" to rating,
            "reviewText" to comment.trim(),
            "comment" to comment.trim(),
            "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
        )

        db.collection("reviews")
            .add(data)
            .addOnSuccessListener {
                db.collection("bookings").document(booking.id)
                    .set(
                        mapOf(
                            "reviewSubmitted" to true,
                            "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                        ),
                        com.google.firebase.firestore.SetOptions.merge()
                    )
                refreshArtistRating(booking.artistId, rating)
                onSuccess()
            }
            .addOnFailureListener(onError)
    }

    fun listenReviews(
        customerId: String? = null,
        artistId: String? = null,
        onReviews: (List<CustomerReview>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {
        val query: Query = when {
            !customerId.isNullOrBlank() -> db.collection("reviews").whereEqualTo("customerId", customerId)
            !artistId.isNullOrBlank() -> db.collection("reviews").whereEqualTo("artistId", artistId)
            else -> db.collection("reviews")
        }

        return query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                onError(error)
                return@addSnapshotListener
            }

            val reviews = snapshot
                ?.documents
                ?.map { document ->
                    val createdDate = document.getTimestamp("createdAt")?.toDate()
                    CustomerReview(
                        customerId = document.getString("customerId").orEmpty(),
                        artistId = document.getString("artistId").orEmpty(),
                        customerName = document.getString("customerName").orEmpty().ifBlank { "Anonymous" },
                        bookingType = document.getString("bookingType").orEmpty().ifBlank { "Booking" },
                        reviewDate = createdDate?.let { formatInquiryTimestamp(it) } ?: "Just now",
                        rating = document.getLong("rating")?.toInt() ?: 0,
                        comment = document.getString("reviewText")
                            ?: document.getString("comment").orEmpty()
                    )
                }
                ?.sortedByDescending { it.reviewDate }
                .orEmpty()

            onReviews(reviews)
        }
    }

    private fun refreshArtistRating(artistId: String, newRating: Int) {
        if (artistId.isBlank()) return
        val artistRef = db.collection("artists").document(artistId)
        db.runTransaction { transaction ->
            val snapshot = transaction.get(artistRef)
            val currentRating = snapshot.getDouble("rating") ?: 0.0
            val currentCount = snapshot.getLong("reviewCount")?.toInt() ?: 0
            val updatedCount = currentCount + 1
            val updatedRating = ((currentRating * currentCount) + newRating) / updatedCount
            transaction.set(
                artistRef,
                mapOf(
                    "rating" to updatedRating,
                    "reviewCount" to updatedCount,
                    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                ),
                com.google.firebase.firestore.SetOptions.merge()
            )
        }
    }

    private fun com.google.firebase.firestore.DocumentSnapshot.getStringList(field: String): List<String> {
        return (get(field) as? List<*>)?.filterIsInstance<String>().orEmpty()
    }
}

private object CulturalImages {
    const val Dollu = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Dollu_Kunitha_Dance.jpg"
    const val DolluTwo = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Dollu_Kunitha_10.jpg"
    const val Yakshagana = "https://commons.wikimedia.org/wiki/Special:Redirect/file/%22Yakshagana%22.jpg"
    const val Veeragase = "https://commons.wikimedia.org/wiki/Special:Redirect/file/8.Men_Perforning_a_Tribal_Dance_Veeragase.jpg"
    const val Kamsale = "https://commons.wikimedia.org/wiki/Special:Redirect/file/4.Men_Perforning_a_Tribal_Dance_Kamsale_Nuthrya.jpg"
    const val KamsaleTwo = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Kamsale1.jpg"
    const val Pooja = "https://commons.wikimedia.org/wiki/Special:Redirect/file/Pooja_Kunitha.jpg"
}

private fun defaultImageForArtForm(artForm: String): String {
    return when (artForm) {
        "Dollu Kunitha" -> CulturalImages.Dollu
        "Yakshagana" -> CulturalImages.Yakshagana
        "Veeragase" -> CulturalImages.Veeragase
        "Kamsale" -> CulturalImages.Kamsale
        "Pooja Kunitha" -> CulturalImages.Pooja
        else -> CulturalImages.KamsaleTwo
    }
}

private fun defaultGalleryForArtForm(artForm: String): List<String> {
    return when (artForm) {
        "Dollu Kunitha" -> listOf(CulturalImages.Dollu, CulturalImages.DolluTwo, CulturalImages.Dollu)
        "Yakshagana" -> listOf(CulturalImages.Yakshagana, CulturalImages.Yakshagana, CulturalImages.Yakshagana)
        "Veeragase" -> listOf(CulturalImages.Veeragase, CulturalImages.Veeragase, CulturalImages.Veeragase)
        "Kamsale" -> listOf(CulturalImages.Kamsale, CulturalImages.KamsaleTwo, CulturalImages.Kamsale)
        "Pooja Kunitha" -> listOf(CulturalImages.Pooja, CulturalImages.Pooja, CulturalImages.Pooja)
        else -> listOf(CulturalImages.KamsaleTwo, CulturalImages.Kamsale, CulturalImages.Pooja)
    }
}

private fun Artist.imageModel(): Any = localImageRes ?: localImageForArtist() ?: imageUrl

private fun Artist.portfolioModels(): List<Any> {
    return localPortfolioForArtist() ?: galleryImages
}

private fun Artist.localPortfolioForArtist(): List<Int>? {
    return when {
        id == "dollu-shakti" || artForm == "Dollu Kunitha" -> listOf(
            R.drawable.dollu_portfolio_1,
            R.drawable.dollu_portfolio_2,
            R.drawable.dollu_portfolio_3
        )
        id == "gamaka-sampada" || artForm == "Gamaka" -> listOf(
            R.drawable.gamaka_portfolio_1,
            R.drawable.gamaka_portfolio_2,
            R.drawable.gamaka_portfolio_3
        )
        id == "kamsale-jyothi" || artForm == "Kamsale" -> listOf(
            R.drawable.kamsale_portfolio_1,
            R.drawable.kamsale_portfolio_2,
            R.drawable.kamsale_portfolio_3
        )
        id == "veera-nada" || artForm == "Veeragase" -> listOf(
            R.drawable.veeragase_portfolio_1,
            R.drawable.veeragase_portfolio_2,
            R.drawable.veeragase_portfolio_3
        )
        id == "yaksha-ranga" || artForm == "Yakshagana" -> listOf(
            R.drawable.yakshagana_portfolio_1,
            R.drawable.yakshagana_portfolio_2,
            R.drawable.yakshagana_portfolio_3
        )
        else -> null
    }
}

private fun Artist.localImageForArtist(): Int? {
    return when (id) {
        "dollu-shakti" -> R.drawable.dollu_kunitha
        "yaksha-ranga" -> R.drawable.yakshagana
        "veera-nada" -> R.drawable.veeragase
        "kamsale-jyothi" -> R.drawable.kamsale
        "gamaka-sampada" -> R.drawable.gamaka
        else -> when (artForm) {
            "Dollu Kunitha" -> R.drawable.dollu_kunitha
            "Yakshagana" -> R.drawable.yakshagana
            "Veeragase" -> R.drawable.veeragase
            "Kamsale" -> R.drawable.kamsale
            "Gamaka" -> R.drawable.gamaka
            else -> null
        }
    }
}

private object SampleData {
    val artForms = listOf(
        "All",
        "Dollu Kunitha",
        "Yakshagana",
        "Veeragase",
        "Kamsale",
        "Gamaka",
        "Pooja Kunitha"
    )

    val artists = listOf(
        Artist(
            id = "dollu-shakti",
            troupeName = "Dollu Shakti Kala Troupe",
            artForm = "Dollu Kunitha",
            district = "Bengaluru Rural",
            yearsActive = 18,
            troupeSize = 14,
            rating = 4.8,
            reviewCount = 64,
            priceRange = "Rs. 18,000 - Rs. 45,000",
            phone = "9876543210",
            bio = "A high-energy Dollu Kunitha troupe known for temple festivals, weddings and corporate cultural showcases across Karnataka.",
            equipment = listOf("Dollu drums x 14", "Costumes x 14", "Portable lighting kit"),
            gallery = listOf("Festival stage", "Wedding procession", "Temple performance", "Corporate event"),
            imageUrl = CulturalImages.Dollu,
            localImageRes = R.drawable.dollu_kunitha,
            galleryImages = defaultGalleryForArtForm("Dollu Kunitha"),
            availability = "Available this week"
        ),
        Artist(
            id = "yaksha-ranga",
            troupeName = "Yaksha Ranga Mandali",
            artForm = "Yakshagana",
            district = "Udupi",
            yearsActive = 32,
            troupeSize = 22,
            rating = 4.9,
            reviewCount = 91,
            priceRange = "Rs. 35,000 - Rs. 85,000",
            phone = "9876501234",
            bio = "Traditional Yakshagana performers offering night-long prasangas, compact stage productions and school cultural programs.",
            equipment = listOf("Maddale x 2", "Chande x 2", "Makeup trunks", "Backdrop set"),
            gallery = listOf("Battle scene", "Makeup session", "Stage portrait", "Village show"),
            imageUrl = CulturalImages.Yakshagana,
            localImageRes = R.drawable.yakshagana,
            galleryImages = defaultGalleryForArtForm("Yakshagana"),
            availability = "2 slots left"
        ),
        Artist(
            id = "veera-nada",
            troupeName = "Veera Nada Kalabalaga",
            artForm = "Veeragase",
            district = "Mysuru",
            yearsActive = 11,
            troupeSize = 10,
            rating = 4.6,
            reviewCount = 37,
            priceRange = "Rs. 15,000 - Rs. 38,000",
            phone = "9876598765",
            bio = "A disciplined Veeragase team specializing in religious processions, Dasara celebrations and public cultural programs.",
            equipment = listOf("Traditional costumes x 10", "Cymbals x 10", "Drum support"),
            gallery = listOf("Procession", "Dasara venue", "Team portrait", "Evening show"),
            imageUrl = CulturalImages.Veeragase,
            localImageRes = R.drawable.veeragase,
            galleryImages = defaultGalleryForArtForm("Veeragase"),
            availability = "Available"
        ),
        Artist(
            id = "kamsale-jyothi",
            troupeName = "Kamsale Jyothi Sangha",
            artForm = "Kamsale",
            district = "Chamarajanagar",
            yearsActive = 24,
            troupeSize = 12,
            rating = 4.7,
            reviewCount = 52,
            priceRange = "Rs. 16,000 - Rs. 42,000",
            phone = "9876511122",
            bio = "A devotional folk dance troupe using cymbals and rhythmic movements for temple festivals, spiritual events and cultural programs across Chamarajanagar and Mysuru.",
            equipment = listOf("Kamsale cymbals x 12", "Devotional costumes x 12", "Drum support"),
            gallery = listOf("Temple courtyard", "Cymbal formation", "Mysuru event", "Devotional stage"),
            imageUrl = CulturalImages.Kamsale,
            localImageRes = R.drawable.kamsale,
            galleryImages = defaultGalleryForArtForm("Kamsale"),
            availability = "Available this month"
        ),
        Artist(
            id = "gamaka-sampada",
            troupeName = "Gamaka Sampada Kala Mandali",
            artForm = "Gamaka",
            district = "Shivamogga",
            yearsActive = 19,
            troupeSize = 5,
            rating = 4.8,
            reviewCount = 46,
            priceRange = "Rs. 10,000 - Rs. 30,000",
            phone = "9876522233",
            bio = "A musical storytelling group presenting Kannada epics and poetry through expressive narration for schools, literary events and cultural sabhas in Shivamogga and Haveri.",
            equipment = listOf("Tambura x 1", "Portable sound system", "Script collection", "Traditional attire x 5"),
            gallery = listOf("Epic narration", "Kannada poetry session", "Haveri sabha", "School program"),
            imageUrl = CulturalImages.KamsaleTwo,
            localImageRes = R.drawable.gamaka,
            galleryImages = defaultGalleryForArtForm("Gamaka"),
            availability = "Available"
        )
    )
}

@Composable
private fun KalavidaraBalagaApp() {
    val navController = rememberNavController()
    var selectedRole by rememberSaveable { mutableStateOf(UserRole.Customer.name) }
    val firestoreRepository = remember { FirestoreRepository() }
    var artists by remember { mutableStateOf(SampleData.artists) }
    var artistSource by remember { mutableStateOf("Sample data") }
    var favoriteArtistIds by rememberSaveable { mutableStateOf(emptyList<String>()) }
    var customerBookingIds by rememberSaveable { mutableStateOf(emptyList<String>()) }
    var currentUserId by rememberSaveable { mutableStateOf("phone_demo") }
    var currentPhone by rememberSaveable { mutableStateOf("9876543210") }
    var currentUserName by rememberSaveable { mutableStateOf("Demo User") }
    var currentDistrict by rememberSaveable { mutableStateOf("Bengaluru") }

    DisposableEffect(firestoreRepository) {
        firestoreRepository.seedArtistsIfMissing(SampleData.artists)
        val registration = firestoreRepository.listenArtists(
            onArtists = { firestoreArtists ->
                if (firestoreArtists.isNotEmpty()) {
                    artists = firestoreArtists
                    artistSource = "Firestore"
                } else {
                    artists = SampleData.artists
                    artistSource = "Sample data"
                }
            },
            onError = {
                artists = SampleData.artists
                artistSource = "Sample data"
            }
        )

        onDispose { registration.remove() }
    }

    DisposableEffect(firestoreRepository, currentUserId, selectedRole) {
        val registration = firestoreRepository.listenUserProfile(
            userId = currentUserId,
            role = UserRole.valueOf(selectedRole),
            onUser = { user ->
                currentUserName = user.name
                currentPhone = user.phone.ifBlank { currentPhone }
                currentDistrict = user.district
                favoriteArtistIds = user.favoriteArtistIds
                customerBookingIds = user.bookingHistory
            },
            onError = {}
        )

        onDispose { registration.remove() }
    }

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen { navController.navigateAndClear(Routes.Role) }
        }
        composable(Routes.Role) {
            RoleSelectionScreen(
                selectedRole = UserRole.valueOf(selectedRole),
                onRoleSelected = { selectedRole = it.name },
                onContinue = { navController.navigate(Routes.Otp) }
            )
        }
        composable(Routes.Otp) {
            OtpLoginScreen(
                role = UserRole.valueOf(selectedRole),
                onVerified = { phone ->
                    currentPhone = phone
                    currentUserId = phone.toFirestoreUserId()
                    firestoreRepository.upsertUserProfile(
                        userId = phone.toFirestoreUserId(),
                        role = UserRole.valueOf(selectedRole),
                        name = currentUserName,
                        phone = phone,
                        district = currentDistrict,
                        favoriteArtistIds = favoriteArtistIds,
                        bookingHistory = customerBookingIds
                    )
                    navController.navigateAndClear(
                        if (selectedRole == UserRole.Artist.name) Routes.ArtistHome else Routes.CustomerHome
                    )
                }
            )
        }
        composable(Routes.CustomerHome) {
            CustomerDashboard(
                artists = artists,
                dataSource = artistSource,
                favoriteArtistIds = favoriteArtistIds,
                onArtistClick = { artist -> navController.navigate(Routes.artistDetail(artist.id)) },
                onFavoriteToggle = { artist ->
                    val updatedFavorites = favoriteArtistIds.toggleFavorite(artist.id)
                    favoriteArtistIds = updatedFavorites
                    firestoreRepository.updateUserFavorites(currentUserId, updatedFavorites)
                },
                onBookingsClick = { navController.navigate(Routes.Bookings) },
                onProfileClick = { navController.navigate(Routes.Profile) },
                onReviewsClick = { navController.navigate(Routes.Reviews) }
            )
        }
        composable(Routes.ArtistHome) {
            ArtistDashboard(
                repository = firestoreRepository,
                onGalleryClick = { navController.navigate(Routes.Gallery) },
                onBookingsClick = { navController.navigate(Routes.Bookings) },
                onProfileClick = { navController.navigate(Routes.Profile) },
                onReviewsClick = { navController.navigate(Routes.Reviews) }
            )
        }
        composable(
            route = "${Routes.ArtistDetail}/{artistId}",
            arguments = listOf(navArgument("artistId") { type = NavType.StringType })
        ) { backStackEntry ->
            val artistId = Uri.decode(backStackEntry.arguments?.getString("artistId").orEmpty())
            val artist = artists.firstOrNull { it.id == artistId }
            if (artist == null) {
                ArtistNotFoundScreen(artistId = artistId, onBack = navController::popBackStack)
            } else {
                ArtistDetailScreen(
                    artist = artist,
                    isFavorite = artist.id in favoriteArtistIds,
                    onBack = navController::popBackStack,
                    onFavoriteToggle = {
                        val updatedFavorites = favoriteArtistIds.toggleFavorite(artist.id)
                        favoriteArtistIds = updatedFavorites
                        firestoreRepository.updateUserFavorites(currentUserId, updatedFavorites)
                    },
                    onBook = { navController.navigate(Routes.booking(artist.id)) }
                )
            }
        }
        composable(
            route = "${Routes.Booking}/{artistId}",
            arguments = listOf(navArgument("artistId") { type = NavType.StringType })
        ) { backStackEntry ->
            val artistId = Uri.decode(backStackEntry.arguments?.getString("artistId").orEmpty())
            val artist = artists.firstOrNull { it.id == artistId }
            if (artist == null) {
                ArtistNotFoundScreen(artistId = artistId, onBack = navController::popBackStack)
            } else {
                BookingScreen(
                    artist = artist,
                    repository = firestoreRepository,
                    customerId = currentUserId,
                    customerName = currentUserName,
                    onBookingSubmitted = { bookingId ->
                        customerBookingIds = (customerBookingIds + bookingId).distinct()
                    },
                    onBack = navController::popBackStack
                )
            }
        }
        composable(Routes.Bookings) {
            BookingsScreen(
                repository = firestoreRepository,
                role = UserRole.valueOf(selectedRole),
                currentUserId = currentUserId,
                customerBookingIds = customerBookingIds,
                onChatClick = { booking -> navController.navigate(Routes.chat(booking.id)) },
                onBack = navController::popBackStack
            )
        }
        composable(Routes.Gallery) {
            GalleryScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Profile) {
            ProfileScreen(
                onBack = navController::popBackStack,
                onEditProfile = { navController.navigate(Routes.EditProfile) },
                onPrivacySecurity = { navController.navigate(Routes.PrivacySecurity) },
                onAppPreferences = { navController.navigate(Routes.AppPreferences) },
                onLanguage = { navController.navigate(Routes.Language) },
                onLogout = { navController.navigateAndClear(Routes.Role) },
                role = UserRole.valueOf(selectedRole),
                favoriteArtistCount = favoriteArtistIds.size
            )
        }
        composable(Routes.EditProfile) {
            EditProfileScreen(
                repository = firestoreRepository,
                userId = currentUserId,
                role = UserRole.valueOf(selectedRole),
                currentName = currentUserName,
                currentPhone = currentPhone,
                currentDistrict = currentDistrict,
                favoriteArtistIds = favoriteArtistIds,
                customerBookingIds = customerBookingIds,
                onProfileSaved = { name, phone, district ->
                    currentUserName = name
                    currentPhone = phone
                    currentDistrict = district
                },
                onBack = navController::popBackStack
            )
        }
        composable(Routes.PrivacySecurity) {
            PrivacySecurityScreen(onBack = navController::popBackStack)
        }
        composable(Routes.AppPreferences) {
            AppPreferencesScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Language) {
            LanguageScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Reviews) {
            ReviewsScreen(
                repository = firestoreRepository,
                role = UserRole.valueOf(selectedRole),
                currentUserId = currentUserId,
                customerBookingIds = customerBookingIds,
                onBack = navController::popBackStack
            )
        }
        composable(
            route = "${Routes.Chat}/{bookingId}",
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) { backStackEntry ->
            ChatScreen(
                repository = firestoreRepository,
                bookingId = Uri.decode(backStackEntry.arguments?.getString("bookingId").orEmpty()),
                senderId = currentUserId,
                senderName = currentUserName,
                senderRole = UserRole.valueOf(selectedRole),
                onBack = navController::popBackStack
            )
        }
    }
}

private fun NavHostController.navigateAndClear(route: String) {
    navigate(route) {
        popUpTo(graph.id) { inclusive = true }
        launchSingleTop = true
    }
}

private fun String.toFirestoreUserId(): String =
    "phone_${filter(Char::isDigit).ifBlank { "demo" }}"

@Composable
private fun SplashScreen(onDone: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1800)
        onDone()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFFBF4),
                        Color(0xFFFFECD8),
                        Color(0xFFF8DFC5),
                        Color(0xFFFFF7EC)
                    )
                )
            )
    ) {
        SplashPatternBackground(Modifier.fillMaxSize())
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 34.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(0.7f))
            PremiumFolkLogo(
                modifier = Modifier
                    .size(162.dp),
                dark = Color(0xFF3A1D12),
                accent = Color(0xFFC66A2E),
                gold = Color(0xFFE6B35A)
            )
            Spacer(Modifier.height(24.dp))
            Text(
                text = "KALAVIDARA BALAGA",
                color = Color(0xFF3A1D12),
                fontSize = 29.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center,
                letterSpacing = 0.sp,
                lineHeight = 34.sp
            )
            Spacer(Modifier.height(7.dp))
            Text(
                text = "Karnataka Folk Artist Booking",
                color = Color(0xFF79513B),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.weight(1f))
            BottomFolkStage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(164.dp)
            )
            EthnicBorder(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(26.dp)
                    .padding(horizontal = 4.dp)
            )
            Spacer(Modifier.height(8.dp))
            CircularProgressIndicator(
                modifier = Modifier.size(28.dp),
                color = Color(0xFF8A3F20),
                strokeWidth = 2.5.dp,
                trackColor = Color(0xFF8A3F20).copy(alpha = 0.14f)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Loading...",
                color = Color(0xFF6B432E),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun SplashPatternBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val brown = Color(0xFF7A321C)
        val gold = Color(0xFFB9742B)
        val motifColor = brown.copy(alpha = 0.055f)
        val lineColor = gold.copy(alpha = 0.06f)
        val step = 76.dp.toPx()

        var y = -step
        while (y < size.height + step) {
            var x = -step
            while (x < size.width + step) {
                val center = androidx.compose.ui.geometry.Offset(x + step / 2, y + step / 2)
                drawCircle(motifColor, radius = 14.dp.toPx(), center = center, style = Stroke(width = 1.dp.toPx()))
                drawCircle(motifColor.copy(alpha = 0.035f), radius = 5.dp.toPx(), center = center)
                drawLine(
                    color = lineColor,
                    start = androidx.compose.ui.geometry.Offset(center.x - 24.dp.toPx(), center.y),
                    end = androidx.compose.ui.geometry.Offset(center.x + 24.dp.toPx(), center.y),
                    strokeWidth = 1.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = lineColor,
                    start = androidx.compose.ui.geometry.Offset(center.x, center.y - 24.dp.toPx()),
                    end = androidx.compose.ui.geometry.Offset(center.x, center.y + 24.dp.toPx()),
                    strokeWidth = 1.dp.toPx(),
                    cap = StrokeCap.Round
                )
                x += step
            }
            y += step
        }

        repeat(5) { index ->
            drawCircle(
                color = Color(0xFF8A2E1B).copy(alpha = 0.018f),
                radius = (58 + index * 18).dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(size.width * 0.5f, size.height * 0.28f),
                style = Stroke(width = 1.dp.toPx())
            )
        }

        val sideFlourish = Path().apply {
            moveTo(size.width * 0.07f, size.height * 0.15f)
            cubicTo(size.width * 0.22f, size.height * 0.1f, size.width * 0.18f, size.height * 0.27f, size.width * 0.1f, size.height * 0.23f)
            cubicTo(size.width * 0.03f, size.height * 0.2f, size.width * 0.08f, size.height * 0.34f, size.width * 0.22f, size.height * 0.29f)
        }
        drawPath(sideFlourish, brown.copy(alpha = 0.045f), style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))

        val mirroredFlourish = Path().apply {
            moveTo(size.width * 0.93f, size.height * 0.15f)
            cubicTo(size.width * 0.78f, size.height * 0.1f, size.width * 0.82f, size.height * 0.27f, size.width * 0.9f, size.height * 0.23f)
            cubicTo(size.width * 0.97f, size.height * 0.2f, size.width * 0.92f, size.height * 0.34f, size.width * 0.78f, size.height * 0.29f)
        }
        drawPath(mirroredFlourish, brown.copy(alpha = 0.045f), style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
    }
}

@Composable
private fun PremiumFolkLogo(modifier: Modifier = Modifier, dark: Color, accent: Color, gold: Color) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = androidx.compose.ui.geometry.Offset(w / 2f, h / 2f)
        val ring = minOf(w, h) * 0.47f

        drawArc(
            brush = Brush.linearGradient(listOf(gold, accent, Color(0xFFF3C891))),
            startAngle = 108f,
            sweepAngle = 252f,
            useCenter = false,
            topLeft = androidx.compose.ui.geometry.Offset(center.x - ring, center.y - ring),
            size = androidx.compose.ui.geometry.Size(ring * 2f, ring * 2f),
            style = Stroke(width = w * 0.085f, cap = StrokeCap.Round)
        )
        drawArc(
            color = dark.copy(alpha = 0.95f),
            startAngle = 338f,
            sweepAngle = 70f,
            useCenter = false,
            topLeft = androidx.compose.ui.geometry.Offset(center.x - ring * 0.98f, center.y - ring * 0.98f),
            size = androidx.compose.ui.geometry.Size(ring * 1.96f, ring * 1.96f),
            style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
        )
        drawArc(
            color = Color(0xFFECC18D).copy(alpha = 0.5f),
            startAngle = 83f,
            sweepAngle = 188f,
            useCenter = false,
            topLeft = androidx.compose.ui.geometry.Offset(center.x - ring * 0.74f, center.y - ring * 0.74f),
            size = androidx.compose.ui.geometry.Size(ring * 1.48f, ring * 1.48f),
            style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
        )

        drawReferenceDrummer(
            x = w * 0.35f,
            baseY = h * 0.74f,
            scale = w * 0.52f,
            color = dark
        )
        drawReferenceDancer(
            x = w * 0.65f,
            baseY = h * 0.76f,
            scale = w * 0.56f,
            color = dark
        )
        drawLogoGrainAccent(
            x = w * 0.8f,
            baseY = h * 0.62f,
            scale = w * 0.34f,
            color = gold
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawReferenceDrummer(
    x: Float,
    baseY: Float,
    scale: Float,
    color: Color
) {
    val whiteLine = Color.White.copy(alpha = 0.72f)
    val head = androidx.compose.ui.geometry.Offset(x - scale * 0.02f, baseY - scale * 0.62f)
    drawCircle(color, radius = scale * 0.075f, center = head)
    drawCircle(color, radius = scale * 0.055f, center = androidx.compose.ui.geometry.Offset(x - scale * 0.12f, head.y + scale * 0.01f))
    drawCircle(color, radius = scale * 0.045f, center = androidx.compose.ui.geometry.Offset(x + scale * 0.07f, head.y - scale * 0.06f))
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(head.x - scale * 0.07f, head.y - scale * 0.02f), androidx.compose.ui.geometry.Offset(head.x + scale * 0.08f, head.y - scale * 0.06f), strokeWidth = scale * 0.012f, cap = StrokeCap.Round)

    val body = Path().apply {
        moveTo(x - scale * 0.11f, baseY - scale * 0.52f)
        cubicTo(x - scale * 0.23f, baseY - scale * 0.42f, x - scale * 0.2f, baseY - scale * 0.24f, x - scale * 0.09f, baseY - scale * 0.15f)
        lineTo(x + scale * 0.1f, baseY - scale * 0.17f)
        cubicTo(x + scale * 0.18f, baseY - scale * 0.32f, x + scale * 0.13f, baseY - scale * 0.48f, x + scale * 0.03f, baseY - scale * 0.54f)
        close()
    }
    drawPath(body, color)

    drawCircle(
        color = Color.White.copy(alpha = 0.82f),
        radius = scale * 0.13f,
        center = androidx.compose.ui.geometry.Offset(x - scale * 0.02f, baseY - scale * 0.35f),
        style = Stroke(width = scale * 0.032f)
    )
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x - scale * 0.15f, baseY - scale * 0.4f), androidx.compose.ui.geometry.Offset(x + scale * 0.12f, baseY - scale * 0.3f), strokeWidth = scale * 0.013f, cap = StrokeCap.Round)
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x - scale * 0.15f, baseY - scale * 0.3f), androidx.compose.ui.geometry.Offset(x + scale * 0.12f, baseY - scale * 0.4f), strokeWidth = scale * 0.013f, cap = StrokeCap.Round)

    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.13f, baseY - scale * 0.43f), androidx.compose.ui.geometry.Offset(x - scale * 0.25f, baseY - scale * 0.35f), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.12f, baseY - scale * 0.43f), androidx.compose.ui.geometry.Offset(x + scale * 0.25f, baseY - scale * 0.5f), strokeWidth = scale * 0.038f, cap = StrokeCap.Round)
    drawCircle(color, radius = scale * 0.018f, center = androidx.compose.ui.geometry.Offset(x + scale * 0.29f, baseY - scale * 0.52f))

    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.04f, baseY - scale * 0.18f), androidx.compose.ui.geometry.Offset(x - scale * 0.17f, baseY + scale * 0.03f), strokeWidth = scale * 0.06f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.07f, baseY - scale * 0.18f), androidx.compose.ui.geometry.Offset(x + scale * 0.17f, baseY + scale * 0.02f), strokeWidth = scale * 0.06f, cap = StrokeCap.Round)
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x - scale * 0.1f, baseY - scale * 0.04f), androidx.compose.ui.geometry.Offset(x - scale * 0.2f, baseY + scale * 0.06f), strokeWidth = scale * 0.012f, cap = StrokeCap.Round)
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x + scale * 0.11f, baseY - scale * 0.04f), androidx.compose.ui.geometry.Offset(x + scale * 0.19f, baseY + scale * 0.05f), strokeWidth = scale * 0.012f, cap = StrokeCap.Round)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawReferenceDancer(x: Float, baseY: Float, scale: Float, color: Color) {
    val whiteLine = Color.White.copy(alpha = 0.72f)
    val head = androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.66f)
    drawCircle(color, radius = scale * 0.06f, center = head)
    drawCircle(color, radius = scale * 0.042f, center = androidx.compose.ui.geometry.Offset(x + scale * 0.03f, head.y - scale * 0.075f))

    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.02f, baseY - scale * 0.6f), androidx.compose.ui.geometry.Offset(x - scale * 0.04f, baseY - scale * 0.35f), strokeWidth = scale * 0.055f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.04f, baseY - scale * 0.56f), androidx.compose.ui.geometry.Offset(x - scale * 0.13f, baseY - scale * 0.74f), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.03f, baseY - scale * 0.56f), androidx.compose.ui.geometry.Offset(x + scale * 0.14f, baseY - scale * 0.78f), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
    drawCircle(color, radius = scale * 0.018f, center = androidx.compose.ui.geometry.Offset(x - scale * 0.15f, baseY - scale * 0.77f))
    drawCircle(color, radius = scale * 0.018f, center = androidx.compose.ui.geometry.Offset(x + scale * 0.16f, baseY - scale * 0.81f))

    val lower = Path().apply {
        moveTo(x - scale * 0.07f, baseY - scale * 0.36f)
        cubicTo(x - scale * 0.22f, baseY - scale * 0.26f, x - scale * 0.22f, baseY - scale * 0.05f, x - scale * 0.06f, baseY - scale * 0.02f)
        cubicTo(x + scale * 0.1f, baseY - scale * 0.06f, x + scale * 0.2f, baseY - scale * 0.24f, x + scale * 0.07f, baseY - scale * 0.38f)
        close()
    }
    drawPath(lower, color)
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x - scale * 0.14f, baseY - scale * 0.32f), androidx.compose.ui.geometry.Offset(x + scale * 0.08f, baseY - scale * 0.38f), strokeWidth = scale * 0.012f, cap = StrokeCap.Round)
    drawLine(whiteLine, androidx.compose.ui.geometry.Offset(x - scale * 0.07f, baseY - scale * 0.58f), androidx.compose.ui.geometry.Offset(x + scale * 0.05f, baseY - scale * 0.39f), strokeWidth = scale * 0.012f, cap = StrokeCap.Round)

    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.04f, baseY - scale * 0.05f), androidx.compose.ui.geometry.Offset(x - scale * 0.14f, baseY + scale * 0.08f), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.08f, baseY - scale * 0.04f), androidx.compose.ui.geometry.Offset(x + scale * 0.22f, baseY - scale * 0.17f), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.22f, baseY - scale * 0.17f), androidx.compose.ui.geometry.Offset(x + scale * 0.28f, baseY - scale * 0.3f), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawLogoGrainAccent(x: Float, baseY: Float, scale: Float, color: Color) {
    val stemBottom = androidx.compose.ui.geometry.Offset(x, baseY + scale * 0.25f)
    val stemTop = androidx.compose.ui.geometry.Offset(x + scale * 0.18f, baseY - scale * 0.45f)
    drawLine(color, stemBottom, stemTop, strokeWidth = scale * 0.025f, cap = StrokeCap.Round)
    repeat(6) { index ->
        val t = index / 5f
        val cy = stemBottom.y + (stemTop.y - stemBottom.y) * t
        val cx = stemBottom.x + (stemTop.x - stemBottom.x) * t
        val side = if (index % 2 == 0) -1f else 1f
        drawOval(
            color = color,
            topLeft = androidx.compose.ui.geometry.Offset(cx + side * scale * 0.03f, cy - scale * 0.045f),
            size = androidx.compose.ui.geometry.Size(scale * 0.085f, scale * 0.045f)
        )
    }
}

@Composable
private fun BottomFolkStage(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val dark = Color(0xFF4A2718)
        val baseY = size.height * 0.84f

        drawHeritageLineArt(baseY = baseY, color = dark.copy(alpha = 0.16f))
        drawLine(
            color = dark.copy(alpha = 0.18f),
            start = androidx.compose.ui.geometry.Offset(size.width * 0.06f, baseY),
            end = androidx.compose.ui.geometry.Offset(size.width * 0.94f, baseY),
            strokeWidth = 1.4.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawDolluSilhouette(x = size.width * 0.2f, baseY = baseY, scale = size.width * 0.26f, color = dark.copy(alpha = 0.82f))
        drawYakshaganaSilhouette(x = size.width * 0.52f, baseY = baseY, scale = size.width * 0.28f, color = dark.copy(alpha = 0.88f))
        drawFolkDanceSilhouette(x = size.width * 0.8f, baseY = baseY, scale = size.width * 0.24f, color = dark.copy(alpha = 0.8f))
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawHeritageLineArt(baseY: Float, color: Color) {
    val palace = Path().apply {
        moveTo(size.width * 0.08f, baseY)
        lineTo(size.width * 0.08f, baseY - size.height * 0.28f)
        quadraticBezierTo(size.width * 0.16f, baseY - size.height * 0.46f, size.width * 0.24f, baseY - size.height * 0.28f)
        lineTo(size.width * 0.24f, baseY)
        moveTo(size.width * 0.38f, baseY)
        lineTo(size.width * 0.38f, baseY - size.height * 0.35f)
        lineTo(size.width * 0.5f, baseY - size.height * 0.52f)
        lineTo(size.width * 0.62f, baseY - size.height * 0.35f)
        lineTo(size.width * 0.62f, baseY)
        moveTo(size.width * 0.76f, baseY)
        lineTo(size.width * 0.76f, baseY - size.height * 0.24f)
        quadraticBezierTo(size.width * 0.84f, baseY - size.height * 0.42f, size.width * 0.92f, baseY - size.height * 0.24f)
        lineTo(size.width * 0.92f, baseY)
    }
    drawPath(palace, color, style = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round))
    repeat(5) { index ->
        val x = size.width * (0.31f + index * 0.09f)
        drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY), androidx.compose.ui.geometry.Offset(x, baseY - size.height * 0.18f), strokeWidth = 1.dp.toPx())
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawDolluSilhouette(x: Float, baseY: Float, scale: Float, color: Color) {
    drawCircle(color, radius = scale * 0.065f, center = androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.48f))
    drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.4f), androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.15f), strokeWidth = scale * 0.055f, cap = StrokeCap.Round)
    drawCircle(color.copy(alpha = 0.82f), radius = scale * 0.13f, center = androidx.compose.ui.geometry.Offset(x + scale * 0.02f, baseY - scale * 0.28f), style = Stroke(width = scale * 0.045f))
    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.03f, baseY - scale * 0.33f), androidx.compose.ui.geometry.Offset(x - scale * 0.23f, baseY - scale * 0.42f), strokeWidth = scale * 0.035f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.06f, baseY - scale * 0.32f), androidx.compose.ui.geometry.Offset(x + scale * 0.24f, baseY - scale * 0.43f), strokeWidth = scale * 0.035f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.16f), androidx.compose.ui.geometry.Offset(x - scale * 0.12f, baseY), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.03f, baseY - scale * 0.16f), androidx.compose.ui.geometry.Offset(x + scale * 0.16f, baseY), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawYakshaganaSilhouette(x: Float, baseY: Float, scale: Float, color: Color) {
    val crown = Path().apply {
        moveTo(x, baseY - scale * 0.72f)
        lineTo(x - scale * 0.13f, baseY - scale * 0.5f)
        lineTo(x + scale * 0.13f, baseY - scale * 0.5f)
        close()
    }
    drawPath(crown, color)
    drawCircle(color, radius = scale * 0.065f, center = androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.48f))
    drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.4f), androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.17f), strokeWidth = scale * 0.06f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.03f, baseY - scale * 0.34f), androidx.compose.ui.geometry.Offset(x - scale * 0.23f, baseY - scale * 0.2f), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.03f, baseY - scale * 0.34f), androidx.compose.ui.geometry.Offset(x + scale * 0.24f, baseY - scale * 0.52f), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
    val skirt = Path().apply {
        moveTo(x, baseY - scale * 0.2f)
        lineTo(x - scale * 0.18f, baseY)
        lineTo(x + scale * 0.2f, baseY)
        close()
    }
    drawPath(skirt, color)
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawFolkDanceSilhouette(x: Float, baseY: Float, scale: Float, color: Color) {
    drawCircle(color, radius = scale * 0.06f, center = androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.45f))
    drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.38f), androidx.compose.ui.geometry.Offset(x - scale * 0.02f, baseY - scale * 0.17f), strokeWidth = scale * 0.045f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.01f, baseY - scale * 0.33f), androidx.compose.ui.geometry.Offset(x - scale * 0.2f, baseY - scale * 0.48f), strokeWidth = scale * 0.035f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x + scale * 0.01f, baseY - scale * 0.33f), androidx.compose.ui.geometry.Offset(x + scale * 0.22f, baseY - scale * 0.5f), strokeWidth = scale * 0.035f, cap = StrokeCap.Round)
    drawArc(
        color = color,
        startAngle = 205f,
        sweepAngle = 130f,
        useCenter = false,
        topLeft = androidx.compose.ui.geometry.Offset(x - scale * 0.19f, baseY - scale * 0.29f),
        size = androidx.compose.ui.geometry.Size(scale * 0.38f, scale * 0.24f),
        style = Stroke(width = scale * 0.055f, cap = StrokeCap.Round)
    )
    drawLine(color, androidx.compose.ui.geometry.Offset(x - scale * 0.02f, baseY - scale * 0.17f), androidx.compose.ui.geometry.Offset(x - scale * 0.15f, baseY), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
    drawLine(color, androidx.compose.ui.geometry.Offset(x, baseY - scale * 0.17f), androidx.compose.ui.geometry.Offset(x + scale * 0.14f, baseY), strokeWidth = scale * 0.04f, cap = StrokeCap.Round)
}

@Composable
private fun EthnicBorder(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val dark = Color(0xFF6B2B18).copy(alpha = 0.5f)
        val accent = Color(0xFFB7682C).copy(alpha = 0.65f)
        val midY = size.height / 2f
        val step = 24.dp.toPx()
        drawLine(dark, androidx.compose.ui.geometry.Offset(0f, midY), androidx.compose.ui.geometry.Offset(size.width, midY), strokeWidth = 1.dp.toPx())
        var x = 0f
        while (x < size.width + step) {
            val diamond = Path().apply {
                moveTo(x, midY)
                lineTo(x + step * 0.25f, midY - step * 0.25f)
                lineTo(x + step * 0.5f, midY)
                lineTo(x + step * 0.25f, midY + step * 0.25f)
                close()
            }
            drawPath(diamond, accent.copy(alpha = 0.28f))
            drawCircle(dark, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x + step * 0.25f, midY))
            x += step * 0.75f
        }
    }
}

@Composable
private fun RoleSelectionScreen(
    selectedRole: UserRole,
    onRoleSelected: (UserRole) -> Unit,
    onContinue: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.Transparent) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            TraditionalHeroBanner()
            Spacer(Modifier.height(20.dp))
            Text("Kalavidara-Balaga", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Choose your role", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(28.dp))

            RoleCard(
                title = "I am an Artist/Vendor",
                subtitle = "Create your troupe profile and manage inquiries.",
                selected = selectedRole == UserRole.Artist,
                onClick = { onRoleSelected(UserRole.Artist) }
            )
            Spacer(Modifier.height(14.dp))
            RoleCard(
                title = "I am a Customer",
                subtitle = "Discover and book Karnataka folk artists.",
                selected = selectedRole == UserRole.Customer,
                onClick = { onRoleSelected(UserRole.Customer) }
            )
            Spacer(Modifier.height(28.dp))
            Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
                Text("Continue")
            }
        }
    }
}

@Composable
private fun RoleCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    val scale by animateFloatAsState(targetValue = if (selected) 1.03f else 1f, label = "roleScale")
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .then(
                if (selected) {
                    Modifier.border(2.dp, Color(0xFFFFB000), RoundedCornerShape(12.dp))
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (selected) Color(0xFFFFD7C7) else MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        )
    ) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(34.dp))
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (selected) {
                Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = Color(0xFF176B87))
            }
        }
    }
}

@Composable
private fun OtpLoginScreen(role: UserRole, onVerified: (String) -> Unit) {
    var phone by rememberSaveable { mutableStateOf("") }
    var otpSent by rememberSaveable { mutableStateOf(false) }
    var otp by rememberSaveable { mutableStateOf("") }
    val validPhone = phone.length == 10 && phone.firstOrNull()?.let { it in '6'..'9' } == true
    val validOtp = otp.length == 6

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Phone login", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Signing in as ${role.label}", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it.filter(Char::isDigit).take(10) },
            label = { Text("Mobile number") },
            prefix = { Text("+91 ") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            isError = phone.isNotEmpty() && !validPhone
        )
        AnimatedVisibility(!otpSent) {
            Button(
                onClick = { otpSent = true },
                enabled = validPhone,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Send OTP")
            }
        }
        AnimatedVisibility(otpSent) {
            Column {
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = otp,
                    onValueChange = { otp = it.filter(Char::isDigit).take(6) },
                    label = { Text("6-digit OTP") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Demo OTP: enter any 6 digits", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                Spacer(Modifier.height(16.dp))
                Button(onClick = { onVerified(phone) }, enabled = validOtp, modifier = Modifier.fillMaxWidth()) {
                    Text("Verify")
                }
                TextButton(onClick = { otp = "" }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("Resend OTP")
                }
            }
        }
    }
}

@Composable
private fun CustomerDashboard(
    artists: List<Artist>,
    dataSource: String,
    favoriteArtistIds: List<String>,
    onArtistClick: (Artist) -> Unit,
    onFavoriteToggle: (Artist) -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var discoveryMode by rememberSaveable { mutableStateOf(DiscoveryMode.Trending.name) }
    val selectedDiscoveryMode = DiscoveryMode.valueOf(discoveryMode)
    val filtered = artists.filter {
        query.isBlank() ||
            it.troupeName.contains(query, ignoreCase = true) ||
            it.district.contains(query, ignoreCase = true) ||
            it.artForm.contains(query, ignoreCase = true)
    }
    val discoveryArtists = remember(artists, discoveryMode) {
        selectedDiscoveryMode.pickArtists(artists)
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            MainBottomBar(
                selected = "Home",
                onHomeClick = {},
                onBookingsClick = onBookingsClick,
                onReviewsClick = onReviewsClick,
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                TraditionalHeroBanner()
                Spacer(Modifier.height(16.dp))
                Text("Hello", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Find folk artists", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text("Data source: $dataSource", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search troupe, district or art form") },
                    singleLine = true
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${filtered.size} artists found", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                    TextButton(
                        onClick = {
                            query = ""
                        }
                    ) {
                        Text("Clear search")
                    }
                }
            }
            item {
                Text("Featured artists", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            item {
                DiscoveryRail(
                    artists = discoveryArtists,
                    selectedMode = selectedDiscoveryMode,
                    onModeSelected = { discoveryMode = it.name },
                    onArtistClick = onArtistClick
                )
            }
            items(filtered) { artist ->
                ArtistListCard(
                    artist = artist,
                    isFavorite = artist.id in favoriteArtistIds,
                    onFavoriteToggle = { onFavoriteToggle(artist) },
                    onClick = { onArtistClick(artist) }
                )
            }
        }
    }
}

private enum class DiscoveryMode(val label: String) {
    Trending("Trending artists"),
    Nearby("Nearby"),
    TopRated("Top-rated");

    fun pickArtists(artists: List<Artist>): List<Artist> = when (this) {
        Trending -> artists.sortedWith(compareByDescending<Artist> { it.reviewCount }.thenByDescending { it.rating })
        Nearby -> artists.sortedWith(
            compareByDescending<Artist> { it.district.contains("Bengaluru", ignoreCase = true) }
                .thenByDescending { it.district.contains("Mysuru", ignoreCase = true) }
                .thenBy { it.district }
        )
        TopRated -> artists.sortedWith(compareByDescending<Artist> { it.rating }.thenByDescending { it.reviewCount })
    }.take(4)
}

@Composable
private fun TraditionalHeroBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(164.dp)
            .clip(RoundedCornerShape(8.dp))
    ) {
        AsyncImage(
            model = R.drawable.folk_banner,
            contentDescription = "Traditional Karnataka folk performance",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun DiscoveryRail(
    artists: List<Artist>,
    selectedMode: DiscoveryMode,
    onModeSelected: (DiscoveryMode) -> Unit,
    onArtistClick: (Artist) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            DiscoveryMode.values().forEach { mode ->
                FilterChip(
                    selected = selectedMode == mode,
                    onClick = { onModeSelected(mode) },
                    label = { Text(mode.label) }
                )
            }
        }
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val cardSpacing = 10.dp
            val cardWidth = ((maxWidth - cardSpacing) / 2).coerceAtMost(190.dp)

            LazyRow(horizontalArrangement = Arrangement.spacedBy(cardSpacing)) {
                items(artists) { artist ->
                    ElevatedCard(
                        modifier = Modifier
                            .width(cardWidth)
                            .clickable { onArtistClick(artist) }
                    ) {
                        Box(modifier = Modifier.height(96.dp)) {
                            AsyncImage(
                                model = artist.imageModel(),
                                contentDescription = artist.troupeName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            AvailabilityBadge(
                                text = artist.availability,
                                modifier = Modifier.align(Alignment.TopEnd).padding(6.dp)
                            )
                        }
                        Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(artist.troupeName, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${artist.artForm} - ${artist.district}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
        Text("${selectedMode.label}: tap a card to view and book", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
    }
}

@Composable
private fun ArtistListCard(
    artist: Artist,
    isFavorite: Boolean,
    onFavoriteToggle: () -> Unit,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f))
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(152.dp)) {
                AsyncImage(
                    model = artist.imageModel(),
                    contentDescription = artist.troupeName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.52f))))
                )
                ArtBadge(text = artist.artForm, modifier = Modifier.align(Alignment.TopStart).padding(10.dp))
                AvailabilityBadge(text = artist.availability, modifier = Modifier.align(Alignment.TopEnd).padding(10.dp))
                Column(Modifier.align(Alignment.BottomStart).padding(12.dp)) {
                    Text(artist.troupeName, color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(artist.district, color = Color.White.copy(alpha = 0.84f), fontSize = 13.sp)
                }
            }
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB000), modifier = Modifier.size(18.dp))
                    Text("${artist.rating} (${artist.reviewCount})")
                }
                IconButton(onClick = onFavoriteToggle) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                        tint = if (isFavorite) Color(0xFFE53935) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(onClick = onClick) { Text("View details") }
            }
        }
    }
}

@Composable
private fun ArtBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(Color(0xFF7A1F13).copy(alpha = 0.9f))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(text, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AvailabilityBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(Color(0xFF1B7F3A).copy(alpha = 0.92f))
            .padding(horizontal = 8.dp, vertical = 5.dp)
    ) {
        Text(text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun ArtistDashboard(
    repository: FirestoreRepository,
    onGalleryClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit
) {
    var available by rememberSaveable { mutableStateOf(true) }
    val artist = SampleData.artists.first()
    var inquiries by remember { mutableStateOf(emptyList<ArtistInquiry>()) }

    DisposableEffect(repository, artist.id) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            onInquiries = {
                inquiries = it
            },
            onError = {
                inquiries = emptyList()
            }
        )

        onDispose { registration.remove() }
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            MainBottomBar(
                selected = "Home",
                onHomeClick = {},
                onBookingsClick = onBookingsClick,
                onReviewsClick = onReviewsClick,
                onProfileClick = onProfileClick
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                ArtistHeroSection(artist = artist, available = available, onAvailabilityChange = { available = it })
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    VisualStatCard(
                        icon = Icons.Default.DateRange,
                        label = "Bookings",
                        value = "12",
                        detail = "This month",
                        colors = listOf(Color(0xFFFF8A3D), Color(0xFFB33A21)),
                        modifier = Modifier.weight(1f)
                    )
                    VisualStatCard(
                        icon = Icons.Default.Star,
                        label = "Rating",
                        value = "4.8",
                        detail = "Average",
                        colors = listOf(Color(0xFFFFC857), Color(0xFFB45F06)),
                        modifier = Modifier.weight(1f)
                    )
                    VisualStatCard(
                        icon = Icons.Default.Visibility,
                        label = "Views",
                        value = "248",
                        detail = "Profile",
                        colors = listOf(Color(0xFF8A2E1B), Color(0xFF3B0900)),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                QuickActionGrid(
                    onGalleryClick = onGalleryClick,
                    onBookingsClick = onBookingsClick,
                    onProfileClick = onProfileClick,
                    onReviewsClick = onReviewsClick
                )
            }
            item {
                ArtistBusinessPanel()
            }
            item {
                Text("Recent inquiries", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                if (inquiries.isEmpty()) {
                    EmptyInquiryCard()
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        inquiries.forEach { InquiryCard(inquiry = it, repository = repository) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtistHeroSection(artist: Artist, available: Boolean, onAvailabilityChange: (Boolean) -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f))
    ) {
        Box {
            ArtistMotifOverlay(modifier = Modifier.matchParentSize())
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = artist.imageModel(),
                        contentDescription = artist.troupeName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(86.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(artist.troupeName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("${artist.artForm} - ${artist.district}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB000), modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("${artist.rating}", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(8.dp))
                            VerifiedArtistChip()
                        }
                    }
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (available) Color(0xFF1B7F3A).copy(alpha = 0.12f) else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(if (available) Color(0xFF1B7F3A) else Color(0xFFB33A21))
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            if (available) "Available for bookings" else "Not available for bookings",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(checked = available, onCheckedChange = onAvailabilityChange)
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtistMotifOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val motif = Color(0xFF8A2E1B).copy(alpha = 0.055f)
        val gold = Color(0xFFFFC857).copy(alpha = 0.08f)
        val step = 42.dp.toPx()
        var x = -step
        while (x < size.width + step) {
            drawCircle(motif, radius = 10.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, 18.dp.toPx()), style = Stroke(width = 1.dp.toPx()))
            drawLine(gold, androidx.compose.ui.geometry.Offset(x + 12.dp.toPx(), size.height - 18.dp.toPx()), androidx.compose.ui.geometry.Offset(x + 32.dp.toPx(), size.height - 18.dp.toPx()), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
            x += step
        }
    }
}

@Composable
private fun VerifiedArtistChip() {
    Surface(shape = RoundedCornerShape(50), color = Color(0xFF1B7F3A).copy(alpha = 0.13f)) {
        Row(Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF1B7F3A), modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(4.dp))
            Text("Verified Artist", color = Color(0xFF1B7F3A), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun VisualStatCard(
    icon: ImageVector,
    label: String,
    value: String,
    detail: String,
    colors: List<Color>,
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(126.dp)
                .background(Brush.verticalGradient(colors))
        ) {
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .size(58.dp)
                    .background(Color.White.copy(alpha = 0.12f), CircleShape)
            )
            Column(
                Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                Text(label.uppercase(), color = Color.White.copy(alpha = 0.84f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(value, color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(detail, color = Color.White.copy(alpha = 0.82f), fontSize = 12.sp, maxLines = 1)
            }
        }
    }
}

@Composable
private fun QuickActionGrid(
    onGalleryClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onReviewsClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            ArtistActionCard(Icons.Default.Person, Color(0xFF176B87), "Edit Profile", "Update troupe details", onProfileClick, Modifier.weight(1f))
            ArtistActionCard(Icons.Default.Image, Color(0xFFB45F06), "Gallery", "Upload performance photos", onGalleryClick, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            ArtistActionCard(Icons.Default.DateRange, Color(0xFFB33A21), "Bookings", "Manage inquiries", onBookingsClick, Modifier.weight(1f))
            ArtistActionCard(Icons.Default.Star, Color(0xFFFFB000), "Reviews", "See customer feedback", onReviewsClick, Modifier.weight(1f))
        }
    }
}

@Composable
private fun ArtistActionCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier.height(112.dp).clickable(onClick = onClick),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f))
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccentIcon(icon = icon, accent = accent)
            Text(title, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun ArtistBusinessPanel() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                BusinessMiniCard(Icons.Default.Work, Color(0xFF1B7F3A), "Earnings", "Rs. 84,000", Modifier.weight(1f))
                BusinessMiniCard(Icons.Default.DateRange, Color(0xFF176B87), "Upcoming", "3 events", Modifier.weight(1f))
            }
            Text("Performance analytics", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) {
                listOf(0.35f, 0.7f, 0.52f, 0.86f, 0.64f).forEachIndexed { index, height ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height((42 + (height * 42)).dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        if (index == 3) Color(0xFFFFB000) else Color(0xFF176B87),
                                        Color(0xFF7A1F13)
                                    )
                                )
                            )
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Profile strength", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("80%", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                LinearProgressIndicator(progress = 0.8f, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)))
                Text("Add two more gallery photos to improve discovery.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun BusinessMiniCard(icon: ImageVector, accent: Color, title: String, value: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shape = RoundedCornerShape(8.dp), color = accent.copy(alpha = 0.11f)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = accent)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                Text(value, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun InquiryCard(inquiry: ArtistInquiry, repository: FirestoreRepository) {
    ManagedBookingCard(inquiry = inquiry, repository = repository, compact = true)
}

@Composable
private fun EmptyInquiryCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.DateRange, Color(0xFF176B87))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No customer inquiries yet", fontWeight = FontWeight.Bold)
                Text(
                    "New bookings submitted from the customer dashboard will appear here automatically.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun StatusChip(status: String, color: Color) {
    Surface(shape = RoundedCornerShape(50), color = color.copy(alpha = 0.14f)) {
        Text(
            status,
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun SoftLabelChip(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(50),
        color = color.copy(alpha = 0.11f)
    ) {
        Text(
            text = text,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun AvailabilityChip(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(50),
        color = color.copy(alpha = 0.11f),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.22f))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
        ) {
            Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(Modifier.width(6.dp))
            Text(text, color = color, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun FolkBookingThumbnail(modifier: Modifier = Modifier, statusColor: Color) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFFFFE4C7),
                        Color(0xFFF8C58F),
                        statusColor.copy(alpha = 0.82f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.fillMaxSize().padding(12.dp)) {
            val dark = Color(0xFF4A2718)
            val w = size.width
            val h = size.height
            drawCircle(Color.White.copy(alpha = 0.26f), radius = w * 0.44f, center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f), style = Stroke(width = 1.2.dp.toPx()))
            drawCircle(dark, radius = w * 0.11f, center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.24f))
            drawLine(dark, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.36f), androidx.compose.ui.geometry.Offset(w * 0.48f, h * 0.62f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
            drawCircle(Color.White.copy(alpha = 0.78f), radius = w * 0.18f, center = androidx.compose.ui.geometry.Offset(w * 0.48f, h * 0.5f), style = Stroke(width = w * 0.045f))
            drawLine(dark, androidx.compose.ui.geometry.Offset(w * 0.42f, h * 0.39f), androidx.compose.ui.geometry.Offset(w * 0.18f, h * 0.26f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
            drawLine(dark, androidx.compose.ui.geometry.Offset(w * 0.56f, h * 0.39f), androidx.compose.ui.geometry.Offset(w * 0.8f, h * 0.25f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
            drawLine(dark, androidx.compose.ui.geometry.Offset(w * 0.47f, h * 0.62f), androidx.compose.ui.geometry.Offset(w * 0.3f, h * 0.86f), strokeWidth = w * 0.065f, cap = StrokeCap.Round)
            drawLine(dark, androidx.compose.ui.geometry.Offset(w * 0.52f, h * 0.62f), androidx.compose.ui.geometry.Offset(w * 0.72f, h * 0.84f), strokeWidth = w * 0.065f, cap = StrokeCap.Round)
        }
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
private fun ManagedBookingCard(
    inquiry: ArtistInquiry,
    repository: FirestoreRepository,
    compact: Boolean = false,
    onChatClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var showMessageDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showDetailsDialog by remember { mutableStateOf(false) }
    var overflowExpanded by remember { mutableStateOf(false) }
    var message by rememberSaveable(inquiry.id) {
        mutableStateOf(inquiry.artistMessage.ifBlank { "We are available for your selected event date. Please share any timing or venue details." })
    }
    val displayStatus = inquiry.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)
    val availabilityLabel = when (inquiry.artistAvailable) {
        true -> "Available"
        false -> "Busy"
        null -> "Offline"
    }
    val availabilityColor = when (inquiry.artistAvailable) {
        true -> Color(0xFF1B7F3A)
        false -> Color(0xFFB33A21)
        null -> Color(0xFF7A6A5E)
    }

    fun update(
        status: String? = null,
        artistAvailable: Boolean? = null,
        artistMessage: String? = null,
        successText: String
    ) {
        repository.updateBookingInquiry(
            inquiryId = inquiry.id,
            status = status,
            artistAvailable = artistAvailable,
            artistMessage = artistMessage,
            onSuccess = { Toast.makeText(context, successText, Toast.LENGTH_SHORT).show() },
            onError = { exception ->
                Toast.makeText(context, exception.localizedMessage ?: "Could not update inquiry", Toast.LENGTH_SHORT).show()
            }
        )
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White.copy(alpha = 0.78f)),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.72f),
                            Color(0xFFFFF2E6).copy(alpha = 0.52f)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    SoftLabelChip(text = inquiry.title, color = Color(0xFF8A3F20))
                    Spacer(Modifier.weight(1f))
                    StatusChip(displayStatus, statusColor)
                    Box {
                        IconButton(onClick = { overflowExpanded = true }, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Default.MoreVert, contentDescription = "More booking options", tint = Color(0xFF5B4031))
                        }
                        DropdownMenu(
                            expanded = overflowExpanded,
                            onDismissRequest = { overflowExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Mark Completed") },
                                onClick = {
                                    overflowExpanded = false
                                    update(status = "completed", successText = "Booking marked completed")
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Delete Booking") },
                                onClick = {
                                    overflowExpanded = false
                                    showDeleteDialog = true
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Open Chat") },
                                onClick = {
                                    overflowExpanded = false
                                    onChatClick()
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("View Details") },
                                onClick = {
                                    overflowExpanded = false
                                    showDetailsDialog = true
                                }
                            )
                        }
                    }
                }

                Divider(color = Color(0xFF6B432E).copy(alpha = 0.08f))

                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    FolkBookingThumbnail(
                        modifier = Modifier.size(if (compact) 58.dp else 64.dp),
                        statusColor = statusColor
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            inquiry.artistName,
                            color = Color(0xFF2F1B12),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF7A6A5E), modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(5.dp))
                            Text(
                                inquiry.customer,
                                color = Color(0xFF6E625B),
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF7A6A5E), modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(5.dp))
                            Text(
                                inquiry.location,
                                color = Color(0xFF6E625B),
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    AvailabilityChip(text = availabilityLabel, color = availabilityColor)
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = Color(0xFF8A3F20), modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Event date: ${inquiry.date}",
                            color = Color(0xFF4B3327),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        "Inquiry received: ${inquiry.timestamp}",
                        color = Color(0xFF8B7D74),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 26.dp)
                    )
                }

                if (inquiry.artistMessage.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFFFE9D6).copy(alpha = 0.52f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            inquiry.artistMessage,
                            modifier = Modifier.padding(12.dp),
                            color = Color(0xFF6B5B51),
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                    }
                }

                Divider(color = Color(0xFF6B432E).copy(alpha = 0.08f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Button(
                        onClick = { update(status = "accepted", artistAvailable = true, successText = "Inquiry accepted") },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(50),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color(0xFF1B7F3A)),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Accept", maxLines = 1, textAlign = TextAlign.Center)
                    }
                    OutlinedButton(
                        onClick = { update(status = "rejected", artistAvailable = false, successText = "Inquiry rejected") },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(50),
                        colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFB33A21)),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Reject", maxLines = 1, textAlign = TextAlign.Center)
                    }
                    OutlinedButton(
                        onClick = { showMessageDialog = true },
                        modifier = Modifier.weight(1.16f).height(44.dp),
                        shape = RoundedCornerShape(50),
                        colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF6B432E)),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text(
                            "Message",
                            maxLines = 1,
                            textAlign = TextAlign.Center,
                            overflow = TextOverflow.Clip
                        )
                    }
                }
            }
        }
    }

    if (showMessageDialog) {
        AlertDialog(
            onDismissRequest = { showMessageDialog = false },
            title = { Text("Message customer") },
            text = {
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Availability message") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        update(artistMessage = message, successText = "Message saved for customer")
                        showMessageDialog = false
                    },
                    enabled = message.isNotBlank()
                ) {
                    Text("Send")
                }
            },
            dismissButton = {
                TextButton(onClick = { showMessageDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete booking?") },
            text = {
                Text("This will remove the booking from the artist dashboard.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        repository.deleteCompletedBooking(
                            inquiryId = inquiry.id,
                            onSuccess = {
                                showDeleteDialog = false
                                Toast.makeText(context, "Booking deleted", Toast.LENGTH_SHORT).show()
                            },
                            onError = { exception ->
                                showDeleteDialog = false
                                Toast.makeText(context, exception.localizedMessage ?: "Could not delete booking", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showDetailsDialog) {
        AlertDialog(
            onDismissRequest = { showDetailsDialog = false },
            title = { Text("Booking details") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Event: ${inquiry.title}")
                    Text("Artist: ${inquiry.artistName}")
                    Text("Customer: ${inquiry.customer}")
                    Text("Location: ${inquiry.location}")
                    Text("Date: ${inquiry.date}")
                    Text("Status: $displayStatus")
                    Text("Availability: $availabilityLabel")
                }
            },
            confirmButton = {
                TextButton(onClick = { showDetailsDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

private fun statusColorFor(status: String): Color = when (status) {
    "Pending" -> Color(0xFFE97722)
    "Accepted", "Confirmed", "Available" -> Color(0xFF176B87)
    "Completed" -> Color(0xFF1B7F3A)
    "Rejected" -> Color(0xFFB33A21)
    else -> Color(0xFF176B87)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun ArtistDetailScreen(
    artist: Artist,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onFavoriteToggle: () -> Unit,
    onBook: () -> Unit
) {
    val context = LocalContext.current
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(artist.troupeName, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") } },
                actions = {
                    IconButton(onClick = { shareArtist(context, artist) }) { Icon(Icons.Default.Share, contentDescription = "Share") }
                    IconButton(
                        onClick = {
                            onFavoriteToggle()
                            Toast.makeText(
                                context,
                                if (isFavorite) "Removed from favorites" else "Added to favorites",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                            tint = if (isFavorite) Color(0xFFE53935) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = { dialArtist(context, artist.phone) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Call, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Call")
                }
                Button(
                    onClick = { whatsappArtist(context, artist.phone, artist.troupeName) },
                    modifier = Modifier.weight(1f),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("WhatsApp", maxLines = 1)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Brush.horizontalGradient(listOf(Color(0xFFFF6B35), Color(0xFFB33A21))))
                        .clickable(onClick = onBook),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Book", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF7A1F13)),
                    contentAlignment = Alignment.BottomStart
                ) {
                    AsyncImage(
                        model = artist.imageModel(),
                        contentDescription = artist.troupeName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))))
                    )
                    Column(Modifier.padding(18.dp)) {
                        Text(artist.artForm, color = Color.White.copy(alpha = 0.84f))
                        Text(artist.troupeName, color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text("${artist.rating} stars") }, leadingIcon = { Icon(Icons.Default.Star, null) })
                    AssistChip(onClick = {}, label = { Text(artist.district) })
                    AssistChip(onClick = {}, label = { Text("${artist.yearsActive} years") })
                    AssistChip(onClick = {}, label = { Text("${artist.troupeSize} artists") })
                }
            }
            item {
                SectionTitle("About")
                Text(artist.bio)
            }
            item {
                SectionTitle("Portfolio")
                PortfolioReel(artist = artist)
            }
            item {
                SectionTitle("Equipment")
                artist.equipment.forEach { Text("- $it") }
            }
            item {
                SectionTitle("Pricing")
                PricingCard(artist = artist)
            }
        }
    }
}

@Composable
private fun PortfolioReel(artist: Artist) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(artist.portfolioModels()) { image ->
            Box(
                modifier = Modifier
                    .size(width = 158.dp, height = 122.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                AsyncImage(
                    model = image,
                    contentDescription = "${artist.troupeName} portfolio",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        item {
            Box(
                modifier = Modifier
                    .size(width = 158.dp, height = 122.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = artist.imageModel(),
                    contentDescription = "Video thumbnail",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.34f)))
                Text("Play video", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun PricingCard(artist: Artist) {
    val startingPrice = artist.priceRange.substringBefore("-").trim()
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFFF1E8))
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Starting from", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(startingPrice, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color(0xFF7A1F13))
            AssistChip(onClick = {}, label = { Text("Negotiable") })
            Text("Final price depends on travel, duration, troupe size and event format.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun BookingScreen(
    artist: Artist,
    repository: FirestoreRepository,
    customerId: String,
    customerName: String,
    onBookingSubmitted: (String) -> Unit,
    onBack: () -> Unit
) {
    var inquiry by remember {
        mutableStateOf(
            BookingInquiry(
                customerId = customerId,
                customerName = customerName,
                eventDate = "",
                eventType = "",
                location = "",
                budget = "",
                customerMessage = ""
            )
        )
    }
    var submitted by rememberSaveable { mutableStateOf(false) }
    var saving by rememberSaveable { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    SimpleTopScreen(title = "Booking inquiry", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Selected artist", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                    Text(artist.troupeName, fontWeight = FontWeight.Bold)
                    Text("${artist.artForm} - ${artist.district}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            OutlinedTextField(
                value = inquiry.eventDate,
                onValueChange = {},
                readOnly = true,
                label = { Text("Event date") },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Pick event date")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true }
            )
            OutlinedTextField(
                value = inquiry.customerName,
                onValueChange = { inquiry = inquiry.copy(customerName = it) },
                label = { Text("Customer or organizer name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(inquiry.eventType, { inquiry = inquiry.copy(eventType = it) }, label = { Text("Event type") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(inquiry.location, { inquiry = inquiry.copy(location = it) }, label = { Text("Event location") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(inquiry.budget, { inquiry = inquiry.copy(budget = it) }, label = { Text("Budget range") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                inquiry.customerMessage,
                { inquiry = inquiry.copy(customerMessage = it) },
                label = { Text("Message for artist") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            Button(
                onClick = {
                    saving = true
                    errorMessage = null
                    repository.submitBooking(
                        artist = artist,
                        inquiry = inquiry,
                        onSuccess = { bookingId ->
                            saving = false
                            submitted = true
                            onBookingSubmitted(bookingId)
                        },
                        onError = { exception ->
                            saving = false
                            errorMessage = exception.localizedMessage ?: "Unable to save booking inquiry."
                        }
                    )
                },
                enabled = !saving && inquiry.customerName.isNotBlank() && inquiry.eventDate.isNotBlank() && inquiry.eventType.isNotBlank() && inquiry.location.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (saving) "Saving..." else "Submit inquiry") }
            AnimatedVisibility(submitted) {
                ElevatedCard {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Booking inquiry submitted", fontWeight = FontWeight.Bold)
                        Text(
                            "Your request for ${artist.troupeName} has been saved",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            errorMessage?.let { message ->
                ElevatedCard {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Could not save inquiry", fontWeight = FontWeight.Bold)
                        Text(message, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            inquiry = inquiry.copy(eventDate = formatEventDate(millis))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

private fun formatEventDate(millis: Long): String {
    return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(millis))
}

private fun formatInquiryTimestamp(date: Date): String {
    return SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(date)
}

@Composable
private fun ArtistNotFoundScreen(artistId: String, onBack: () -> Unit) {
    SimpleTopScreen(title = "Artist not found", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Artist could not be loaded", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                "No artist was found for ID: $artistId. Please go back and select the artist again.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Back")
            }
        }
    }
}

@Composable
private fun BookingsScreen(
    repository: FirestoreRepository,
    role: UserRole,
    currentUserId: String,
    customerBookingIds: List<String>,
    onChatClick: (ArtistInquiry) -> Unit,
    onBack: () -> Unit
) {
    var bookings by remember { mutableStateOf(emptyList<ArtistInquiry>()) }

    DisposableEffect(repository) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            customerId = if (role == UserRole.Customer) currentUserId else null,
            onInquiries = {
                bookings = it
            },
            onError = {
                bookings = emptyList()
            }
        )

        onDispose { registration.remove() }
    }

    SimpleTopScreen(title = "Bookings", onBack = onBack) { innerPadding ->
        val visibleBookings = if (role == UserRole.Customer) {
            bookings.filter { customerBookingIds.isEmpty() || it.id in customerBookingIds }
        } else {
            bookings
        }

        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(start = 20.dp, top = 22.dp, end = 20.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(
                        if (role == UserRole.Customer) "My Booking Requests" else "Booking Activity",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF2F1B12),
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        if (role == UserRole.Customer) {
                            "Track artists' responses to requests you submitted."
                        } else {
                            "Manage customer inquiries and artist availability."
                        },
                        color = Color(0xFF7A6A5E),
                        fontSize = 15.sp,
                        lineHeight = 21.sp
                    )
                }
            }
            if (visibleBookings.isEmpty()) {
                item {
                    if (role == UserRole.Customer) EmptyCustomerBookingCard() else EmptyInquiryCard()
                }
            } else {
                items(visibleBookings) { booking ->
                    if (role == UserRole.Customer) {
                        CustomerBookingActivityCard(booking, onChatClick = { onChatClick(booking) })
                    } else {
                        BookingActivityCard(booking = booking, repository = repository, onChatClick = { onChatClick(booking) })
                    }
                }
            }
        }
    }
}

@Composable
private fun BookingActivityCard(booking: ArtistInquiry, repository: FirestoreRepository, onChatClick: () -> Unit) {
    ManagedBookingCard(inquiry = booking, repository = repository, onChatClick = onChatClick)
}

@Composable
private fun CustomerBookingActivityCard(booking: ArtistInquiry, onChatClick: () -> Unit) {
    val displayStatus = booking.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row {
            Box(Modifier.width(5.dp).height(196.dp).background(statusColor))
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                AccentIcon(Icons.Default.DateRange, statusColor)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(booking.artistName, fontWeight = FontWeight.Bold)
                    Text(booking.title, color = Color(0xFF7A1F13), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Event date: ${booking.date}", color = Color(0xFF176B87), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Location: ${booking.location}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                    booking.artistAvailable?.let { available ->
                        Text(
                            if (available) "Artist marked available" else "Artist marked unavailable",
                            color = if (available) Color(0xFF1B7F3A) else Color(0xFFB33A21),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (booking.artistMessage.isNotBlank()) {
                        Text("Artist message: ${booking.artistMessage}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                    }
                    OutlinedButton(onClick = onChatClick, modifier = Modifier.fillMaxWidth()) {
                        Text("Open chat")
                    }
                }
                StatusChip(displayStatus, statusColor)
            }
        }
    }
}

@Composable
private fun EmptyCustomerBookingCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.Search, Color(0xFF176B87))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No booking requests yet", fontWeight = FontWeight.Bold)
                Text(
                    "Book an artist from the customer dashboard and your request status will appear here.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun ChatScreen(
    repository: FirestoreRepository,
    bookingId: String,
    senderId: String,
    senderName: String,
    senderRole: UserRole,
    onBack: () -> Unit
) {
    var messages by remember { mutableStateOf(emptyList<ChatMessage>()) }
    var draft by rememberSaveable(bookingId) { mutableStateOf("") }
    var sending by rememberSaveable(bookingId) { mutableStateOf(false) }
    var errorMessage by rememberSaveable(bookingId) { mutableStateOf<String?>(null) }

    DisposableEffect(repository, bookingId) {
        val registration = repository.listenChatMessages(
            bookingId = bookingId,
            onMessages = { messages = it },
            onError = { errorMessage = it.localizedMessage ?: "Could not load chat." }
        )

        onDispose { registration.remove() }
    }

    SimpleTopScreen(title = "Booking chat", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (messages.isEmpty()) {
                    item {
                        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Start the booking discussion", fontWeight = FontWeight.Bold)
                                Text(
                                    "Use chat for availability, timings, travel, pricing and event details.",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
                items(messages) { message ->
                    ChatBubble(message = message, isMine = message.senderId == senderId)
                }
            }

            errorMessage?.let {
                Text(it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it.take(700) },
                    label = { Text("Message") },
                    modifier = Modifier.weight(1f),
                    minLines = 1,
                    maxLines = 4,
                    enabled = !sending
                )
                Button(
                    onClick = {
                        sending = true
                        errorMessage = null
                        repository.sendChatMessage(
                            bookingId = bookingId,
                            senderId = senderId,
                            senderName = senderName,
                            senderRole = senderRole,
                            text = draft,
                            onSuccess = {
                                sending = false
                                draft = ""
                            },
                            onError = { exception ->
                                sending = false
                                errorMessage = exception.localizedMessage ?: "Could not send message."
                            }
                        )
                    },
                    enabled = !sending && draft.isNotBlank()
                ) {
                    Text(if (sending) "Sending" else "Send")
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage, isMine: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMine) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = if (isMine) Color(0xFF176B87) else MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth(0.82f)
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    message.senderName,
                    color = if (isMine) Color.White.copy(alpha = 0.82f) else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(message.text, color = if (isMine) Color.White else MaterialTheme.colorScheme.onSurface)
                Text(
                    message.sentAt,
                    color = if (isMine) Color.White.copy(alpha = 0.72f) else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun ProfileScreen(
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onPrivacySecurity: () -> Unit,
    onAppPreferences: () -> Unit,
    onLanguage: () -> Unit,
    onLogout: () -> Unit,
    role: UserRole,
    favoriteArtistCount: Int
) {
    SimpleTopScreen(title = "Account", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProfileHeader(
                role = role,
                totalBookings = if (role == UserRole.Artist) 12 else 7,
                favoriteArtistCount = favoriteArtistCount
            )

            AccountRow(
                icon = Icons.Default.AccountCircle,
                accent = Color(0xFF176B87),
                title = "Edit Profile",
                subtitle = "Name, phone number and district",
                onClick = onEditProfile
            )
            AccountRow(
                icon = Icons.Default.Security,
                accent = Color(0xFF7A1F13),
                title = "Privacy & Security",
                subtitle = "Login, permissions and account safety",
                onClick = onPrivacySecurity
            )
            AccountRow(
                icon = Icons.Default.Palette,
                accent = Color(0xFFB45F06),
                title = "App Preferences",
                subtitle = "Notifications and display settings",
                onClick = onAppPreferences
            )
            AccountRow(
                icon = Icons.Default.Translate,
                accent = Color(0xFF5E35B1),
                title = "Language",
                subtitle = "English (App)",
                onClick = onLanguage
            )
            AccountRow(
                icon = Icons.Default.Help,
                accent = Color(0xFF00897B),
                title = "Help & Support",
                subtitle = "Booking help, artist onboarding and contact support",
                onClick = {}
            )
            AccountRow(
                icon = Icons.Default.Book,
                accent = Color(0xFF6D4C41),
                title = "About Karnataka Arts",
                subtitle = "Learn about folk forms, troupes and cultural traditions",
                onClick = {}
            )
            AccountRow(
                icon = Icons.Default.Lock,
                accent = Color(0xFF455A64),
                title = "Terms & Privacy",
                subtitle = "Platform rules, privacy policy and data safety",
                onClick = onPrivacySecurity
            )
            SettingsInfoCard(
                icon = Icons.Default.Info,
                accent = Color(0xFF607D8B),
                title = "App Version",
                subtitle = "Kalavidara-Balaga 1.0.0"
            )

            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text("Sign out")
            }
        }
    }
}

@Composable
private fun EditProfileScreen(
    repository: FirestoreRepository,
    userId: String,
    role: UserRole,
    currentName: String,
    currentPhone: String,
    currentDistrict: String,
    favoriteArtistIds: List<String>,
    customerBookingIds: List<String>,
    onProfileSaved: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var name by rememberSaveable(currentName) { mutableStateOf(currentName) }
    var phone by rememberSaveable(currentPhone) { mutableStateOf(currentPhone.filter(Char::isDigit).take(10)) }
    var district by rememberSaveable(currentDistrict) { mutableStateOf(currentDistrict) }
    var troupeName by rememberSaveable { mutableStateOf("Dollu Shakti Kala Troupe") }
    var artForm by rememberSaveable { mutableStateOf("Dollu Kunitha") }
    var description by rememberSaveable { mutableStateOf("Traditional Karnataka folk performance troupe available for cultural events.") }
    var availability by rememberSaveable { mutableStateOf("Available") }
    var pricing by rememberSaveable { mutableStateOf("Rs. 18,000 - Rs. 55,000") }
    var selectedGalleryUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var saved by rememberSaveable { mutableStateOf(false) }
    var saving by rememberSaveable { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    val galleryPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 8)
    ) { uris ->
        selectedGalleryUris = uris
    }

    SimpleTopScreen(title = "Edit Profile", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(role.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
            OutlinedTextField(name, { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                phone,
                { phone = it.filter(Char::isDigit).take(10) },
                label = { Text("Phone number") },
                prefix = { Text("+91 ") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(district, { district = it }, label = { Text("District") }, modifier = Modifier.fillMaxWidth())
            if (role == UserRole.Artist) {
                OutlinedTextField(
                    troupeName,
                    { troupeName = it },
                    label = { Text("Troupe name") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(artForm, { artForm = it }, label = { Text("Art form") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(description, { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
                OutlinedTextField(availability, { availability = it }, label = { Text("Availability") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(pricing, { pricing = it }, label = { Text("Pricing") }, modifier = Modifier.fillMaxWidth())
                OutlinedButton(
                    onClick = {
                        galleryPicker.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Image, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (selectedGalleryUris.isEmpty()) "Add portfolio images" else "Change portfolio images")
                }
                if (selectedGalleryUris.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(selectedGalleryUris) { uri ->
                            AsyncImage(
                                model = uri,
                                contentDescription = "Selected portfolio image",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(width = 118.dp, height = 88.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                        }
                    }
                }
            }
            errorMessage?.let {
                Text(it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
            }
            Button(
                onClick = {
                    saving = true
                    saved = false
                    errorMessage = null
                    repository.upsertUserProfile(
                        userId = userId,
                        role = role,
                        name = name,
                        phone = phone,
                        district = district,
                        favoriteArtistIds = favoriteArtistIds,
                        bookingHistory = customerBookingIds,
                        onSuccess = {
                            if (role == UserRole.Artist) {
                                repository.uploadGalleryImages(
                                    artistId = userId,
                                    imageUris = selectedGalleryUris,
                                    onSuccess = { uploadedGalleryUrls ->
                                        repository.upsertArtistProfile(
                                            artistId = userId,
                                            artistName = troupeName,
                                            artForm = artForm,
                                            district = district,
                                            phone = phone,
                                            description = description,
                                            availability = availability,
                                            pricing = pricing,
                                            galleryUrls = uploadedGalleryUrls.ifEmpty { defaultGalleryForArtForm(artForm) },
                                            onSuccess = {
                                                saving = false
                                                saved = true
                                                onProfileSaved(name, phone, district)
                                            },
                                            onError = { exception ->
                                                saving = false
                                                errorMessage = exception.localizedMessage ?: "Unable to save artist profile."
                                            }
                                        )
                                    },
                                    onError = { exception ->
                                        saving = false
                                        errorMessage = exception.localizedMessage ?: "Unable to upload portfolio images."
                                    }
                                )
                            } else {
                                saving = false
                                saved = true
                                onProfileSaved(name, phone, district)
                            }
                        },
                        onError = { exception ->
                            saving = false
                            errorMessage = exception.localizedMessage ?: "Unable to save profile."
                        }
                    )
                },
                enabled = !saving && name.isNotBlank() && phone.length == 10 && district.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (saving) "Saving..." else "Save changes")
            }
            AnimatedVisibility(saved) {
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Profile saved to Firestore.", Modifier.padding(16.dp))
                }
            }
        }
    }
}

@Composable
private fun PrivacySecurityScreen(onBack: () -> Unit) {
    SimpleTopScreen(title = "Privacy & Security", onBack = onBack) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { SettingsInfoCard(Icons.Default.Security, Color(0xFF7A1F13), "Phone Login", "OTP-based login is enabled for this demo account.") }
            item { SettingsInfoCard(Icons.Default.Verified, Color(0xFF1B7F3A), "Profile Visibility", "Artists are visible in search after profile approval.") }
            item { SettingsInfoCard(Icons.Default.Call, Color(0xFF176B87), "Contact Sharing", "Phone and WhatsApp actions open only when the user taps them.") }
            item { SettingsInfoCard(Icons.Default.Lock, Color(0xFF455A64), "Data Safety", "No real user data is uploaded in this demo build.") }
        }
    }
}

@Composable
private fun AppPreferencesScreen(onBack: () -> Unit) {
    var notifications by rememberSaveable { mutableStateOf("Enabled") }
    var theme by rememberSaveable { mutableStateOf("System default") }

    SimpleTopScreen(title = "App Preferences", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SettingsChoiceCard(Icons.Default.Notifications, Color(0xFFB45F06), "Notifications", notifications) {
                notifications = if (notifications == "Enabled") "Muted" else "Enabled"
            }
            SettingsChoiceCard(Icons.Default.Palette, Color(0xFF5E35B1), "Theme", theme) {
                theme = if (theme == "System default") "Light" else "System default"
            }
            SettingsInfoCard(Icons.Default.DateRange, Color(0xFF176B87), "Booking Reminders", "Reminder alerts are shown for upcoming confirmed bookings.")
        }
    }
}

@Composable
private fun LanguageScreen(onBack: () -> Unit) {
    var language by rememberSaveable { mutableStateOf("English (App)") }

    SimpleTopScreen(title = "Language", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SettingsChoiceCard(Icons.Default.Translate, Color(0xFF176B87), "English", if (language == "English (App)") "Selected" else "Tap to select") {
                language = "English (App)"
            }
            SettingsChoiceCard(Icons.Default.Translate, Color(0xFF7A1F13), "Kannada", if (language == "Kannada") "Coming soon" else "Coming soon") {
                language = "Kannada"
            }
            Text("Current language: $language", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ProfileHeader(role: UserRole, totalBookings: Int, favoriteArtistCount: Int) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f))
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(Color(0xFF176B87), Color(0xFFB33A21)))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("Demo User", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(role.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MiniProfileStat("Bookings", totalBookings.toString(), Modifier.weight(1f))
                MiniProfileStat("Favorites", favoriteArtistCount.toString(), Modifier.weight(1f))
                MiniProfileStat("Verified", "Yes", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun MiniProfileStat(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.46f)
    ) {
        Column(Modifier.padding(horizontal = 10.dp, vertical = 9.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp, maxLines = 1)
        }
    }
}

@Composable
private fun AccentIcon(icon: ImageVector, accent: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(42.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(accent.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = accent)
    }
}

@Composable
private fun SettingsInfoCard(icon: ImageVector, accent: Color, title: String, subtitle: String) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun SettingsChoiceCard(icon: ImageVector, accent: Color, title: String, value: String, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun AccountRow(icon: ImageVector, accent: Color, title: String, subtitle: String, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AccentIcon(icon = icon, accent = accent)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun GalleryScreen(onBack: () -> Unit) {
    val galleryImages = SampleData.artists.flatMap { it.galleryImages }.distinct()
    SimpleTopScreen(title = "My Gallery", onBack = onBack) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Box(
                    modifier = Modifier.aspectRatio(1f).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add photo")
                }
            }
            items(galleryImages) { image ->
                AsyncImage(
                    model = image,
                    contentDescription = "Portfolio image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
    }
}

@Composable
private fun ReviewsScreen(
    repository: FirestoreRepository,
    role: UserRole,
    currentUserId: String,
    customerBookingIds: List<String>,
    onBack: () -> Unit
) {
    val reviews = listOf(
        CustomerReview(
            customerId = "sample-priya",
            artistId = "sample-artist",
            customerName = "Priya S.",
            bookingType = "Wedding Booking",
            reviewDate = "May 2, 2026",
            rating = 5,
            comment = "Excellent wedding performance."
        ),
        CustomerReview(
            customerId = "sample-arjun",
            artistId = "sample-artist",
            customerName = "Arjun M.",
            bookingType = "Corporate Cultural Show",
            reviewDate = "Apr 18, 2026",
            rating = 5,
            comment = "Beautiful traditional costumes and strong stage presence."
        ),
        CustomerReview(
            customerId = "sample-meera",
            artistId = "sample-artist",
            customerName = "Meera K.",
            bookingType = "Temple Festival Booking",
            reviewDate = "Mar 30, 2026",
            rating = 4,
            comment = "The audience loved the performance and the team arrived on time."
        )
    )
    var bookings by remember { mutableStateOf(emptyList<ArtistInquiry>()) }
    var firestoreReviews by remember { mutableStateOf(emptyList<CustomerReview>()) }

    DisposableEffect(repository) {
        val registration = repository.listenBookingInquiries(
            artistId = null,
            customerId = if (role == UserRole.Customer) currentUserId else null,
            onInquiries = { bookings = it },
            onError = { bookings = emptyList() }
        )

        onDispose { registration.remove() }
    }

    DisposableEffect(repository, role, currentUserId) {
        val registration = repository.listenReviews(
            customerId = if (role == UserRole.Customer) currentUserId else null,
            artistId = null,
            onReviews = { firestoreReviews = it },
            onError = { firestoreReviews = emptyList() }
        )

        onDispose { registration.remove() }
    }

    val customerBookings = bookings.filter { customerBookingIds.isEmpty() || it.id in customerBookingIds }
    val reviewableBookings = customerBookings.filter {
        it.status.equals("accepted", ignoreCase = true) ||
            it.status.equals("confirmed", ignoreCase = true) ||
            it.status.equals("completed", ignoreCase = true) ||
            it.status.equals("available", ignoreCase = true)
    }

    SimpleTopScreen(title = "Reviews", onBack = onBack) { innerPadding ->
        val visibleReviews = firestoreReviews.ifEmpty { reviews }
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (role == UserRole.Artist) {
                item {
                    Text("4.8", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text("Customer feedback for your verified bookings", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                items(visibleReviews) { review ->
                    ReviewCard(review = review)
                }
            } else {
                item {
                    Text("My reviews", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Review artists after they accept or complete your booking.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                items(firestoreReviews) { review ->
                    ReviewCard(review = review)
                }
                if (customerBookings.isEmpty()) {
                    item { EmptyCustomerReviewCard() }
                } else {
                    if (reviewableBookings.isEmpty()) {
                        item {
                            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    AccentIcon(Icons.Default.Star, Color(0xFFFFB000))
                                    Spacer(Modifier.width(12.dp))
                                    Column {
                                        Text("No reviews ready yet", fontWeight = FontWeight.Bold)
                                        Text(
                                            "Your booking requests are waiting for artist confirmation.",
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                    items(reviewableBookings) { booking ->
                        CustomerReviewPromptCard(repository = repository, booking = booking)
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomerReviewPromptCard(repository: FirestoreRepository, booking: ArtistInquiry) {
    val context = LocalContext.current
    val displayStatus = booking.status.replaceFirstChar { it.uppercase() }
    val statusColor = statusColorFor(displayStatus)
    var expanded by rememberSaveable(booking.id) { mutableStateOf(false) }
    var rating by rememberSaveable(booking.id) { mutableStateOf(5) }
    var reviewText by rememberSaveable(booking.id) { mutableStateOf("") }
    var submitted by rememberSaveable(booking.id) { mutableStateOf(false) }
    var saving by rememberSaveable(booking.id) { mutableStateOf(false) }
    var errorMessage by rememberSaveable(booking.id) { mutableStateOf<String?>(null) }
    val trimmedReview = reviewText.trim()

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AccentIcon(Icons.Default.Star, Color(0xFFFFB000))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(booking.artistName, fontWeight = FontWeight.Bold)
                    Text("${booking.title} - ${booking.date}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                }
                StatusChip(displayStatus, statusColor)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                repeat(5) { index ->
                    val starNumber = index + 1
                    Icon(
                        Icons.Default.Star,
                        contentDescription = "$starNumber star rating",
                        tint = if (starNumber <= rating) Color(0xFFFFB000) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .clickable(enabled = !submitted && !saving) {
                                rating = starNumber
                                expanded = true
                            }
                            .padding(3.dp)
                    )
                }
            }
            AnimatedVisibility(visible = submitted) {
                Surface(
                    color = Color(0xFF1B7F3A).copy(alpha = 0.12f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Review submitted",
                        modifier = Modifier.padding(12.dp),
                        color = Color(0xFF1B7F3A),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            AnimatedVisibility(visible = expanded && !submitted) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = reviewText,
                        onValueChange = { if (it.length <= 500) reviewText = it },
                        label = { Text("Write your review") },
                        placeholder = { Text("Share your experience with ${booking.artistName}") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        maxLines = 5,
                        supportingText = { Text("${reviewText.length}/500") },
                        enabled = !saving
                    )
                    errorMessage?.let {
                        Text(it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                expanded = false
                                errorMessage = null
                            },
                            enabled = !saving,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Cancel")
                        }
                        Button(
                            onClick = {
                                saving = true
                                errorMessage = null
                                repository.submitReview(
                                    booking = booking,
                                    rating = rating,
                                    comment = trimmedReview,
                                    onSuccess = {
                                        saving = false
                                        submitted = true
                                        Toast.makeText(context, "Review submitted", Toast.LENGTH_SHORT).show()
                                    },
                                    onError = { error ->
                                        saving = false
                                        errorMessage = error.localizedMessage ?: "Unable to submit review"
                                    }
                                )
                            },
                            enabled = !saving && trimmedReview.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (saving) "Submitting" else "Submit")
                        }
                    }
                }
            }
            AnimatedVisibility(visible = !expanded && !submitted) {
                OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Write review")
                }
            }
        }
    }
}

@Composable
private fun EmptyCustomerReviewCard() {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            AccentIcon(Icons.Default.Search, Color(0xFF176B87))
            Spacer(Modifier.width(12.dp))
            Column {
                Text("No customer reviews yet", fontWeight = FontWeight.Bold)
                Text(
                    "Book an artist first. Review options will appear after the artist responds.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun ReviewCard(review: CustomerReview) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(5) { index ->
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = if (index < review.rating) Color(0xFFFFB000) else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                Text(review.reviewDate, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
            }
            Text("\"${review.comment}\"")
            Row(verticalAlignment = Alignment.CenterVertically) {
                AccentIcon(icon = Icons.Default.Work, accent = Color(0xFF176B87), modifier = Modifier.size(36.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("- ${review.customerName}", fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF1B7F3A), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Verified ${review.bookingType}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SimpleTopScreen(title: String, onBack: () -> Unit, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        content = content
    )
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}

@Composable
private fun GalleryTile(label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFFFD166), Color(0xFF2D9CDB)))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {
            Icon(Icons.Default.Image, contentDescription = null, tint = Color.White)
            Text(label, color = Color.White, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun MainBottomBar(
    selected: String,
    onHomeClick: () -> Unit,
    onBookingsClick: () -> Unit,
    onReviewsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 14.dp, vertical = 10.dp),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        tonalElevation = 8.dp,
        shadowElevation = 10.dp
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp
        ) {
            FloatingNavItem(
                selected = selected == "Home",
                onClick = onHomeClick,  
                icon = Icons.Default.Search,
                label = "Home"
            )
            FloatingNavItem(
                selected = selected == "Bookings",
                onClick = onBookingsClick,
                icon = Icons.Default.DateRange,
                label = "Bookings"
            )
            FloatingNavItem(
                selected = selected == "Reviews",
                onClick = onReviewsClick,
                icon = Icons.Default.Star,
                label = "Reviews"
            )
            FloatingNavItem(
                selected = selected == "Profile",
                onClick = onProfileClick,
                icon = Icons.Default.Person,
                label = "Profile"
            )
        }
    }
}

@Composable
private fun androidx.compose.foundation.layout.RowScope.FloatingNavItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    label: String
) {
    val scale by animateFloatAsState(if (selected) 1.08f else 1f, label = "navScale")
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)
            )
        },
        label = { Text(label, maxLines = 1) },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.White,
            selectedTextColor = Color(0xFF7A1F13),
            indicatorColor = Color(0xFF7A1F13),
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    )
}

private fun dialArtist(context: Context, phone: String) {
    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+91$phone")))
}

private fun whatsappArtist(context: Context, phone: String, troupeName: String) {
    val message = URLEncoder.encode(
        "Hi, I am interested in booking $troupeName through Kalavidara-Balaga.",
        StandardCharsets.UTF_8.toString()
    )
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/91$phone?text=$message")))
}

private fun shareArtist(context: Context, artist: Artist) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, "Check out ${artist.troupeName} on Kalavidara-Balaga.")
    }
    context.startActivity(Intent.createChooser(intent, "Share profile"))
}
