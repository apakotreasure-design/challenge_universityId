package ug.ac.ndejje.challenge_universityid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ug.ac.ndejje.challenge_universityid.ui.theme.Challenge_universityIdTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Challenge_universityIdTheme {

                    IdentityCard()
                }
            }
        }
    }

    @Composable
    fun challenge_universityId() {
        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .height(270.dp),
            shape =RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation =10.dp)
        ){
            Box(modifier = Modifier.fillMaxSize()) {
                Surface(
                    color = Color(0xFF8B0000),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                ) { }

                Image(
                    painter = painterResource(id = R.drawable.ndejjeuni_logo),
                    contentDescription = "ndejjelogo",
                    modifier = Modifier
                        .padding(10.dp)
                        .clip(CircleShape)
                        .size(70.dp)
                        .align(Alignment.TopStart)
                )
                Image(
                    painter = painterResource(id = R.drawable.uganda_flagz),
                    contentDescription = "Ugflag",
                    modifier = Modifier
                        .padding(10.dp)
                        .size(60.dp)
                        .align(Alignment.TopEnd)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(450.dp)
                        .clip(RoundedCornerShape(20.dp))
                )
                {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 1.dp)
                            .offset(y = 75.dp)
                            .graphicsLayer(alpha = 0.05f),
                        horizontalArrangement = Arrangement.spacedBy(50.dp)
                    )
                    {
                        Image(
                            painter = painterResource(id = R.drawable.ndejjeuni_logo),
                            contentDescription = "ndejjelogo",
                            modifier = Modifier
                                .size(140.dp)
                                .offset(x = (-55).dp)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.ndejjeuni_logo),
                            contentDescription = "ndejjelogo",
                            modifier = Modifier
                                .size(140.dp)
                                .offset(x = (100).dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier
                        .height(10.dp)
                    )
                    Image(
                        painter = painterResource(id = R.drawable.dorothy),
                        contentDescription = null,
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .border(3.dp, Color.White, CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        text = stringResource(R.string.student_name),
                        color = Color.Black,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,

                        )


                    Row {
                        Text(
                            text = "Programme: ",
                            color = Color.Black,
                            style = MaterialTheme.typography.labelMedium

                        )

                        Text(
                            text = stringResource(R.string.programme_of_study),
                            color = Color.Black,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold

                        )
                    }


                    Spacer(modifier = Modifier.height(5.dp))

                    Row {
                        Text(
                            text = "Registration Number: ",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Black
                        )

                        Text(
                            text = stringResource(R.string.reg_no),
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = FontFamily.Monospace,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(5.dp))

                    Row {
                        Text(
                            text = "Date of issue: ",
                            style = MaterialTheme.typography.labelMedium
                        )

                        Text(
                            text = stringResource(R.string.date_issue),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold

                        )
                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Expiry date: ",
                            style = MaterialTheme.typography.labelMedium
                        )

                        Text(
                            text = stringResource(R.string.date_expiry),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )


                    }
                    val qrBitmap = remember { generateQRCode("24/1/306/D/078") }

                    Image(
                        bitmap = qrBitmap.asImageBitmap(),
                        contentDescription = "Student QR Code",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .padding(8.dp)


                    )
                    Surface(
                        color = Color(0xFF8B0000),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                    )
                    { }
                }
            }
        }

        }



    @Composable
    fun IdentityCard() {
        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
                    .copy(alpha = 0.5f)
            )
        ) {

        }

    }

    @Preview(showBackground = true)
    @Composable
    fun PreviewUniversityId() {
        Challenge_universityIdTheme {
            challenge_universityId()
        }
    }

