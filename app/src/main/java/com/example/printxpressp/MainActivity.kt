package com.example.printxpressp

import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import android.content.ContentValues

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PrintXpressTheme {

                var currentScreen by remember {
                    mutableStateOf("splash")
                }

                var selectedCategory by remember {
                    mutableStateOf("Business Cards")
                }

                when (currentScreen) {

                    // ================= SPLASH =================

                    "splash" -> {
                        SplashScreen(
                            onGetStarted = {
                                currentScreen = "login"
                            }
                        )
                    }

                    // ================= LOGIN =================

                    "login" -> {
                        LoginScreen(
                            onRegisterClick = {
                                currentScreen = "register"
                            },
                            onLoginSuccess = {
                                currentScreen = "home"
                            }
                        )
                    }

                    // ================= REGISTER =================

                    "register" -> {
                        RegisterScreen(
                            onBackToLogin = {
                                currentScreen = "login"
                            }
                        )
                    }

                    // ================= HOME =================

                    "home" -> {
                        HomeScreen(
                            onCategoryClick = { category ->

                                selectedCategory = category

                                currentScreen = "products"
                            },

                            onProfileClick = {
                                currentScreen = "profile"
                            },
                            onHelpClick = {
                                currentScreen = "help"
                            },
                            onOffersClick = {
                                currentScreen = "offers"
                            }
                        )
                    }

                    // ================= PRODUCTS =================

                    "products" -> {
                        ProductsScreen(
                            category = selectedCategory,

                            onBack = {
                                currentScreen = "home"
                            },

                            onProductClick = {
                                currentScreen = "details"
                            }
                        )
                    }

                    // ================= DETAILS =================

                    "details" -> {
                        ProductDetailsScreen(
                            productName = "Premium $selectedCategory",
                            price = "From Rs. 1,500",
                            emoji = "💳",

                            onBack = {
                                currentScreen = "products"
                            },

                            onUploadDesign = {
                                currentScreen = "upload"
                            }
                        )
                    }

                    // ================= UPLOAD =================

                    "upload" -> {
                        UploadDesignScreen(
                            onBack = {
                                currentScreen = "details"
                            },
                            onContinue = {
                                currentScreen = "cart"
                            }
                        )
                    }
                    "cart" -> {
                        CartScreen(
                            onBack = {
                                currentScreen = "upload"
                            },
                            onCheckout = {
                                currentScreen = "checkout"
                            }
                        )
                    }
                    "checkout" -> {
                        CheckoutScreen(
                            onBack = {
                                currentScreen = "cart"
                            },
                            onPlaceOrder = {
                                currentScreen = "orderSuccess"
                            }
                        )
                    }
                    "orderSuccess" -> {
                        OrderSuccessScreen(
                            onTrackOrder = {
                                currentScreen = "tracking"
                            },
                            onBackHome = {
                                currentScreen = "home"
                            }
                        )
                    }
                    "tracking" -> {
                        OrderTrackingScreen(
                            onBack = {
                                currentScreen = "orderSuccess"
                            }
                        )
                    }
                    "profile" -> ProfileScreen(
                        onBack = { currentScreen = "home" },
                        onEditProfile = { currentScreen = "editProfile" }
                    )"editProfile" -> EditProfileScreen(
                    onBack = { currentScreen = "profile" }
                )
                    "help" -> HelpScreen(
                        onBack = { currentScreen = "home" }
                    )
                    "offers" -> OffersScreen(
                        onBack = { currentScreen = "home" }
                    )
                    }
                    }
                }
            }
        }




// ============================================================
// THEME
// ============================================================

@Composable
fun PrintXpressTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        content = content
    )
}


