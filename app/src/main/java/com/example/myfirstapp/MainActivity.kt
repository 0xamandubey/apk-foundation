package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstapp.ui.theme.AppBackground
import com.example.myfirstapp.ui.theme.CardNeutral
import com.example.myfirstapp.ui.theme.CardNeutralBorder
import com.example.myfirstapp.ui.theme.ClearButtonBorder
import com.example.myfirstapp.ui.theme.ClearButtonText
import com.example.myfirstapp.ui.theme.DeepInk
import com.example.myfirstapp.ui.theme.HelloBlue
import com.example.myfirstapp.ui.theme.HelloBlueBadge
import com.example.myfirstapp.ui.theme.HelloBlueBorder
import com.example.myfirstapp.ui.theme.HelloBlueContainer
import com.example.myfirstapp.ui.theme.HelloBlueText
import com.example.myfirstapp.ui.theme.MutedInk
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import com.example.myfirstapp.ui.theme.SoftPlaceholder
import com.example.myfirstapp.ui.theme.TipAmber
import com.example.myfirstapp.ui.theme.TipAmberBadge
import com.example.myfirstapp.ui.theme.TipAmberBorder
import com.example.myfirstapp.ui.theme.TipAmberContainer
import com.example.myfirstapp.ui.theme.TipAmberText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstAppTheme {
                MyFirstAppScreen()
            }
        }
    }
}

private enum class MessageKind {
    NONE,
    HELLO,
    TIP
}

@Composable
fun MyFirstAppScreen() {
    // rememberSaveable keeps the selected message even if the phone is rotated.
    var messageKind by rememberSaveable { mutableStateOf(MessageKind.NONE) }

    val messageText = when (messageKind) {
        MessageKind.NONE -> ""
        MessageKind.HELLO -> "Hello! Your app is working."
        MessageKind.TIP -> "You made this app!"
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = AppBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Header section
            Surface(
                color = HelloBlueBadge,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "Offline Starter App",
                    color = HelloBlueText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "My First App",
                style = MaterialTheme.typography.headlineLarge,
                color = DeepInk,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Try the buttons below",
                style = MaterialTheme.typography.titleMedium,
                color = MutedInk,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Visible message card that updates when a button is tapped
            MessageCard(
                messageKind = messageKind,
                messageText = messageText
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Action buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Button(
                    onClick = { messageKind = MessageKind.HELLO },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HelloBlue,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text(
                        text = "Say Hello",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Button(
                    onClick = { messageKind = MessageKind.TIP },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TipAmber,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text(
                        text = "Show a Tip",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = { messageKind = MessageKind.NONE },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.5.dp, ClearButtonBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = CardNeutral,
                        contentColor = ClearButtonText
                    )
                ) {
                    Text(
                        text = "Clear",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun MessageCard(
    messageKind: MessageKind,
    messageText: String
) {
    val cardContainerColor by animateColorAsState(
        targetValue = when (messageKind) {
            MessageKind.NONE -> CardNeutral
            MessageKind.HELLO -> HelloBlueContainer
            MessageKind.TIP -> TipAmberContainer
        },
        label = "card_container_color"
    )

    val cardBorderColor by animateColorAsState(
        targetValue = when (messageKind) {
            MessageKind.NONE -> CardNeutralBorder
            MessageKind.HELLO -> HelloBlueBorder
            MessageKind.TIP -> TipAmberBorder
        },
        label = "card_border_color"
    )

    val badgeText = when (messageKind) {
        MessageKind.NONE -> "MESSAGE"
        MessageKind.HELLO -> "GREETING"
        MessageKind.TIP -> "TIP"
    }

    val badgeBackground = when (messageKind) {
        MessageKind.NONE -> Color(0xFFF1F5F9)
        MessageKind.HELLO -> HelloBlueBadge
        MessageKind.TIP -> TipAmberBadge
    }

    val badgeContentColor = when (messageKind) {
        MessageKind.NONE -> SoftPlaceholder
        MessageKind.HELLO -> HelloBlueText
        MessageKind.TIP -> TipAmberText
    }

    val messageColor = when (messageKind) {
        MessageKind.NONE -> SoftPlaceholder
        MessageKind.HELLO -> HelloBlueText
        MessageKind.TIP -> TipAmberText
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 164.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = cardContainerColor),
        border = BorderStroke(1.5.dp, cardBorderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 164.dp)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                color = badgeBackground,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = badgeText,
                    color = badgeContentColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                AnimatedContent(
                    targetState = messageText,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "message_text_transition"
                ) { text ->
                    if (text.isEmpty()) {
                        Text(
                            text = "No message yet.\nTap a button below!",
                            style = MaterialTheme.typography.titleMedium,
                            color = messageColor,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = text,
                            style = MaterialTheme.typography.headlineSmall,
                            color = messageColor,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun MyFirstAppScreenPreview() {
    MyFirstAppTheme {
        MyFirstAppScreen()
    }
}
