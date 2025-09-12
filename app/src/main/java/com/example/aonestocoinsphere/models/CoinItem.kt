package com.example.aonestocoinsphere.models

data class CoinItem (
    val coin : String,
    val image : String,
    val price : String
)

val coins = listOf(
    CoinItem(
        coin = "Bitcoin",
        image = "https://assets.coingecko.com/coins/images/1/large/bitcoin.png",
        price = "$109,797.37"
    ),
    CoinItem(
        coin = "Ethereum",
        image = "https://assets.coingecko.com/coins/images/279/large/ethereum.png",
        price = "$4,321.21"
    ),
    CoinItem(
        coin = "Tether",
        image = "https://assets.coingecko.com/coins/images/325/large/Tether.png",
        price = "$1.0000"
    ),
    CoinItem(
        coin = "XRP",
        image = "https://assets.coingecko.com/coins/images/44/large/xrp-symbol-white-128.png",
        price = "$2.8100"
    ),
    CoinItem(
        coin = "BNB",
        image = "https://assets.coingecko.com/coins/images/825/large/binance-coin-logo.png",
        price = "$845.0000"
    ),
    CoinItem(
        coin = "Solana",
        image = "https://assets.coingecko.com/coins/images/4128/large/solana.png",
        price = "$201.8500"
    ),
    CoinItem(
        coin = "USDC",
        image = "https://assets.coingecko.com/coins/images/6319/large/USD_Coin_icon.png",
        price = "$0.9998"
    ),
    CoinItem(
        coin = "Dogecoin",
        image = "https://assets.coingecko.com/coins/images/5/large/dogecoin.png",
        price = "$0.1320"
    ),
    CoinItem(
        coin = "TRON",
        image = "https://assets.coingecko.com/coins/images/1094/large/tron-logo.png",
        price = "$0.3630"
    )
)
