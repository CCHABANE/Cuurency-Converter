package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.annotations.SerializedName;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Path;

public class MainActivity extends AppCompatActivity {

    // 1. نموذج استجابة API
    public static class ExchangeResponse {
        public String result;

        @SerializedName("base_code")
        public String baseCode;

        public Map<String, Double> rates;
    }

    // 2. واجهة Retrofit
    public interface CurrencyApiService {
        @GET("v6/latest/{base}")
        Call<ExchangeResponse> getRates(@Path("base") String baseCurrency);
    }

    private void applyThemeColors() {
        int nightModeFlags = getResources().getConfiguration().uiMode
                & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
        boolean isDark = (nightModeFlags == android.content.res.Configuration.UI_MODE_NIGHT_YES);

        // 1. ضبط لون أيقونات شريط الحالة (الساعة والبطارية)
        new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(!isDark);

        // 2. اختيار الألوان حسب الوضع
        int bgColor = android.graphics.Color.parseColor(isDark ? "#121212" : "#FFFFFF");
        int brandGreen = android.graphics.Color.parseColor(isDark ? "#4CAF50" : "#008000");
        int textPrimary = android.graphics.Color.parseColor(isDark ? "#E8F0E8" : "#1F291F");
        int textSecondary = android.graphics.Color.parseColor(isDark ? "#A0ACA0" : "#667066");
        int resultBg = android.graphics.Color.parseColor(isDark ? "#1B2A1B" : "#F3F9F3");
        int resultText = android.graphics.Color.parseColor(isDark ? "#81C784" : "#006400");

        // 3. تطبيق الألوان على الخلفية والنصوص
        findViewById(R.id.main).setBackgroundColor(bgColor);
        ((TextView) findViewById(R.id.textView1)).setTextColor(brandGreen);
        ((TextView) findViewById(R.id.tvSubtitle)).setTextColor(textSecondary);
        ((TextView) findViewById(R.id.textView2)).setTextColor(textPrimary);
        ((TextView) findViewById(R.id.textView3)).setTextColor(textPrimary);
        ((TextView) findViewById(R.id.textView4)).setTextColor(textPrimary);
        ((TextView) findViewById(R.id.tvRateInfo)).setTextColor(textSecondary);

        // 4. تطبيق الألوان على الأزرار
        Button btnConvert = findViewById(R.id.button);
        btnConvert.setBackgroundTintList(android.content.res.ColorStateList.valueOf(brandGreen));

        MaterialButton btnSwap = findViewById(R.id.btnSwap);
        btnSwap.setTextColor(brandGreen);
        btnSwap.setStrokeColor(android.content.res.ColorStateList.valueOf(brandGreen));

        // 5. تطبيق الألوان على حقول الإدخال ومربع النتيجة
        int[] inputLayoutIds = {
                R.id.textInputLayout,
                R.id.textInputLayout2,
                R.id.textInputLayout3
        };
        android.content.res.ColorStateList strokeList =
                android.content.res.ColorStateList.valueOf(brandGreen);

        for (int id : inputLayoutIds) {
            com.google.android.material.textfield.TextInputLayout layout = findViewById(id);
            layout.setBoxStrokeColor(brandGreen);
            layout.setHintTextColor(strokeList);
        }

        ((AutoCompleteTextView) findViewById(R.id.FromField)).setTextColor(textPrimary);
        ((AutoCompleteTextView) findViewById(R.id.toField)).setTextColor(textPrimary);
        ((TextInputEditText) findViewById(R.id.amountt)).setTextColor(textPrimary);

        com.google.android.material.textfield.TextInputLayout resultLayout = findViewById(R.id.resultLayout);
        resultLayout.setBoxBackgroundColor(resultBg);
        resultLayout.setBoxStrokeColor(brandGreen);
        resultLayout.setHintTextColor(strokeList);
        ((TextInputEditText) findViewById(R.id.Resultt)).setTextColor(resultText);
    }
    // 3. إعداد Retrofit
    private static CurrencyApiService apiService;

    private static CurrencyApiService getApiService() {
        if (apiService == null) {
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://open.er-api.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            apiService = retrofit.create(CurrencyApiService.class);
        }
        return apiService;
    }

    private static final String USD = "American Dollar (USD)";
    private static final String EUR = "Euro (EUR)";
    private static final String DZD = "Algerian Dinar (DZD)";
    private static final String GBP = "British Pound (GBP)";

    private final Map<String, String> currencyCodes = new HashMap<>();
    private final Map<String, String> currencyFlags = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // إظهار الساعة والبطارية باللون الداكن فوق الخلفية البيضاء
        new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(true);

        // تعبئة رموز العملات والأعلام
        currencyCodes.put(USD, "USD");
        currencyCodes.put(EUR, "EUR");
        currencyCodes.put(DZD, "DZD");
        currencyCodes.put(GBP, "GBP");

