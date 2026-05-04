package models


import slick.jdbc.PostgresProfile.api._
import java.util.UUID
import java.time.Instant


class ItemsTable(tag: Tag) extends Table[Item](tag, "ITEM") {

  def id      = column[UUID]("ID", O.PrimaryKey, O.Default(UUID.randomUUID()))
  def name  = column[String]("NAME")
  def quantity = column[Int]("QUANTITY")
  def price = column[BigDecimal]("PRICE")
  def createdBy = column[Option[UUID]]("CREATED_BY")
  def createdAt = column[Instant]("CREATED_AT")
  def updatedAt = column[Instant]("UPDATED_AT")

  def * = (id, name, quantity, price,createdBy,createdAt, updatedAt).mapTo[Item]
}


val items = TableQuery[ItemsTable]