// ============================================================
// SPLASH SCREEN
// ============================================================

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit
) {

    val purple = Color(0xFF4B0082)
    val darkPurple = Color(0xFF21004F)
    val orange = Color(0xFFFF6B00)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        purple,
                        darkPurple,
                        Color(0xFF7B008F),
                        orange
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Spacer(
                modifier = Modifier.height(50.dp)
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "P",
                    color = Color.White,
                    fontSize = 70.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "PrintXpress",
                    color = Color.White,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Your Ideas  •  Our Prints",
                    color = Color.White,
                    fontSize = 15.sp
                )

                Spacer(
                    modifier = Modifier.height(30.dp)
                )

                Text(
                    text = "Quality Printing\nMade Easy!",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Button(
                    onClick = {
                        onGetStarted()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = orange
                    ),

                    shape = RoundedCornerShape(30.dp)
                ) {

                    Text(
                        text = "Get Started",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(
                    modifier = Modifier.height(25.dp)
                )

                Row {

                    Box(
                        modifier = Modifier
                            .width(35.dp)
                            .height(5.dp)
                            .background(
                                Color.White,
                                RoundedCornerShape(10.dp)
                            )
                    )

                    Spacer(
                        modifier = Modifier.width(7.dp)
                    )

                    Box(
                        modifier = Modifier
                            .width(20.dp)
                            .height(5.dp)
                            .background(
                                Color.White.copy(alpha = 0.5f),
                                RoundedCornerShape(10.dp)
                            )
                    )

                    Spacer(
                        modifier = Modifier.width(7.dp)
                    )

                    Box(
                        modifier = Modifier
                            .width(20.dp)
                            .height(5.dp)
                            .background(
                                Color.White.copy(alpha = 0.5f),
                                RoundedCornerShape(10.dp)
                            )
                    )
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )
            }
        }
    }
}


// ============================================================
// LOGIN SCREEN
// ============================================================

