package com.vp.treelivesmatter.ui.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.treelivesmatter.R
import com.vp.treelivesmatter.ui.theme.TreeLivesMatterTheme

enum class AuthMode {
    SIGN_IN,
    CREATE_ACCOUNT
}

private val DarkGreen = Color(0xFF0B5D3B)
private val TitleColor = Color(0xFF0C3823)
private val InputBgColor = Color(0xFFF1F4EB)
private val LabelColor = Color(0xFF525B62)
private val PlaceholderColor = Color(0xFF94A3B8)

@Composable
fun AppLogo(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.treelivesmatter_icon),
        contentDescription = "TreeLivesMatter Logo",
        modifier = modifier
            .size(112.dp)
            .clip(RoundedCornerShape(26.dp)),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun OnboardingScreen(
    initialMode: AuthMode = AuthMode.CREATE_ACCOUNT,
    onSignInClick: (email: String, pass: String) -> Unit = { _, _ -> },
    onCreateAccountClick: (name: String, email: String, pass: String) -> Unit = { _, _, _ -> },
    onTermsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {}
) {
    var authMode by remember { mutableStateOf(initialMode) }
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Logo
                AppLogo()

                Spacer(modifier = Modifier.height(24.dp))

                // Title
                Text(
                    text = if (authMode == AuthMode.CREATE_ACCOUNT) {
                        "Create your\nTreeLivesMatter\naccount"
                    } else {
                        "Welcome back to\nTreeLivesMatter"
                    },
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = TitleColor,
                        lineHeight = 34.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Subtitle
                Text(
                    text = if (authMode == AuthMode.CREATE_ACCOUNT) {
                        "Join the community and start your impact."
                    } else {
                        "Sign in to continue your journey."
                    },
                    style = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        color = LabelColor
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(28.dp))

                // Segmented Tab Selector
                AuthTabRow(
                    selectedMode = authMode,
                    onModeSelected = { authMode = it }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Form Fields
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (authMode == AuthMode.CREATE_ACCOUNT) {
                        CustomInputField(
                            label = "Full Name",
                            value = fullName,
                            onValueChange = { fullName = it },
                            placeholder = "Your Name"
                        )
                    }

                    CustomInputField(
                        label = if (authMode == AuthMode.CREATE_ACCOUNT) "Email Address" else "Email address",
                        value = email,
                        onValueChange = { email = it },
                        placeholder = "your@example.com"
                    )

                    CustomInputField(
                        label = "Password",
                        value = password,
                        onValueChange = { password = it },
                        placeholder = "Your Password",
                        isPassword = true
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Action Button
                Button(
                    onClick = {
                        if (authMode == AuthMode.CREATE_ACCOUNT) {
                            onCreateAccountClick(fullName, email, password)
                        } else {
                            onSignInClick(email, password)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DarkGreen,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Text(
                        text = if (authMode == AuthMode.CREATE_ACCOUNT) "Create Account" else "Sign In",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Footer Disclaimer
            val annotatedFooterString = buildAnnotatedString {
                append("By continuing, you agree to TreeLivesMatter's ")
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen
                    )
                ) {
                    append("Terms of Service")
                }
                append("\nand ")
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen
                    )
                ) {
                    append("Privacy Policy")
                }
                append(".")
            }

            Text(
                text = annotatedFooterString,
                style = TextStyle(
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal,
                    color = LabelColor,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun AuthTabRow(
    selectedMode: AuthMode,
    onModeSelected: (AuthMode) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .background(
                color = InputBgColor,
                shape = RoundedCornerShape(18.dp)
            )
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Sign In Tab
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .clip(RoundedCornerShape(14.dp))
                .then(
                    if (selectedMode == AuthMode.SIGN_IN) {
                        Modifier.shadow(1.dp, RoundedCornerShape(14.dp)).background(Color.White)
                    } else {
                        Modifier
                    }
                )
                .clickable { onModeSelected(AuthMode.SIGN_IN) },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Sign In",
                style = TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (selectedMode == AuthMode.SIGN_IN) DarkGreen else LabelColor
                )
            )
        }

        // Create Account Tab
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .clip(RoundedCornerShape(14.dp))
                .then(
                    if (selectedMode == AuthMode.CREATE_ACCOUNT) {
                        Modifier.shadow(1.dp, RoundedCornerShape(14.dp)).background(Color.White)
                    } else {
                        Modifier
                    }
                )
                .clickable { onModeSelected(AuthMode.CREATE_ACCOUNT) },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Create Account",
                style = TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (selectedMode == AuthMode.CREATE_ACCOUNT) DarkGreen else LabelColor
                )
            )
        }
    }
}

@Composable
private fun CustomInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isPassword: Boolean = false
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = LabelColor
            ),
            modifier = Modifier.padding(bottom = 6.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = placeholder,
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = PlaceholderColor
                    )
                )
            },
            textStyle = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = TitleColor
            ),
            singleLine = true,
            visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = InputBgColor,
                unfocusedContainerColor = InputBgColor,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = DarkGreen
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreenCreateAccountPreview() {
    TreeLivesMatterTheme {
        OnboardingScreen(initialMode = AuthMode.CREATE_ACCOUNT)
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreenSignInPreview() {
    TreeLivesMatterTheme {
        OnboardingScreen(initialMode = AuthMode.SIGN_IN)
    }
}
