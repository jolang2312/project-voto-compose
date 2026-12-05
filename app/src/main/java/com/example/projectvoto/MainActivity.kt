package com.example.projectvoto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectvoto.ui.theme.ProjectVotoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectVotoTheme {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen() {
    var selectedScreen by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == 0,
                    onClick = { selectedScreen = 0 },
                    label = { Text("Login") },
                    icon = { Icon(painterResource(id = R.drawable.ic_android_black_24dp), contentDescription = "Login", modifier = Modifier.size(24.dp)) },
                )
                NavigationBarItem(
                    selected = selectedScreen == 1,
                    onClick = { selectedScreen = 1 },
                    label = { Text("Home") },
                    icon = { Icon(painterResource(id = R.drawable.ic_android_black_24dp), contentDescription = "Home", modifier = Modifier.size(24.dp)) },
                )
                NavigationBarItem(
                    selected = selectedScreen == 2,
                    onClick = { selectedScreen = 2 },
                    label = { Text("Checkout") },
                    icon = { Icon(painterResource(id = R.drawable.ic_android_black_24dp), contentDescription = "Checkout", modifier = Modifier.size(24.dp)) },
                )
                NavigationBarItem(
                    selected = selectedScreen == 3,
                    onClick = { selectedScreen = 3 },
                    label = { Text("History") },
                    icon = { Icon(painterResource(id = R.drawable.ic_android_black_24dp), contentDescription = "History", modifier = Modifier.size(24.dp)) },
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedScreen) {
                0 -> LoginScreen()
                1 -> HomeScreen()
                2 -> CheckoutScreen()
                3 -> OrderHistoryScreen()
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 1. Login Screen (activity_login.xml)
// -----------------------------------------------------------------------------
@Composable
fun LoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_android_black_24dp),
            contentDescription = "App Logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Email")
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(text = "Password")
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2. Home Screen (activity_home.xml)
// -----------------------------------------------------------------------------
@Composable
fun HomeScreen() {
    var category by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_android_black_24dp),
                contentDescription = "Logo",
                modifier = Modifier.size(32.dp)
            )

            Row(horizontalArrangement = Arrangement.End) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_android_black_24dp),
                    contentDescription = "Nav 1",
                    modifier = Modifier.size(32.dp)
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_android_black_24dp),
                    contentDescription = "Nav 2",
                    modifier = Modifier.size(32.dp)
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_android_black_24dp),
                    contentDescription = "Nav 3",
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Text(
            text = "All Products",
            fontSize = 24.sp,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Category")
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 5.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Search")
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 5.dp)
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 3. Checkout Screen (activity_checkout.xml)
// -----------------------------------------------------------------------------
@Composable
fun CheckoutScreen() {
    var recipientName by remember { mutableStateOf("") }
    var recipientPhone by remember { mutableStateOf("") }
    var recipientAddress by remember { mutableStateOf("") }
    var useInfoAsRecipient by remember { mutableStateOf(value = false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Back",
            modifier = Modifier.padding(vertical = 15.dp)
        )

        Text(
            text = "Checkout",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Column(modifier = Modifier.padding(top = 15.dp)) {
            Text(text = "Recipient Name:")
            OutlinedTextField(
                value = recipientName,
                onValueChange = { recipientName = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(modifier = Modifier.padding(top = 15.dp)) {
            Text(text = "Recipient Phone Number:")
            OutlinedTextField(
                value = recipientPhone,
                onValueChange = { recipientPhone = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(modifier = Modifier.padding(top = 15.dp)) {
            Text(text = "Recipient Address:")
            OutlinedTextField(
                value = recipientAddress,
                onValueChange = { recipientAddress = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Checkbox(
                checked = useInfoAsRecipient,
                onCheckedChange = { useInfoAsRecipient = it }
            )
            Text(text = "Use my information as recipient")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Subtotal:")
                Text(text = "Delivery Fee:")
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Rp30.000",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
                Text(
                    text = "Rp30.000",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
            }
        }

        Text(
            text = "Total: Rp60.000,-",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Checkout")
        }
    }
}

// -----------------------------------------------------------------------------
// 4. Order History Screen (activity_history.xml)
// -----------------------------------------------------------------------------
@Composable
fun OrderHistoryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Back",
            modifier = Modifier.padding(vertical = 15.dp)
        )

        Text(
            text = "Order History",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Card 1
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(0.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF323232))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "O-0000001", color = Color.White, modifier = Modifier.weight(1f))
                    Text(
                        text = "Status: On Packing",
                        color = Color.White,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.End
                    )
                }

                Column(modifier = Modifier.padding(bottom = 15.dp)) {
                    Text(text = "Fujifilm XA5", color = Color.White)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "1x", color = Color.White, modifier = Modifier.weight(1f))
                        Text(
                            text = "Rp10.000",
                            color = Color.White,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                Column(modifier = Modifier.padding(bottom = 15.dp)) {
                    Text(text = "Nikon D5000", color = Color.White)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "1x", color = Color.White, modifier = Modifier.weight(1f))
                        Text(
                            text = "Rp20.000",
                            color = Color.White,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                Text(
                    text = "Total: Rp30.000,-",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 15.dp),
                    textAlign = TextAlign.End
                )
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        // Card 2
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(0.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF323232))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "O-0000002", color = Color.White, modifier = Modifier.weight(1f))
                    Text(
                        text = "Status: On Delivery",
                        color = Color.White,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.End
                    )
                }

                Column(modifier = Modifier.padding(bottom = 15.dp)) {
                    Text(text = "Fujifilm XA5", color = Color.White)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "1x", color = Color.White, modifier = Modifier.weight(1f))
                        Text(
                            text = "Rp10.000",
                            color = Color.White,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                Column(modifier = Modifier.padding(bottom = 15.dp)) {
                    Text(text = "Nikon D5000", color = Color.White)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "1x", color = Color.White, modifier = Modifier.weight(1f))
                        Text(
                            text = "Rp20.000",
                            color = Color.White,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                Column(modifier = Modifier.padding(bottom = 15.dp)) {
                    Text(text = "Sony Mark III", color = Color.White)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "3x", color = Color.White, modifier = Modifier.weight(1f))
                        Text(
                            text = "Rp45.000",
                            color = Color.White,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                }

                Text(
                    text = "Total: Rp75.000,-",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 15.dp),
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// Previews
// -----------------------------------------------------------------------------
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    ProjectVotoTheme {
        LoginScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    ProjectVotoTheme {
        HomeScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun CheckoutPreview() {
    ProjectVotoTheme {
        CheckoutScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun HistoryPreview() {
    ProjectVotoTheme {
        OrderHistoryScreen()
    }
}
