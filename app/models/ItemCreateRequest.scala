package models

import play.api.libs.json._



case class ItemCreateRequest(
	name: String,
	quantity: Int,
	price: BigDecimal,
)

object ItemCreateRequest{
	implicit val Format: OFormat[ItemCreateRequest] = Json.format[ItemCreateRequest]
}