@Composable
fun LoginScreen(
    onRegisterClick: () -> Unit,
    onLoginSuccess: () -> Unit
) {

    var emailOrPhone by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var loginError by remember {
        mutableStateOf("")
    }

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)
    val db = PrintXpressDatabase(LocalContext.current)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(45.dp)
        )

        Text(
            text = "←",
            modifier = Modifier.fillMaxWidth(),
            color = purple,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "PrintXpress",
            color = purple,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Your Ideas  •  Our Prints",
            color = purple,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(45.dp)
        )

        Text(
            text = "Login to Your Account",
            color = purple,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Enter your phone number or email\nand password to continue.",
            color = Color.Gray,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        OutlinedTextField(
            value = emailOrPhone,

            onValueChange = {
                emailOrPhone = it
                loginError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Phone Number or Email")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedTextField(
            value = password,

            onValueChange = {
                password = it
                loginError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Password")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "☑ Remember me",
                color = purple,
                fontSize = 14.sp
            )

            Text(
                text = "Forgot Password?",
                color = orange,
                fontSize = 14.sp
            )
        }

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        if (loginError.isNotEmpty()) {

            Text(
                text = loginError,

                color = if (loginError == "Login successful!")
                    Color(0xFF2E7D32)
                else
                    Color.Red,

                fontSize = 13.sp,

                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Button(
            onClick = {

                if (emailOrPhone.isBlank()) {

                    loginError =
                        "Please enter your phone number or email"

                } else if (password.isBlank()) {

                    loginError =
                        "Please enter your password"

                } else {

                    val cursor = db.readableDatabase.rawQuery(
                        "SELECT * FROM users WHERE (email = ? OR phone = ?) AND password = ?",
                        arrayOf(emailOrPhone, emailOrPhone, password)
                    )

                    if (cursor.moveToFirst()) {
                        loginError = "Login successful!"
                        onLoginSuccess()
                    } else {
                        loginError = "Invalid email/phone or password"
                    }

                    cursor.close()
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),

            shape = RoundedCornerShape(30.dp)
        ) {

            Text(
                text = "Login",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        TextButton(
            onClick = {
                onRegisterClick()
            }
        ) {

            Text(
                text = "Don't have an account?  Register",
                color = purple,
                fontSize = 14.sp
            )
        }
    }
}


// ============================================================
// REGISTER SCREEN
// ============================================================

@Composable
fun RegisterScreen(
    onBackToLogin: () -> Unit
) {

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)
    val db = PrintXpressDatabase(LocalContext.current)

    var fullName by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var registerError by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        TextButton(
            onClick = {
                onBackToLogin()
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "← Back to Login",
                color = purple,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "PrintXpress",
            color = purple,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Text(
            text = "Create Your Account",
            color = purple,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Register to start ordering your prints",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        OutlinedTextField(
            value = fullName,

            onValueChange = {
                fullName = it
                registerError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Full Name")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = email,

            onValueChange = {
                email = it
                registerError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Email")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = phone,

            onValueChange = {
                phone = it
                registerError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Phone Number")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = password,

            onValueChange = {
                password = it
                registerError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Password")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = confirmPassword,

            onValueChange = {
                confirmPassword = it
                registerError = ""
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Confirm Password")
            },

            singleLine = true
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        if (registerError.isNotEmpty()) {

            Text(
                text = registerError,

                color = if (
                    registerError == "Registration successful!"
                )
                    Color(0xFF2E7D32)
                else
                    Color.Red,

                fontSize = 13.sp,

                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Button(
            onClick = {

                when {

                    fullName.isBlank() ->
                        registerError =
                            "Please enter your full name"

                    email.isBlank() ->
                        registerError =
                            "Please enter your email"

                    phone.isBlank() ->
                        registerError =
                            "Please enter your phone number"

                    password.isBlank() ->
                        registerError =
                            "Please enter a password"

                    confirmPassword.isBlank() ->
                        registerError =
                            "Please confirm your password"

                    password != confirmPassword ->
                        registerError =
                            "Passwords do not match"

                    else -> {
                        val values = ContentValues().apply {
                            put("name", fullName)
                            put("email", email)
                            put("phone", phone)
                            put("password", password)
                        }

                        db.writableDatabase.insert("users", null, values)
                        registerError = "Registration successful!"
                    }
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),

            shape = RoundedCornerShape(30.dp)
        ) {

            Text(
                text = "Create Account",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// ============================================================
// HOME SCREEN
// ============================================================

@Composable
fun HomeScreen(
    onCategoryClick: (String) -> Unit,
    onProfileClick: () -> Unit,
    onHelpClick: () -> Unit,
    onOffersClick: () -> Unit
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        // HEADER

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.SpaceBetween,

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = "Hello 👋",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Text(
                    text = "Welcome to PrintXpress",
                    color = purple,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "🔔",
                fontSize = 26.sp
            )
        }

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // SEARCH

        OutlinedTextField(
            value = searchText,

            onValueChange = {
                searchText = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Search printing products")
            },

            singleLine = true
        )

        // SEARCH RESULTS

        if (searchText.isNotBlank()) {

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Text(
                text = "Search Results",
                color = purple,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            if (
                searchText.contains(
                    "mug",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Custom Mugs",
                    price = "From Rs. 1,200",
                    emoji = "☕",
                    orange = orange,

                    onClick = {
                        onCategoryClick("Mugs")
                    }
                )

            } else if (
                searchText.contains(
                    "flyer",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Custom Flyers",
                    price = "From Rs. 1,000",
                    emoji = "📄",
                    orange = orange,

                    onClick = {
                        onCategoryClick("Flyers")
                    }
                )

            } else if (
                searchText.contains(
                    "poster",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Custom Posters",
                    price = "From Rs. 1,500",
                    emoji = "🪧",
                    orange = orange,

                    onClick = {
                        onCategoryClick("Posters")
                    }
                )

            } else if (
                searchText.contains(
                    "sticker",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Custom Stickers",
                    price = "From Rs. 800",
                    emoji = "🎯",
                    orange = orange,

                    onClick = {
                        onCategoryClick("Stickers")
                    }
                )

            } else if (
                searchText.contains(
                    "shirt",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Custom T-Shirts",
                    price = "From Rs. 2,500",
                    emoji = "👕",
                    orange = orange,

                    onClick = {
                        onCategoryClick("T-Shirts")
                    }
                )
            } else if (
                searchText.contains(
                    "business",
                    ignoreCase = true
                ) ||
                searchText.contains(
                    "card",
                    ignoreCase = true
                )
            ) {

                ProductCard(
                    title = "Premium Business Cards",
                    price = "From Rs. 1,500",
                    emoji = "💳",
                    orange = orange,

                    onClick = {
                        onCategoryClick("Business Cards")
                    }
                )

            } else {

                Text(
                    text = "No products found",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // CATEGORIES

        Text(
            text = "Print Categories",
            color = purple,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            CategoryCard(
                emoji = "💳",
                title = "Business\nCards",
                color = purple,

                onClick = {
                    onCategoryClick("Business Cards")
                }
            )

            CategoryCard(
                emoji = "📄",
                title = "Flyers",
                color = orange,

                onClick = {
                    onCategoryClick("Flyers")
                }
            )

            CategoryCard(
                emoji = "🪧",
                title = "Posters",
                color = purple,

                onClick = {
                    onCategoryClick("Posters")
                }
            )
        }

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            CategoryCard(
                emoji = "🎯",
                title = "Stickers",
                color = orange,

                onClick = {
                    onCategoryClick("Stickers")
                }
            )

            CategoryCard(
                emoji = "👕",
                title = "T-Shirts",
                color = purple,

                onClick = {
                    onCategoryClick("T-Shirts")
                }
            )

            CategoryCard(
                emoji = "☕",
                title = "Mugs",
                color = orange,

                onClick = {
                    onCategoryClick("Mugs")
                }
            )
        }

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        // POPULAR PRODUCTS

        Text(
            text = "Popular Products",
            color = purple,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        ProductCard(
            title = "Premium Business Cards",
            price = "From Rs. 1,500",
            emoji = "💳",
            orange = orange,

            onClick = {
                onCategoryClick("Business Cards")
            }
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        ProductCard(
            title = "Custom T-Shirt Printing",
            price = "From Rs. 2,500",
            emoji = "👕",
            orange = orange,

            onClick = {
                onCategoryClick("T-Shirts")
            }
        )
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onHelpClick() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        )
        {
            Text(
                text = "📖 Guidelines & FAQ",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = { onProfileClick() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = purple
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "👤 My Profile",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onOffersClick() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "🔔 Notifications & Offers",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        }
    }



// ============================================================
// CATEGORY CARD
// ============================================================

@Composable
fun CategoryCard(
    emoji: String,
    title: String,
    color: Color,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,

        modifier = Modifier
            .width(105.dp)
            .height(105.dp),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {

            Text(
                text = emoji,
                fontSize = 30.sp
            )

            Spacer(
                modifier = Modifier.height(5.dp)
            )

            Text(
                text = title,
                color = color,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}


// ============================================================
// PRODUCT CARD
// ============================================================

@Composable
fun ProductCard(
    title: String,
    price: String,
    emoji: String,
    orange: Color,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Text(
                text = emoji,
                fontSize = 42.sp
            )

            Spacer(
                modifier = Modifier.width(15.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(5.dp)
                )

                Text(
                    text = price,
                    color = orange,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "›",
                color = orange,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// ============================================================
// PRODUCTS SCREEN
// ============================================================

@Composable
fun ProductsScreen(
    category: String,
    onBack: () -> Unit,
    onProductClick: () -> Unit
) {

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = {
                onBack()
            }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = category,
            color = purple,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Choose your printing product",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        // PREMIUM PRODUCT
        ProductCard(
            title = "Premium $category",
            price = "From Rs. 1,500",
            emoji = "🖨️",
            orange = orange,
            onClick = {
                onProductClick()
            }
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        // STANDARD PRODUCT
        ProductCard(
            title = "Standard $category",
            price = "From Rs. 1,000",
            emoji = "📄",
            orange = orange,
            onClick = {
                onProductClick()
            }
        )

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        // CUSTOM PRODUCT
        ProductCard(
            title = "Custom $category",
            price = "From Rs. 2,000",
            emoji = "✨",
            orange = orange,
            onClick = {
                onProductClick()
            }
        )
    }
}


// ============================================================
// PRODUCT DETAILS
// ============================================================

@Composable
fun ProductDetailsScreen(
    productName: String,
    price: String,
    emoji: String,
    onBack: () -> Unit,
    onUploadDesign: () -> Unit
) {

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = {
                onBack()
            }
        ) {

            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),

            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 5.dp
            )
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),

                horizontalAlignment =
                    Alignment.CenterHorizontally,

                verticalArrangement =
                    Arrangement.Center
            ) {

                Text(
                    text = emoji,
                    fontSize = 70.sp
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = productName,
                    color = purple,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Text(
            text = "Product Details",
            color = purple,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "High-quality custom printing with professional finishing. Upload your own design and create a personalised print order.",
            color = Color.DarkGray,
            fontSize = 15.sp
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Text(
            text = price,
            color = orange,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        Button(
            onClick = {
                onUploadDesign()
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),

            shape = RoundedCornerShape(14.dp)
        ) {

            Text(
                text = "Upload Design",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// ============================================================
// UPLOAD DESIGN SCREEN
// ============================================================

@Composable
fun UploadDesignScreen(
    onBack: () -> Unit,
    onContinue: () -> Unit
) {

    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    var instructions by remember {
        mutableStateOf("")
    }
    var selectedFileName by remember { mutableStateOf("") }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedFileName = uri?.lastPathSegment ?: ""
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = {
                onBack()
            }
        ) {

            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Upload Design",
            color = purple,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Add your design or printing instructions",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Card(
            onClick = {
                filePickerLauncher.launch("*/*")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),

            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),

                horizontalAlignment =
                    Alignment.CenterHorizontally,

                verticalArrangement =
                    Arrangement.Center
            ) {

                Text(
                    text = "📁",
                    fontSize = 55.sp
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = "Choose Design File",
                    color = purple,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                if (selectedFileName.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Selected: $selectedFileName",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        OutlinedTextField(
            value = instructions,

            onValueChange = {
                instructions = it
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp),

            label = {
                Text("Printing Instructions")
            }
        )

        Spacer(
            modifier = Modifier.height(25.dp)
        )

        Button(
            onClick = { onContinue() },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),

            shape = RoundedCornerShape(14.dp)
        ) {

            Text(
                text = "Continue",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun CartScreen(
    onBack: () -> Unit,
    onCheckout: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = { onBack() }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Your Cart",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Premium Printing Order",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Design file uploaded",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Estimated Price",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Text(
                    text = "Rs. 1,500",
                    color = orange,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { onCheckout() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Proceed to Checkout",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun CheckoutScreen(
    onBack: () -> Unit,
    onPlaceOrder: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)
    val db = PrintXpressDatabase(LocalContext.current)

    var customerName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        TextButton(
            onClick = { onBack() }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Checkout",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Customer Name") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Phone Number") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Delivery Address") }
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Total: Rs. 1,500",
            color = orange,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                if (
                    customerName.isBlank() ||
                    phoneNumber.isBlank() ||
                    address.isBlank()
                ) {
                    errorMessage = "Please fill in all details"
                } else {
                    errorMessage = ""

                    val values = ContentValues().apply {
                        put("customerName", customerName)
                        put("phone", phoneNumber)
                        put("address", address)
                        put("total", "1500")
                    }

                    db.writableDatabase.insert("orders", null, values)

                    onPlaceOrder()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Place Order",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun OrderSuccessScreen(
    onTrackOrder: () -> Unit,
    onBackHome: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "✓",
            color = orange,
            fontSize = 70.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "Order Placed!",
            color = purple,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Your printing order has been successfully placed.",
            color = Color.Gray,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Order ID: PX1001",
            color = Color.DarkGray,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { onTrackOrder() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Track Order",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { onBackHome() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Back to Home",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = purple
            )
        }
    }
}
@Composable
fun OrderTrackingScreen(
    onBack: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = { onBack() }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Track Your Order",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Order ID: PX1001",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Order Status",
                    color = purple,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "✓ Order Confirmed",
                    color = orange,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "✓ Design Processing",
                    color = orange,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "○ Printing",
                    color = Color.Gray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "○ Ready for Delivery",
                    color = Color.Gray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "○ Delivered",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Estimated delivery: 2–3 working days",
            color = Color.DarkGray,
            fontSize = 15.sp
        )
    }
}
@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onEditProfile: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = { onBack() }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "My Profile",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Customer Profile",
                    color = purple,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Name: PrintXpress Customer",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Phone: +94 77 123 4567",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Email: customer@printxpress.com",
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = { onEditProfile() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Edit Profile",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun EditProfileScreen(
    onBack: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    var name by remember { mutableStateOf("PrintXpress Customer") }
    var phone by remember { mutableStateOf("+94 77 123 4567") }
    var email by remember { mutableStateOf("customer@printxpress.com") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {

        TextButton(
            onClick = { onBack() }
        ) {
            Text(
                text = "← Back",
                color = purple,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Edit Profile",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Full Name") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Phone Number") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = { onBack() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = orange
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Save Changes",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun HelpScreen(
    onBack: () -> Unit
) {
    val purple = Color(0xFF4B0082)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = purple)
        }

        Text(
            text = "Guidelines & FAQ",
            color = purple,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Printing Guidelines",
            color = purple,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "• Upload a clear, high-quality design.\n" +
                    "• Check size and text before ordering.\n" +
                    "• Use suitable colours for printing.",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Frequently Asked Questions",
            color = purple,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Q: How long does delivery take?\n" +
                    "A: Usually 2–3 working days.\n\n" +
                    "Q: Can I upload my own design?\n" +
                    "A: Yes, during ordering.\n\n" +
                    "Q: How can I track my order?\n" +
                    "A: Use Order Tracking after placing an order.",
            fontSize = 16.sp
        )
    }
}
@Composable
fun OffersScreen(
    onBack: () -> Unit
) {
    val purple = Color(0xFF4B0082)
    val orange = Color(0xFFFF6B00)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FB))
            .padding(20.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = purple)
        }

        Text(
            text = "Notifications & Offers",
            color = purple,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "🎉 Special Offer",
                    color = orange,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Get 10% OFF on your next printing order!",
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "📢 Order Update",
                    color = purple,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your printing order is being processed.",
                    fontSize = 16.sp
                )
            }
        }
    }
}