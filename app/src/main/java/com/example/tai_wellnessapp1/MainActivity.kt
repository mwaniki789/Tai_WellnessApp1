package com.example.tai_wellnessapp1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    private var mInterstitialAd: InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //        banner ad
        MobileAds.initialize(this)
        val adView=findViewById<AdView>(R.id.ad_view)
        val adRequest= AdRequest.Builder().build()
        adView.loadAd(adRequest)

        //        load Intestetial Ad
        loadInterstitialAd()


        //        find our views
        val healthyRecepies=findViewById<Button>(R.id.healthy_recipies)
        healthyRecepies.setOnClickListener {
            val intent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
        //Nutrition advice
        val nutritionAdvice=findViewById<Button>(R.id.nutrition_advice)
        nutritionAdvice.setOnClickListener {
            val intent= Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(intent)
        }
        //meditation
        val meditation=findViewById<Button>(R.id.meditation_)
        meditation.setOnClickListener {
            val intent= Intent(applicationContext, Meditation::class.java)
            startActivity(intent)
        }
        //hydration alert
        val hydrationAlert=findViewById<Button>(R.id.hydration_alert)
        hydrationAlert.setOnClickListener {
            val intent= Intent(applicationContext, HydrationAlert::class.java)
            startActivity(intent)
        }
        //start exercise
        val startExercise=findViewById<Button>(R.id.start_exercise)
        startExercise.setOnClickListener {
            val intent= Intent(applicationContext, StartExercise::class.java)
            startActivity(intent)
        }
        //daily motivation
        val dailyMotivation=findViewById<Button>(R.id.daily_motivation)
        dailyMotivation.setOnClickListener {
            val intent= Intent(applicationContext, DailyMotivation::class.java)
            startActivity(intent)
        }
        //Weekly goals
        val weeklyGoals=findViewById<Button>(R.id.weekly_goals)
        weeklyGoals.setOnClickListener {
            val intent= Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(intent)
        }
        //Check Progress
        val checkProgress=findViewById<Button>(R.id.check_progress)
        checkProgress.setOnClickListener {
            val intent= Intent(applicationContext, CheckProgress::class.java)
            startActivity(intent)
        }

    }

    //    load our interstitial ad

//    copy
fun loadInterstitialAd(){
    val adRequest= AdRequest.Builder().build()
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                mInterstitialAd=null
            }
        }
    )
}

    //    show interstitial Ad
    fun showInterstitialAd(){
        if (mInterstitialAd!=null){
            mInterstitialAd?.show(this)
        }
    }


}
