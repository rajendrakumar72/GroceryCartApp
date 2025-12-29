package com.mrk.grocerycartapp.utils

import androidx.compose.material.icons.Icons
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.model.AccountMenuModel
import com.mrk.grocerycartapp.model.CartItemModel
import com.mrk.grocerycartapp.model.ExploreModel
import com.mrk.grocerycartapp.model.FavouriteModel
import com.mrk.grocerycartapp.model.ProductModel
import com.mrk.grocerycartapp.model.ProductTypeModel
import com.mrk.grocerycartapp.ui.theme.productTyBlue
import com.mrk.grocerycartapp.ui.theme.productTyGreen
import com.mrk.grocerycartapp.ui.theme.productTyOrange
import com.mrk.grocerycartapp.ui.theme.productTyPink
import com.mrk.grocerycartapp.ui.theme.productTyYellow
import com.mrk.grocerycartapp.ui.theme.splashColor


val bannerAddList = listOf<Int>(R.drawable.banner,R.drawable.banner,R.drawable.banner,R.drawable.banner,)


val productList = listOf<ProductModel>(
    ProductModel(R.drawable.apple,"Organic Apple","45","7 pcs, 1 kg "),
    ProductModel(R.drawable.juice_apple_grape_64oz,"Apple Juice","100","7 pcs, 1 liter "),
    ProductModel(R.drawable.coke,"Coke","45","7 pcs, 1 kg "),
    ProductModel(R.drawable.maynoise,"mayonnaise","152","1 qty 500ml"),
    ProductModel(R.drawable.egg_red,"Organic Egg","82","8 pcs"),
    ProductModel(R.drawable.ginger,"Ginger","45","71 kg "),
)

val productMeatList = listOf<ProductModel>(
    ProductModel(R.drawable.chicken,"Broiler Chicken","150","1 kg "),
    ProductModel(R.drawable.meat_beef,"Beef Bone","250","1 kg"),
    ProductModel(R.drawable.egg_red,"Organic Egg","82","8 pcs"),
)

val productTypeList = listOf<ProductTypeModel>(
    ProductTypeModel(R.drawable.rices,"Rice", splashColor),
    ProductTypeModel(R.drawable.fruitsandveg,"Vegetables & Fruits", productTyYellow),
    ProductTypeModel(R.drawable.bread,"Bakery", productTyPink),
    ProductTypeModel(R.drawable.pulses,"Pulses", productTyOrange),
)


val exploreProductList = listOf<ExploreModel>(
    ExploreModel(R.drawable.fruitsandveg,"Fresh Fruits\n"+"& Vegetable", productTyGreen),
    ExploreModel(R.drawable.oil,"Cooking Oil\n" + "& Ghee", productTyOrange),
        ExploreModel(R.drawable.meats,"Meat & Fish", productTyYellow),
    ExploreModel(R.drawable.bread,"Bakery & Snacks", productTyPink),
    ExploreModel(R.drawable.diary,"Diary & Eggs", productTyYellow),
    ExploreModel(R.drawable.bevarage,"Beverages", productTyBlue),
)

val cartItemList = listOf<CartItemModel>(
    CartItemModel(image = R.drawable.coke, productName = "Coke", productPrice = "$12", qty = 5,"5 Pcs"),
    CartItemModel(image = R.drawable.egg_red, productName = "Egg Organic Red", productPrice = "$4.99", qty = 4,"4 Pcs"),
    CartItemModel(image = R.drawable.egg_red, productName = "Egg Organic Red", productPrice = "$4.99", qty = 4,"4 Pcs"),
        CartItemModel(image = R.drawable.bannan, productName = "Organic Banana", productPrice = "$5.89", qty = 8,"8 Pcs"),
    CartItemModel(image = R.drawable.ginger, productName = "Ginger", productPrice = "$15", qty = 1,"250 gms"),
)

val favouriteList = listOf<FavouriteModel>(
    FavouriteModel(image = R.drawable.coke, productName = "Coke", price = "12", productInfo = "5 Pcs"),
    FavouriteModel(image = R.drawable.egg_red, productName = "Egg Organic Red", price = "4.99", productInfo ="4 Pcs"),
    FavouriteModel(image = R.drawable.egg_red, productName = "Egg Organic Red", price = "4.99",  productInfo ="4 Pcs"),
    FavouriteModel(image = R.drawable.bannan, productName = "Organic Banana", price = "5.89",  productInfo ="8 Pcs"),
    FavouriteModel(image = R.drawable.ginger, productName = "Ginger", price = "15",  productInfo ="250 gms"),
)

val accountMenuList = listOf<AccountMenuModel>(
    AccountMenuModel(R.drawable.orders_icon,"Orders"),
    AccountMenuModel(R.drawable.details_icon,"My Details"),
    AccountMenuModel(R.drawable.delivery_icon,"Delivery Address"),
    AccountMenuModel(R.drawable.card_icon,"Payment Methods"),
    AccountMenuModel(R.drawable.promo_icon,"Promo Code"),
    AccountMenuModel(R.drawable.notification_icon,"Notification"),
    AccountMenuModel(R.drawable.help_icon,"Help"),
    AccountMenuModel(R.drawable.about_icon,"About"),

)