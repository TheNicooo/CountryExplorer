# Project-specific R8 rules. Library rules (Retrofit, OkHttp, Gson, Hilt, Compose)
# ship inside their own artifacts and are applied automatically.

# DTOs are reached only through Gson's reflection, so R8 sees them as unused and
# strips them. @SerializedName carries the JSON names, so obfuscation stays allowed.
-keep,allowobfuscation class com.techtest.countryexplorer.data.model.** { <fields>; }
