package Models

data class AccessFeatures(
    val id: Int,
    val title: String,
    val icon: String
)

data class AccessFeatureResponse(
    val access_features: List<AccessFeatures>
)