        currencyFlags.put(USD, "🇺🇸");
        currencyFlags.put(EUR, "🇪🇺");
        currencyFlags.put(DZD, "🇩🇿");
        currencyFlags.put(GBP, "🇬🇧");

        Button btnConvert = findViewById(R.id.button);
        MaterialButton btnSwap = findViewById(R.id.btnSwap);
        TextInputEditText etAmount = findViewById(R.id.amountt);
        TextInputEditText etResult = findViewById(R.id.Resultt);
        AutoCompleteTextView fromDropdown = findViewById(R.id.FromField);
        AutoCompleteTextView toDropdown = findViewById(R.id.toField);
        TextView tvFromFlag = findViewById(R.id.tvFromFlag);
        TextView tvToFlag = findViewById(R.id.tvToFlag);
        TextView tvRateInfo = findViewById(R.id.tvRateInfo);

        List<String> currenciesList = Arrays.asList(USD, EUR, DZD, GBP);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.dropdownlist, currenciesList);

        fromDropdown.setAdapter(adapter);
        toDropdown.setAdapter(adapter);

        // القيم الافتراضية (false يمنع فلترة القائمة المنسدلة)
        fromDropdown.setText(USD, false);
        toDropdown.setText(EUR, false);
        tvFromFlag.setText(currencyFlags.get(USD));
        tvToFlag.setText(currencyFlags.get(EUR));

        // تحديث الأعلام عند اختيار عملة
        fromDropdown.setOnItemClickListener((parent, view, position, id) -> {
            String selected = fromDropdown.getText().toString();
            tvFromFlag.setText(currencyFlags.getOrDefault(selected, ""));
        });

        toDropdown.setOnItemClickListener((parent, view, position, id) -> {
            String selected = toDropdown.getText().toString();
            tvToFlag.setText(currencyFlags.getOrDefault(selected, ""));
        });

        // زر التبديل السريع بين From و To
        btnSwap.setOnClickListener(v -> {
            String fromText = fromDropdown.getText().toString();
            String toText = toDropdown.getText().toString();

            fromDropdown.setText(toText, false);
            toDropdown.setText(fromText, false);
            tvFromFlag.setText(currencyFlags.getOrDefault(toText, ""));
            tvToFlag.setText(currencyFlags.getOrDefault(fromText, ""));
        });

        // زر التحويل
        btnConvert.setOnClickListener(v -> {
            String amountText = etAmount.getText() != null
                    ? etAmount.getText().toString().trim()
                    : "";

            if (amountText.isEmpty()) {
                etAmount.setError("Please enter an amount");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountText);
            } catch (NumberFormatException e) {
                etAmount.setError("Invalid number");
                return;
            }

            if (amount < 0) {
                etAmount.setError("Invalid number");
                return;
            }

            String fromCode = currencyCodes.get(fromDropdown.getText().toString());
            String toCode = currencyCodes.get(toDropdown.getText().toString());

            if (fromCode == null || toCode == null) {
                Toast.makeText(this, "Please select valid currencies", Toast.LENGTH_SHORT).show();
                return;
            }

            if (fromCode.equals(toCode)) {
                etResult.setText(String.format(Locale.US, "%.2f %s", amount, toCode));
                tvRateInfo.setText("1 " + fromCode + " = 1.00 " + toCode);
                return;
            }

            convertWithRetrofit(amount, fromCode, toCode, btnConvert, etResult, tvRateInfo);
        });
    }

    private void convertWithRetrofit(
            double amount,
            String fromCode,
            String toCode,
            Button btnConvert,
            TextInputEditText etResult,
            TextView tvRateInfo
    ) {
        btnConvert.setEnabled(false);
        btnConvert.setText("Converting...");

        getApiService().getRates(fromCode).enqueue(new Callback<ExchangeResponse>() {
            @Override
            public void onResponse(@NonNull Call<ExchangeResponse> call,
                                   @NonNull Response<ExchangeResponse> response) {
                btnConvert.setEnabled(true);
                btnConvert.setText("Convert");

                if (response.isSuccessful() && response.body() != null && response.body().rates != null) {
                    Double rate = response.body().rates.get(toCode);
                    if (rate != null) {
                        double result = amount * rate;
                        etResult.setText(String.format(Locale.US, "%.2f %s", result, toCode));
                        tvRateInfo.setText(String.format(
                                Locale.US,
                                "1 %s = %.4f %s",
                                fromCode,
                                rate,
                                toCode
                        ));
                    } else {
                        Toast.makeText(MainActivity.this,
                                "Rate not available for " + toCode,
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this,
                            "Server error. Please try again.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ExchangeResponse> call, @NonNull Throwable t) {
                btnConvert.setEnabled(true);
                btnConvert.setText("Convert");
                Toast.makeText(MainActivity.this,
                        "Connection error. Check your internet.",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}