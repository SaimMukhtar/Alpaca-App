
AlpacaScreen.kt

package com.example.alpakaElection

import androidx.compose.Composable
import androidx.compose.Model
import androidx.ui.core.Alignment
import androidx.ui.core.Modifier
import androidx.ui.foundation.Box
import androidx.ui.foundation.Image
import androidx.ui.foundation.Text
import androidx.ui.foundation.shape.corner.RoundedCornerShape
import androidx.ui.graphics.Color
import androidx.ui.layout.*
import androidx.ui.material.Divider
import androidx.ui.material.DropdownMenu
import androidx.ui.material.MaterialTheme
import androidx.ui.material.Surface
import androidx.ui.res.imageResource
import androidx.ui.unit.dp

@Model
class AlpacaViewModel {
    var alpacaList: List<Alpaca> = emptyList()
    var districtSelected = 0
}

@Composable
fun AlpacaScreen(alpacaViewModel: AlpacaViewModel) {
    val alpacaList = alpacaViewModel.alpacaList
    val districts = listOf("District 1", "District 2", "District 3")
    val districtSelected = alpacaViewModel.districtSelected

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Alpaka Election")
            DropdownMenu(
                items = districts,
                selectedIndex = districtSelected
            ) {
                // Update districtSelected in AlpacaViewModel when district selected
                alpacaViewModel.districtSelected = it
            }
        }
        Divider(
            color = Color.LightGray,
            modifier = Modifier.fillMaxWidth()
        )
        LazyColumnFor(
            alpacaList,
            modifier = Modifier.fillMaxSize()
        ) { alpaca ->
            AlpacaCard(alpaca)
        }
    }
}

@Composable
fun AlpacaCard(alpaca: Alpaca) {
    Surface(
        modifier = Modifier.padding(16.dp),
        color = Color.LightGray,
        shape = RoundedCornerShape(4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceBetween) {
            Spacer(modifier = Modifier.preferredWidth(20.dp), backgroundColor = alpaca.party.color)
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
                Text(text = alpaca.party.name, style = MaterialTheme.typography.caption, color = Color.Black)
                Text(text = alpaca.party.leaderName, style = MaterialTheme.typography.h6, color = Color.Black)
            }
            Column(modifier = Modifier.fillMaxWidth(), horizontalGravity = Alignment.End) {
                Image(
                    asset = imageResource(id = alpaca.party.leaderImage),
                    modifier = Modifier.preferredSize(50.dp)
                )
                Text(text = alpaca.party.votes.toString(), style = MaterialTheme.typography.h6, color = Color.Black)
            }
        }
    }
}