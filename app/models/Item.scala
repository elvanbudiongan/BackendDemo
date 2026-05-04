package models

import java.util.UUID
import play.api.libs.json._
import java.time.Instant



case class Item(
	id: UUID = UUID.randomUUID(),
	name: String,
	quantity: Int,
	price: BigDecimal,
	createdBy: Option[UUID],
	createdAt: Instant = Instant.now,
	updatedAt: Instant = Instant.now
)

object Item{
	implicit val Format: OFormat[Item] = Json.format[Item]
}


