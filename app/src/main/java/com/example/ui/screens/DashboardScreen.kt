package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.GoldViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: GoldViewModel) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("dashboard_screen"),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Secure Ledger",
                            tint = GoldPure,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "GOLDPAYMENTS",
                            color = GoldPure,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp,
                            fontFamily = FontFamily.SansSerif
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DeepVelvetBg
                )
            )
        },
        containerColor = DeepVelvetBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(DeepVelvetBg)
                .padding(horizontal = 16.dp)
        ) {
            // Main visual list
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Luxury Balance Card
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(DeepVelvetSurface, Color(0xFF2C072A))
                                )
                            )
                            .border(1.5.dp, GoldPure.copy(alpha = 0.3f), RoundedCornerShape(24.dp))
                            .padding(24.dp)
                            .testTag("balance_card")
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "SALDO DISPONIBLE CORRIENTE",
                                    color = PremiumTextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF00FF66))
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "$1,450,280.00 MXN",
                                color = GoldLight,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.ExtraBold,
                                fontFamily = FontFamily.SansSerif
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Verified CLABE",
                                    tint = PremiumTextSecondary,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Cuenta CLABE: 646180123456789012 (STP)",
                                    color = PremiumTextSecondary.copy(alpha = 0.8f),
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    }
                }

                // SPEI Sandbox Module
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, PremiumBorder, RoundedCornerShape(20.dp)),
                        colors = CardDefaults.cardColors(containerColor = DeepVelvetSurface),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Send,
                                    contentDescription = "Transfer",
                                    tint = GoldPure,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Transferencia Interbancaria SPEI / STP",
                                    color = PremiumTextPrimary,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Divider(color = PremiumBorder, thickness = 1.dp)

                            // CLABE Input
                            OutlinedTextField(
                                value = state.clabeInput,
                                onValueChange = { viewModel.onClabeChanged(it) },
                                label = { Text("CLABE Beneficiario (18 dígitos)", color = PremiumTextSecondary) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.AccountBox,
                                        contentDescription = "CLABE Prefix",
                                        tint = if (state.isClabeValid) GoldPure else PremiumTextSecondary
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = GoldPure,
                                    unfocusedBorderColor = PremiumBorder,
                                    focusedLabelColor = GoldPure,
                                    focusedTextColor = PremiumTextPrimary,
                                    unfocusedTextColor = PremiumTextPrimary,
                                    focusedContainerColor = DeepVelvetBg,
                                    unfocusedContainerColor = DeepVelvetBg
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("clabe_input"),
                                shape = RoundedCornerShape(12.dp),
                                supportingText = {
                                    if (state.clabeInput.isNotEmpty()) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = if (state.isClabeValid) Icons.Default.CheckCircle else Icons.Default.Warning,
                                                contentDescription = if (state.isClabeValid) "Valid" else "Invalid",
                                                tint = if (state.isClabeValid) GoldLight else MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = if (state.isClabeValid) "Banco: ${state.detectedBank} ✓" else "CLABE inválida (requiere 18 dígitos y dígito de control correcto)",
                                                color = if (state.isClabeValid) GoldLight else MaterialTheme.colorScheme.error,
                                                fontSize = 11.sp
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = "La CLABE valida el banco registrado y dígito verificador.",
                                            color = PremiumTextSecondary.copy(alpha = 0.6f),
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            )

                            // Amount Input
                            OutlinedTextField(
                                value = state.amountInput,
                                onValueChange = { viewModel.onAmountChanged(it) },
                                label = { Text("Monto Enviar (MXN)", color = PremiumTextSecondary) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Monto",
                                        tint = if (state.amountInput.isNotEmpty()) GoldPure else PremiumTextSecondary
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = GoldPure,
                                    unfocusedBorderColor = PremiumBorder,
                                    focusedLabelColor = GoldPure,
                                    focusedTextColor = PremiumTextPrimary,
                                    unfocusedTextColor = PremiumTextPrimary,
                                    focusedContainerColor = DeepVelvetBg,
                                    unfocusedContainerColor = DeepVelvetBg
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("amount_input"),
                                shape = RoundedCornerShape(12.dp)
                            )

                            // Concept Input
                            OutlinedTextField(
                                value = state.conceptInput,
                                onValueChange = { viewModel.onConceptChanged(it) },
                                label = { Text("Concepto de Pago", color = PremiumTextSecondary) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Concept",
                                        tint = PremiumTextSecondary
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = GoldPure,
                                    unfocusedBorderColor = PremiumBorder,
                                    focusedLabelColor = GoldPure,
                                    focusedTextColor = PremiumTextPrimary,
                                    unfocusedTextColor = PremiumTextPrimary,
                                    focusedContainerColor = DeepVelvetBg,
                                    unfocusedContainerColor = DeepVelvetBg
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("concept_input"),
                                shape = RoundedCornerShape(12.dp),
                                placeholder = {
                                    Text(
                                        "Ej. Conciliación STP Lote",
                                        color = PremiumTextSecondary.copy(alpha = 0.4f)
                                    )
                                }
                            )

                            // Error or Success Banner
                            AnimatedVisibility(
                                visible = state.errorMessage != null || state.successMessage != null,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                val messageColor = if (state.successMessage != null) GoldLight else MaterialTheme.colorScheme.error
                                val messageText = state.successMessage ?: state.errorMessage ?: ""
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(messageColor.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                                        .border(1.dp, messageColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (state.successMessage != null) Icons.Default.CheckCircle else Icons.Default.Warning,
                                        contentDescription = "Status Banner",
                                        tint = messageColor,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = messageText,
                                        color = messageColor,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            // Confirm Button
                            Button(
                                onClick = { viewModel.executeTransfer() },
                                enabled = state.isClabeValid && state.amountInput.isNotEmpty() && !state.isProcessing,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("submit_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = GoldPure,
                                    disabledContainerColor = PremiumBorder
                                ),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                if (state.isProcessing) {
                                    CircularProgressIndicator(
                                        color = DeepVelvetBg,
                                        modifier = Modifier.size(24.dp),
                                        strokeWidth = 2.5.dp
                                    )
                                } else {
                                    Text(
                                        text = "CONFIRMER TRANSFER SPEI",
                                        color = if (state.isClabeValid && state.amountInput.isNotEmpty()) DeepVelvetBg else PremiumTextSecondary,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.2.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Active Activity History Section
                item {
                    Text(
                        text = "HISTORIAL DE ACTIVIDAD LEDGER",
                        color = PremiumTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        modifier = Modifier
                            .padding(top = 16.dp, bottom = 4.dp)
                            .testTag("history_header")
                    )
                }

                if (state.transactions.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                                .background(DeepVelvetSurface, RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No hay registros cargados aún.",
                                color = PremiumTextSecondary.copy(alpha = 0.6f),
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    items(state.transactions) { tx ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(DeepVelvetSurface)
                                .border(0.5.dp, PremiumBorder, RoundedCornerShape(16.dp))
                                .padding(16.dp)
                                .testTag("tx_${tx.id}"),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(GoldPure.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Tx Type",
                                        tint = GoldPure,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = tx.concepto,
                                        color = PremiumTextPrimary,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "Dest: ${tx.clabeDestino.take(6)}...${tx.clabeDestino.takeLast(4)}",
                                        color = PremiumTextSecondary,
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = tx.id,
                                        color = PremiumTextSecondary.copy(alpha = 0.5f),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                }
                            }
                            Text(
                                text = "-$${String.format("%.2f", tx.monto)}",
                                color = GoldLight,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                textAlign = TextAlign.End
                            )
                        }
                    }
                }
            }
        }
    }
}
